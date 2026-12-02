package ru.VirtaMarketAnalyzer.parser;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.VirtaMarketAnalyzer.data.*;
import ru.VirtaMarketAnalyzer.main.Utils;
import ru.VirtaMarketAnalyzer.main.Wizard;
import ru.VirtaMarketAnalyzer.scrapper.Downloader;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Created by cobr123 on 26.02.16.
 */
public final class ServiceAtCityParser {
    private static final Logger logger = LoggerFactory.getLogger(ServiceAtCityParser.class);

    private static ServiceSpecRetail addRetailStatByProduct(final String host, final String realm, final String productID, final City city) {
        try {
            final TradeAtCity tac = CityParser.get(Wizard.host, realm, city, ProductInitParser.getTradingProduct(host, realm, productID)).build();
            return new ServiceSpecRetail(tac.getLocalPrice(), tac.getLocalQuality(), tac.getShopPrice(), tac.getShopQuality());
        } catch (final Exception e) {
            logger.error("Ошибка: ", e);
        }
        return null;
    }

    private static Map<String, ServiceSpecRetail> getRetailStat(final String host, final String realm
            , final UnitTypeSpec spec
            , final City city
            , final Set<String> tradingProductsId
    ) {
        final Map<String, ServiceSpecRetail> stat = new HashMap<>();
        if (tradingProductsId.contains(spec.equipment().id())) {
            stat.put(spec.equipment().id(), addRetailStatByProduct(host, realm, spec.equipment().id(), city));
        }

        spec.rawMaterials()
                .stream()
                .forEach(mat -> {
                    if (tradingProductsId.contains(mat.id())) {
                        stat.put(mat.id(), addRetailStatByProduct(host, realm, mat.id(), city));
                    } else {
                        //на реалме fast в рознице нет товара 'Прохладительные напитки', а в расходниках сервиса есть
                        stat.put(mat.id(), new ServiceSpecRetail(0, 0, 0, 0));
//                        logger.error("tradingProductsId не содержит id '" + mat.getId() + "', realm = " + realm);
                    }
                });
        return stat;
    }

    private static ServiceSpecRetail calcBySpec(final String realm, final UnitTypeSpec spec, final Map<String, ServiceSpecRetail> stat) {
        try {
//            logger.info("spec.getRawMaterials().size() = {}", spec.getRawMaterials().size());
//            logger.info("stat.containsKey(spec.getEquipment()) = {}", stat.containsKey(spec.getEquipment().getId()));
            if (!spec.rawMaterials().isEmpty()) {
                final double localPrice = spec.rawMaterials()
                        .stream()
                        .mapToDouble(mat -> stat.get(mat.id()).localPrice() * mat.quantity())
                        .sum();
                final double localQuality = spec.rawMaterials()
                        .stream()
                        .mapToDouble(mat -> stat.get(mat.id()).localQuality())
                        .average().orElse(0);
                final double shopPrice = spec.rawMaterials()
                        .stream()
                        .mapToDouble(mat -> stat.get(mat.id()).shopPrice() * mat.quantity())
                        .sum();
                final double shopQuality = spec.rawMaterials()
                        .stream()
                        .mapToDouble(mat -> stat.get(mat.id()).shopQuality())
                        .average().orElse(0);
                return new ServiceSpecRetail(localPrice, localQuality, shopPrice, shopQuality);
            } else if (stat.containsKey(spec.equipment().id())) {
                final ServiceSpecRetail serviceSpecRetail = stat.get(spec.equipment().id());
                final double localPrice = serviceSpecRetail.localPrice();
                final double localQuality = serviceSpecRetail.localQuality();
                final double shopPrice = serviceSpecRetail.shopPrice();
                final double shopQuality = serviceSpecRetail.shopQuality();
                return new ServiceSpecRetail(localPrice, localQuality, shopPrice, shopQuality);
            }
        } catch (final Exception e) {
            logger.error("stat.size() = {}", stat.size());
            for (final RawMaterial mat : spec.rawMaterials()) {
                logger.error("('{}', stat.containsKey('{}') = {}", mat.caption(), mat.id(), stat.containsKey(mat.id()));
            }
            logger.error("spec.getCaption() = {}, spec.getRawMaterials().size() = {}, realm = {}", spec.caption(), spec.rawMaterials().size(), realm, e);
        }
        return new ServiceSpecRetail(0, 0, 0, 0);
    }

    public static ServiceAtCity get(
            final String host
            , final String realm
            , final City city
            , final UnitType service
            , final List<Region> regions
            , final Set<String> tradingProductsId
            , final List<RentAtCity> rents
    ) throws IOException {
        final ServiceMetrics serviceMetrics = getServiceMetrics(host, realm, city, service);
        final Map<String, Double> percentBySpec = getPercentBySpec(host, realm, city, service);

        final double incomeTaxRate = (regions == null) ? 0 : regions.stream().filter(r -> r.id().equals(city.regionId())).findFirst().get().incomeTaxRate();

        final Map<String, Map<String, ServiceSpecRetail>> retailBySpec = new HashMap<>();
        final Map<String, ServiceSpecRetail> retailCalcBySpec = new HashMap<>();
        service.specializations().forEach(spec -> {
            final Map<String, ServiceSpecRetail> stat = getRetailStat(host, realm, spec, city, tradingProductsId);
            retailCalcBySpec.put(spec.caption(), calcBySpec(realm, spec, stat));
            //в retailBySpec только расходники, оборудование не включаем
            stat.remove(spec.equipment().id());
            retailBySpec.put(spec.caption(), stat);
        });

        final double areaRent = rents.stream()
                .filter(r -> r.cityId().equalsIgnoreCase(city.id()))
                .filter(r -> r.unitTypeImgSrc().equalsIgnoreCase(service.getUnitTypeImgSrc()))
                .findAny()
                .get()
                .areaRent();

        return new ServiceAtCity(city.countryId()
                , city.regionId()
                , city.id()
                , serviceMetrics.sales()
                , serviceMetrics.price()
                , serviceMetrics.unitCount()
                , serviceMetrics.companyCount()
                , Utils.round2(serviceMetrics.revenuePerRetail() * 100.0)
                , percentBySpec
                , city.wealthIndex()
                , incomeTaxRate
                , retailBySpec
                , retailCalcBySpec
                , areaRent
        );
    }

    public static List<ServiceAtCity> get(
            final String host
            , final String realm
            , final List<City> cities
            , final UnitType service
            , final List<Region> regions
            , final List<RentAtCity> rents
    ) throws IOException {
        //получаем список доступных розничных товаров
        final Set<String> tradingProductsId = ProductInitParser.getTradingProducts(host, realm).stream().map(Product::id).collect(Collectors.toSet());

        return cities.parallelStream().map(city -> {
                    try {
                        return get(host, realm, city, service, regions, tradingProductsId, rents);
                    } catch (final Exception e) {
                        logger.error(e.getLocalizedMessage(), e);
                    }
                    return null;
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    private static ServiceMetrics getServiceMetrics(final String host, final String realm, final City city, final UnitType service) throws IOException {
        //TODO: &produce_id=422835
        final String url = host + "api/" + realm + "/main/marketing/report/service/metrics?geo=" + city.getGeo() + "&unit_type_id=" + service.id();
        try {
            final String json = Downloader.getJson(url);
            if ("false".equalsIgnoreCase(json)) {
                // если запрос возвращает false значит не было продаж в этом городе в этот ход
                return new ServiceMetrics("", 0, 0, 0, 0, 0, "", "", "");
            }
            final Gson gson = new Gson();
            final Type mapType = new TypeToken<Map<String, Object>>() {
            }.getType();
            final Map<String, Object> mapOfMetrics = gson.fromJson(json, mapType);

            final String name = mapOfMetrics.get("name").toString();
            final String symbol = mapOfMetrics.get("symbol").toString();
            final String specialization = mapOfMetrics.get("specialization").toString();

            if (mapOfMetrics.get("turn_id") == null) {
                logger.trace("Не найден turn_id. {}&format=debug", url);
                logger.trace("{}{}/main/globalreport/marketing?geo={}&unit_type_id={}#by-service", host, realm, city.getGeo(), service.id());
                return new ServiceMetrics("", 0, 0, 0, 0, 0, name, symbol, specialization);
            } else {
                final String turnId = mapOfMetrics.get("turn_id").toString();
                final double price = Double.parseDouble(mapOfMetrics.get("price").toString());
                final long sales = Long.parseLong(mapOfMetrics.get("sales").toString());
                final int unitCount = Integer.parseInt(mapOfMetrics.get("unit_count").toString());
                final int companyCount = Integer.parseInt(mapOfMetrics.get("company_count").toString());
                final double revenuePerRetail = Double.parseDouble(mapOfMetrics.get("revenue_per_retail").toString());

                return new ServiceMetrics(turnId, price, sales, unitCount, companyCount, revenuePerRetail, name, symbol, specialization);
            }
        } catch (final Exception e) {
            logger.error("{}&format=debug", url);
            throw e;
        }
    }

    private static Map<String, Double> getPercentBySpec(final String host, final String realm, final City city, final UnitType service) throws IOException {
        final Map<String, Double> percentBySpec = new HashMap<>();
        //TODO: &produce_id=422835
        final String url = host + "api/" + realm + "/main/marketing/report/service/specializations?geo=" + city.getGeo() + "&unit_type_id=" + service.id();
        try {
            final String json = Downloader.getJson(url);
            final Gson gson = new Gson();
            final Type mapType = new TypeToken<Map<String, Map<String, Object>>>() {
            }.getType();
            final Map<String, Map<String, Object>> mapOfMetrics = gson.fromJson(json, mapType);

            for (final Map.Entry<String, Map<String, Object>> entry : mapOfMetrics.entrySet()) {
                final Map<String, Object> metrics = entry.getValue();

                final String caption = metrics.get("name").toString();
                final double marketPerc = Double.parseDouble(metrics.get("market_size").toString());

                percentBySpec.put(caption, marketPerc);
            }
        } catch (final Exception e) {
            logger.error("{}&format=debug", url);
            throw e;
        }
        return percentBySpec;
    }
}

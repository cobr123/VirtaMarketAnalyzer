package ru.VirtaMarketAnalyzer.ml;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.VirtaMarketAnalyzer.data.*;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Created by cobr123 on 16.01.16.
 */
public final class PrepareAnalitics {
    private static final Logger logger = LoggerFactory.getLogger(PrepareAnalitics.class);

    public static List<RetailAnalytics> getRetailAnalitincsByProducts(
            final List<Shop> shops
            , final List<TradeAtCity> stats
            , final Product product
            , final List<City> cities
    ) {
        final Map<String, List<Shop>> shopBy = shops.parallelStream().collect(Collectors.groupingBy(Shop::getGeo));

        return getRetailAnalitincsByProduct(product, shopBy, stats, cities);
    }

    public static List<RetailAnalytics> getRetailAnalitincsByProduct(final Product product,
                                                                     final Map<String, List<Shop>> shopBy,
                                                                     final List<TradeAtCity> stats,
                                                                     final List<City> cities
    ) {
        final Map<String, List<TradeAtCity>> statsBy = stats.parallelStream()
                .filter(tradeAtCity -> tradeAtCity.getProductId().equals(product.id()))
                .collect(Collectors.groupingBy(TradeAtCity::getGeo));
        final List<RetailAnalytics> retailAnalitincs = new ArrayList<>();

        for (final Map.Entry<String, List<TradeAtCity>> entry : statsBy.entrySet()) {
            try {
                for (final TradeAtCity tradeAtCity : entry.getValue()) {
                    if (!shopBy.containsKey(entry.getKey())) {
                        continue;
                    }
                    for (final Shop shop : shopBy.get(entry.getKey())) {
                        try {
                            final Optional<ShopProduct> shopProductOpt = shop.shopProducts().stream().filter(sp -> sp.getProductId().equals(product.id())).findFirst();
                            if (shopProductOpt.isEmpty()) {
                                continue;
                            }
                            final ShopProduct shopProduct = shopProductOpt.get();
                            retailAnalitincs.add(
                                    new RetailAnalytics(
                                            product.id(),
                                            product.productCategory(),
                                            shop.shopSize(),
                                            shop.townDistrict(),
                                            shop.departmentCount(),
                                            shop.notoriety(),
                                            shop.visitorsCount(),
                                            shop.serviceLevel(),
                                            shopProduct.getSellVolumeAsNumber(),
                                            shopProduct.getPrice(),
                                            shopProduct.getQuality(),
                                            shopProduct.getBrand(),
                                            shopProduct.getMarketShare(),
                                            tradeAtCity.getWealthIndex(),
                                            tradeAtCity.getEducationIndex(),
                                            tradeAtCity.getAverageSalary(),
                                            tradeAtCity.getMarketIdx(),
                                            tradeAtCity.getVolume(),
                                            tradeAtCity.getSellerCnt(),
                                            tradeAtCity.getLocalPercent(),
                                            tradeAtCity.getLocalPrice(),
                                            tradeAtCity.getLocalQuality(),
                                            cities.stream().filter(c -> c.id().equals(tradeAtCity.getTownId())).findAny().get().demography()
                                    )
                            );
                        } catch (final Exception e) {
                            logger.error(e.getLocalizedMessage(), e);
                        }
                    }
                }
            } catch (final Exception e) {
                logger.error(e.getLocalizedMessage(), e);
            }
        }
        return retailAnalitincs;
    }
}

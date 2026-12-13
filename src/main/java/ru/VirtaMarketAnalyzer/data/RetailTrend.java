package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;
import ru.VirtaMarketAnalyzer.main.TrendUpdater;

import java.util.Date;

/**
 * Created by cobr123 on 09.02.2017.
 */
public record RetailTrend(@SerializedName("d") String dateStr,
                          @SerializedName("lpr") double localPrice,
                          @SerializedName("lq") double localQuality,
                          @SerializedName("spr") double shopPrice,
                          @SerializedName("sq") double shopQuality,
                          @SerializedName("v") double volume) {

    public static RetailTrend fromTradeAtCity(final TradeAtCity tradeAtCity, final Date date) {
        return new RetailTrend(
                TrendUpdater.dateFormat.format(date),
                tradeAtCity.getLocalPrice(),
                tradeAtCity.getLocalQuality(),
                tradeAtCity.getShopPrice(),
                tradeAtCity.getShopQuality(),
                tradeAtCity.getVolume()
        );
    }
}

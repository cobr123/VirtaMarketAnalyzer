package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

/**
 * Created by cobr123 on 09.02.2017.
 */
public record RetailTrend(@SerializedName("d") String dateStr,
                          @SerializedName("lpr") double localPrice,
                          @SerializedName("lq") double localQuality,
                          @SerializedName("spr") double shopPrice,
                          @SerializedName("sq") double shopQuality,
                          @SerializedName("v") double volume) {
}

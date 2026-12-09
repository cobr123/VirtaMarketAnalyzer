package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

import java.util.List;

/**
 * Created by cobr123 on 13.02.2017.
 */
public record ProductRemainTrend(@SerializedName("d") String dateStr,
                                 @SerializedName("r") double remain,
                                 @SerializedName("q") double quality,
                                 @SerializedName("p") double price,
                                 @SerializedName("s") List<ProductRemainTrendSup> sup) {
}

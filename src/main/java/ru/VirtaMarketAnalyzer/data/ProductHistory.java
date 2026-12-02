package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

/**
 * Created by cobr123 on 16.10.2016.
 */
public record ProductHistory(@SerializedName("pi") String productID,
                             @SerializedName("vp") long volumeProd,
                             @SerializedName("vc") long volumeCons,
                             @SerializedName("q") double quality,
                             @SerializedName("c") double cost,
                             @SerializedName("av") double assessedValue) {
}

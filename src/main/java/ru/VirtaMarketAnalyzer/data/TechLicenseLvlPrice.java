package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

public record TechLicenseLvlPrice(@SerializedName("ask_count") int askCount,
                                  @SerializedName("bid_count") int bidCount,
                                  @SerializedName("price") double price) {
}

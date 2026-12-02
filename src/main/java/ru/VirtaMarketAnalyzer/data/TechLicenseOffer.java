package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

public record TechLicenseOffer(@SerializedName("unit_type_id") String unitTypeID,
                               @SerializedName("level") int level,
                               @SerializedName("ask_count") int askCount,
                               @SerializedName("bid_count") int bidCount) {
}

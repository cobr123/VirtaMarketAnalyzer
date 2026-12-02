package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

/**
 * Created by cobr123 on 25.04.2015.
 */
public record Region(@SerializedName("ci") String countryId,
                     @SerializedName("i") String id,
                     @SerializedName("c") String caption,
                     @SerializedName("itr") double incomeTaxRate) {
}

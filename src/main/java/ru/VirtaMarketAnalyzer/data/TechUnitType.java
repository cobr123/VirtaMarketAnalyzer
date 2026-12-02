package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

/**
 * Created by cobr123 on 21.03.2016.
 */
public record TechUnitType(@SerializedName("i") String id,
                           @SerializedName("c") String caption) {
}

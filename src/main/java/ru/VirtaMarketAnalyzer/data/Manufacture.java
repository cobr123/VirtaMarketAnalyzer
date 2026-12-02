package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

import java.util.List;

/**
 * Created by cobr123 on 18.05.2015.
 */
public record Manufacture(@SerializedName("i") String id,
                          @SerializedName("mc") String manufactureCategory,
                          @SerializedName("c") String caption,
                          @SerializedName("ms") List<ManufactureSize> sizes) {
}

package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

/**
 * Created by cobr123 on 10.11.2016.
 */
public record ManufactureSize(@SerializedName("wc") int workplacesCount,
                              @SerializedName("me") int maxEquipment,
                              @SerializedName("bdw") int buildingDurationWeeks) {
}

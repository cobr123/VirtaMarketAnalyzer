package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

import java.util.List;

/**
 * Created by cobr123 on 26.02.2016.
 */
public record UnitTypeSpec(@SerializedName("i") String id,
                           @SerializedName("c") String caption,
                           @SerializedName("e") Product equipment,
                           @SerializedName("rm") List<RawMaterial> rawMaterials) {
}

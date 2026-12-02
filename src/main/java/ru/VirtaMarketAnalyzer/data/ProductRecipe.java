package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

import java.util.List;

/**
 * Created by cobr123 on 18.05.2015.
 */
public record ProductRecipe(@SerializedName("i") String manufactureID,
                            @SerializedName("s") String specialization,
                            @SerializedName("e") Product equipment,
                            @SerializedName("epw") double equipmentPerWorker,
                            @SerializedName("ec") double energyConsumption,
                            @SerializedName("ip") List<ManufactureIngredient> inputProducts,
                            @SerializedName("rp") List<ManufactureResult> resultProducts) {
}

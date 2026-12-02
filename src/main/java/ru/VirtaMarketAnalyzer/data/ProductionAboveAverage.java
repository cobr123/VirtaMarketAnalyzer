package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

import java.util.List;

/**
 * Created by r.tabulov on 16.10.2016.
 */
public record ProductionAboveAverage(@SerializedName("mi") String manufactureID,
                                     @SerializedName("s") String specialization,
                                     @SerializedName("pi") String productID,
                                     @SerializedName("v") long volume,
                                     @SerializedName("q") double quality,
                                     @SerializedName("c") double cost,
                                     @SerializedName("tl") double techLvl,
                                     @SerializedName("ir") List<ProductRemain> ingredientsRemain,
                                     @SerializedName("mwc") long maxWorkplacesCount,
                                     @SerializedName("ctm") boolean cheaperThenMarket) {
    public ProductionAboveAverage(final String manufactureID
            , final String specialization
            , final String productID
            , final long volume
            , final double quality
            , final double cost
            , final List<ProductRemain> ingredientsRemain
            , final double techLvl
            , final long maxWorkplacesCount
            , final boolean cheaperThenMarket
    ) {
        this(manufactureID, specialization, productID, volume, quality, cost, techLvl, ingredientsRemain, maxWorkplacesCount, cheaperThenMarket);
    }
}

package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

import java.util.List;

/**
 * Created by cobr123 on 17.02.2019.
 */
public record ServiceGuideProduct(@SerializedName("pi") String productId,
                                  @SerializedName("qps") double quantityPerSell,
                                  @SerializedName("q") double quality,
                                  @SerializedName("bp") double buyPrice,
                                  @SerializedName("sp") double sellPrice,
                                  @SerializedName("v") long volume,
                                  @SerializedName("sui") List<String> suppliersUnitIds) {
}

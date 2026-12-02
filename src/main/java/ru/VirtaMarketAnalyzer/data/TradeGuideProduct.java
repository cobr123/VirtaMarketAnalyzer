package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

import java.util.List;

/**
 * Created by cobr123 on 08.02.2019.
 */
public record TradeGuideProduct(@SerializedName("pi") String productId,
                                @SerializedName("q") double quality,
                                @SerializedName("bp") double buyPrice,
                                @SerializedName("sp") double sellPrice,
                                @SerializedName("v") long volume,
                                @SerializedName("iat") double incomeAfterTax,
                                @SerializedName("sui") List<String> suppliersUnitIds) {
}

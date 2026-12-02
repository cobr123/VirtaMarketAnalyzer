package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

/**
 * Created by cobr123 on 18.05.2015.
 */
public record ManufactureResult(@SerializedName("pi") String productID,
                                @SerializedName("pbq") Double prodBaseQty,
                                @SerializedName("rq") Double resultQty,
                                @SerializedName("qbp") Double qualityBonusPercent) {
    // количество товаров производимых 1 человеком
    // итоговое количество товара за единицу производства
}

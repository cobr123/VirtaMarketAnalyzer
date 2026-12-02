package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

/**
 * Created by cobr123 on 18.05.2015.
 */
public record ManufactureIngredient(@SerializedName("pi") String productID,
                                    @SerializedName("q") Double qty,
                                    @SerializedName("mq") Double minQuality) {
}

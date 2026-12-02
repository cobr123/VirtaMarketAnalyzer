package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

/**
 * Created by cobr123 on 06.07.2016.
 */
public record ServiceSpecRetail(@SerializedName("lpr") double localPrice,
                                @SerializedName("lq") double localQuality,
                                @SerializedName("spr") double shopPrice,
                                @SerializedName("sq") double shopQuality) {
    public ServiceSpecRetail(final double localPrice, final double localQuality, final double shopPrice, final double shopQuality) {
        //round up to two decimal points
        this.localPrice = Math.round(localPrice * 100.0) / 100.0;
        this.localQuality = Math.round(localQuality * 100.0) / 100.0;
        this.shopPrice = Math.round(shopPrice * 100.0) / 100.0;
        this.shopQuality = Math.round(shopQuality * 100.0) / 100.0;
    }
}

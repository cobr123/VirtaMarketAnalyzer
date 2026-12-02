package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

import java.util.List;

/**
 * Created by cobr123 on 08.02.2019.
 */
public record TradeGuide(@SerializedName("ci") String countryId,
                         @SerializedName("ri") String regionId,
                         @SerializedName("ti") String townId,
                         @SerializedName("tgp") List<TradeGuideProduct> tradeGuideProduct) {

    public String getGeo() {
        return countryId() + "/" + regionId() + "/" + townId();
    }
}

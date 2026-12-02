package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

import java.util.List;

/**
 * Created by cobr123 on 20.03.16.
 */
public record TechLicenseLvl(@SerializedName("i") String techId,
                             @SerializedName("l") int lvl,
                             @SerializedName("awb") List<TechLicenseAskBid> askWoBid) {
}

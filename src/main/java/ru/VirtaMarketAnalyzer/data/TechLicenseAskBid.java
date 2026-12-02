package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

/**
 * Created by cobr123 on 21.03.2016.
 */
public record TechLicenseAskBid(@SerializedName("p") double price,
                                @SerializedName("q") int quantity) {
}

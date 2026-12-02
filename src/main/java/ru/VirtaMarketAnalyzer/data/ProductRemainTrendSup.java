package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

/**
 * Created by cobr123 on 02.03.2017.
 */
public record ProductRemainTrendSup(@SerializedName("cn") String companyName,
                                    @SerializedName("ui") String unitID,
                                    @SerializedName("t") double total,
                                    @SerializedName("r") double remain,
                                    @SerializedName("q") double quality,
                                    @SerializedName("p") double price,
                                    @SerializedName("mot") ProductRemain.MaxOrderType maxOrderType,
                                    @SerializedName("mo") double maxOrder) {
}

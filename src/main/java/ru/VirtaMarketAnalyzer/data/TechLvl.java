package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

/**
 * Created by cobr123 on 17.10.16.
 */
public record TechLvl(@SerializedName("i") String techId,
                      @SerializedName("l") int lvl,
                      @SerializedName("p") double price) {
}

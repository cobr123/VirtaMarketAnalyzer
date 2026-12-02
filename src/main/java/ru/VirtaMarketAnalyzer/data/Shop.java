package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

import java.util.List;

/**
 * Created by cobr123 on 16.01.16.
 */
public record Shop(@SerializedName("ci") String countryId,
                   @SerializedName("ri") String regionId,
                   @SerializedName("ti") String townId,
                   @SerializedName("ss") int shopSize,
                   @SerializedName("td") String townDistrict,
                   @SerializedName("dc") int departmentCount,
                   @SerializedName("n") double notoriety,
                   @SerializedName("vc") String visitorsCount,
                   @SerializedName("sl") String serviceLevel,
                   @SerializedName("sp") List<ShopProduct> shopProducts) {

    public String getGeo() {
        return countryId() + "/" + regionId() + "/" + townId();
    }
}

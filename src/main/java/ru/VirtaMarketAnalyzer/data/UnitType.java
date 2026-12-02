package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

import java.util.List;

/**
 * Created by cobr123 on 25.02.16.
 */
public record UnitType(@SerializedName("i") String id,
                       @SerializedName("c") String caption,
                       @SerializedName("iu") String imgUrl,
                       @SerializedName("s") List<UnitTypeSpec> specializations) {

    public String getUnitTypeImgSrc() {
        if (imgUrl.equalsIgnoreCase("/img/unit_types/restaurant.gif")) {
            return imgUrl;
        } else if (imgUrl.equalsIgnoreCase("/img/unit_types/repair.gif")) {
            return imgUrl;
        } else {
            return "/img/unit_types/service_light.gif";
        }
    }
}

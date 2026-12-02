package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

/**
 * Created by cobr123 on 11.12.16.
 *
 * @param areaRent      Rent 1 thousands m2
 * @param workplaceRent Office rent for one employee
 */
public record RentAtCity(@SerializedName("utis") String unitTypeImgSrc,
                         @SerializedName("ci") String cityId,
                         @SerializedName("ar") double areaRent,
                         @SerializedName("wr") double workplaceRent) {
}

package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

import java.util.List;

/**
 * Created by cobr123 on 25.04.2015.
 *
 * @param mayoralBonuses названия спонсируемых мэром продуктовых категорий
 */
public record City(@SerializedName("ci") String countryId,
                   @SerializedName("ri") String regionId,
                   @SerializedName("i") String id,
                   @SerializedName("c") String caption,
                   @SerializedName("wi") double wealthIndex,
                   @SerializedName("ei") double educationIndex,
                   @SerializedName("as") double averageSalary,
                   @SerializedName("d") int demography,
                   @SerializedName("p") int population,
                   @SerializedName("mb") List<String> mayoralBonuses) {

    public String getGeo() {
        return countryId() + "/" + regionId() + "/" + id();
    }
}

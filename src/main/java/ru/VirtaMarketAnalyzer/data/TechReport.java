package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

/**
 * Created by cobr123 on 05.05.2017.
 */
public record TechReport(@SerializedName("unit_type_id") String unitTypeID,
                         @SerializedName("unit_type_symbol") String unitTypeSymbol,
                         @SerializedName("unit_type_name") String unitTypeName,
                         @SerializedName("level") int level,
                         @SerializedName("price") double price,
                         @SerializedName("status") int status) {
}

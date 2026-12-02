package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

import java.util.Map;

/**
 * Created by cobr123 on 25.02.16.
 *
 * @param retailBySpec     spec, prodictID, stats
 * @param retailCalcBySpec spec, prodictID, stats calc
 */
public record ServiceAtCity(@SerializedName("ci") String countryId,
                            @SerializedName("ri") String regionId,
                            @SerializedName("ti") String townId,
                            @SerializedName("v") long volume,
                            @SerializedName("p") double price,
                            @SerializedName("sc") int subdivisionsCnt,
                            @SerializedName("cc") long companiesCnt,
                            @SerializedName("mdi") double marketDevelopmentIndex,
                            @SerializedName("pbs") Map<String, Double> percentBySpec,
                            @SerializedName("rbs") Map<String, Map<String, ServiceSpecRetail>> retailBySpec,
                            @SerializedName("cbs") Map<String, ServiceSpecRetail> retailCalcBySpec,
                            @SerializedName("wi") double wealthIndex,
                            @SerializedName("itr") double incomeTaxRate,
                            @SerializedName("ar") double areaRent) {
    public ServiceAtCity(final String countryId, final String regionId, final String townId,
                         final long volume, final double price, final int subdivisionsCnt, final long companiesCnt,
                         final double marketDevelopmentIndex, final Map<String, Double> percentBySpec,
                         final double wealthIndex, final double incomeTaxRate,
                         final Map<String, Map<String, ServiceSpecRetail>> retailBySpec,
                         final Map<String, ServiceSpecRetail> retailCalcBySpec,
                         final double areaRent
    ) {
        this(countryId, regionId, townId, volume, price, subdivisionsCnt, companiesCnt, marketDevelopmentIndex, percentBySpec, retailBySpec, retailCalcBySpec, wealthIndex, incomeTaxRate, areaRent);
    }
}

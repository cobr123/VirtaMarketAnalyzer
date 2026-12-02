package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

/**
 * Created by cobr123 on 25.04.2015.
 */
public record Product(@SerializedName("pc") String productCategory,
                      @SerializedName("pci") String productCategoryID,
                      @SerializedName("s") String imgUrl,
                      @SerializedName("i") String id,
                      @SerializedName("c") String caption,
                      @SerializedName("sym") String symbol) {
    @Override
    public int hashCode() {
        return new HashCodeBuilder()
                .append(productCategory)
                .append(imgUrl)
                .append(id)
                .append(caption)
                .append(productCategoryID)
                .append(symbol)
                .toHashCode();
    }

    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof Product other) {
            return new EqualsBuilder()
                    .append(productCategory, other.productCategory)
                    .append(imgUrl, other.imgUrl)
                    .append(id, other.id)
                    .append(caption, other.caption)
                    .append(productCategoryID, other.productCategoryID)
                    .append(symbol, other.symbol)
                    .isEquals();
        } else {
            return false;
        }
    }
}

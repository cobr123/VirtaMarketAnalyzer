package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

/**
 * Created by cobr123 on 06.04.2016.
 */
public record RawMaterial(@SerializedName("pc") String productCategory,
                          @SerializedName("s") String imgUrl,
                          @SerializedName("i") String id,
                          @SerializedName("c") String caption,
                          @SerializedName("q") double quantity) {

    @Override
    public int hashCode() {
        return new HashCodeBuilder()
                .append(productCategory)
                .append(imgUrl)
                .append(id)
                .append(caption)
                .toHashCode();
    }

    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof RawMaterial other) {
            return new EqualsBuilder()
                    .append(productCategory, other.productCategory)
                    .append(imgUrl, other.imgUrl)
                    .append(id, other.id)
                    .append(caption, other.caption)
                    .isEquals();
        } else {
            return false;
        }
    }
}

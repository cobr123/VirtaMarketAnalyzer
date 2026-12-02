package ru.VirtaMarketAnalyzer.data;

import com.google.gson.annotations.SerializedName;

import java.util.Objects;

/**
 * Created by cobr123 on 25.04.2015.
 */
public record ProductCategory(@SerializedName("i") String id, @SerializedName("c") String caption) {

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        final ProductCategory that = (ProductCategory) o;
        return id().equals(that.id()) &&
                caption().equals(that.caption());
    }

    @Override
    public int hashCode() {
        return Objects.hash(id(), caption());
    }
}

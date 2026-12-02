package ru.VirtaMarketAnalyzer.data;

/**
 * Created by cobr123 on 01.02.2019.
 */
public record ServiceMetrics(String turnId,
                             double price,
                             long sales,
                             int unitCount,
                             int companyCount,
                             double revenuePerRetail,
                             String name,
                             String symbol,
                             String specialization) {
}

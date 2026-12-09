package com.platform.u20241h037.caseobservatory.shared.domain.model.valuebjects;

import java.math.BigDecimal;

public record SkyConditions(BigDecimal cloudCoveragePercent, BigDecimal humidityPercent) {

    /**
     * Constructor for SkyConditions.
     *
     * @param cloudCoveragePercent the cloud coverage percentage (0 to 100)
     * @param humidityPercent      the humidity percentage (0 to 100)
     * @throws IllegalArgumentException if cloudCoveragePercent or humidityPercent is null or not in the range [0, 100]
     */
    public SkyConditions {
        if (cloudCoveragePercent == null || cloudCoveragePercent.compareTo(BigDecimal.ZERO) < 0 || cloudCoveragePercent.compareTo(BigDecimal.valueOf(100)) > 0) {
            throw new IllegalArgumentException("cloudCoveragePercent must be between 0 and 100");
        }
        if (humidityPercent == null || humidityPercent.compareTo(BigDecimal.ZERO) < 0 || humidityPercent.compareTo(BigDecimal.valueOf(100)) > 0) {
            throw new IllegalArgumentException("humidityPercent must be between 0 and 100");
        }
    }
}

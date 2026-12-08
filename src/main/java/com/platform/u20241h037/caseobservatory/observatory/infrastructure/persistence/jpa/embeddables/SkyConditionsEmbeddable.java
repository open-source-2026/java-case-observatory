package com.platform.u20241h037.caseobservatory.observatory.infrastructure.persistence.jpa.embeddables;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Embeddable
public class SkyConditionsEmbeddable {

    // Attributes ( Columns )

    @Column( name = "cloud_coverage_percent" )
    private BigDecimal cloudCoveragePercent;

    @Column( name = "humidity_percent" )
    private BigDecimal humidityPercent;

    // Constructor without parameters

    public SkyConditionsEmbeddable() {
    }

    // Constructor with parameters

    public SkyConditionsEmbeddable(BigDecimal cloudCoveragePercent, BigDecimal humidityPercent) {
        this.cloudCoveragePercent = cloudCoveragePercent;
        this.humidityPercent = humidityPercent;
    }
}

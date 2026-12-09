package com.platform.u20241h037.caseobservatory.observatory.infrastructure.persistence.jpa.entities;

import com.platform.u20241h037.caseobservatory.observatory.domain.model.valueobjects.AvailabilityStatus;
import com.platform.u20241h037.caseobservatory.observatory.infrastructure.persistence.jpa.embeddables.SkyConditionsEmbeddable;
import com.platform.u20241h037.caseobservatory.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Persistence entity representing a telescope.
 */
@Entity
@Table(name = "telescopes")
@Getter
@Setter
@NoArgsConstructor
public class TelescopePersistenceEntity extends AuditableAbstractPersistenceEntity {


    @Column(nullable = false)
    private String telescopeCode;

    @Column(nullable = false)
    private Integer apertureNm;

    @Embedded
    private SkyConditionsEmbeddable skyConditions;

    @Column(nullable = false)
    private Long lastReservationId;

    @Column(nullable = false)
    private Long activeCriticalReservationId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AvailabilityStatus availabilityStatus;

}

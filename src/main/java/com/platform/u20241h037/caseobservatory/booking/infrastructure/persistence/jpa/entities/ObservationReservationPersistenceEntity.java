package com.platform.u20241h037.caseobservatory.booking.infrastructure.persistence.jpa.entities;

import com.platform.u20241h037.caseobservatory.booking.domain.model.valueobjects.ReservationPriority;
import com.platform.u20241h037.caseobservatory.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "observation_reservations")
@Getter
@Setter
@NoArgsConstructor
public class ObservationReservationPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(nullable = false)
    private Long telescopeId;

    @Column(nullable = false, length = 80)
    private String teamName;

    @Column(nullable = false, columnDefinition = "text")
    private String observationNotes;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    private ReservationPriority priority;

    @Column(nullable = false)
    private LocalDateTime reservedAt;
}

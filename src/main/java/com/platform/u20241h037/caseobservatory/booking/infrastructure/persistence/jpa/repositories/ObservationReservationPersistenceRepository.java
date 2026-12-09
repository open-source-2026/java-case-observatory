package com.platform.u20241h037.caseobservatory.booking.infrastructure.persistence.jpa.repositories;

import com.platform.u20241h037.caseobservatory.booking.infrastructure.persistence.jpa.entities.ObservationReservationPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ObservationReservationPersistenceRepository
        extends JpaRepository<ObservationReservationPersistenceEntity, Long> {
}

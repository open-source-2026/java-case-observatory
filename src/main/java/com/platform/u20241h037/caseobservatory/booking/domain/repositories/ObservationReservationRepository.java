package com.platform.u20241h037.caseobservatory.booking.domain.repositories;

import com.platform.u20241h037.caseobservatory.booking.domain.model.aggregates.ObservationReservation;

import java.util.Optional;

public interface ObservationReservationRepository {
    ObservationReservation save(ObservationReservation reservation);
    Optional<ObservationReservation> findById(Long id);
}

package com.platform.u20241h037.caseobservatory.booking.infrastructure.persistence.jpa.assemblers;

import com.platform.u20241h037.caseobservatory.booking.domain.model.aggregates.ObservationReservation;
import com.platform.u20241h037.caseobservatory.booking.infrastructure.persistence.jpa.entities.ObservationReservationPersistenceEntity;

public final class ObservationReservationPersistenceAssembler {

    private ObservationReservationPersistenceAssembler() {
    }

    public static ObservationReservation toDomainFromPersistence(ObservationReservationPersistenceEntity entity) {
        if (entity == null) return null;
        return ObservationReservation.reconstitute(
                entity.getId(), entity.getTelescopeId(), entity.getTeamName(),
                entity.getObservationNotes(), entity.getPriority(), entity.getReservedAt());
    }

    public static ObservationReservationPersistenceEntity toPersistenceFromDomain(ObservationReservation reservation) {
        if (reservation == null) return null;
        var entity = new ObservationReservationPersistenceEntity();
        entity.setId(reservation.getId());
        entity.setTelescopeId(reservation.getTelescopeId());
        entity.setTeamName(reservation.getTeamName());
        entity.setObservationNotes(reservation.getObservationNotes());
        entity.setPriority(reservation.getPriority());
        entity.setReservedAt(reservation.getReservedAt());
        return entity;
    }
}

package com.platform.u20241h037.caseobservatory.booking.interfaces.rest.transform;

import com.platform.u20241h037.caseobservatory.booking.domain.model.aggregates.ObservationReservation;
import com.platform.u20241h037.caseobservatory.booking.interfaces.rest.resources.ObservationReservationResource;

import java.time.format.DateTimeFormatter;

public final class ObservationReservationResourceFromEntityAssembler {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private ObservationReservationResourceFromEntityAssembler() {
    }

    public static ObservationReservationResource toResourceFromEntity(ObservationReservation reservation) {
        return new ObservationReservationResource(
                reservation.getId(), reservation.getTelescopeId(), reservation.getTeamName(),
                reservation.getObservationNotes(), reservation.getPriority().name(),
                reservation.getReservedAt().format(FORMATTER));
    }
}

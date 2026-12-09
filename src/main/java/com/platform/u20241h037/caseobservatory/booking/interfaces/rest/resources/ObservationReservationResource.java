package com.platform.u20241h037.caseobservatory.booking.interfaces.rest.resources;

public record ObservationReservationResource(
        Long id,
        Long telescopeId,
        String teamName,
        String observationNotes,
        String priority,
        String reservedAt
) {
}

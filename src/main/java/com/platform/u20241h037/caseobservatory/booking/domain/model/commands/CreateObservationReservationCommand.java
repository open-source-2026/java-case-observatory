package com.platform.u20241h037.caseobservatory.booking.domain.model.commands;

import java.time.LocalDateTime;

public record CreateObservationReservationCommand(
        Long telescopeId,
        String teamName,
        String observationNotes,
        String priority,
        LocalDateTime reservedAt
) {
}

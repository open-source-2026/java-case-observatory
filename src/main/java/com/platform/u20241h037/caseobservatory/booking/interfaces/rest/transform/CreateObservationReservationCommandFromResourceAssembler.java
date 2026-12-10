package com.platform.u20241h037.caseobservatory.booking.interfaces.rest.transform;

import com.platform.u20241h037.caseobservatory.booking.domain.model.commands.CreateObservationReservationCommand;
import com.platform.u20241h037.caseobservatory.booking.interfaces.rest.resources.CreateObservationReservationResource;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;

public final class CreateObservationReservationCommandFromResourceAssembler {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss");
    private static final Pattern DATE_TIME_PATTERN =
            Pattern.compile("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}");

    private CreateObservationReservationCommandFromResourceAssembler() {
    }

    public static CreateObservationReservationCommand toCommandFromResource(
            CreateObservationReservationResource resource) {
        if (resource == null) throw new IllegalArgumentException("Request body is required");
        if (resource.reservedAt() == null || !DATE_TIME_PATTERN.matcher(resource.reservedAt()).matches())
            throw new IllegalArgumentException("reservedAt must use yyyy-MM-dd HH:mm:ss format");
        try {
            return new CreateObservationReservationCommand(
                    resource.telescopeId(), resource.teamName(), resource.observationNotes(),
                    resource.priority(), LocalDateTime.parse(resource.reservedAt(), FORMATTER));
        } catch (DateTimeParseException exception) {
            throw new IllegalArgumentException("reservedAt is not a valid date and time", exception);
        }
    }
}

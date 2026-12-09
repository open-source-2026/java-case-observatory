package com.platform.u20241h037.caseobservatory.booking.domain.model.aggregates;

import com.platform.u20241h037.caseobservatory.booking.domain.model.commands.CreateObservationReservationCommand;
import com.platform.u20241h037.caseobservatory.booking.domain.model.valueobjects.ReservationPriority;
import com.platform.u20241h037.caseobservatory.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Locale;

@Getter
public class ObservationReservation extends AbstractDomainAggregateRoot<ObservationReservation> {

    private Long id;
    private Long telescopeId;
    private String teamName;
    private String observationNotes;
    private ReservationPriority priority;
    private LocalDateTime reservedAt;

    public ObservationReservation(CreateObservationReservationCommand command) {
        this(null, command.telescopeId(), command.teamName(), command.observationNotes(),
                parsePriority(command.priority()), command.reservedAt());
    }

    private ObservationReservation(Long id, Long telescopeId, String teamName, String observationNotes,
                                  ReservationPriority priority, LocalDateTime reservedAt) {
        if (telescopeId == null || telescopeId <= 0)
            throw new IllegalArgumentException("telescopeId must be a positive number");
        if (teamName == null || teamName.isBlank() || teamName.length() > 80)
            throw new IllegalArgumentException("teamName is required and must not exceed 80 characters");
        if (observationNotes == null || !observationNotes.matches("VENTANA NOCTURNA: [A-Za-z0-9]{8}( .*)?"))
            throw new IllegalArgumentException("observationNotes must start with 'VENTANA NOCTURNA: ' followed by 8 alphanumeric characters");
        if (priority == null)
            throw new IllegalArgumentException("priority is required");
        if (reservedAt == null || reservedAt.isAfter(LocalDateTime.now()))
            throw new IllegalArgumentException("reservedAt is required and cannot be in the future");

        this.id = id;
        this.telescopeId = telescopeId;
        this.teamName = teamName.trim();
        this.observationNotes = observationNotes.trim();
        this.priority = priority;
        this.reservedAt = reservedAt;
    }

    public static ObservationReservation reconstitute(Long id, Long telescopeId, String teamName,
                                                       String observationNotes, ReservationPriority priority,
                                                       LocalDateTime reservedAt) {
        return new ObservationReservation(id, telescopeId, teamName, observationNotes, priority, reservedAt);
    }

    private static ReservationPriority parsePriority(String value) {
        if (value == null || value.isBlank())
            throw new IllegalArgumentException("priority is required");
        try {
            return ReservationPriority.valueOf(value.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException("priority must be LOW, MEDIUM, HIGH or CRITICAL");
        }
    }
}

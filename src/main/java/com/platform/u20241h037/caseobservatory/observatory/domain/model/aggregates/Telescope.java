package com.platform.u20241h037.caseobservatory.observatory.domain.model.aggregates;

import com.platform.u20241h037.caseobservatory.observatory.domain.model.commands.CreateTelescopeCommand;
import com.platform.u20241h037.caseobservatory.observatory.domain.model.valueobjects.AvailabilityStatus;
import com.platform.u20241h037.caseobservatory.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.platform.u20241h037.caseobservatory.shared.domain.model.valuebjects.SkyConditions;
import lombok.Getter;

import java.math.BigDecimal;

/**
 * Represents a telescope aggregate in the observatory domain.
 */
@Getter
public class Telescope extends AbstractDomainAggregateRoot<Telescope> {

    private Long id;
    private String telescopeCode;
    private Integer apertureNm;
    private SkyConditions skyConditions;
    private Long lastReservationId;
    private Long activeCriticalReservationId;
    private AvailabilityStatus availabilityStatus;

    // Constructor with validations

    public Telescope(Long id, String telescopeCode, Integer apertureNm, SkyConditions skyConditions,
                     Long lastReservationId, Long activeCriticalReservationId, AvailabilityStatus availabilityStatus) {
        if (telescopeCode == null || telescopeCode.isBlank()) {
            throw new IllegalArgumentException("telescopeCode cannot be null or blank");
        }
        if (apertureNm == null || apertureNm <= 0) {
            throw new IllegalArgumentException("apertureNm must be a positive integer");
        }
        if (skyConditions == null) {
            throw new IllegalArgumentException("skyConditions cannot be null");
        }
        if (availabilityStatus == null) {
            throw new IllegalArgumentException("availabilityStatus cannot be null");
        }

        this.id = id;
        this.telescopeCode = telescopeCode;
        this.apertureNm = apertureNm;
        this.skyConditions = skyConditions;
        this.lastReservationId = lastReservationId;
        this.activeCriticalReservationId = activeCriticalReservationId;
        this.availabilityStatus = availabilityStatus;
    }

    // Reconstitute

    public static Telescope reconstitute(Long id, String telescopeCode, Integer apertureNm, SkyConditions skyConditions,
                                         Long lastReservationId, Long activeCriticalReservationId, AvailabilityStatus availabilityStatus) {
        return new Telescope(id, telescopeCode, apertureNm, skyConditions, lastReservationId, activeCriticalReservationId, availabilityStatus);
    }


    /**
     * Updates the availability status of the telescope based on the provided sky conditions and active critical reservation ID.
     *
     * @param skyConditions            The current sky conditions. Cannot be null.
     * @param activeCriticalReservationId The ID of the active critical reservation, if any. Can be null.
     * @throws IllegalArgumentException if skyConditions is null.
     */
    public void updateAvailabilityStatus(SkyConditions skyConditions, Long activeCriticalReservationId) {
        if (skyConditions == null) {
            throw new IllegalArgumentException("skyConditions cannot be null");
        }

        this.skyConditions = skyConditions;
        this.activeCriticalReservationId = activeCriticalReservationId;

        boolean cloudCoverageIsAcceptable =
                skyConditions.cloudCoveragePercent().compareTo(BigDecimal.valueOf(25)) <= 0;

        boolean humidityIsAcceptable =
                skyConditions.humidityPercent().compareTo(BigDecimal.valueOf(80)) <= 0;

        if (cloudCoverageIsAcceptable
                && humidityIsAcceptable
                && activeCriticalReservationId == null) {
            this.availabilityStatus = AvailabilityStatus.AVAILABLE;
        } else {
            this.availabilityStatus = AvailabilityStatus.BLOCKED;
        }
    }

    public Telescope(CreateTelescopeCommand command){
        this.telescopeCode = command.telescopeCode();
        this.apertureNm = command.apertureNm();
        this.skyConditions = command.skyConditions();
        this.lastReservationId = command.lastReservationId();
        this.activeCriticalReservationId = command.activeCriticalReservationId();
        this.availabilityStatus = command.availabilityStatus();
    }

}

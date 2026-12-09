package com.platform.u20241h037.caseobservatory.observatory.domain.model.commands;

import com.platform.u20241h037.caseobservatory.observatory.domain.model.valueobjects.AvailabilityStatus;
import com.platform.u20241h037.caseobservatory.shared.domain.model.valuebjects.SkyConditions;

/**
 * Command to create a telescope
 * @param telescopeCode the telescope code.
 *                      Cannot be null or blank
 * @param apertureNm the aperture in nanometers.
 *                   Cannot be null or less than 1
 * @param skyConditions the sky conditions.
 *                      Cannot be null
 * @param lastReservationId the last reservation ID.
 *                          Can be null if no reservations exist
 * @param activeCriticalReservationId the active critical reservation ID.
 *                                    Can be null if no critical reservations exist
 * @param availabilityStatus the availability status of the telescope.
 *                           Cannot be null
 */
public record CreateTelescopeCommand(
        String telescopeCode,
        Integer apertureNm,
        SkyConditions skyConditions,
        Long lastReservationId,
        Long activeCriticalReservationId,
        AvailabilityStatus availabilityStatus
) {
}

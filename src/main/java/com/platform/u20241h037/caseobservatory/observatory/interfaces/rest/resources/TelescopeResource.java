package com.platform.u20241h037.caseobservatory.observatory.interfaces.rest.resources;

import com.platform.u20241h037.caseobservatory.observatory.domain.model.valueobjects.AvailabilityStatus;
import com.platform.u20241h037.caseobservatory.shared.domain.model.valuebjects.SkyConditions;

public record TelescopeResource(

        Long id,
        String telescopeCode,
        Integer apertureNm,
        SkyConditions skyConditions,
        Long lastReservationId,
        // Long activeCriticalReservationId, // This attribute don't must be appeared in the resource, according to the requirements
        AvailabilityStatus availabilityStatus


) {
}

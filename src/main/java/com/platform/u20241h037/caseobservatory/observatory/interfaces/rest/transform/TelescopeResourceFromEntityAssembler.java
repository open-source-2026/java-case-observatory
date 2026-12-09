package com.platform.u20241h037.caseobservatory.observatory.interfaces.rest.transform;

import com.platform.u20241h037.caseobservatory.observatory.domain.model.aggregates.Telescope;
import com.platform.u20241h037.caseobservatory.observatory.interfaces.rest.resources.TelescopeResource;

/**
 * Assembler class to transform Telescope entities into TelescopeResource representations.
 */
public class TelescopeResourceFromEntityAssembler {

    public static TelescopeResource toResourceFromEntity(Telescope telescope) {
        return new TelescopeResource(
                telescope.getId(),
                telescope.getTelescopeCode(),
                telescope.getApertureNm(),
                telescope.getSkyConditions(),
                telescope.getLastReservationId(),
                // telescope.getActiveCriticalReservationId(),
                telescope.getAvailabilityStatus()
        );
    }

}

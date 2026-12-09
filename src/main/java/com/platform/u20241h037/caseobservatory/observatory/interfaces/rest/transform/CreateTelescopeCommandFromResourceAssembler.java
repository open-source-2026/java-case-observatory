package com.platform.u20241h037.caseobservatory.observatory.interfaces.rest.transform;

import com.platform.u20241h037.caseobservatory.observatory.domain.model.commands.CreateTelescopeCommand;
import com.platform.u20241h037.caseobservatory.observatory.interfaces.rest.resources.CreateTelescopeResource;

public class CreateTelescopeCommandFromResourceAssembler {

    public static CreateTelescopeCommand toCommandFromResource(CreateTelescopeResource resource) {
        return new CreateTelescopeCommand(
                resource.telescopeCode(),
                resource.apertureNm(),
                resource.skyConditions(),
                resource.lastReservationId(),
                resource.activeCriticalReservationId(),
                resource.availabilityStatus()
        );
    }
}

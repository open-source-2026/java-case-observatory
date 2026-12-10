package com.platform.u20241h037.caseobservatory.observatory.application.acl;

import com.platform.u20241h037.caseobservatory.observatory.application.queryservices.TelescopeQueryService;
import com.platform.u20241h037.caseobservatory.observatory.domain.model.queries.GetTelescopeByIdQuery;
import com.platform.u20241h037.caseobservatory.observatory.domain.model.valueobjects.AvailabilityStatus;
import com.platform.u20241h037.caseobservatory.observatory.interfaces.acl.ObservatoryContextFacade;
import org.springframework.stereotype.Service;

@Service
public class ObservatoryContextFacadeImpl implements ObservatoryContextFacade {

    private final TelescopeQueryService telescopeQueryService;

    public ObservatoryContextFacadeImpl(TelescopeQueryService telescopeQueryService) {
        this.telescopeQueryService = telescopeQueryService;
    }

    @Override
    public boolean isTelescopeAvailable(Long telescopeId) {
        if (telescopeId == null) {
            return false;
        }

        return telescopeQueryService
                .handle(new GetTelescopeByIdQuery(telescopeId))
                .map(telescope ->
                        telescope.getAvailabilityStatus() == AvailabilityStatus.AVAILABLE)
                .orElse(false);
    }
}
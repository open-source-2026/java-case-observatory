package com.platform.u20241h037.caseobservatory.booking.application.internal.outboundservices.acl;

import com.platform.u20241h037.caseobservatory.observatory.interfaces.acl.ObservatoryContextFacade;
import org.springframework.stereotype.Service;

@Service
public class ExternalObservatoryService {

    private final ObservatoryContextFacade observatoryContextFacade;

    public ExternalObservatoryService(ObservatoryContextFacade observatoryContextFacade) {
        this.observatoryContextFacade = observatoryContextFacade;
    }

    public boolean isTelescopeAvailable(Long telescopeId) {
        return observatoryContextFacade.isTelescopeAvailable(telescopeId);
    }
}
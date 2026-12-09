package com.platform.u20241h037.caseobservatory.booking.application.queryservices;

import com.platform.u20241h037.caseobservatory.booking.domain.model.aggregates.ObservationReservation;
import com.platform.u20241h037.caseobservatory.booking.domain.model.queries.GetObservationReservationByIdQuery;

import java.util.Optional;

public interface ObservationReservationQueryService {
    Optional<ObservationReservation> handle(GetObservationReservationByIdQuery query);
}

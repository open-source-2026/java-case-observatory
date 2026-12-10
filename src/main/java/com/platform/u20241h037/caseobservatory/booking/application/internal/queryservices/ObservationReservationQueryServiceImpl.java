package com.platform.u20241h037.caseobservatory.booking.application.internal.queryservices;

import com.platform.u20241h037.caseobservatory.booking.application.queryservices.ObservationReservationQueryService;
import com.platform.u20241h037.caseobservatory.booking.domain.model.aggregates.ObservationReservation;
import com.platform.u20241h037.caseobservatory.booking.domain.model.queries.GetObservationReservationByIdQuery;
import com.platform.u20241h037.caseobservatory.booking.domain.repositories.ObservationReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class ObservationReservationQueryServiceImpl implements ObservationReservationQueryService {

    private final ObservationReservationRepository reservationRepository;

    public ObservationReservationQueryServiceImpl(ObservationReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ObservationReservation> handle(GetObservationReservationByIdQuery query) {
        if (query == null || query.reservationId() == null) return Optional.empty();
        return reservationRepository.findById(query.reservationId());
    }
}

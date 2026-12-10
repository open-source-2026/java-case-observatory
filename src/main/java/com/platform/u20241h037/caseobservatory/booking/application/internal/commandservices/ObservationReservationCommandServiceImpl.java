package com.platform.u20241h037.caseobservatory.booking.application.internal.commandservices;

import com.platform.u20241h037.caseobservatory.booking.application.commandservices.ObservationReservationCommandService;
import com.platform.u20241h037.caseobservatory.booking.application.internal.outboundservices.acl.ExternalObservatoryService;
import com.platform.u20241h037.caseobservatory.booking.domain.model.aggregates.ObservationReservation;
import com.platform.u20241h037.caseobservatory.booking.domain.model.commands.CreateObservationReservationCommand;
import com.platform.u20241h037.caseobservatory.booking.domain.repositories.ObservationReservationRepository;
import com.platform.u20241h037.caseobservatory.shared.application.result.ApplicationError;
import com.platform.u20241h037.caseobservatory.shared.application.result.Result;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ObservationReservationCommandServiceImpl
        implements ObservationReservationCommandService {

    private final ObservationReservationRepository reservationRepository;
    private final ExternalObservatoryService externalObservatoryService;

    public ObservationReservationCommandServiceImpl(
            ObservationReservationRepository reservationRepository,
            ExternalObservatoryService externalObservatoryService) {
        this.reservationRepository = reservationRepository;
        this.externalObservatoryService = externalObservatoryService;
    }

    @Override
    @Transactional
    public Result<Long, ApplicationError> handle(
            CreateObservationReservationCommand command) {

        if (!externalObservatoryService.isTelescopeAvailable(command.telescopeId())) {
            return Result.failure(ApplicationError.businessRuleViolation(
                    "telescope-availability",
                    "The telescope does not exist or is not available for reservation"
            ));
        }

        final ObservationReservation reservation;
        try {
            reservation = new ObservationReservation(command);
        } catch (IllegalArgumentException exception) {
            return Result.failure(ApplicationError.validationError(
                    "observation-reservation",
                    exception.getMessage()
            ));
        }

        try {
            var saved = reservationRepository.save(reservation);
            return Result.success(saved.getId());
        } catch (Exception exception) {
            return Result.failure(ApplicationError.unexpected(
                    "create-observation-reservation",
                    exception.getMessage()
            ));
        }
    }
}
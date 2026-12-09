package com.platform.u20241h037.caseobservatory.booking.application.commandservices;

import com.platform.u20241h037.caseobservatory.booking.domain.model.commands.CreateObservationReservationCommand;
import com.platform.u20241h037.caseobservatory.shared.application.result.ApplicationError;
import com.platform.u20241h037.caseobservatory.shared.application.result.Result;

public interface ObservationReservationCommandService {
    Result<Long, ApplicationError> handle(CreateObservationReservationCommand command);
}

package com.platform.u20241h037.caseobservatory.observatory.application.commandservices;

import com.platform.u20241h037.caseobservatory.observatory.domain.model.commands.CreateTelescopeCommand;
import com.platform.u20241h037.caseobservatory.shared.application.result.ApplicationError;
import com.platform.u20241h037.caseobservatory.shared.application.result.Result;

/**
 * Service interface for handling telescope-related commands.
 */
public interface TelescopeCommandService {

    Result<Long, ApplicationError> handle(CreateTelescopeCommand command);
}

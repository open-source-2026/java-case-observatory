package com.platform.u20241h037.caseobservatory.observatory.application.internal.commandservices;

import com.platform.u20241h037.caseobservatory.observatory.application.commandservices.TelescopeCommandService;
import com.platform.u20241h037.caseobservatory.observatory.domain.model.aggregates.Telescope;
import com.platform.u20241h037.caseobservatory.observatory.domain.model.commands.CreateTelescopeCommand;
import com.platform.u20241h037.caseobservatory.observatory.domain.repositories.TelescopeRepository;
import com.platform.u20241h037.caseobservatory.shared.application.result.ApplicationError;
import com.platform.u20241h037.caseobservatory.shared.application.result.Result;
import org.springframework.stereotype.Service;

/**
 * Implementation of the TelescopeCommandService interface for handling telescope-related commands.
 */
@Service
public class TelescopeCommandServiceImpl implements TelescopeCommandService {

    private final TelescopeRepository telescopeRepository;

    public TelescopeCommandServiceImpl(TelescopeRepository telescopeRepository) {
        this.telescopeRepository = telescopeRepository;
    }

    /**
     * Handles the creation of a new telescope based on the provided command.
     *
     * @param command the command containing telescope creation details
     * @return a Result containing the ID of the created telescope or an ApplicationError
     */
    @Override
    public Result<Long, ApplicationError> handle(CreateTelescopeCommand command) {
        if (telescopeRepository.existsByTelescopeCode(command.telescopeCode())) {
            return Result.failure(ApplicationError.conflict(
                    "Telescope",
                    "Telescope code '%s' already exists".formatted(command.telescopeCode())
            ));
        }

        var telescope = new Telescope(command);

        try {
            telescope = telescopeRepository.save(telescope);
        } catch (Exception e) {
            return Result.failure(
                    ApplicationError.unexpected("create-telescope", e.getMessage())
            );
        }

        return Result.success(telescope.getId());
    }
}

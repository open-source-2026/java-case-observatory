package com.platform.u20241h037.caseobservatory.booking.interfaces.rest;

import com.platform.u20241h037.caseobservatory.booking.application.commandservices.ObservationReservationCommandService;
import com.platform.u20241h037.caseobservatory.booking.application.queryservices.ObservationReservationQueryService;
import com.platform.u20241h037.caseobservatory.booking.domain.model.aggregates.ObservationReservation;
import com.platform.u20241h037.caseobservatory.booking.domain.model.queries.GetObservationReservationByIdQuery;
import com.platform.u20241h037.caseobservatory.booking.interfaces.rest.resources.CreateObservationReservationResource;
import com.platform.u20241h037.caseobservatory.booking.interfaces.rest.transform.CreateObservationReservationCommandFromResourceAssembler;
import com.platform.u20241h037.caseobservatory.booking.interfaces.rest.transform.ObservationReservationResourceFromEntityAssembler;
import com.platform.u20241h037.caseobservatory.shared.application.result.ApplicationError;
import com.platform.u20241h037.caseobservatory.shared.application.result.Result;
import com.platform.u20241h037.caseobservatory.shared.interfaces.rest.transform.ResponseEntityAssembler;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.util.MimeTypeUtils.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(value = "/api/v1/observation-reservations", produces = APPLICATION_JSON_VALUE)
public class ObservationReservationsController {

    private final ObservationReservationCommandService commandService;
    private final ObservationReservationQueryService queryService;

    public ObservationReservationsController(ObservationReservationCommandService commandService,
                                             ObservationReservationQueryService queryService) {
        this.commandService = commandService;
        this.queryService = queryService;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreateObservationReservationResource resource) {
        CreateObservationReservationResource requestResource = resource;
        final com.platform.u20241h037.caseobservatory.booking.domain.model.commands.CreateObservationReservationCommand command;
        try {
            command = CreateObservationReservationCommandFromResourceAssembler.toCommandFromResource(requestResource);
        } catch (IllegalArgumentException exception) {
            var error = Result.<ObservationReservation, ApplicationError>failure(
                    ApplicationError.validationError("observation-reservation", exception.getMessage()));
            return ResponseEntityAssembler.toResponseEntityFromResult(
                    error, ObservationReservationResourceFromEntityAssembler::toResourceFromEntity, HttpStatus.BAD_REQUEST);
        }

        var result = commandService.handle(command)
                .flatMap(id -> queryService.handle(new GetObservationReservationByIdQuery(id))
                        .<Result<ObservationReservation, ApplicationError>>map(Result::success)
                        .orElseGet(() -> Result.failure(ApplicationError.notFound("ObservationReservation", id.toString()))));

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                ObservationReservationResourceFromEntityAssembler::toResourceFromEntity,
                HttpStatus.CREATED);
    }
}

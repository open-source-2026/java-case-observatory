package com.platform.u20241h037.caseobservatory.observatory.interfaces.rest;

import com.platform.u20241h037.caseobservatory.observatory.application.commandservices.TelescopeCommandService;
import com.platform.u20241h037.caseobservatory.observatory.application.queryservices.TelescopeQueryService;
import com.platform.u20241h037.caseobservatory.observatory.domain.model.aggregates.Telescope;
import com.platform.u20241h037.caseobservatory.observatory.domain.model.queries.GetTelescopeByIdQuery;
import com.platform.u20241h037.caseobservatory.observatory.interfaces.rest.resources.CreateTelescopeResource;
import com.platform.u20241h037.caseobservatory.observatory.interfaces.rest.transform.CreateTelescopeCommandFromResourceAssembler;
import com.platform.u20241h037.caseobservatory.observatory.interfaces.rest.transform.TelescopeResourceFromEntityAssembler;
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
@RequestMapping(value= "/api/v1/telescopes", produces = APPLICATION_JSON_VALUE)
public class TelescopesController {

    private final TelescopeCommandService telescopeCommandService;
    private final TelescopeQueryService telescopeQueryService;

    public TelescopesController(TelescopeCommandService telescopeCommandService, TelescopeQueryService telescopeQueryService) {
        this.telescopeCommandService = telescopeCommandService;
        this.telescopeQueryService = telescopeQueryService;
    }

    // Improve in the final version to return the created telescope resource with its ID and other details, instead of just a success message.

    @PostMapping
    public ResponseEntity<?> createTelescope(@RequestBody CreateTelescopeResource resource) {

        var createTelescopeCommand = CreateTelescopeCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = telescopeCommandService.handle(createTelescopeCommand)
                .flatMap(telescopeId ->
                        telescopeQueryService
                                .handle(new GetTelescopeByIdQuery(telescopeId))
                                .<Result<Telescope, ApplicationError>>map(Result::success)
                                .orElseGet(() ->
                                        Result.failure(ApplicationError.notFound(
                                                "Telescope",
                                                telescopeId.toString()
                                        ))
                                )
                );

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                TelescopeResourceFromEntityAssembler::toResourceFromEntity,
                HttpStatus.CREATED
        );

       // return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body("This endpoint is not yet implemented.");

    }


}

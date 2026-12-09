package com.platform.u20241h037.caseobservatory.observatory.application.queryservices;

import com.platform.u20241h037.caseobservatory.observatory.domain.model.aggregates.Telescope;
import com.platform.u20241h037.caseobservatory.observatory.domain.model.queries.GetAllTelescopesQuery;
import com.platform.u20241h037.caseobservatory.observatory.domain.model.queries.GetTelescopeByIdQuery;
import org.hibernate.internal.util.Optional;

import java.util.List;

public interface TelescopeQueryService {

    List<Telescope> handle(GetAllTelescopesQuery query);

    Optional<Telescope> handle(GetTelescopeByIdQuery query);

}

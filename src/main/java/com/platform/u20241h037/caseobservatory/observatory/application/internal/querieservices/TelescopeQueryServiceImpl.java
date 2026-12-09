package com.platform.u20241h037.caseobservatory.observatory.application.internal.querieservices;

import com.platform.u20241h037.caseobservatory.observatory.application.queryservices.TelescopeQueryService;
import com.platform.u20241h037.caseobservatory.observatory.domain.model.aggregates.Telescope;
import com.platform.u20241h037.caseobservatory.observatory.domain.model.queries.GetAllTelescopesQuery;
import com.platform.u20241h037.caseobservatory.observatory.domain.model.queries.GetTelescopeByIdQuery;
import com.platform.u20241h037.caseobservatory.observatory.domain.repositories.TelescopeRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.List;

@Service
public class TelescopeQueryServiceImpl implements TelescopeQueryService {

    private final TelescopeRepository telescopeRepository;

    public TelescopeQueryServiceImpl(TelescopeRepository telescopeRepository) {
        this.telescopeRepository = telescopeRepository;
    }

    @Override
    public List<Telescope> handle(GetAllTelescopesQuery query){
        return telescopeRepository.findAll();
    }

    @Override
    public Optional<Telescope> handle(GetTelescopeByIdQuery query){
        return telescopeRepository.findById(query.telescopeId());
    }

}

package com.platform.u20241h037.caseobservatory.observatory.domain.repositories;

import com.platform.u20241h037.caseobservatory.observatory.domain.model.aggregates.Telescope;

import java.util.List;

/**
 * Repository interface for managing Telescope aggregates.
 */
public interface TelescopeRepository {

    // commands

    boolean existsByTelescopeCode(String telescopeCode);

    Telescope save(Telescope telescope);

    // queries

    List<Telescope> findAll();

    Telescope findById(Long id);

}

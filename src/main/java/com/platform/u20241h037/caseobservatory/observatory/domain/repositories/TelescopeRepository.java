package com.platform.u20241h037.caseobservatory.observatory.domain.repositories;

import com.platform.u20241h037.caseobservatory.observatory.domain.model.aggregates.Telescope;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for managing Telescope aggregates.
 */
public interface TelescopeRepository {

    // commands

    boolean existsByTelescopeCode(String telescopeCode);

    Telescope save(Telescope telescope);

    // queries

    List<Telescope> findAll();

    Optional<Telescope> findById(Long id);

}

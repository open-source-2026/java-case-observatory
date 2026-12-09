package com.platform.u20241h037.caseobservatory.observatory.infrastructure.persistence.jpa.repositories;

import com.platform.u20241h037.caseobservatory.observatory.infrastructure.persistence.jpa.entities.TelescopePersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TelescopePersistenceRepository extends JpaRepository<TelescopePersistenceEntity, Long> {

    /**
     * Checks if a telescope with the given code exists in the database.
     *
     * @param telescopeCode the code of the telescope to check for existence
     * @return true if a telescope with the given code exists, false otherwise
     */
    boolean existsByTelescopeCode(String telescopeCode);
    
}

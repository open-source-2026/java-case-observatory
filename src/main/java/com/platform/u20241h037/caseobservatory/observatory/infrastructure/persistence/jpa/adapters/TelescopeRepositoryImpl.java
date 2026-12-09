package com.platform.u20241h037.caseobservatory.observatory.infrastructure.persistence.jpa.adapters;

import com.platform.u20241h037.caseobservatory.observatory.domain.model.aggregates.Telescope;
import com.platform.u20241h037.caseobservatory.observatory.domain.repositories.TelescopeRepository;
import com.platform.u20241h037.caseobservatory.observatory.infrastructure.persistence.jpa.assemblers.TelescopePersistenceAssembler;
import com.platform.u20241h037.caseobservatory.observatory.infrastructure.persistence.jpa.repositories.TelescopePersistenceRepository;
import com.platform.u20241h037.caseobservatory.shared.infrastructure.events.DomainEventPublisher;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TelescopeRepositoryImpl implements TelescopeRepository {

    private final TelescopePersistenceRepository telescopePersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    public TelescopeRepositoryImpl(TelescopePersistenceRepository telescopePersistenceRepository, DomainEventPublisher domainEventPublisher) {
        this.telescopePersistenceRepository = telescopePersistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public boolean existsByTelescopeCode(String telescopeCode) {

        return telescopePersistenceRepository.existsByTelescopeCode(telescopeCode);

    }

    @Override
    public Telescope save(Telescope telescope) {
        var saved = telescopePersistenceRepository.save(TelescopePersistenceAssembler.toPersistenceFromDomain(telescope));
        var savedTelescope = TelescopePersistenceAssembler.toDomainFromPersistence(saved);
        domainEventPublisher.publishAndClearEvents(telescope);
        return savedTelescope;
    }

    @Override
    public Optional<Telescope> findById(Long id) {

        return telescopePersistenceRepository.findById(id).map(TelescopePersistenceAssembler::toDomainFromPersistence);

    }

    @Override
    public List<Telescope> findAll() {
        return telescopePersistenceRepository.findAll().stream()
                .map(TelescopePersistenceAssembler::toDomainFromPersistence)
                .toList();
    }



}

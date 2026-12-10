package com.platform.u20241h037.caseobservatory.booking.infrastructure.persistence.jpa.adapters;

import com.platform.u20241h037.caseobservatory.booking.domain.model.aggregates.ObservationReservation;
import com.platform.u20241h037.caseobservatory.booking.domain.repositories.ObservationReservationRepository;
import com.platform.u20241h037.caseobservatory.booking.infrastructure.persistence.jpa.assemblers.ObservationReservationPersistenceAssembler;
import com.platform.u20241h037.caseobservatory.booking.infrastructure.persistence.jpa.repositories.ObservationReservationPersistenceRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class ObservationReservationRepositoryImpl implements ObservationReservationRepository {

    private final ObservationReservationPersistenceRepository persistenceRepository;

    public ObservationReservationRepositoryImpl(ObservationReservationPersistenceRepository persistenceRepository) {
        this.persistenceRepository = persistenceRepository;
    }

    @Override
    public ObservationReservation save(ObservationReservation reservation) {
        var saved = persistenceRepository.save(
                ObservationReservationPersistenceAssembler.toPersistenceFromDomain(reservation));
        return ObservationReservationPersistenceAssembler.toDomainFromPersistence(saved);
    }

    @Override
    public Optional<ObservationReservation> findById(Long id) {
        return persistenceRepository.findById(id)
                .map(ObservationReservationPersistenceAssembler::toDomainFromPersistence);
    }
}

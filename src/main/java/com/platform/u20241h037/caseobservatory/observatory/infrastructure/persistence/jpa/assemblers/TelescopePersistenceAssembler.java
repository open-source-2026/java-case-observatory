package com.platform.u20241h037.caseobservatory.observatory.infrastructure.persistence.jpa.assemblers;

import com.platform.u20241h037.caseobservatory.observatory.domain.model.aggregates.Telescope;
import com.platform.u20241h037.caseobservatory.observatory.infrastructure.persistence.jpa.embeddables.SkyConditionsEmbeddable;
import com.platform.u20241h037.caseobservatory.observatory.infrastructure.persistence.jpa.entities.TelescopePersistenceEntity;
import com.platform.u20241h037.caseobservatory.shared.domain.model.valuebjects.SkyConditions;

public class TelescopePersistenceAssembler {

    private TelescopePersistenceAssembler() {

    }

    /**
     * Converts a Telescope domain object to its corresponding persistence entity.
     *
     * @param telescope the Telescope domain object
     * @return the corresponding TelescopePersistenceEntity
     */
    public static Telescope toDomainFromPersistence(TelescopePersistenceEntity entity) {

        if(entity == null) return null;


        var skyConditions = new SkyConditions(
                entity.getSkyConditions().getCloudCoveragePercent(),
                entity.getSkyConditions().getHumidityPercent()
        );

        return Telescope.reconstitute(
                entity.getId(),
                entity.getTelescopeCode(),
                entity.getApertureNm(),
                skyConditions,
                entity.getLastReservationId(),
                entity.getActiveCriticalReservationId(),
                entity.getAvailabilityStatus()
        );

    }

    /**
     * Converts a Telescope domain object to its corresponding persistence entity.
     *
     * @param telescope the Telescope domain object
     * @return the corresponding TelescopePersistenceEntity
     */
    public static TelescopePersistenceEntity toPersistenceFromDomain(Telescope telescope) {
        if (telescope == null) return null;

        var entity = new TelescopePersistenceEntity();

        entity.setId(telescope.getId());
        entity.setTelescopeCode(telescope.getTelescopeCode());
        entity.setApertureNm(telescope.getApertureNm());

        // Embeddable

        var skyConditionsEmbeddable = new SkyConditionsEmbeddable(
                telescope.getSkyConditions().cloudCoveragePercent(),
                telescope.getSkyConditions().humidityPercent()
        );

        entity.setSkyConditions(skyConditionsEmbeddable);
        entity.setLastReservationId(telescope.getLastReservationId());
        entity.setActiveCriticalReservationId(telescope.getActiveCriticalReservationId());
        entity.setAvailabilityStatus(telescope.getAvailabilityStatus());

        return entity;
    }

}

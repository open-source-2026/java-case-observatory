package com.platform.u20241h037.caseobservatory.observatory.domain.model.queries;

/**
 * Query to retrieve a telescope by its ID.
 * @param telescopeId the telescope ID.
 *                    Cannot be null or less than 1
 */
public record GetTelescopeByIdQuery(Long telescopeId) {
    /**
     * Constructor
     * @param telescopeId the telescope ID.
     *                    Cannot be null or less than 1
     * @throws IllegalArgumentException if telescopeId is null or less than 1
     */
    public GetTelescopeByIdQuery {
        if (telescopeId == null || telescopeId <= 0) {
            throw new IllegalArgumentException("telescopeId cannot be null or less than 1");
        }
    }
}

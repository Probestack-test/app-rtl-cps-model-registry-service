package com.probestack.forgestudio.design.domain.repository;

import com.probestack.forgestudio.design.model.GetHealth200Response;
import java.util.List;
import java.util.Optional;

/**
 * Persistence-neutral repository port for GetHealth200Response domain operations.
 */
public interface GetHealth200ResponseDomainRepository {
    GetHealth200Response save(GetHealth200Response getHealth200Response);

    Optional<GetHealth200Response> findById(String id);

    List<GetHealth200Response> findAll();

    boolean existsById(String id);

    void deleteById(String id);

    long count();
}

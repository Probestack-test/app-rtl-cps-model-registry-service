package com.probestack.forgestudio.design.domain.repository;

import com.probestack.forgestudio.design.model.CreateModelRequest;
import java.util.List;
import java.util.Optional;

/**
 * Persistence-neutral repository port for CreateModelRequest domain operations.
 */
public interface CreateModelRequestDomainRepository {
    CreateModelRequest save(CreateModelRequest createModelRequest);

    Optional<CreateModelRequest> findById(String id);

    List<CreateModelRequest> findAll();

    boolean existsById(String id);

    void deleteById(String id);

    long count();
}

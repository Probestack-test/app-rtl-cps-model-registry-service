package com.probestack.forgestudio.design.domain.repository;

import com.probestack.forgestudio.design.model.PromoteVersionRequest;
import java.util.List;
import java.util.Optional;

/**
 * Persistence-neutral repository port for PromoteVersionRequest domain operations.
 */
public interface PromoteVersionRequestDomainRepository {
    PromoteVersionRequest save(PromoteVersionRequest promoteVersionRequest);

    Optional<PromoteVersionRequest> findById(String id);

    List<PromoteVersionRequest> findAll();

    boolean existsById(String id);

    void deleteById(String id);

    long count();
}

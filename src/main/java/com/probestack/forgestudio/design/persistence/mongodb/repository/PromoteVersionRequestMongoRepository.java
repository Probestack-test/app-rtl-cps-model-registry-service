package com.probestack.forgestudio.design.persistence.mongodb.repository;

import com.probestack.forgestudio.design.persistence.mongodb.document.PromoteVersionRequestDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * Spring Data MongoDB repository for PromoteVersionRequest documents.
 */
public interface PromoteVersionRequestMongoRepository extends MongoRepository<PromoteVersionRequestDocument, String> {
}

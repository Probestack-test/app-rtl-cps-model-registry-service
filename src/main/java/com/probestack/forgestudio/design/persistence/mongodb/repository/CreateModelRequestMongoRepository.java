package com.probestack.forgestudio.design.persistence.mongodb.repository;

import com.probestack.forgestudio.design.persistence.mongodb.document.CreateModelRequestDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * Spring Data MongoDB repository for CreateModelRequest documents.
 */
public interface CreateModelRequestMongoRepository extends MongoRepository<CreateModelRequestDocument, String> {
}

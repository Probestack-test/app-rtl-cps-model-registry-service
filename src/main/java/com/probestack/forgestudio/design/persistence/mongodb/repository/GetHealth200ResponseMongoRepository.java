package com.probestack.forgestudio.design.persistence.mongodb.repository;

import com.probestack.forgestudio.design.persistence.mongodb.document.GetHealth200ResponseDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * Spring Data MongoDB repository for GetHealth200Response documents.
 */
public interface GetHealth200ResponseMongoRepository extends MongoRepository<GetHealth200ResponseDocument, String> {
}

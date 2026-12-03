package com.probestack.forgestudio.design.persistence.mongodb.adapter;

import com.probestack.forgestudio.design.domain.repository.GetHealth200ResponseDomainRepository;
import com.probestack.forgestudio.design.model.GetHealth200Response;
import com.probestack.forgestudio.design.persistence.mongodb.document.GetHealth200ResponseDocument;
import com.probestack.forgestudio.design.persistence.mongodb.repository.GetHealth200ResponseMongoRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class GetHealth200ResponseMongoPersistenceAdapter implements GetHealth200ResponseDomainRepository {
    private final GetHealth200ResponseMongoRepository repository;

    public GetHealth200ResponseMongoPersistenceAdapter(
            GetHealth200ResponseMongoRepository repository) {
        this.repository = repository;
    }

    @Override
    public GetHealth200Response save(GetHealth200Response getHealth200Response) {
        GetHealth200ResponseDocument document = toDocument(getHealth200Response);
        return toDomain(repository.save(document));
    }

    @Override
    public Optional<GetHealth200Response> findById(String id) {
        return repository.findById(id).map(this::toDomain);
    }

    @Override
    public List<GetHealth200Response> findAll() {
        return repository.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public boolean existsById(String id) {
        return repository.existsById(id);
    }

    @Override
    public void deleteById(String id) {
        repository.deleteById(id);
    }

    @Override
    public long count() {
        return repository.count();
    }

    private GetHealth200ResponseDocument toDocument(GetHealth200Response getHealth200Response) {
        GetHealth200ResponseDocument document = new GetHealth200ResponseDocument();
        BeanUtils.copyProperties(getHealth200Response, document);
        return document;
    }

    private GetHealth200Response toDomain(GetHealth200ResponseDocument document) {
        GetHealth200Response domain = new GetHealth200Response();
        BeanUtils.copyProperties(document, domain);
        return domain;
    }
}

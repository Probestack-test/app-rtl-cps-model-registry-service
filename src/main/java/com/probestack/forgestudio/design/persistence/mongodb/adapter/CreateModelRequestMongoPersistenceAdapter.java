package com.probestack.forgestudio.design.persistence.mongodb.adapter;

import com.probestack.forgestudio.design.domain.repository.CreateModelRequestDomainRepository;
import com.probestack.forgestudio.design.model.CreateModelRequest;
import com.probestack.forgestudio.design.persistence.mongodb.document.CreateModelRequestDocument;
import com.probestack.forgestudio.design.persistence.mongodb.repository.CreateModelRequestMongoRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class CreateModelRequestMongoPersistenceAdapter implements CreateModelRequestDomainRepository {
    private final CreateModelRequestMongoRepository repository;

    public CreateModelRequestMongoPersistenceAdapter(CreateModelRequestMongoRepository repository) {
        this.repository = repository;
    }

    @Override
    public CreateModelRequest save(CreateModelRequest createModelRequest) {
        CreateModelRequestDocument document = toDocument(createModelRequest);
        return toDomain(repository.save(document));
    }

    @Override
    public Optional<CreateModelRequest> findById(String id) {
        return repository.findById(id).map(this::toDomain);
    }

    @Override
    public List<CreateModelRequest> findAll() {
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

    private CreateModelRequestDocument toDocument(CreateModelRequest createModelRequest) {
        CreateModelRequestDocument document = new CreateModelRequestDocument();
        BeanUtils.copyProperties(createModelRequest, document);
        return document;
    }

    private CreateModelRequest toDomain(CreateModelRequestDocument document) {
        CreateModelRequest domain = new CreateModelRequest();
        BeanUtils.copyProperties(document, domain);
        return domain;
    }
}

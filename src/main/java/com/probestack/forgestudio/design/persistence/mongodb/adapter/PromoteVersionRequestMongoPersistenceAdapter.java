package com.probestack.forgestudio.design.persistence.mongodb.adapter;

import com.probestack.forgestudio.design.domain.repository.PromoteVersionRequestDomainRepository;
import com.probestack.forgestudio.design.model.PromoteVersionRequest;
import com.probestack.forgestudio.design.persistence.mongodb.document.PromoteVersionRequestDocument;
import com.probestack.forgestudio.design.persistence.mongodb.repository.PromoteVersionRequestMongoRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class PromoteVersionRequestMongoPersistenceAdapter implements PromoteVersionRequestDomainRepository {
    private final PromoteVersionRequestMongoRepository repository;

    public PromoteVersionRequestMongoPersistenceAdapter(
            PromoteVersionRequestMongoRepository repository) {
        this.repository = repository;
    }

    @Override
    public PromoteVersionRequest save(PromoteVersionRequest promoteVersionRequest) {
        PromoteVersionRequestDocument document = toDocument(promoteVersionRequest);
        return toDomain(repository.save(document));
    }

    @Override
    public Optional<PromoteVersionRequest> findById(String id) {
        return repository.findById(id).map(this::toDomain);
    }

    @Override
    public List<PromoteVersionRequest> findAll() {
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

    private PromoteVersionRequestDocument toDocument(PromoteVersionRequest promoteVersionRequest) {
        PromoteVersionRequestDocument document = new PromoteVersionRequestDocument();
        BeanUtils.copyProperties(promoteVersionRequest, document);
        return document;
    }

    private PromoteVersionRequest toDomain(PromoteVersionRequestDocument document) {
        PromoteVersionRequest domain = new PromoteVersionRequest();
        BeanUtils.copyProperties(document, domain);
        return domain;
    }
}

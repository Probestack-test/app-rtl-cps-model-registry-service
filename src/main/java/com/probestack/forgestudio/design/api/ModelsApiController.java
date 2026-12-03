package com.probestack.forgestudio.design.api;

import com.probestack.forgestudio.design.model.CreateModelRequest;
import com.probestack.forgestudio.design.model.Model;
import com.probestack.forgestudio.design.model.ModelList;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.validation.constraints.*;
import jakarta.annotation.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.probestack.forgestudio.design.service.ModelsService;
import com.probestack.forgestudio.design.validation.GeneratedRequestValidator;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-03T14:51:44.729919776Z[GMT]")
@Controller
@RequestMapping("${openapi.modelRegistryService.base-path:/v1}")
public class ModelsApiController implements ModelsApi {

    private static final Logger log = LoggerFactory.getLogger(ModelsApiController.class);

    private final ModelsService modelsService;

    private final GeneratedRequestValidator generatedRequestValidator;

    @Autowired()
    public ModelsApiController(ModelsService modelsService, GeneratedRequestValidator generatedRequestValidator) {
        this.modelsService = modelsService;
        this.generatedRequestValidator = generatedRequestValidator;
    }

    @Override()
    public ResponseEntity<Model> createModel(@RequestBody() CreateModelRequest createModelRequest) {
        log.info("Processing createModel request");
        try {
            generatedRequestValidator.validate("createModel", createModelRequest);
            var response = modelsService.createModel(createModelRequest);
            log.info("createModel completed successfully");
            return ResponseEntity.status(HttpStatus.CREATED).body(response.getBody());
        } catch (Exception e) {
            log.error("Failed to process createModel: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<Void> deleteModel(@PathVariable() UUID modelId) {
        log.info("Processing deleteModel request");
        try {
            var response = modelsService.deleteModel(modelId);
            log.info("deleteModel completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process deleteModel: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<Model> getModel(@PathVariable() UUID modelId, @RequestParam(value = "includeVersions", required = false, defaultValue = "true") Boolean includeVersions) {
        log.info("Processing getModel request");
        try {
            var response = modelsService.getModel(modelId, includeVersions);
            log.info("getModel completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process getModel: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<ModelList> listModels(@RequestParam(value = "framework", required = false) String framework, @RequestParam(value = "team", required = false) String team, @RequestParam(value = "q", required = false) String q, @RequestParam(value = "page", required = false, defaultValue = "0") Integer page, @RequestParam(value = "size", required = false, defaultValue = "20") Integer size) {
        log.info("Processing listModels request");
        try {
            var response = modelsService.listModels(framework, team, q, page, size);
            log.info("listModels completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process listModels: {}", e.getMessage(), e);
            throw e;
        }
    }
}

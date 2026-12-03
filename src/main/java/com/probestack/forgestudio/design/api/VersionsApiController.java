package com.probestack.forgestudio.design.api;

import com.probestack.forgestudio.design.model.CreateVersionRequest;
import com.probestack.forgestudio.design.model.PromoteVersionRequest;
import java.util.UUID;
import com.probestack.forgestudio.design.model.Version;
import com.probestack.forgestudio.design.model.VersionList;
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
import com.probestack.forgestudio.design.service.VersionsService;
import com.probestack.forgestudio.design.validation.GeneratedRequestValidator;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-03T14:51:44.729919776Z[GMT]")
@Controller
@RequestMapping("${openapi.modelRegistryService.base-path:/v1}")
public class VersionsApiController implements VersionsApi {

    private static final Logger log = LoggerFactory.getLogger(VersionsApiController.class);

    private final VersionsService versionsService;

    private final GeneratedRequestValidator generatedRequestValidator;

    @Autowired()
    public VersionsApiController(VersionsService versionsService, GeneratedRequestValidator generatedRequestValidator) {
        this.versionsService = versionsService;
        this.generatedRequestValidator = generatedRequestValidator;
    }

    @Override()
    public ResponseEntity<Version> createVersion(@PathVariable() UUID modelId, @RequestBody() CreateVersionRequest createVersionRequest) {
        log.info("Processing createVersion request");
        try {
            generatedRequestValidator.validate("createVersion", createVersionRequest);
            var response = versionsService.createVersion(modelId, createVersionRequest);
            log.info("createVersion completed successfully");
            return ResponseEntity.status(HttpStatus.CREATED).body(response.getBody());
        } catch (Exception e) {
            log.error("Failed to process createVersion: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<Version> getVersion(@PathVariable() UUID modelId, @PathVariable() String versionTag) {
        log.info("Processing getVersion request");
        try {
            var response = versionsService.getVersion(modelId, versionTag);
            log.info("getVersion completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process getVersion: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<VersionList> listVersions(@PathVariable() UUID modelId, @RequestParam(value = "stage", required = false) String stage, @RequestParam(value = "page", required = false, defaultValue = "0") Integer page, @RequestParam(value = "size", required = false, defaultValue = "20") Integer size) {
        log.info("Processing listVersions request");
        try {
            var response = versionsService.listVersions(modelId, stage, page, size);
            log.info("listVersions completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process listVersions: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<Version> promoteVersion(@PathVariable() UUID modelId, @PathVariable() String versionTag, @RequestBody() PromoteVersionRequest promoteVersionRequest) {
        log.info("Processing promoteVersion request");
        try {
            generatedRequestValidator.validate("promoteVersion", promoteVersionRequest);
            var response = versionsService.promoteVersion(modelId, versionTag, promoteVersionRequest);
            log.info("promoteVersion completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process promoteVersion: {}", e.getMessage(), e);
            throw e;
        }
    }
}

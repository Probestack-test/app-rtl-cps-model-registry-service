package com.probestack.forgestudio.design.api;

import com.probestack.forgestudio.design.model.GetHealth200Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import jakarta.validation.constraints.*;
import jakarta.annotation.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.probestack.forgestudio.design.service.HealthService;
import com.probestack.forgestudio.design.validation.GeneratedRequestValidator;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-03T14:51:44.729919776Z[GMT]")
@Controller
@RequestMapping("${openapi.modelRegistryService.base-path:/v1}")
public class HealthApiController implements HealthApi {

    private static final Logger log = LoggerFactory.getLogger(HealthApiController.class);

    private final HealthService healthService;

    private final GeneratedRequestValidator generatedRequestValidator;

    @Autowired()
    public HealthApiController(HealthService healthService, GeneratedRequestValidator generatedRequestValidator) {
        this.healthService = healthService;
        this.generatedRequestValidator = generatedRequestValidator;
    }

    @Override()
    public ResponseEntity<GetHealth200Response> getHealth() {
        log.info("Processing getHealth request");
        try {
            var response = healthService.getHealth();
            log.info("getHealth completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process getHealth: {}", e.getMessage(), e);
            throw e;
        }
    }
}

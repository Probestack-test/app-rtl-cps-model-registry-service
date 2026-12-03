package com.probestack.forgestudio.design.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * PromoteVersionRequest
 */
@JsonTypeName("promoteVersion_request")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-03T14:51:44.729919776Z[GMT]")public class PromoteVersionRequest {

  private String justification;

  private String approvedBy;

  private Integer trafficPercentage = 100;

  private Integer monitoringWindowMinutes = 1440;

  public PromoteVersionRequest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public PromoteVersionRequest(String justification, String approvedBy) {
    this.justification = justification;
    this.approvedBy = approvedBy;
  }

  public PromoteVersionRequest justification(String justification) {
    this.justification = justification;
    return this;
  }

  /**
   * Why this version should be promoted (min 20 chars).
   * @return justification
  */
  @NotNull @Size(min = 20)   @Schema(name = "justification", example = "v2.5.0 passed all offline tests, A/B test showed +8% CTR, and shadow deployment ran 48h without issues.", description = "Why this version should be promoted (min 20 chars).", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("justification")
  public String getJustification() {
    return justification;
  }

  public void setJustification(String justification) {
    this.justification = justification;
  }

  public PromoteVersionRequest approvedBy(String approvedBy) {
    this.approvedBy = approvedBy;
    return this;
  }

  /**
   * ML lead who approved the promotion.
   * @return approvedBy
  */
  @NotNull @jakarta.validation.constraints.Email   @Schema(name = "approvedBy", example = "ml-lead@forgesphere.example.com", description = "ML lead who approved the promotion.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("approvedBy")
  public String getApprovedBy() {
    return approvedBy;
  }

  public void setApprovedBy(String approvedBy) {
    this.approvedBy = approvedBy;
  }

  public PromoteVersionRequest trafficPercentage(Integer trafficPercentage) {
    this.trafficPercentage = trafficPercentage;
    return this;
  }

  /**
   * Initial traffic percentage (for gradual rollout).
   * minimum: 1
   * maximum: 100
   * @return trafficPercentage
  */
  @Min(1) @Max(100)   @Schema(name = "trafficPercentage", example = "10", description = "Initial traffic percentage (for gradual rollout).", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("trafficPercentage")
  public Integer getTrafficPercentage() {
    return trafficPercentage;
  }

  public void setTrafficPercentage(Integer trafficPercentage) {
    this.trafficPercentage = trafficPercentage;
  }

  public PromoteVersionRequest monitoringWindowMinutes(Integer monitoringWindowMinutes) {
    this.monitoringWindowMinutes = monitoringWindowMinutes;
    return this;
  }

  /**
   * Observation period before full rollout.
   * minimum: 30
   * maximum: 10080
   * @return monitoringWindowMinutes
  */
  @Min(30) @Max(10080)   @Schema(name = "monitoringWindowMinutes", example = "1440", description = "Observation period before full rollout.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("monitoringWindowMinutes")
  public Integer getMonitoringWindowMinutes() {
    return monitoringWindowMinutes;
  }

  public void setMonitoringWindowMinutes(Integer monitoringWindowMinutes) {
    this.monitoringWindowMinutes = monitoringWindowMinutes;
  }
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PromoteVersionRequest promoteVersionRequest = (PromoteVersionRequest) o;
    return Objects.equals(this.justification, promoteVersionRequest.justification) &&
        Objects.equals(this.approvedBy, promoteVersionRequest.approvedBy) &&
        Objects.equals(this.trafficPercentage, promoteVersionRequest.trafficPercentage) &&
        Objects.equals(this.monitoringWindowMinutes, promoteVersionRequest.monitoringWindowMinutes);
  }

  @Override
  public int hashCode() {
    return Objects.hash(justification, approvedBy, trafficPercentage, monitoringWindowMinutes);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PromoteVersionRequest {\n");
    sb.append("    justification: ").append(toIndentedString(justification)).append("\n");
    sb.append("    approvedBy: ").append(toIndentedString(approvedBy)).append("\n");
    sb.append("    trafficPercentage: ").append(toIndentedString(trafficPercentage)).append("\n");
    sb.append("    monitoringWindowMinutes: ").append(toIndentedString(monitoringWindowMinutes)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}


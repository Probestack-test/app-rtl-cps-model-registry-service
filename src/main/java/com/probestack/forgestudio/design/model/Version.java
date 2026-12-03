package com.probestack.forgestudio.design.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.net.URI;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * Version
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-03T14:51:44.729919776Z[GMT]")public class Version {

  private String versionTag;

  private UUID modelId;

  /**
   * Current deployment stage.
   */
  public enum StageEnum {
    NONE("NONE"),
    
    STAGING("STAGING"),
    
    PRODUCTION("PRODUCTION"),
    
    ARCHIVED("ARCHIVED");

    private String value;

    StageEnum(String value) {
      this.value = value;
    }

    @JsonValue
    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static StageEnum fromValue(String value) {
      for (StageEnum b : StageEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }
  private StageEnum stage;

  private URI artifactUri;

  private Long artifactSizeBytes;

  @Valid
  private Map<String, Object> trainingMetrics = new HashMap<>();

  private String trainingDataVersion;

  private String gitCommitSha;

  private Integer trafficPercentage;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private OffsetDateTime createdAt;

  private String createdBy;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private OffsetDateTime promotedAt;

  private String promotedBy;

  private String promotionJustification;

  public Version() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public Version(String versionTag, UUID modelId, StageEnum stage, URI artifactUri, OffsetDateTime createdAt) {
    this.versionTag = versionTag;
    this.modelId = modelId;
    this.stage = stage;
    this.artifactUri = artifactUri;
    this.createdAt = createdAt;
  }

  public Version versionTag(String versionTag) {
    this.versionTag = versionTag;
    return this;
  }

  /**
   * Version identifier (semantic version or custom tag).
   * @return versionTag
  */
  @NotNull   @Schema(name = "versionTag", example = "v2.5.0", description = "Version identifier (semantic version or custom tag).", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("versionTag")
  public String getVersionTag() {
    return versionTag;
  }

  public void setVersionTag(String versionTag) {
    this.versionTag = versionTag;
  }

  public Version modelId(UUID modelId) {
    this.modelId = modelId;
    return this;
  }

  /**
   * Parent model ID.
   * @return modelId
  */
  @NotNull @Valid   @Schema(name = "modelId", example = "123e4567-e89b-12d3-a456-426614174000", description = "Parent model ID.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("modelId")
  public UUID getModelId() {
    return modelId;
  }

  public void setModelId(UUID modelId) {
    this.modelId = modelId;
  }

  public Version stage(StageEnum stage) {
    this.stage = stage;
    return this;
  }

  /**
   * Current deployment stage.
   * @return stage
  */
  @NotNull   @Schema(name = "stage", example = "STAGING", description = "Current deployment stage.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("stage")
  public StageEnum getStage() {
    return stage;
  }

  public void setStage(StageEnum stage) {
    this.stage = stage;
  }

  public Version artifactUri(URI artifactUri) {
    this.artifactUri = artifactUri;
    return this;
  }

  /**
   * URI to the model artifact (S3, GCS, registry).
   * @return artifactUri
  */
  @NotNull @Valid   @Schema(name = "artifactUri", example = "s3://ml-models/product-recommender/v2.5.0/", description = "URI to the model artifact (S3, GCS, registry).", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("artifactUri")
  public URI getArtifactUri() {
    return artifactUri;
  }

  public void setArtifactUri(URI artifactUri) {
    this.artifactUri = artifactUri;
  }

  public Version artifactSizeBytes(Long artifactSizeBytes) {
    this.artifactSizeBytes = artifactSizeBytes;
    return this;
  }

  /**
   * Artifact size in bytes.
   * @return artifactSizeBytes
  */
    @Schema(name = "artifactSizeBytes", example = "524288000", description = "Artifact size in bytes.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("artifactSizeBytes")
  public Long getArtifactSizeBytes() {
    return artifactSizeBytes;
  }

  public void setArtifactSizeBytes(Long artifactSizeBytes) {
    this.artifactSizeBytes = artifactSizeBytes;
  }

  public Version trainingMetrics(Map<String, Object> trainingMetrics) {
    this.trainingMetrics = trainingMetrics;
    return this;
  }

  public Version putTrainingMetricsItem(String key, Object trainingMetricsItem) {
    if (this.trainingMetrics == null) {
      this.trainingMetrics = new HashMap<>();
    }
    this.trainingMetrics.put(key, trainingMetricsItem);
    return this;
  }

  /**
   * Metrics from the training run.
   * @return trainingMetrics
  */
    @Schema(name = "trainingMetrics", example = "{\"accuracy\":0.92,\"precision\":0.88,\"recall\":0.91}", description = "Metrics from the training run.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("trainingMetrics")
  public Map<String, Object> getTrainingMetrics() {
    return trainingMetrics;
  }

  public void setTrainingMetrics(Map<String, Object> trainingMetrics) {
    this.trainingMetrics = trainingMetrics;
  }

  public Version trainingDataVersion(String trainingDataVersion) {
    this.trainingDataVersion = trainingDataVersion;
    return this;
  }

  /**
   * Version of the training dataset used.
   * @return trainingDataVersion
  */
    @Schema(name = "trainingDataVersion", example = "training-data-2026-11", description = "Version of the training dataset used.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("trainingDataVersion")
  public String getTrainingDataVersion() {
    return trainingDataVersion;
  }

  public void setTrainingDataVersion(String trainingDataVersion) {
    this.trainingDataVersion = trainingDataVersion;
  }

  public Version gitCommitSha(String gitCommitSha) {
    this.gitCommitSha = gitCommitSha;
    return this;
  }

  /**
   * Git commit SHA that produced this version.
   * @return gitCommitSha
  */
    @Schema(name = "gitCommitSha", example = "a1b2c3d4e5f6", description = "Git commit SHA that produced this version.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("gitCommitSha")
  public String getGitCommitSha() {
    return gitCommitSha;
  }

  public void setGitCommitSha(String gitCommitSha) {
    this.gitCommitSha = gitCommitSha;
  }

  public Version trafficPercentage(Integer trafficPercentage) {
    this.trafficPercentage = trafficPercentage;
    return this;
  }

  /**
   * Traffic % (if deployed with gradual rollout).
   * minimum: 0
   * maximum: 100
   * @return trafficPercentage
  */
  @Min(0) @Max(100)   @Schema(name = "trafficPercentage", example = "10", description = "Traffic % (if deployed with gradual rollout).", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("trafficPercentage")
  public Integer getTrafficPercentage() {
    return trafficPercentage;
  }

  public void setTrafficPercentage(Integer trafficPercentage) {
    this.trafficPercentage = trafficPercentage;
  }

  public Version createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * Get createdAt
   * @return createdAt
  */
  @NotNull @Valid   @Schema(name = "createdAt", example = "2026-11-20T14:30Z", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("createdAt")
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public Version createdBy(String createdBy) {
    this.createdBy = createdBy;
    return this;
  }

  /**
   * User or service that registered this version.
   * @return createdBy
  */
    @Schema(name = "createdBy", example = "training-pipeline@forgesphere.example.com", description = "User or service that registered this version.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("createdBy")
  public String getCreatedBy() {
    return createdBy;
  }

  public void setCreatedBy(String createdBy) {
    this.createdBy = createdBy;
  }

  public Version promotedAt(OffsetDateTime promotedAt) {
    this.promotedAt = promotedAt;
    return this;
  }

  /**
   * When this version was promoted to production.
   * @return promotedAt
  */
  @Valid   @Schema(name = "promotedAt", description = "When this version was promoted to production.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("promotedAt")
  public OffsetDateTime getPromotedAt() {
    return promotedAt;
  }

  public void setPromotedAt(OffsetDateTime promotedAt) {
    this.promotedAt = promotedAt;
  }

  public Version promotedBy(String promotedBy) {
    this.promotedBy = promotedBy;
    return this;
  }

  /**
   * User who approved promotion.
   * @return promotedBy
  */
    @Schema(name = "promotedBy", example = "ml-lead@forgesphere.example.com", description = "User who approved promotion.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("promotedBy")
  public String getPromotedBy() {
    return promotedBy;
  }

  public void setPromotedBy(String promotedBy) {
    this.promotedBy = promotedBy;
  }

  public Version promotionJustification(String promotionJustification) {
    this.promotionJustification = promotionJustification;
    return this;
  }

  /**
   * Justification text from promotion.
   * @return promotionJustification
  */
    @Schema(name = "promotionJustification", example = "Passed all offline tests; +8% CTR in A/B test.", description = "Justification text from promotion.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("promotionJustification")
  public String getPromotionJustification() {
    return promotionJustification;
  }

  public void setPromotionJustification(String promotionJustification) {
    this.promotionJustification = promotionJustification;
  }
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Version version = (Version) o;
    return Objects.equals(this.versionTag, version.versionTag) &&
        Objects.equals(this.modelId, version.modelId) &&
        Objects.equals(this.stage, version.stage) &&
        Objects.equals(this.artifactUri, version.artifactUri) &&
        Objects.equals(this.artifactSizeBytes, version.artifactSizeBytes) &&
        Objects.equals(this.trainingMetrics, version.trainingMetrics) &&
        Objects.equals(this.trainingDataVersion, version.trainingDataVersion) &&
        Objects.equals(this.gitCommitSha, version.gitCommitSha) &&
        Objects.equals(this.trafficPercentage, version.trafficPercentage) &&
        Objects.equals(this.createdAt, version.createdAt) &&
        Objects.equals(this.createdBy, version.createdBy) &&
        Objects.equals(this.promotedAt, version.promotedAt) &&
        Objects.equals(this.promotedBy, version.promotedBy) &&
        Objects.equals(this.promotionJustification, version.promotionJustification);
  }

  @Override
  public int hashCode() {
    return Objects.hash(versionTag, modelId, stage, artifactUri, artifactSizeBytes, trainingMetrics, trainingDataVersion, gitCommitSha, trafficPercentage, createdAt, createdBy, promotedAt, promotedBy, promotionJustification);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Version {\n");
    sb.append("    versionTag: ").append(toIndentedString(versionTag)).append("\n");
    sb.append("    modelId: ").append(toIndentedString(modelId)).append("\n");
    sb.append("    stage: ").append(toIndentedString(stage)).append("\n");
    sb.append("    artifactUri: ").append(toIndentedString(artifactUri)).append("\n");
    sb.append("    artifactSizeBytes: ").append(toIndentedString(artifactSizeBytes)).append("\n");
    sb.append("    trainingMetrics: ").append(toIndentedString(trainingMetrics)).append("\n");
    sb.append("    trainingDataVersion: ").append(toIndentedString(trainingDataVersion)).append("\n");
    sb.append("    gitCommitSha: ").append(toIndentedString(gitCommitSha)).append("\n");
    sb.append("    trafficPercentage: ").append(toIndentedString(trafficPercentage)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    createdBy: ").append(toIndentedString(createdBy)).append("\n");
    sb.append("    promotedAt: ").append(toIndentedString(promotedAt)).append("\n");
    sb.append("    promotedBy: ").append(toIndentedString(promotedBy)).append("\n");
    sb.append("    promotionJustification: ").append(toIndentedString(promotionJustification)).append("\n");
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


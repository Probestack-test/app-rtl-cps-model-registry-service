package com.probestack.forgestudio.design.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.probestack.forgestudio.design.model.Version;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
 * Model
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-03T14:51:44.729919776Z[GMT]")public class Model {

  private UUID modelId;

  private String name;

  private String description;

  /**
   * ML framework used.
   */
  public enum FrameworkEnum {
    TENSORFLOW("TENSORFLOW"),
    
    PYTORCH("PYTORCH"),
    
    SKLEARN("SKLEARN"),
    
    XGBOOST("XGBOOST"),
    
    ONNX("ONNX"),
    
    CUSTOM("CUSTOM");

    private String value;

    FrameworkEnum(String value) {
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
    public static FrameworkEnum fromValue(String value) {
      for (FrameworkEnum b : FrameworkEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }
  private FrameworkEnum framework;

  private String team;

  @Valid
  private Map<String, Object> metadata = new HashMap<>();

  @Valid
  private List<@Valid Version> versions;

  private String productionVersion;

  private Integer totalVersions;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private OffsetDateTime createdAt;

  private String createdBy;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private OffsetDateTime updatedAt;

  public Model() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public Model(UUID modelId, String name, FrameworkEnum framework, String team, OffsetDateTime createdAt) {
    this.modelId = modelId;
    this.name = name;
    this.framework = framework;
    this.team = team;
    this.createdAt = createdAt;
  }

  public Model modelId(UUID modelId) {
    this.modelId = modelId;
    return this;
  }

  /**
   * Unique identifier of the model.
   * @return modelId
  */
  @NotNull @Valid   @Schema(name = "modelId", example = "123e4567-e89b-12d3-a456-426614174000", description = "Unique identifier of the model.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("modelId")
  public UUID getModelId() {
    return modelId;
  }

  public void setModelId(UUID modelId) {
    this.modelId = modelId;
  }

  public Model name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Model name (unique across the platform).
   * @return name
  */
  @NotNull   @Schema(name = "name", example = "product-recommender", description = "Model name (unique across the platform).", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public Model description(String description) {
    this.description = description;
    return this;
  }

  /**
   * Human-readable description.
   * @return description
  */
    @Schema(name = "description", example = "Personalized product recommendations using collaborative filtering.", description = "Human-readable description.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("description")
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public Model framework(FrameworkEnum framework) {
    this.framework = framework;
    return this;
  }

  /**
   * ML framework used.
   * @return framework
  */
  @NotNull   @Schema(name = "framework", example = "PYTORCH", description = "ML framework used.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("framework")
  public FrameworkEnum getFramework() {
    return framework;
  }

  public void setFramework(FrameworkEnum framework) {
    this.framework = framework;
  }

  public Model team(String team) {
    this.team = team;
    return this;
  }

  /**
   * Owning team.
   * @return team
  */
  @NotNull   @Schema(name = "team", example = "recommendations-team", description = "Owning team.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("team")
  public String getTeam() {
    return team;
  }

  public void setTeam(String team) {
    this.team = team;
  }

  public Model metadata(Map<String, Object> metadata) {
    this.metadata = metadata;
    return this;
  }

  public Model putMetadataItem(String key, Object metadataItem) {
    if (this.metadata == null) {
      this.metadata = new HashMap<>();
    }
    this.metadata.put(key, metadataItem);
    return this;
  }

  /**
   * Free-form metadata (schemas, tags, etc.).
   * @return metadata
  */
    @Schema(name = "metadata", example = "{\"inputSchema\":\"user_id, recent_views\",\"outputSchema\":\"product_ids, scores\"}", description = "Free-form metadata (schemas, tags, etc.).", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("metadata")
  public Map<String, Object> getMetadata() {
    return metadata;
  }

  public void setMetadata(Map<String, Object> metadata) {
    this.metadata = metadata;
  }

  public Model versions(List<@Valid Version> versions) {
    this.versions = versions;
    return this;
  }

  public Model addVersionsItem(Version versionsItem) {
    if (this.versions == null) {
      this.versions = new ArrayList<>();
    }
    this.versions.add(versionsItem);
    return this;
  }

  /**
   * Versions of this model (present if includeVersions=true).
   * @return versions
  */
  @Valid   @Schema(name = "versions", description = "Versions of this model (present if includeVersions=true).", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("versions")
  public List<@Valid Version> getVersions() {
    return versions;
  }

  public void setVersions(List<@Valid Version> versions) {
    this.versions = versions;
  }

  public Model productionVersion(String productionVersion) {
    this.productionVersion = productionVersion;
    return this;
  }

  /**
   * Current production version tag.
   * @return productionVersion
  */
    @Schema(name = "productionVersion", example = "v2.4.1", description = "Current production version tag.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("productionVersion")
  public String getProductionVersion() {
    return productionVersion;
  }

  public void setProductionVersion(String productionVersion) {
    this.productionVersion = productionVersion;
  }

  public Model totalVersions(Integer totalVersions) {
    this.totalVersions = totalVersions;
    return this;
  }

  /**
   * Get totalVersions
   * @return totalVersions
  */
    @Schema(name = "totalVersions", example = "42", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("totalVersions")
  public Integer getTotalVersions() {
    return totalVersions;
  }

  public void setTotalVersions(Integer totalVersions) {
    this.totalVersions = totalVersions;
  }

  public Model createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * Get createdAt
   * @return createdAt
  */
  @NotNull @Valid   @Schema(name = "createdAt", example = "2025-06-15T10:30Z", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("createdAt")
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public Model createdBy(String createdBy) {
    this.createdBy = createdBy;
    return this;
  }

  /**
   * User who registered the model.
   * @return createdBy
  */
    @Schema(name = "createdBy", example = "ml-engineer@forgesphere.example.com", description = "User who registered the model.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("createdBy")
  public String getCreatedBy() {
    return createdBy;
  }

  public void setCreatedBy(String createdBy) {
    this.createdBy = createdBy;
  }

  public Model updatedAt(OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

  /**
   * Get updatedAt
   * @return updatedAt
  */
  @Valid   @Schema(name = "updatedAt", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("updatedAt")
  public OffsetDateTime getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
  }
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Model model = (Model) o;
    return Objects.equals(this.modelId, model.modelId) &&
        Objects.equals(this.name, model.name) &&
        Objects.equals(this.description, model.description) &&
        Objects.equals(this.framework, model.framework) &&
        Objects.equals(this.team, model.team) &&
        Objects.equals(this.metadata, model.metadata) &&
        Objects.equals(this.versions, model.versions) &&
        Objects.equals(this.productionVersion, model.productionVersion) &&
        Objects.equals(this.totalVersions, model.totalVersions) &&
        Objects.equals(this.createdAt, model.createdAt) &&
        Objects.equals(this.createdBy, model.createdBy) &&
        Objects.equals(this.updatedAt, model.updatedAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(modelId, name, description, framework, team, metadata, versions, productionVersion, totalVersions, createdAt, createdBy, updatedAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Model {\n");
    sb.append("    modelId: ").append(toIndentedString(modelId)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    framework: ").append(toIndentedString(framework)).append("\n");
    sb.append("    team: ").append(toIndentedString(team)).append("\n");
    sb.append("    metadata: ").append(toIndentedString(metadata)).append("\n");
    sb.append("    versions: ").append(toIndentedString(versions)).append("\n");
    sb.append("    productionVersion: ").append(toIndentedString(productionVersion)).append("\n");
    sb.append("    totalVersions: ").append(toIndentedString(totalVersions)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    createdBy: ").append(toIndentedString(createdBy)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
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


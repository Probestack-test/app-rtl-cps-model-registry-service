package com.probestack.forgestudio.design.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.HashMap;
import java.util.Map;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * CreateModelRequest
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-03T14:51:44.729919776Z[GMT]")public class CreateModelRequest {

  private String name;

  private String description;

  /**
   * ML framework.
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

  public CreateModelRequest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public CreateModelRequest(String name, FrameworkEnum framework, String team) {
    this.name = name;
    this.framework = framework;
    this.team = team;
  }

  public CreateModelRequest name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Model name (unique).
   * @return name
  */
  @NotNull @Size(min = 1, max = 100)   @Schema(name = "name", example = "product-recommender", description = "Model name (unique).", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("name")
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public CreateModelRequest description(String description) {
    this.description = description;
    return this;
  }

  /**
   * What the model does.
   * @return description
  */
  @Size(max = 2000)   @Schema(name = "description", example = "Personalized product recommendations.", description = "What the model does.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("description")
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public CreateModelRequest framework(FrameworkEnum framework) {
    this.framework = framework;
    return this;
  }

  /**
   * ML framework.
   * @return framework
  */
  @NotNull   @Schema(name = "framework", example = "PYTORCH", description = "ML framework.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("framework")
  public FrameworkEnum getFramework() {
    return framework;
  }

  public void setFramework(FrameworkEnum framework) {
    this.framework = framework;
  }

  public CreateModelRequest team(String team) {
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

  public CreateModelRequest metadata(Map<String, Object> metadata) {
    this.metadata = metadata;
    return this;
  }

  public CreateModelRequest putMetadataItem(String key, Object metadataItem) {
    if (this.metadata == null) {
      this.metadata = new HashMap<>();
    }
    this.metadata.put(key, metadataItem);
    return this;
  }

  /**
   * Free-form metadata.
   * @return metadata
  */
    @Schema(name = "metadata", example = "{\"inputSchema\":\"user_id, recent_views\",\"outputSchema\":\"product_ids, scores\"}", description = "Free-form metadata.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("metadata")
  public Map<String, Object> getMetadata() {
    return metadata;
  }

  public void setMetadata(Map<String, Object> metadata) {
    this.metadata = metadata;
  }
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreateModelRequest createModelRequest = (CreateModelRequest) o;
    return Objects.equals(this.name, createModelRequest.name) &&
        Objects.equals(this.description, createModelRequest.description) &&
        Objects.equals(this.framework, createModelRequest.framework) &&
        Objects.equals(this.team, createModelRequest.team) &&
        Objects.equals(this.metadata, createModelRequest.metadata);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, description, framework, team, metadata);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateModelRequest {\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    framework: ").append(toIndentedString(framework)).append("\n");
    sb.append("    team: ").append(toIndentedString(team)).append("\n");
    sb.append("    metadata: ").append(toIndentedString(metadata)).append("\n");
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


package com.probestack.forgestudio.design.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * CreateVersionRequest
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-03T14:51:44.729919776Z[GMT]")public class CreateVersionRequest {

  private String versionTag;

  private URI artifactUri;

  private Long artifactSizeBytes;

  @Valid
  private Map<String, Object> trainingMetrics = new HashMap<>();

  private String trainingDataVersion;

  private String gitCommitSha;

  public CreateVersionRequest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public CreateVersionRequest(String versionTag, URI artifactUri) {
    this.versionTag = versionTag;
    this.artifactUri = artifactUri;
  }

  public CreateVersionRequest versionTag(String versionTag) {
    this.versionTag = versionTag;
    return this;
  }

  /**
   * Version identifier.
   * @return versionTag
  */
  @NotNull @Size(min = 1, max = 64)   @Schema(name = "versionTag", example = "v2.5.0", description = "Version identifier.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("versionTag")
  public String getVersionTag() {
    return versionTag;
  }

  public void setVersionTag(String versionTag) {
    this.versionTag = versionTag;
  }

  public CreateVersionRequest artifactUri(URI artifactUri) {
    this.artifactUri = artifactUri;
    return this;
  }

  /**
   * URI to the model artifact.
   * @return artifactUri
  */
  @NotNull @Valid   @Schema(name = "artifactUri", example = "s3://ml-models/product-recommender/v2.5.0/", description = "URI to the model artifact.", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("artifactUri")
  public URI getArtifactUri() {
    return artifactUri;
  }

  public void setArtifactUri(URI artifactUri) {
    this.artifactUri = artifactUri;
  }

  public CreateVersionRequest artifactSizeBytes(Long artifactSizeBytes) {
    this.artifactSizeBytes = artifactSizeBytes;
    return this;
  }

  /**
   * Artifact size in bytes.
   * minimum: 0
   * @return artifactSizeBytes
  */
  @Min(0L)   @Schema(name = "artifactSizeBytes", example = "524288000", description = "Artifact size in bytes.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("artifactSizeBytes")
  public Long getArtifactSizeBytes() {
    return artifactSizeBytes;
  }

  public void setArtifactSizeBytes(Long artifactSizeBytes) {
    this.artifactSizeBytes = artifactSizeBytes;
  }

  public CreateVersionRequest trainingMetrics(Map<String, Object> trainingMetrics) {
    this.trainingMetrics = trainingMetrics;
    return this;
  }

  public CreateVersionRequest putTrainingMetricsItem(String key, Object trainingMetricsItem) {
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
    @Schema(name = "trainingMetrics", example = "{\"accuracy\":0.92,\"precision\":0.88}", description = "Metrics from the training run.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("trainingMetrics")
  public Map<String, Object> getTrainingMetrics() {
    return trainingMetrics;
  }

  public void setTrainingMetrics(Map<String, Object> trainingMetrics) {
    this.trainingMetrics = trainingMetrics;
  }

  public CreateVersionRequest trainingDataVersion(String trainingDataVersion) {
    this.trainingDataVersion = trainingDataVersion;
    return this;
  }

  /**
   * Training dataset version.
   * @return trainingDataVersion
  */
    @Schema(name = "trainingDataVersion", example = "training-data-2026-11", description = "Training dataset version.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("trainingDataVersion")
  public String getTrainingDataVersion() {
    return trainingDataVersion;
  }

  public void setTrainingDataVersion(String trainingDataVersion) {
    this.trainingDataVersion = trainingDataVersion;
  }

  public CreateVersionRequest gitCommitSha(String gitCommitSha) {
    this.gitCommitSha = gitCommitSha;
    return this;
  }

  /**
   * Git commit SHA of the training code.
   * @return gitCommitSha
  */
    @Schema(name = "gitCommitSha", example = "a1b2c3d4e5f6", description = "Git commit SHA of the training code.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("gitCommitSha")
  public String getGitCommitSha() {
    return gitCommitSha;
  }

  public void setGitCommitSha(String gitCommitSha) {
    this.gitCommitSha = gitCommitSha;
  }
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreateVersionRequest createVersionRequest = (CreateVersionRequest) o;
    return Objects.equals(this.versionTag, createVersionRequest.versionTag) &&
        Objects.equals(this.artifactUri, createVersionRequest.artifactUri) &&
        Objects.equals(this.artifactSizeBytes, createVersionRequest.artifactSizeBytes) &&
        Objects.equals(this.trainingMetrics, createVersionRequest.trainingMetrics) &&
        Objects.equals(this.trainingDataVersion, createVersionRequest.trainingDataVersion) &&
        Objects.equals(this.gitCommitSha, createVersionRequest.gitCommitSha);
  }

  @Override
  public int hashCode() {
    return Objects.hash(versionTag, artifactUri, artifactSizeBytes, trainingMetrics, trainingDataVersion, gitCommitSha);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateVersionRequest {\n");
    sb.append("    versionTag: ").append(toIndentedString(versionTag)).append("\n");
    sb.append("    artifactUri: ").append(toIndentedString(artifactUri)).append("\n");
    sb.append("    artifactSizeBytes: ").append(toIndentedString(artifactSizeBytes)).append("\n");
    sb.append("    trainingMetrics: ").append(toIndentedString(trainingMetrics)).append("\n");
    sb.append("    trainingDataVersion: ").append(toIndentedString(trainingDataVersion)).append("\n");
    sb.append("    gitCommitSha: ").append(toIndentedString(gitCommitSha)).append("\n");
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


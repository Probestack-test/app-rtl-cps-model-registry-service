package com.probestack.forgestudio.design.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * OAuth 2.0 error response per RFC 6749 §5.2.
 */
@Schema(name = "OAuthError", description = "OAuth 2.0 error response per RFC 6749 §5.2.")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-03T14:51:44.729919776Z[GMT]")public class OAuthError {

  /**
   * Gets or Sets error
   */
  public enum ErrorEnum {
    INVALID_TOKEN("invalid_token"),
    
    INSUFFICIENT_SCOPE("insufficient_scope"),
    
    INVALID_REQUEST("invalid_request"),
    
    ACCESS_DENIED("access_denied");

    private String value;

    ErrorEnum(String value) {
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
    public static ErrorEnum fromValue(String value) {
      for (ErrorEnum b : ErrorEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }
  private ErrorEnum error;

  private String errorDescription;

  private String scope;

  public OAuthError() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public OAuthError(ErrorEnum error) {
    this.error = error;
  }

  public OAuthError error(ErrorEnum error) {
    this.error = error;
    return this;
  }

  /**
   * Get error
   * @return error
  */
  @NotNull   @Schema(name = "error", example = "insufficient_scope", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("error")
  public ErrorEnum getError() {
    return error;
  }

  public void setError(ErrorEnum error) {
    this.error = error;
  }

  public OAuthError errorDescription(String errorDescription) {
    this.errorDescription = errorDescription;
    return this;
  }

  /**
   * Get errorDescription
   * @return errorDescription
  */
    @Schema(name = "error_description", example = "This endpoint requires the 'models.promote' scope.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("error_description")
  public String getErrorDescription() {
    return errorDescription;
  }

  public void setErrorDescription(String errorDescription) {
    this.errorDescription = errorDescription;
  }

  public OAuthError scope(String scope) {
    this.scope = scope;
    return this;
  }

  /**
   * Present when error = insufficient_scope.
   * @return scope
  */
    @Schema(name = "scope", example = "models.promote", description = "Present when error = insufficient_scope.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("scope")
  public String getScope() {
    return scope;
  }

  public void setScope(String scope) {
    this.scope = scope;
  }
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OAuthError oauthError = (OAuthError) o;
    return Objects.equals(this.error, oauthError.error) &&
        Objects.equals(this.errorDescription, oauthError.errorDescription) &&
        Objects.equals(this.scope, oauthError.scope);
  }

  @Override
  public int hashCode() {
    return Objects.hash(error, errorDescription, scope);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OAuthError {\n");
    sb.append("    error: ").append(toIndentedString(error)).append("\n");
    sb.append("    errorDescription: ").append(toIndentedString(errorDescription)).append("\n");
    sb.append("    scope: ").append(toIndentedString(scope)).append("\n");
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


/*
 * PostnlEcommerceLib
 *
 * This file was automatically generated for PostNL by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package nl.postnl.api.models;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonSetter;

/**
 * This is a model class for LabellingError type.
 */
public class LabellingError {
    private String error;
    private String code;
    private String description;

    /**
     * Default constructor.
     */
    public LabellingError() {
    }

    /**
     * Initialization constructor.
     * @param  error  String value for error.
     * @param  code  String value for code.
     * @param  description  String value for description.
     */
    public LabellingError(
            String error,
            String code,
            String description) {
        this.error = error;
        this.code = code;
        this.description = description;
    }

    /**
     * Getter for Error.
     * The error reason
     * @return Returns the String
     */
    @JsonGetter("Error")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getError() {
        return error;
    }

    /**
     * Setter for Error.
     * The error reason
     * @param error Value for String
     */
    @JsonSetter("Error")
    public void setError(String error) {
        this.error = error;
    }

    /**
     * Getter for Code.
     * The error code
     * @return Returns the String
     */
    @JsonGetter("Code")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCode() {
        return code;
    }

    /**
     * Setter for Code.
     * The error code
     * @param code Value for String
     */
    @JsonSetter("Code")
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Getter for Description.
     * The description of the error
     * @return Returns the String
     */
    @JsonGetter("Description")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getDescription() {
        return description;
    }

    /**
     * Setter for Description.
     * The description of the error
     * @param description Value for String
     */
    @JsonSetter("Description")
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Converts this LabellingError into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "LabellingError [" + "error=" + error + ", code=" + code + ", description="
                + description + "]";
    }

    /**
     * Builds a new {@link LabellingError.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link LabellingError.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .error(getError())
                .code(getCode())
                .description(getDescription());
        return builder;
    }

    /**
     * Class to build instances of {@link LabellingError}.
     */
    public static class Builder {
        private String error;
        private String code;
        private String description;



        /**
         * Setter for error.
         * @param  error  String value for error.
         * @return Builder
         */
        public Builder error(String error) {
            this.error = error;
            return this;
        }

        /**
         * Setter for code.
         * @param  code  String value for code.
         * @return Builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * Setter for description.
         * @param  description  String value for description.
         * @return Builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * Builds a new {@link LabellingError} object using the set fields.
         * @return {@link LabellingError}
         */
        public LabellingError build() {
            return new LabellingError(error, code, description);
        }
    }
}

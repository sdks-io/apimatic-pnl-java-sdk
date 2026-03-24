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
 * This is a model class for Sustainability type.
 */
public class Sustainability {
    private CodeEnum code;
    private String description;

    /**
     * Default constructor.
     */
    public Sustainability() {
    }

    /**
     * Initialization constructor.
     * @param  code  CodeEnum value for code.
     * @param  description  String value for description.
     */
    public Sustainability(
            CodeEnum code,
            String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * Getter for Code.
     * Sustainability score code
     * @return Returns the CodeEnum
     */
    @JsonGetter("Code")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public CodeEnum getCode() {
        return code;
    }

    /**
     * Setter for Code.
     * Sustainability score code
     * @param code Value for CodeEnum
     */
    @JsonSetter("Code")
    public void setCode(CodeEnum code) {
        this.code = code;
    }

    /**
     * Getter for Description.
     * Sustainability score code description
     * @return Returns the String
     */
    @JsonGetter("Description")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getDescription() {
        return description;
    }

    /**
     * Setter for Description.
     * Sustainability score code description
     * @param description Value for String
     */
    @JsonSetter("Description")
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Converts this Sustainability into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "Sustainability [" + "code=" + code + ", description=" + description + "]";
    }

    /**
     * Builds a new {@link Sustainability.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link Sustainability.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .code(getCode())
                .description(getDescription());
        return builder;
    }

    /**
     * Class to build instances of {@link Sustainability}.
     */
    public static class Builder {
        private CodeEnum code;
        private String description;



        /**
         * Setter for code.
         * @param  code  CodeEnum value for code.
         * @return Builder
         */
        public Builder code(CodeEnum code) {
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
         * Builds a new {@link Sustainability} object using the set fields.
         * @return {@link Sustainability}
         */
        public Sustainability build() {
            return new Sustainability(code, description);
        }
    }
}

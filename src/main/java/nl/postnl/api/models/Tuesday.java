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
 * This is a model class for Tuesday type.
 */
public class Tuesday {
    private String string;

    /**
     * Default constructor.
     */
    public Tuesday() {
    }

    /**
     * Initialization constructor.
     * @param  string  String value for string.
     */
    public Tuesday(
            String string) {
        this.string = string;
    }

    /**
     * Getter for MString.
     * @return Returns the String
     */
    @JsonGetter("string")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getMString() {
        return string;
    }

    /**
     * Setter for MString.
     * @param string Value for String
     */
    @JsonSetter("string")
    public void setMString(String string) {
        this.string = string;
    }

    /**
     * Converts this Tuesday into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "Tuesday [" + "string=" + string + "]";
    }

    /**
     * Builds a new {@link Tuesday.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link Tuesday.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .string(getMString());
        return builder;
    }

    /**
     * Class to build instances of {@link Tuesday}.
     */
    public static class Builder {
        private String string;



        /**
         * Setter for string.
         * @param  string  String value for string.
         * @return Builder
         */
        public Builder string(String string) {
            this.string = string;
            return this;
        }

        /**
         * Builds a new {@link Tuesday} object using the set fields.
         * @return {@link Tuesday}
         */
        public Tuesday build() {
            return new Tuesday(string);
        }
    }
}

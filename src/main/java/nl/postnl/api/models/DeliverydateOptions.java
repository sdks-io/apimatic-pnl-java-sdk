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
 * This is a model class for DeliverydateOptions type.
 */
public class DeliverydateOptions {
    private DeliverydateOptionEnum string;

    /**
     * Default constructor.
     */
    public DeliverydateOptions() {
    }

    /**
     * Initialization constructor.
     * @param  string  DeliverydateOptionEnum value for string.
     */
    public DeliverydateOptions(
            DeliverydateOptionEnum string) {
        this.string = string;
    }

    /**
     * Getter for MString.
     * @return Returns the DeliverydateOptionEnum
     */
    @JsonGetter("string")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public DeliverydateOptionEnum getMString() {
        return string;
    }

    /**
     * Setter for MString.
     * @param string Value for DeliverydateOptionEnum
     */
    @JsonSetter("string")
    public void setMString(DeliverydateOptionEnum string) {
        this.string = string;
    }

    /**
     * Converts this DeliverydateOptions into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "DeliverydateOptions [" + "string=" + string + "]";
    }

    /**
     * Builds a new {@link DeliverydateOptions.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link DeliverydateOptions.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .string(getMString());
        return builder;
    }

    /**
     * Class to build instances of {@link DeliverydateOptions}.
     */
    public static class Builder {
        private DeliverydateOptionEnum string;



        /**
         * Setter for string.
         * @param  string  DeliverydateOptionEnum value for string.
         * @return Builder
         */
        public Builder string(DeliverydateOptionEnum string) {
            this.string = string;
            return this;
        }

        /**
         * Builds a new {@link DeliverydateOptions} object using the set fields.
         * @return {@link DeliverydateOptions}
         */
        public DeliverydateOptions build() {
            return new DeliverydateOptions(string);
        }
    }
}

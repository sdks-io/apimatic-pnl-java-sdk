/*
 * PostnlEcommerceLib
 *
 * This file was automatically generated for PostNL by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package nl.postnl.api.models;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonSetter;
import java.util.List;

/**
 * This is a model class for DeliveryOptions type.
 */
public class DeliveryOptions {
    private List<String> string;

    /**
     * Default constructor.
     */
    public DeliveryOptions() {
    }

    /**
     * Initialization constructor.
     * @param  string  List of String value for string.
     */
    public DeliveryOptions(
            List<String> string) {
        this.string = string;
    }

    /**
     * Getter for MString.
     * @return Returns the List of String
     */
    @JsonGetter("string")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<String> getMString() {
        return string;
    }

    /**
     * Setter for MString.
     * @param string Value for List of String
     */
    @JsonSetter("string")
    public void setMString(List<String> string) {
        this.string = string;
    }

    /**
     * Converts this DeliveryOptions into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "DeliveryOptions [" + "string=" + string + "]";
    }

    /**
     * Builds a new {@link DeliveryOptions.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link DeliveryOptions.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .string(getMString());
        return builder;
    }

    /**
     * Class to build instances of {@link DeliveryOptions}.
     */
    public static class Builder {
        private List<String> string;



        /**
         * Setter for string.
         * @param  string  List of String value for string.
         * @return Builder
         */
        public Builder string(List<String> string) {
            this.string = string;
            return this;
        }

        /**
         * Builds a new {@link DeliveryOptions} object using the set fields.
         * @return {@link DeliveryOptions}
         */
        public DeliveryOptions build() {
            return new DeliveryOptions(string);
        }
    }
}

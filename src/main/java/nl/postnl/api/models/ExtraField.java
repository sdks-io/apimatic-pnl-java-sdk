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
 * This is a model class for ExtraField type.
 */
public class ExtraField {
    private String key;
    private String value;

    /**
     * Default constructor.
     */
    public ExtraField() {
    }

    /**
     * Initialization constructor.
     * @param  key  String value for key.
     * @param  value  String value for value.
     */
    public ExtraField(
            String key,
            String value) {
        this.key = key;
        this.value = value;
    }

    /**
     * Getter for Key.
     * @return Returns the String
     */
    @JsonGetter("Key")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getKey() {
        return key;
    }

    /**
     * Setter for Key.
     * @param key Value for String
     */
    @JsonSetter("Key")
    public void setKey(String key) {
        this.key = key;
    }

    /**
     * Getter for Value.
     * @return Returns the String
     */
    @JsonGetter("Value")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getValue() {
        return value;
    }

    /**
     * Setter for Value.
     * @param value Value for String
     */
    @JsonSetter("Value")
    public void setValue(String value) {
        this.value = value;
    }

    /**
     * Converts this ExtraField into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "ExtraField [" + "key=" + key + ", value=" + value + "]";
    }

    /**
     * Builds a new {@link ExtraField.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link ExtraField.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .key(getKey())
                .value(getValue());
        return builder;
    }

    /**
     * Class to build instances of {@link ExtraField}.
     */
    public static class Builder {
        private String key;
        private String value;



        /**
         * Setter for key.
         * @param  key  String value for key.
         * @return Builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * Setter for value.
         * @param  value  String value for value.
         * @return Builder
         */
        public Builder value(String value) {
            this.value = value;
            return this;
        }

        /**
         * Builds a new {@link ExtraField} object using the set fields.
         * @return {@link ExtraField}
         */
        public ExtraField build() {
            return new ExtraField(key, value);
        }
    }
}

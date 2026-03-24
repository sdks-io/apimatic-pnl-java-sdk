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
 * This is a model class for Options type.
 */
public class Options {
    private TimeframeOptionsEnum string;

    /**
     * Default constructor.
     */
    public Options() {
    }

    /**
     * Initialization constructor.
     * @param  string  TimeframeOptionsEnum value for string.
     */
    public Options(
            TimeframeOptionsEnum string) {
        this.string = string;
    }

    /**
     * Getter for MString.
     * @return Returns the TimeframeOptionsEnum
     */
    @JsonGetter("string")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public TimeframeOptionsEnum getMString() {
        return string;
    }

    /**
     * Setter for MString.
     * @param string Value for TimeframeOptionsEnum
     */
    @JsonSetter("string")
    public void setMString(TimeframeOptionsEnum string) {
        this.string = string;
    }

    /**
     * Converts this Options into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "Options [" + "string=" + string + "]";
    }

    /**
     * Builds a new {@link Options.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link Options.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .string(getMString());
        return builder;
    }

    /**
     * Class to build instances of {@link Options}.
     */
    public static class Builder {
        private TimeframeOptionsEnum string;



        /**
         * Setter for string.
         * @param  string  TimeframeOptionsEnum value for string.
         * @return Builder
         */
        public Builder string(TimeframeOptionsEnum string) {
            this.string = string;
            return this;
        }

        /**
         * Builds a new {@link Options} object using the set fields.
         * @return {@link Options}
         */
        public Options build() {
            return new Options(string);
        }
    }
}

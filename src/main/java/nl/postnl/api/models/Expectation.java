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
 * This is a model class for Expectation type.
 */
public class Expectation {
    private String eTAFrom;
    private String eTATo;

    /**
     * Default constructor.
     */
    public Expectation() {
    }

    /**
     * Initialization constructor.
     * @param  eTAFrom  String value for eTAFrom.
     * @param  eTATo  String value for eTATo.
     */
    public Expectation(
            String eTAFrom,
            String eTATo) {
        this.eTAFrom = eTAFrom;
        this.eTATo = eTATo;
    }

    /**
     * Getter for ETAFrom.
     * The start of the timeframe
     * @return Returns the String
     */
    @JsonGetter("ETAFrom")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getETAFrom() {
        return eTAFrom;
    }

    /**
     * Setter for ETAFrom.
     * The start of the timeframe
     * @param eTAFrom Value for String
     */
    @JsonSetter("ETAFrom")
    public void setETAFrom(String eTAFrom) {
        this.eTAFrom = eTAFrom;
    }

    /**
     * Getter for ETATo.
     * The end of the timeframe
     * @return Returns the String
     */
    @JsonGetter("ETATo")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getETATo() {
        return eTATo;
    }

    /**
     * Setter for ETATo.
     * The end of the timeframe
     * @param eTATo Value for String
     */
    @JsonSetter("ETATo")
    public void setETATo(String eTATo) {
        this.eTATo = eTATo;
    }

    /**
     * Converts this Expectation into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "Expectation [" + "eTAFrom=" + eTAFrom + ", eTATo=" + eTATo + "]";
    }

    /**
     * Builds a new {@link Expectation.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link Expectation.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .eTAFrom(getETAFrom())
                .eTATo(getETATo());
        return builder;
    }

    /**
     * Class to build instances of {@link Expectation}.
     */
    public static class Builder {
        private String eTAFrom;
        private String eTATo;



        /**
         * Setter for eTAFrom.
         * @param  eTAFrom  String value for eTAFrom.
         * @return Builder
         */
        public Builder eTAFrom(String eTAFrom) {
            this.eTAFrom = eTAFrom;
            return this;
        }

        /**
         * Setter for eTATo.
         * @param  eTATo  String value for eTATo.
         * @return Builder
         */
        public Builder eTATo(String eTATo) {
            this.eTATo = eTATo;
            return this;
        }

        /**
         * Builds a new {@link Expectation} object using the set fields.
         * @return {@link Expectation}
         */
        public Expectation build() {
            return new Expectation(eTAFrom, eTATo);
        }
    }
}

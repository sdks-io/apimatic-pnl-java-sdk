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
 * This is a model class for GetLocationsResultSingle type.
 */
public class GetLocationsResultSingle {
    private Location responseLocation;

    /**
     * Default constructor.
     */
    public GetLocationsResultSingle() {
    }

    /**
     * Initialization constructor.
     * @param  responseLocation  Location value for responseLocation.
     */
    public GetLocationsResultSingle(
            Location responseLocation) {
        this.responseLocation = responseLocation;
    }

    /**
     * Getter for ResponseLocation.
     * @return Returns the Location
     */
    @JsonGetter("ResponseLocation")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Location getResponseLocation() {
        return responseLocation;
    }

    /**
     * Setter for ResponseLocation.
     * @param responseLocation Value for Location
     */
    @JsonSetter("ResponseLocation")
    public void setResponseLocation(Location responseLocation) {
        this.responseLocation = responseLocation;
    }

    /**
     * Converts this GetLocationsResultSingle into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "GetLocationsResultSingle [" + "responseLocation=" + responseLocation + "]";
    }

    /**
     * Builds a new {@link GetLocationsResultSingle.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link GetLocationsResultSingle.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .responseLocation(getResponseLocation());
        return builder;
    }

    /**
     * Class to build instances of {@link GetLocationsResultSingle}.
     */
    public static class Builder {
        private Location responseLocation;



        /**
         * Setter for responseLocation.
         * @param  responseLocation  Location value for responseLocation.
         * @return Builder
         */
        public Builder responseLocation(Location responseLocation) {
            this.responseLocation = responseLocation;
            return this;
        }

        /**
         * Builds a new {@link GetLocationsResultSingle} object using the set fields.
         * @return {@link GetLocationsResultSingle}
         */
        public GetLocationsResultSingle build() {
            return new GetLocationsResultSingle(responseLocation);
        }
    }
}

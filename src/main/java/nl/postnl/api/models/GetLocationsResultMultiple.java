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
 * This is a model class for GetLocationsResultMultiple type.
 */
public class GetLocationsResultMultiple {
    private List<Location> responseLocation;

    /**
     * Default constructor.
     */
    public GetLocationsResultMultiple() {
    }

    /**
     * Initialization constructor.
     * @param  responseLocation  List of Location value for responseLocation.
     */
    public GetLocationsResultMultiple(
            List<Location> responseLocation) {
        this.responseLocation = responseLocation;
    }

    /**
     * Getter for ResponseLocation.
     * @return Returns the List of Location
     */
    @JsonGetter("ResponseLocation")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<Location> getResponseLocation() {
        return responseLocation;
    }

    /**
     * Setter for ResponseLocation.
     * @param responseLocation Value for List of Location
     */
    @JsonSetter("ResponseLocation")
    public void setResponseLocation(List<Location> responseLocation) {
        this.responseLocation = responseLocation;
    }

    /**
     * Converts this GetLocationsResultMultiple into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "GetLocationsResultMultiple [" + "responseLocation=" + responseLocation + "]";
    }

    /**
     * Builds a new {@link GetLocationsResultMultiple.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link GetLocationsResultMultiple.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .responseLocation(getResponseLocation());
        return builder;
    }

    /**
     * Class to build instances of {@link GetLocationsResultMultiple}.
     */
    public static class Builder {
        private List<Location> responseLocation;



        /**
         * Setter for responseLocation.
         * @param  responseLocation  List of Location value for responseLocation.
         * @return Builder
         */
        public Builder responseLocation(List<Location> responseLocation) {
            this.responseLocation = responseLocation;
            return this;
        }

        /**
         * Builds a new {@link GetLocationsResultMultiple} object using the set fields.
         * @return {@link GetLocationsResultMultiple}
         */
        public GetLocationsResultMultiple build() {
            return new GetLocationsResultMultiple(responseLocation);
        }
    }
}

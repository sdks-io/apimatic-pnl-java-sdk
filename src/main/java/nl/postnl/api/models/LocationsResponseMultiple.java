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
 * This is a model class for LocationsResponseMultiple type.
 */
public class LocationsResponseMultiple {
    private GetLocationsResultMultiple getLocationsResult;

    /**
     * Default constructor.
     */
    public LocationsResponseMultiple() {
    }

    /**
     * Initialization constructor.
     * @param  getLocationsResult  GetLocationsResultMultiple value for getLocationsResult.
     */
    public LocationsResponseMultiple(
            GetLocationsResultMultiple getLocationsResult) {
        this.getLocationsResult = getLocationsResult;
    }

    /**
     * Getter for GetLocationsResult.
     * @return Returns the GetLocationsResultMultiple
     */
    @JsonGetter("GetLocationsResult")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public GetLocationsResultMultiple getGetLocationsResult() {
        return getLocationsResult;
    }

    /**
     * Setter for GetLocationsResult.
     * @param getLocationsResult Value for GetLocationsResultMultiple
     */
    @JsonSetter("GetLocationsResult")
    public void setGetLocationsResult(GetLocationsResultMultiple getLocationsResult) {
        this.getLocationsResult = getLocationsResult;
    }

    /**
     * Converts this LocationsResponseMultiple into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "LocationsResponseMultiple [" + "getLocationsResult=" + getLocationsResult + "]";
    }

    /**
     * Builds a new {@link LocationsResponseMultiple.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link LocationsResponseMultiple.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .getLocationsResult(getGetLocationsResult());
        return builder;
    }

    /**
     * Class to build instances of {@link LocationsResponseMultiple}.
     */
    public static class Builder {
        private GetLocationsResultMultiple getLocationsResult;



        /**
         * Setter for getLocationsResult.
         * @param  getLocationsResult  GetLocationsResultMultiple value for getLocationsResult.
         * @return Builder
         */
        public Builder getLocationsResult(GetLocationsResultMultiple getLocationsResult) {
            this.getLocationsResult = getLocationsResult;
            return this;
        }

        /**
         * Builds a new {@link LocationsResponseMultiple} object using the set fields.
         * @return {@link LocationsResponseMultiple}
         */
        public LocationsResponseMultiple build() {
            return new LocationsResponseMultiple(getLocationsResult);
        }
    }
}

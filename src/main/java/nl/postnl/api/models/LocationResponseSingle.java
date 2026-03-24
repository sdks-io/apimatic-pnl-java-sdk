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
 * This is a model class for LocationResponseSingle type.
 */
public class LocationResponseSingle {
    private GetLocationsResultSingle getLocationsResult;

    /**
     * Default constructor.
     */
    public LocationResponseSingle() {
    }

    /**
     * Initialization constructor.
     * @param  getLocationsResult  GetLocationsResultSingle value for getLocationsResult.
     */
    public LocationResponseSingle(
            GetLocationsResultSingle getLocationsResult) {
        this.getLocationsResult = getLocationsResult;
    }

    /**
     * Getter for GetLocationsResult.
     * @return Returns the GetLocationsResultSingle
     */
    @JsonGetter("GetLocationsResult")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public GetLocationsResultSingle getGetLocationsResult() {
        return getLocationsResult;
    }

    /**
     * Setter for GetLocationsResult.
     * @param getLocationsResult Value for GetLocationsResultSingle
     */
    @JsonSetter("GetLocationsResult")
    public void setGetLocationsResult(GetLocationsResultSingle getLocationsResult) {
        this.getLocationsResult = getLocationsResult;
    }

    /**
     * Converts this LocationResponseSingle into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "LocationResponseSingle [" + "getLocationsResult=" + getLocationsResult + "]";
    }

    /**
     * Builds a new {@link LocationResponseSingle.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link LocationResponseSingle.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .getLocationsResult(getGetLocationsResult());
        return builder;
    }

    /**
     * Class to build instances of {@link LocationResponseSingle}.
     */
    public static class Builder {
        private GetLocationsResultSingle getLocationsResult;



        /**
         * Setter for getLocationsResult.
         * @param  getLocationsResult  GetLocationsResultSingle value for getLocationsResult.
         * @return Builder
         */
        public Builder getLocationsResult(GetLocationsResultSingle getLocationsResult) {
            this.getLocationsResult = getLocationsResult;
            return this;
        }

        /**
         * Builds a new {@link LocationResponseSingle} object using the set fields.
         * @return {@link LocationResponseSingle}
         */
        public LocationResponseSingle build() {
            return new LocationResponseSingle(getLocationsResult);
        }
    }
}

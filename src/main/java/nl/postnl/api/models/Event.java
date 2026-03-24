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
 * This is a model class for Event type.
 */
public class Event {
    private String code;
    private String description;
    private String destinationLocationCode;
    private String locationCode;
    private String routeCode;
    private String routeNumber;
    private String timeStamp;

    /**
     * Default constructor.
     */
    public Event() {
    }

    /**
     * Initialization constructor.
     * @param  code  String value for code.
     * @param  description  String value for description.
     * @param  destinationLocationCode  String value for destinationLocationCode.
     * @param  locationCode  String value for locationCode.
     * @param  routeCode  String value for routeCode.
     * @param  routeNumber  String value for routeNumber.
     * @param  timeStamp  String value for timeStamp.
     */
    public Event(
            String code,
            String description,
            String destinationLocationCode,
            String locationCode,
            String routeCode,
            String routeNumber,
            String timeStamp) {
        this.code = code;
        this.description = description;
        this.destinationLocationCode = destinationLocationCode;
        this.locationCode = locationCode;
        this.routeCode = routeCode;
        this.routeNumber = routeNumber;
        this.timeStamp = timeStamp;
    }

    /**
     * Getter for Code.
     * The event code
     * @return Returns the String
     */
    @JsonGetter("Code")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCode() {
        return code;
    }

    /**
     * Setter for Code.
     * The event code
     * @param code Value for String
     */
    @JsonSetter("Code")
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Getter for Description.
     * The event description
     * @return Returns the String
     */
    @JsonGetter("Description")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getDescription() {
        return description;
    }

    /**
     * Setter for Description.
     * The event description
     * @param description Value for String
     */
    @JsonSetter("Description")
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Getter for DestinationLocationCode.
     * Location code of the destination
     * @return Returns the String
     */
    @JsonGetter("DestinationLocationCode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getDestinationLocationCode() {
        return destinationLocationCode;
    }

    /**
     * Setter for DestinationLocationCode.
     * Location code of the destination
     * @param destinationLocationCode Value for String
     */
    @JsonSetter("DestinationLocationCode")
    public void setDestinationLocationCode(String destinationLocationCode) {
        this.destinationLocationCode = destinationLocationCode;
    }

    /**
     * Getter for LocationCode.
     * The current location code
     * @return Returns the String
     */
    @JsonGetter("LocationCode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getLocationCode() {
        return locationCode;
    }

    /**
     * Setter for LocationCode.
     * The current location code
     * @param locationCode Value for String
     */
    @JsonSetter("LocationCode")
    public void setLocationCode(String locationCode) {
        this.locationCode = locationCode;
    }

    /**
     * Getter for RouteCode.
     * The route code
     * @return Returns the String
     */
    @JsonGetter("RouteCode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getRouteCode() {
        return routeCode;
    }

    /**
     * Setter for RouteCode.
     * The route code
     * @param routeCode Value for String
     */
    @JsonSetter("RouteCode")
    public void setRouteCode(String routeCode) {
        this.routeCode = routeCode;
    }

    /**
     * Getter for RouteNumber.
     * The route number
     * @return Returns the String
     */
    @JsonGetter("RouteNumber")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getRouteNumber() {
        return routeNumber;
    }

    /**
     * Setter for RouteNumber.
     * The route number
     * @param routeNumber Value for String
     */
    @JsonSetter("RouteNumber")
    public void setRouteNumber(String routeNumber) {
        this.routeNumber = routeNumber;
    }

    /**
     * Getter for TimeStamp.
     * Timestamp of the event
     * @return Returns the String
     */
    @JsonGetter("TimeStamp")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getTimeStamp() {
        return timeStamp;
    }

    /**
     * Setter for TimeStamp.
     * Timestamp of the event
     * @param timeStamp Value for String
     */
    @JsonSetter("TimeStamp")
    public void setTimeStamp(String timeStamp) {
        this.timeStamp = timeStamp;
    }

    /**
     * Converts this Event into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "Event [" + "code=" + code + ", description=" + description
                + ", destinationLocationCode=" + destinationLocationCode + ", locationCode="
                + locationCode + ", routeCode=" + routeCode + ", routeNumber=" + routeNumber
                + ", timeStamp=" + timeStamp + "]";
    }

    /**
     * Builds a new {@link Event.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link Event.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .code(getCode())
                .description(getDescription())
                .destinationLocationCode(getDestinationLocationCode())
                .locationCode(getLocationCode())
                .routeCode(getRouteCode())
                .routeNumber(getRouteNumber())
                .timeStamp(getTimeStamp());
        return builder;
    }

    /**
     * Class to build instances of {@link Event}.
     */
    public static class Builder {
        private String code;
        private String description;
        private String destinationLocationCode;
        private String locationCode;
        private String routeCode;
        private String routeNumber;
        private String timeStamp;



        /**
         * Setter for code.
         * @param  code  String value for code.
         * @return Builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * Setter for description.
         * @param  description  String value for description.
         * @return Builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * Setter for destinationLocationCode.
         * @param  destinationLocationCode  String value for destinationLocationCode.
         * @return Builder
         */
        public Builder destinationLocationCode(String destinationLocationCode) {
            this.destinationLocationCode = destinationLocationCode;
            return this;
        }

        /**
         * Setter for locationCode.
         * @param  locationCode  String value for locationCode.
         * @return Builder
         */
        public Builder locationCode(String locationCode) {
            this.locationCode = locationCode;
            return this;
        }

        /**
         * Setter for routeCode.
         * @param  routeCode  String value for routeCode.
         * @return Builder
         */
        public Builder routeCode(String routeCode) {
            this.routeCode = routeCode;
            return this;
        }

        /**
         * Setter for routeNumber.
         * @param  routeNumber  String value for routeNumber.
         * @return Builder
         */
        public Builder routeNumber(String routeNumber) {
            this.routeNumber = routeNumber;
            return this;
        }

        /**
         * Setter for timeStamp.
         * @param  timeStamp  String value for timeStamp.
         * @return Builder
         */
        public Builder timeStamp(String timeStamp) {
            this.timeStamp = timeStamp;
            return this;
        }

        /**
         * Builds a new {@link Event} object using the set fields.
         * @return {@link Event}
         */
        public Event build() {
            return new Event(code, description, destinationLocationCode, locationCode, routeCode,
                    routeNumber, timeStamp);
        }
    }
}

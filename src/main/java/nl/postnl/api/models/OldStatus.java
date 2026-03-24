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
 * This is a model class for OldStatus type.
 */
public class OldStatus {
    private String timeStamp;
    private String statusCode;
    private String statusDescription;
    private String phaseCode;
    private String phaseDescription;

    /**
     * Default constructor.
     */
    public OldStatus() {
    }

    /**
     * Initialization constructor.
     * @param  timeStamp  String value for timeStamp.
     * @param  statusCode  String value for statusCode.
     * @param  statusDescription  String value for statusDescription.
     * @param  phaseCode  String value for phaseCode.
     * @param  phaseDescription  String value for phaseDescription.
     */
    public OldStatus(
            String timeStamp,
            String statusCode,
            String statusDescription,
            String phaseCode,
            String phaseDescription) {
        this.timeStamp = timeStamp;
        this.statusCode = statusCode;
        this.statusDescription = statusDescription;
        this.phaseCode = phaseCode;
        this.phaseDescription = phaseDescription;
    }

    /**
     * Getter for TimeStamp.
     * The status timestamp
     * @return Returns the String
     */
    @JsonGetter("TimeStamp")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getTimeStamp() {
        return timeStamp;
    }

    /**
     * Setter for TimeStamp.
     * The status timestamp
     * @param timeStamp Value for String
     */
    @JsonSetter("TimeStamp")
    public void setTimeStamp(String timeStamp) {
        this.timeStamp = timeStamp;
    }

    /**
     * Getter for StatusCode.
     * The status code
     * @return Returns the String
     */
    @JsonGetter("StatusCode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getStatusCode() {
        return statusCode;
    }

    /**
     * Setter for StatusCode.
     * The status code
     * @param statusCode Value for String
     */
    @JsonSetter("StatusCode")
    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    /**
     * Getter for StatusDescription.
     * The status description
     * @return Returns the String
     */
    @JsonGetter("StatusDescription")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getStatusDescription() {
        return statusDescription;
    }

    /**
     * Setter for StatusDescription.
     * The status description
     * @param statusDescription Value for String
     */
    @JsonSetter("StatusDescription")
    public void setStatusDescription(String statusDescription) {
        this.statusDescription = statusDescription;
    }

    /**
     * Getter for PhaseCode.
     * The phase code
     * @return Returns the String
     */
    @JsonGetter("PhaseCode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getPhaseCode() {
        return phaseCode;
    }

    /**
     * Setter for PhaseCode.
     * The phase code
     * @param phaseCode Value for String
     */
    @JsonSetter("PhaseCode")
    public void setPhaseCode(String phaseCode) {
        this.phaseCode = phaseCode;
    }

    /**
     * Getter for PhaseDescription.
     * The phase description
     * @return Returns the String
     */
    @JsonGetter("PhaseDescription")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getPhaseDescription() {
        return phaseDescription;
    }

    /**
     * Setter for PhaseDescription.
     * The phase description
     * @param phaseDescription Value for String
     */
    @JsonSetter("PhaseDescription")
    public void setPhaseDescription(String phaseDescription) {
        this.phaseDescription = phaseDescription;
    }

    /**
     * Converts this OldStatus into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "OldStatus [" + "timeStamp=" + timeStamp + ", statusCode=" + statusCode
                + ", statusDescription=" + statusDescription + ", phaseCode=" + phaseCode
                + ", phaseDescription=" + phaseDescription + "]";
    }

    /**
     * Builds a new {@link OldStatus.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link OldStatus.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .timeStamp(getTimeStamp())
                .statusCode(getStatusCode())
                .statusDescription(getStatusDescription())
                .phaseCode(getPhaseCode())
                .phaseDescription(getPhaseDescription());
        return builder;
    }

    /**
     * Class to build instances of {@link OldStatus}.
     */
    public static class Builder {
        private String timeStamp;
        private String statusCode;
        private String statusDescription;
        private String phaseCode;
        private String phaseDescription;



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
         * Setter for statusCode.
         * @param  statusCode  String value for statusCode.
         * @return Builder
         */
        public Builder statusCode(String statusCode) {
            this.statusCode = statusCode;
            return this;
        }

        /**
         * Setter for statusDescription.
         * @param  statusDescription  String value for statusDescription.
         * @return Builder
         */
        public Builder statusDescription(String statusDescription) {
            this.statusDescription = statusDescription;
            return this;
        }

        /**
         * Setter for phaseCode.
         * @param  phaseCode  String value for phaseCode.
         * @return Builder
         */
        public Builder phaseCode(String phaseCode) {
            this.phaseCode = phaseCode;
            return this;
        }

        /**
         * Setter for phaseDescription.
         * @param  phaseDescription  String value for phaseDescription.
         * @return Builder
         */
        public Builder phaseDescription(String phaseDescription) {
            this.phaseDescription = phaseDescription;
            return this;
        }

        /**
         * Builds a new {@link OldStatus} object using the set fields.
         * @return {@link OldStatus}
         */
        public OldStatus build() {
            return new OldStatus(timeStamp, statusCode, statusDescription, phaseCode,
                    phaseDescription);
        }
    }
}

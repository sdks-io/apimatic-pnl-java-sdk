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
 * This is a model class for ShippingstatusResponse type.
 */
public class ShippingstatusResponse {
    private CompleteStatus completeStatus;
    private CurrentStatus currentStatus;
    private List<ShippingstatusWarning> warnings;

    /**
     * Default constructor.
     */
    public ShippingstatusResponse() {
    }

    /**
     * Initialization constructor.
     * @param  completeStatus  CompleteStatus value for completeStatus.
     * @param  currentStatus  CurrentStatus value for currentStatus.
     * @param  warnings  List of ShippingstatusWarning value for warnings.
     */
    public ShippingstatusResponse(
            CompleteStatus completeStatus,
            CurrentStatus currentStatus,
            List<ShippingstatusWarning> warnings) {
        this.completeStatus = completeStatus;
        this.currentStatus = currentStatus;
        this.warnings = warnings;
    }

    /**
     * Getter for CompleteStatus.
     * The current status and old statuses of the shipment
     * @return Returns the CompleteStatus
     */
    @JsonGetter("CompleteStatus")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public CompleteStatus getCompleteStatus() {
        return completeStatus;
    }

    /**
     * Setter for CompleteStatus.
     * The current status and old statuses of the shipment
     * @param completeStatus Value for CompleteStatus
     */
    @JsonSetter("CompleteStatus")
    public void setCompleteStatus(CompleteStatus completeStatus) {
        this.completeStatus = completeStatus;
    }

    /**
     * Getter for CurrentStatus.
     * The current status and old statuses of the shipment
     * @return Returns the CurrentStatus
     */
    @JsonGetter("CurrentStatus")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public CurrentStatus getCurrentStatus() {
        return currentStatus;
    }

    /**
     * Setter for CurrentStatus.
     * The current status and old statuses of the shipment
     * @param currentStatus Value for CurrentStatus
     */
    @JsonSetter("CurrentStatus")
    public void setCurrentStatus(CurrentStatus currentStatus) {
        this.currentStatus = currentStatus;
    }

    /**
     * Getter for Warnings.
     * Possible warnings (see [Error
     * Codes](https://developer.postnl.nl/docs/#/http/reference-data/error-codes) for possible
     * values)
     * @return Returns the List of ShippingstatusWarning
     */
    @JsonGetter("Warnings")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<ShippingstatusWarning> getWarnings() {
        return warnings;
    }

    /**
     * Setter for Warnings.
     * Possible warnings (see [Error
     * Codes](https://developer.postnl.nl/docs/#/http/reference-data/error-codes) for possible
     * values)
     * @param warnings Value for List of ShippingstatusWarning
     */
    @JsonSetter("Warnings")
    public void setWarnings(List<ShippingstatusWarning> warnings) {
        this.warnings = warnings;
    }

    /**
     * Converts this ShippingstatusResponse into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "ShippingstatusResponse [" + "completeStatus=" + completeStatus + ", currentStatus="
                + currentStatus + ", warnings=" + warnings + "]";
    }

    /**
     * Builds a new {@link ShippingstatusResponse.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link ShippingstatusResponse.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .completeStatus(getCompleteStatus())
                .currentStatus(getCurrentStatus())
                .warnings(getWarnings());
        return builder;
    }

    /**
     * Class to build instances of {@link ShippingstatusResponse}.
     */
    public static class Builder {
        private CompleteStatus completeStatus;
        private CurrentStatus currentStatus;
        private List<ShippingstatusWarning> warnings;



        /**
         * Setter for completeStatus.
         * @param  completeStatus  CompleteStatus value for completeStatus.
         * @return Builder
         */
        public Builder completeStatus(CompleteStatus completeStatus) {
            this.completeStatus = completeStatus;
            return this;
        }

        /**
         * Setter for currentStatus.
         * @param  currentStatus  CurrentStatus value for currentStatus.
         * @return Builder
         */
        public Builder currentStatus(CurrentStatus currentStatus) {
            this.currentStatus = currentStatus;
            return this;
        }

        /**
         * Setter for warnings.
         * @param  warnings  List of ShippingstatusWarning value for warnings.
         * @return Builder
         */
        public Builder warnings(List<ShippingstatusWarning> warnings) {
            this.warnings = warnings;
            return this;
        }

        /**
         * Builds a new {@link ShippingstatusResponse} object using the set fields.
         * @return {@link ShippingstatusResponse}
         */
        public ShippingstatusResponse build() {
            return new ShippingstatusResponse(completeStatus, currentStatus, warnings);
        }
    }
}

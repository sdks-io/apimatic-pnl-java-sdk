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
 * This is a model class for CompleteStatus type.
 */
public class CompleteStatus {
    private CompleteStatusShipment shipment;

    /**
     * Default constructor.
     */
    public CompleteStatus() {
    }

    /**
     * Initialization constructor.
     * @param  shipment  CompleteStatusShipment value for shipment.
     */
    public CompleteStatus(
            CompleteStatusShipment shipment) {
        this.shipment = shipment;
    }

    /**
     * Getter for Shipment.
     * @return Returns the CompleteStatusShipment
     */
    @JsonGetter("Shipment")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public CompleteStatusShipment getShipment() {
        return shipment;
    }

    /**
     * Setter for Shipment.
     * @param shipment Value for CompleteStatusShipment
     */
    @JsonSetter("Shipment")
    public void setShipment(CompleteStatusShipment shipment) {
        this.shipment = shipment;
    }

    /**
     * Converts this CompleteStatus into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "CompleteStatus [" + "shipment=" + shipment + "]";
    }

    /**
     * Builds a new {@link CompleteStatus.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link CompleteStatus.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .shipment(getShipment());
        return builder;
    }

    /**
     * Class to build instances of {@link CompleteStatus}.
     */
    public static class Builder {
        private CompleteStatusShipment shipment;



        /**
         * Setter for shipment.
         * @param  shipment  CompleteStatusShipment value for shipment.
         * @return Builder
         */
        public Builder shipment(CompleteStatusShipment shipment) {
            this.shipment = shipment;
            return this;
        }

        /**
         * Builds a new {@link CompleteStatus} object using the set fields.
         * @return {@link CompleteStatus}
         */
        public CompleteStatus build() {
            return new CompleteStatus(shipment);
        }
    }
}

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
 * This is a model class for CurrentStatus type.
 */
public class CurrentStatus {
    private CurrentStatusShipment shipment;

    /**
     * Default constructor.
     */
    public CurrentStatus() {
    }

    /**
     * Initialization constructor.
     * @param  shipment  CurrentStatusShipment value for shipment.
     */
    public CurrentStatus(
            CurrentStatusShipment shipment) {
        this.shipment = shipment;
    }

    /**
     * Getter for Shipment.
     * @return Returns the CurrentStatusShipment
     */
    @JsonGetter("Shipment")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public CurrentStatusShipment getShipment() {
        return shipment;
    }

    /**
     * Setter for Shipment.
     * @param shipment Value for CurrentStatusShipment
     */
    @JsonSetter("Shipment")
    public void setShipment(CurrentStatusShipment shipment) {
        this.shipment = shipment;
    }

    /**
     * Converts this CurrentStatus into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "CurrentStatus [" + "shipment=" + shipment + "]";
    }

    /**
     * Builds a new {@link CurrentStatus.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link CurrentStatus.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .shipment(getShipment());
        return builder;
    }

    /**
     * Class to build instances of {@link CurrentStatus}.
     */
    public static class Builder {
        private CurrentStatusShipment shipment;



        /**
         * Setter for shipment.
         * @param  shipment  CurrentStatusShipment value for shipment.
         * @return Builder
         */
        public Builder shipment(CurrentStatusShipment shipment) {
            this.shipment = shipment;
            return this;
        }

        /**
         * Builds a new {@link CurrentStatus} object using the set fields.
         * @return {@link CurrentStatus}
         */
        public CurrentStatus build() {
            return new CurrentStatus(shipment);
        }
    }
}

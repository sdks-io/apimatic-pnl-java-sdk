/*
 * PostnlEcommerceLib
 *
 * This file was automatically generated for PostNL by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package nl.postnl.api.models;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonSetter;
import java.util.List;

/**
 * This is a model class for ConfirmingRequest type.
 */
public class ConfirmingRequest {
    private Customer customer;
    private ConfirmingMessage message;
    private List<ConfirmingShipment> shipments;

    /**
     * Default constructor.
     */
    public ConfirmingRequest() {
    }

    /**
     * Initialization constructor.
     * @param  customer  Customer value for customer.
     * @param  message  ConfirmingMessage value for message.
     * @param  shipments  List of ConfirmingShipment value for shipments.
     */
    public ConfirmingRequest(
            Customer customer,
            ConfirmingMessage message,
            List<ConfirmingShipment> shipments) {
        this.customer = customer;
        this.message = message;
        this.shipments = shipments;
    }

    /**
     * Getter for Customer.
     * @return Returns the Customer
     */
    @JsonGetter("Customer")
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Setter for Customer.
     * @param customer Value for Customer
     */
    @JsonSetter("Customer")
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Getter for Message.
     * @return Returns the ConfirmingMessage
     */
    @JsonGetter("Message")
    public ConfirmingMessage getMessage() {
        return message;
    }

    /**
     * Setter for Message.
     * @param message Value for ConfirmingMessage
     */
    @JsonSetter("Message")
    public void setMessage(ConfirmingMessage message) {
        this.message = message;
    }

    /**
     * Getter for Shipments.
     * List of 1 or more Shipments. At least 1 shipment is required.
     * @return Returns the List of ConfirmingShipment
     */
    @JsonGetter("Shipments")
    public List<ConfirmingShipment> getShipments() {
        return shipments;
    }

    /**
     * Setter for Shipments.
     * List of 1 or more Shipments. At least 1 shipment is required.
     * @param shipments Value for List of ConfirmingShipment
     */
    @JsonSetter("Shipments")
    public void setShipments(List<ConfirmingShipment> shipments) {
        this.shipments = shipments;
    }

    /**
     * Converts this ConfirmingRequest into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "ConfirmingRequest [" + "customer=" + customer + ", message=" + message
                + ", shipments=" + shipments + "]";
    }

    /**
     * Builds a new {@link ConfirmingRequest.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link ConfirmingRequest.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder(customer, message, shipments);
        return builder;
    }

    /**
     * Class to build instances of {@link ConfirmingRequest}.
     */
    public static class Builder {
        private Customer customer;
        private ConfirmingMessage message;
        private List<ConfirmingShipment> shipments;

        /**
         * Initialization constructor.
         */
        public Builder() {
        }

        /**
         * Initialization constructor.
         * @param  customer  Customer value for customer.
         * @param  message  ConfirmingMessage value for message.
         * @param  shipments  List of ConfirmingShipment value for shipments.
         */
        public Builder(Customer customer, ConfirmingMessage message,
                List<ConfirmingShipment> shipments) {
            this.customer = customer;
            this.message = message;
            this.shipments = shipments;
        }

        /**
         * Setter for customer.
         * @param  customer  Customer value for customer.
         * @return Builder
         */
        public Builder customer(Customer customer) {
            this.customer = customer;
            return this;
        }

        /**
         * Setter for message.
         * @param  message  ConfirmingMessage value for message.
         * @return Builder
         */
        public Builder message(ConfirmingMessage message) {
            this.message = message;
            return this;
        }

        /**
         * Setter for shipments.
         * @param  shipments  List of ConfirmingShipment value for shipments.
         * @return Builder
         */
        public Builder shipments(List<ConfirmingShipment> shipments) {
            this.shipments = shipments;
            return this;
        }

        /**
         * Builds a new {@link ConfirmingRequest} object using the set fields.
         * @return {@link ConfirmingRequest}
         */
        public ConfirmingRequest build() {
            return new ConfirmingRequest(customer, message, shipments);
        }
    }
}

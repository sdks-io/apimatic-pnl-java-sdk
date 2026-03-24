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
 * This is a model class for LabellingRequest type.
 */
public class LabellingRequest {
    private LabellingCustomer customer;
    private String labelSignature;
    private LabellingCustomerMessage message;
    private List<LabellingCustomerShipment> shipments;

    /**
     * Default constructor.
     */
    public LabellingRequest() {
    }

    /**
     * Initialization constructor.
     * @param  customer  LabellingCustomer value for customer.
     * @param  message  LabellingCustomerMessage value for message.
     * @param  shipments  List of LabellingCustomerShipment value for shipments.
     * @param  labelSignature  String value for labelSignature.
     */
    public LabellingRequest(
            LabellingCustomer customer,
            LabellingCustomerMessage message,
            List<LabellingCustomerShipment> shipments,
            String labelSignature) {
        this.customer = customer;
        this.labelSignature = labelSignature;
        this.message = message;
        this.shipments = shipments;
    }

    /**
     * Getter for Customer.
     * @return Returns the LabellingCustomer
     */
    @JsonGetter("Customer")
    public LabellingCustomer getCustomer() {
        return customer;
    }

    /**
     * Setter for Customer.
     * @param customer Value for LabellingCustomer
     */
    @JsonSetter("Customer")
    public void setCustomer(LabellingCustomer customer) {
        this.customer = customer;
    }

    /**
     * Getter for LabelSignature.
     * GIF image of the signature (as a base64 encoded string) max size: 280x60 mm (1058x226
     * pixels). This can be used to automatically sign the customs forms. The value of this element
     * can have a maximum size of 65536 characters. Note that the total request can have a maximum
     * size of 200KB. Larger requests will not be accepted by the server for performance reasons.
     * Requests that exceed this limit will not return a validation error,but a HTTP 404 error.
     * @return Returns the String
     */
    @JsonGetter("LabelSignature")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getLabelSignature() {
        return labelSignature;
    }

    /**
     * Setter for LabelSignature.
     * GIF image of the signature (as a base64 encoded string) max size: 280x60 mm (1058x226
     * pixels). This can be used to automatically sign the customs forms. The value of this element
     * can have a maximum size of 65536 characters. Note that the total request can have a maximum
     * size of 200KB. Larger requests will not be accepted by the server for performance reasons.
     * Requests that exceed this limit will not return a validation error,but a HTTP 404 error.
     * @param labelSignature Value for String
     */
    @JsonSetter("LabelSignature")
    public void setLabelSignature(String labelSignature) {
        this.labelSignature = labelSignature;
    }

    /**
     * Getter for Message.
     * @return Returns the LabellingCustomerMessage
     */
    @JsonGetter("Message")
    public LabellingCustomerMessage getMessage() {
        return message;
    }

    /**
     * Setter for Message.
     * @param message Value for LabellingCustomerMessage
     */
    @JsonSetter("Message")
    public void setMessage(LabellingCustomerMessage message) {
        this.message = message;
    }

    /**
     * Getter for Shipments.
     * List of 1 or more Shipments. At least 1 shipment is required.
     * @return Returns the List of LabellingCustomerShipment
     */
    @JsonGetter("Shipments")
    public List<LabellingCustomerShipment> getShipments() {
        return shipments;
    }

    /**
     * Setter for Shipments.
     * List of 1 or more Shipments. At least 1 shipment is required.
     * @param shipments Value for List of LabellingCustomerShipment
     */
    @JsonSetter("Shipments")
    public void setShipments(List<LabellingCustomerShipment> shipments) {
        this.shipments = shipments;
    }

    /**
     * Converts this LabellingRequest into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "LabellingRequest [" + "customer=" + customer + ", message=" + message
                + ", shipments=" + shipments + ", labelSignature=" + labelSignature + "]";
    }

    /**
     * Builds a new {@link LabellingRequest.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link LabellingRequest.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder(customer, message, shipments)
                .labelSignature(getLabelSignature());
        return builder;
    }

    /**
     * Class to build instances of {@link LabellingRequest}.
     */
    public static class Builder {
        private LabellingCustomer customer;
        private LabellingCustomerMessage message;
        private List<LabellingCustomerShipment> shipments;
        private String labelSignature;

        /**
         * Initialization constructor.
         */
        public Builder() {
        }

        /**
         * Initialization constructor.
         * @param  customer  LabellingCustomer value for customer.
         * @param  message  LabellingCustomerMessage value for message.
         * @param  shipments  List of LabellingCustomerShipment value for shipments.
         */
        public Builder(LabellingCustomer customer, LabellingCustomerMessage message,
                List<LabellingCustomerShipment> shipments) {
            this.customer = customer;
            this.message = message;
            this.shipments = shipments;
        }

        /**
         * Setter for customer.
         * @param  customer  LabellingCustomer value for customer.
         * @return Builder
         */
        public Builder customer(LabellingCustomer customer) {
            this.customer = customer;
            return this;
        }

        /**
         * Setter for message.
         * @param  message  LabellingCustomerMessage value for message.
         * @return Builder
         */
        public Builder message(LabellingCustomerMessage message) {
            this.message = message;
            return this;
        }

        /**
         * Setter for shipments.
         * @param  shipments  List of LabellingCustomerShipment value for shipments.
         * @return Builder
         */
        public Builder shipments(List<LabellingCustomerShipment> shipments) {
            this.shipments = shipments;
            return this;
        }

        /**
         * Setter for labelSignature.
         * @param  labelSignature  String value for labelSignature.
         * @return Builder
         */
        public Builder labelSignature(String labelSignature) {
            this.labelSignature = labelSignature;
            return this;
        }

        /**
         * Builds a new {@link LabellingRequest} object using the set fields.
         * @return {@link LabellingRequest}
         */
        public LabellingRequest build() {
            return new LabellingRequest(customer, message, shipments, labelSignature);
        }
    }
}

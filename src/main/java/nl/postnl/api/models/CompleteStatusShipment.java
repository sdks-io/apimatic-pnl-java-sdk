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
 * This is a model class for CompleteStatusShipment type.
 */
public class CompleteStatusShipment {
    private String mainBarcode;
    private String barcode;
    private String shipmentAmount;
    private String shipmentCounter;
    private ShippingstatusCustomer customer;
    private String productCode;
    private String productDescription;
    private String reference;
    private String deliveryDate;
    private ShippingstatusDimension dimension;
    private ShippingstatusAmount amount;
    private List<ShippingstatusAddress> address;
    private List<Event> event;
    private Expectation expectation;
    private List<ShippingstatusProductOptions> productOptions;
    private Status status;
    private List<OldStatus> oldStatus;

    /**
     * Default constructor.
     */
    public CompleteStatusShipment() {
    }

    /**
     * Initialization constructor.
     * @param  mainBarcode  String value for mainBarcode.
     * @param  barcode  String value for barcode.
     * @param  shipmentAmount  String value for shipmentAmount.
     * @param  shipmentCounter  String value for shipmentCounter.
     * @param  customer  ShippingstatusCustomer value for customer.
     * @param  productCode  String value for productCode.
     * @param  productDescription  String value for productDescription.
     * @param  reference  String value for reference.
     * @param  deliveryDate  String value for deliveryDate.
     * @param  dimension  ShippingstatusDimension value for dimension.
     * @param  amount  ShippingstatusAmount value for amount.
     * @param  address  List of ShippingstatusAddress value for address.
     * @param  event  List of Event value for event.
     * @param  expectation  Expectation value for expectation.
     * @param  productOptions  List of ShippingstatusProductOptions value for productOptions.
     * @param  status  Status value for status.
     * @param  oldStatus  List of OldStatus value for oldStatus.
     */
    public CompleteStatusShipment(
            String mainBarcode,
            String barcode,
            String shipmentAmount,
            String shipmentCounter,
            ShippingstatusCustomer customer,
            String productCode,
            String productDescription,
            String reference,
            String deliveryDate,
            ShippingstatusDimension dimension,
            ShippingstatusAmount amount,
            List<ShippingstatusAddress> address,
            List<Event> event,
            Expectation expectation,
            List<ShippingstatusProductOptions> productOptions,
            Status status,
            List<OldStatus> oldStatus) {
        this.mainBarcode = mainBarcode;
        this.barcode = barcode;
        this.shipmentAmount = shipmentAmount;
        this.shipmentCounter = shipmentCounter;
        this.customer = customer;
        this.productCode = productCode;
        this.productDescription = productDescription;
        this.reference = reference;
        this.deliveryDate = deliveryDate;
        this.dimension = dimension;
        this.amount = amount;
        this.address = address;
        this.event = event;
        this.expectation = expectation;
        this.productOptions = productOptions;
        this.status = status;
        this.oldStatus = oldStatus;
    }

    /**
     * Getter for MainBarcode.
     * The main barcode of the shipment
     * @return Returns the String
     */
    @JsonGetter("MainBarcode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getMainBarcode() {
        return mainBarcode;
    }

    /**
     * Setter for MainBarcode.
     * The main barcode of the shipment
     * @param mainBarcode Value for String
     */
    @JsonSetter("MainBarcode")
    public void setMainBarcode(String mainBarcode) {
        this.mainBarcode = mainBarcode;
    }

    /**
     * Getter for Barcode.
     * The barcode of the shipment
     * @return Returns the String
     */
    @JsonGetter("Barcode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getBarcode() {
        return barcode;
    }

    /**
     * Setter for Barcode.
     * The barcode of the shipment
     * @param barcode Value for String
     */
    @JsonSetter("Barcode")
    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    /**
     * Getter for ShipmentAmount.
     * The amount of parcels in the multi-collo shipment
     * @return Returns the String
     */
    @JsonGetter("ShipmentAmount")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getShipmentAmount() {
        return shipmentAmount;
    }

    /**
     * Setter for ShipmentAmount.
     * The amount of parcels in the multi-collo shipment
     * @param shipmentAmount Value for String
     */
    @JsonSetter("ShipmentAmount")
    public void setShipmentAmount(String shipmentAmount) {
        this.shipmentAmount = shipmentAmount;
    }

    /**
     * Getter for ShipmentCounter.
     * The sequence of this parcel in the multi-collo shipment
     * @return Returns the String
     */
    @JsonGetter("ShipmentCounter")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getShipmentCounter() {
        return shipmentCounter;
    }

    /**
     * Setter for ShipmentCounter.
     * The sequence of this parcel in the multi-collo shipment
     * @param shipmentCounter Value for String
     */
    @JsonSetter("ShipmentCounter")
    public void setShipmentCounter(String shipmentCounter) {
        this.shipmentCounter = shipmentCounter;
    }

    /**
     * Getter for Customer.
     * @return Returns the ShippingstatusCustomer
     */
    @JsonGetter("Customer")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public ShippingstatusCustomer getCustomer() {
        return customer;
    }

    /**
     * Setter for Customer.
     * @param customer Value for ShippingstatusCustomer
     */
    @JsonSetter("Customer")
    public void setCustomer(ShippingstatusCustomer customer) {
        this.customer = customer;
    }

    /**
     * Getter for ProductCode.
     * The product code of the shipment
     * @return Returns the String
     */
    @JsonGetter("ProductCode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getProductCode() {
        return productCode;
    }

    /**
     * Setter for ProductCode.
     * The product code of the shipment
     * @param productCode Value for String
     */
    @JsonSetter("ProductCode")
    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    /**
     * Getter for ProductDescription.
     * The description of the product code
     * @return Returns the String
     */
    @JsonGetter("ProductDescription")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getProductDescription() {
        return productDescription;
    }

    /**
     * Setter for ProductDescription.
     * The description of the product code
     * @param productDescription Value for String
     */
    @JsonSetter("ProductDescription")
    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    /**
     * Getter for Reference.
     * The customer reference belonging to the shipment
     * @return Returns the String
     */
    @JsonGetter("Reference")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getReference() {
        return reference;
    }

    /**
     * Setter for Reference.
     * The customer reference belonging to the shipment
     * @param reference Value for String
     */
    @JsonSetter("Reference")
    public void setReference(String reference) {
        this.reference = reference;
    }

    /**
     * Getter for DeliveryDate.
     * The expected delivery date of the shipment
     * @return Returns the String
     */
    @JsonGetter("DeliveryDate")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getDeliveryDate() {
        return deliveryDate;
    }

    /**
     * Setter for DeliveryDate.
     * The expected delivery date of the shipment
     * @param deliveryDate Value for String
     */
    @JsonSetter("DeliveryDate")
    public void setDeliveryDate(String deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    /**
     * Getter for Dimension.
     * @return Returns the ShippingstatusDimension
     */
    @JsonGetter("Dimension")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public ShippingstatusDimension getDimension() {
        return dimension;
    }

    /**
     * Setter for Dimension.
     * @param dimension Value for ShippingstatusDimension
     */
    @JsonSetter("Dimension")
    public void setDimension(ShippingstatusDimension dimension) {
        this.dimension = dimension;
    }

    /**
     * Getter for Amount.
     * The amounts belonging to the shipment
     * @return Returns the ShippingstatusAmount
     */
    @JsonGetter("Amount")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public ShippingstatusAmount getAmount() {
        return amount;
    }

    /**
     * Setter for Amount.
     * The amounts belonging to the shipment
     * @param amount Value for ShippingstatusAmount
     */
    @JsonSetter("Amount")
    public void setAmount(ShippingstatusAmount amount) {
        this.amount = amount;
    }

    /**
     * Getter for Address.
     * A list of addresses belonging to the shipment
     * @return Returns the List of ShippingstatusAddress
     */
    @JsonGetter("Address")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<ShippingstatusAddress> getAddress() {
        return address;
    }

    /**
     * Setter for Address.
     * A list of addresses belonging to the shipment
     * @param address Value for List of ShippingstatusAddress
     */
    @JsonSetter("Address")
    public void setAddress(List<ShippingstatusAddress> address) {
        this.address = address;
    }

    /**
     * Getter for Event.
     * The events of the shipment. (see the [Event
     * Codes](https://developer.postnl.nl/docs/#/http/reference-data/t-t-status-codes/event-codes)
     * for possible values.
     * @return Returns the List of Event
     */
    @JsonGetter("Event")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<Event> getEvent() {
        return event;
    }

    /**
     * Setter for Event.
     * The events of the shipment. (see the [Event
     * Codes](https://developer.postnl.nl/docs/#/http/reference-data/t-t-status-codes/event-codes)
     * for possible values.
     * @param event Value for List of Event
     */
    @JsonSetter("Event")
    public void setEvent(List<Event> event) {
        this.event = event;
    }

    /**
     * Getter for Expectation.
     * The expected delivery timeframe
     * @return Returns the Expectation
     */
    @JsonGetter("Expectation")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Expectation getExpectation() {
        return expectation;
    }

    /**
     * Setter for Expectation.
     * The expected delivery timeframe
     * @param expectation Value for Expectation
     */
    @JsonSetter("Expectation")
    public void setExpectation(Expectation expectation) {
        this.expectation = expectation;
    }

    /**
     * Getter for ProductOptions.
     * A list of product options.
     * @return Returns the List of ShippingstatusProductOptions
     */
    @JsonGetter("ProductOptions")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<ShippingstatusProductOptions> getProductOptions() {
        return productOptions;
    }

    /**
     * Setter for ProductOptions.
     * A list of product options.
     * @param productOptions Value for List of ShippingstatusProductOptions
     */
    @JsonSetter("ProductOptions")
    public void setProductOptions(List<ShippingstatusProductOptions> productOptions) {
        this.productOptions = productOptions;
    }

    /**
     * Getter for Status.
     * The current status of the shipment (see the [Status
     * codes](https://developer.postnl.nl/docs/#/http/reference-data/t-t-status-codes/event-codes)
     * for possible values.
     * @return Returns the Status
     */
    @JsonGetter("Status")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Status getStatus() {
        return status;
    }

    /**
     * Setter for Status.
     * The current status of the shipment (see the [Status
     * codes](https://developer.postnl.nl/docs/#/http/reference-data/t-t-status-codes/event-codes)
     * for possible values.
     * @param status Value for Status
     */
    @JsonSetter("Status")
    public void setStatus(Status status) {
        this.status = status;
    }

    /**
     * Getter for OldStatus.
     * A list of previous status codes (see the [Status
     * codes](https://developer.postnl.nl/docs/#/http/reference-data/t-t-status-codes/event-codes)
     * for possible values.
     * @return Returns the List of OldStatus
     */
    @JsonGetter("OldStatus")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<OldStatus> getOldStatus() {
        return oldStatus;
    }

    /**
     * Setter for OldStatus.
     * A list of previous status codes (see the [Status
     * codes](https://developer.postnl.nl/docs/#/http/reference-data/t-t-status-codes/event-codes)
     * for possible values.
     * @param oldStatus Value for List of OldStatus
     */
    @JsonSetter("OldStatus")
    public void setOldStatus(List<OldStatus> oldStatus) {
        this.oldStatus = oldStatus;
    }

    /**
     * Converts this CompleteStatusShipment into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "CompleteStatusShipment [" + "mainBarcode=" + mainBarcode + ", barcode=" + barcode
                + ", shipmentAmount=" + shipmentAmount + ", shipmentCounter=" + shipmentCounter
                + ", customer=" + customer + ", productCode=" + productCode
                + ", productDescription=" + productDescription + ", reference=" + reference
                + ", deliveryDate=" + deliveryDate + ", dimension=" + dimension + ", amount="
                + amount + ", address=" + address + ", event=" + event + ", expectation="
                + expectation + ", productOptions=" + productOptions + ", status=" + status
                + ", oldStatus=" + oldStatus + "]";
    }

    /**
     * Builds a new {@link CompleteStatusShipment.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link CompleteStatusShipment.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .mainBarcode(getMainBarcode())
                .barcode(getBarcode())
                .shipmentAmount(getShipmentAmount())
                .shipmentCounter(getShipmentCounter())
                .customer(getCustomer())
                .productCode(getProductCode())
                .productDescription(getProductDescription())
                .reference(getReference())
                .deliveryDate(getDeliveryDate())
                .dimension(getDimension())
                .amount(getAmount())
                .address(getAddress())
                .event(getEvent())
                .expectation(getExpectation())
                .productOptions(getProductOptions())
                .status(getStatus())
                .oldStatus(getOldStatus());
        return builder;
    }

    /**
     * Class to build instances of {@link CompleteStatusShipment}.
     */
    public static class Builder {
        private String mainBarcode;
        private String barcode;
        private String shipmentAmount;
        private String shipmentCounter;
        private ShippingstatusCustomer customer;
        private String productCode;
        private String productDescription;
        private String reference;
        private String deliveryDate;
        private ShippingstatusDimension dimension;
        private ShippingstatusAmount amount;
        private List<ShippingstatusAddress> address;
        private List<Event> event;
        private Expectation expectation;
        private List<ShippingstatusProductOptions> productOptions;
        private Status status;
        private List<OldStatus> oldStatus;



        /**
         * Setter for mainBarcode.
         * @param  mainBarcode  String value for mainBarcode.
         * @return Builder
         */
        public Builder mainBarcode(String mainBarcode) {
            this.mainBarcode = mainBarcode;
            return this;
        }

        /**
         * Setter for barcode.
         * @param  barcode  String value for barcode.
         * @return Builder
         */
        public Builder barcode(String barcode) {
            this.barcode = barcode;
            return this;
        }

        /**
         * Setter for shipmentAmount.
         * @param  shipmentAmount  String value for shipmentAmount.
         * @return Builder
         */
        public Builder shipmentAmount(String shipmentAmount) {
            this.shipmentAmount = shipmentAmount;
            return this;
        }

        /**
         * Setter for shipmentCounter.
         * @param  shipmentCounter  String value for shipmentCounter.
         * @return Builder
         */
        public Builder shipmentCounter(String shipmentCounter) {
            this.shipmentCounter = shipmentCounter;
            return this;
        }

        /**
         * Setter for customer.
         * @param  customer  ShippingstatusCustomer value for customer.
         * @return Builder
         */
        public Builder customer(ShippingstatusCustomer customer) {
            this.customer = customer;
            return this;
        }

        /**
         * Setter for productCode.
         * @param  productCode  String value for productCode.
         * @return Builder
         */
        public Builder productCode(String productCode) {
            this.productCode = productCode;
            return this;
        }

        /**
         * Setter for productDescription.
         * @param  productDescription  String value for productDescription.
         * @return Builder
         */
        public Builder productDescription(String productDescription) {
            this.productDescription = productDescription;
            return this;
        }

        /**
         * Setter for reference.
         * @param  reference  String value for reference.
         * @return Builder
         */
        public Builder reference(String reference) {
            this.reference = reference;
            return this;
        }

        /**
         * Setter for deliveryDate.
         * @param  deliveryDate  String value for deliveryDate.
         * @return Builder
         */
        public Builder deliveryDate(String deliveryDate) {
            this.deliveryDate = deliveryDate;
            return this;
        }

        /**
         * Setter for dimension.
         * @param  dimension  ShippingstatusDimension value for dimension.
         * @return Builder
         */
        public Builder dimension(ShippingstatusDimension dimension) {
            this.dimension = dimension;
            return this;
        }

        /**
         * Setter for amount.
         * @param  amount  ShippingstatusAmount value for amount.
         * @return Builder
         */
        public Builder amount(ShippingstatusAmount amount) {
            this.amount = amount;
            return this;
        }

        /**
         * Setter for address.
         * @param  address  List of ShippingstatusAddress value for address.
         * @return Builder
         */
        public Builder address(List<ShippingstatusAddress> address) {
            this.address = address;
            return this;
        }

        /**
         * Setter for event.
         * @param  event  List of Event value for event.
         * @return Builder
         */
        public Builder event(List<Event> event) {
            this.event = event;
            return this;
        }

        /**
         * Setter for expectation.
         * @param  expectation  Expectation value for expectation.
         * @return Builder
         */
        public Builder expectation(Expectation expectation) {
            this.expectation = expectation;
            return this;
        }

        /**
         * Setter for productOptions.
         * @param  productOptions  List of ShippingstatusProductOptions value for productOptions.
         * @return Builder
         */
        public Builder productOptions(List<ShippingstatusProductOptions> productOptions) {
            this.productOptions = productOptions;
            return this;
        }

        /**
         * Setter for status.
         * @param  status  Status value for status.
         * @return Builder
         */
        public Builder status(Status status) {
            this.status = status;
            return this;
        }

        /**
         * Setter for oldStatus.
         * @param  oldStatus  List of OldStatus value for oldStatus.
         * @return Builder
         */
        public Builder oldStatus(List<OldStatus> oldStatus) {
            this.oldStatus = oldStatus;
            return this;
        }

        /**
         * Builds a new {@link CompleteStatusShipment} object using the set fields.
         * @return {@link CompleteStatusShipment}
         */
        public CompleteStatusShipment build() {
            return new CompleteStatusShipment(mainBarcode, barcode, shipmentAmount, shipmentCounter,
                    customer, productCode, productDescription, reference, deliveryDate, dimension,
                    amount, address, event, expectation, productOptions, status, oldStatus);
        }
    }
}

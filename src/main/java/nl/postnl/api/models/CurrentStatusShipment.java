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
 * This is a model class for CurrentStatusShipment type.
 */
public class CurrentStatusShipment {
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
    private List<ShippingstatusAddress> address;
    private List<ShippingstatusProductOptions> productOptions;
    private Status status;

    /**
     * Default constructor.
     */
    public CurrentStatusShipment() {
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
     * @param  address  List of ShippingstatusAddress value for address.
     * @param  productOptions  List of ShippingstatusProductOptions value for productOptions.
     * @param  status  Status value for status.
     */
    public CurrentStatusShipment(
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
            List<ShippingstatusAddress> address,
            List<ShippingstatusProductOptions> productOptions,
            Status status) {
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
        this.address = address;
        this.productOptions = productOptions;
        this.status = status;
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
     * Converts this CurrentStatusShipment into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "CurrentStatusShipment [" + "mainBarcode=" + mainBarcode + ", barcode=" + barcode
                + ", shipmentAmount=" + shipmentAmount + ", shipmentCounter=" + shipmentCounter
                + ", customer=" + customer + ", productCode=" + productCode
                + ", productDescription=" + productDescription + ", reference=" + reference
                + ", deliveryDate=" + deliveryDate + ", dimension=" + dimension + ", address="
                + address + ", productOptions=" + productOptions + ", status=" + status + "]";
    }

    /**
     * Builds a new {@link CurrentStatusShipment.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link CurrentStatusShipment.Builder} object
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
                .address(getAddress())
                .productOptions(getProductOptions())
                .status(getStatus());
        return builder;
    }

    /**
     * Class to build instances of {@link CurrentStatusShipment}.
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
        private List<ShippingstatusAddress> address;
        private List<ShippingstatusProductOptions> productOptions;
        private Status status;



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
         * Setter for address.
         * @param  address  List of ShippingstatusAddress value for address.
         * @return Builder
         */
        public Builder address(List<ShippingstatusAddress> address) {
            this.address = address;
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
         * Builds a new {@link CurrentStatusShipment} object using the set fields.
         * @return {@link CurrentStatusShipment}
         */
        public CurrentStatusShipment build() {
            return new CurrentStatusShipment(mainBarcode, barcode, shipmentAmount, shipmentCounter,
                    customer, productCode, productDescription, reference, deliveryDate, dimension,
                    address, productOptions, status);
        }
    }
}

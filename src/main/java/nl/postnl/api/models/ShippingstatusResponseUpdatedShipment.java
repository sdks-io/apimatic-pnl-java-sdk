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
 * This is a model class for ShippingstatusResponseUpdatedShipment type.
 */
public class ShippingstatusResponseUpdatedShipment {
    private String barcode;
    private String creationDate;
    private String customerNumber;
    private String customerCode;
    private UpdatedShipmentStatus status;

    /**
     * Default constructor.
     */
    public ShippingstatusResponseUpdatedShipment() {
    }

    /**
     * Initialization constructor.
     * @param  barcode  String value for barcode.
     * @param  creationDate  String value for creationDate.
     * @param  customerNumber  String value for customerNumber.
     * @param  customerCode  String value for customerCode.
     * @param  status  UpdatedShipmentStatus value for status.
     */
    public ShippingstatusResponseUpdatedShipment(
            String barcode,
            String creationDate,
            String customerNumber,
            String customerCode,
            UpdatedShipmentStatus status) {
        this.barcode = barcode;
        this.creationDate = creationDate;
        this.customerNumber = customerNumber;
        this.customerCode = customerCode;
        this.status = status;
    }

    /**
     * Getter for Barcode.
     * The barcode belonging to the status update
     * @return Returns the String
     */
    @JsonGetter("Barcode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getBarcode() {
        return barcode;
    }

    /**
     * Setter for Barcode.
     * The barcode belonging to the status update
     * @param barcode Value for String
     */
    @JsonSetter("Barcode")
    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    /**
     * Getter for CreationDate.
     * The date of the update
     * @return Returns the String
     */
    @JsonGetter("CreationDate")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCreationDate() {
        return creationDate;
    }

    /**
     * Setter for CreationDate.
     * The date of the update
     * @param creationDate Value for String
     */
    @JsonSetter("CreationDate")
    public void setCreationDate(String creationDate) {
        this.creationDate = creationDate;
    }

    /**
     * Getter for CustomerNumber.
     * The customer number
     * @return Returns the String
     */
    @JsonGetter("CustomerNumber")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCustomerNumber() {
        return customerNumber;
    }

    /**
     * Setter for CustomerNumber.
     * The customer number
     * @param customerNumber Value for String
     */
    @JsonSetter("CustomerNumber")
    public void setCustomerNumber(String customerNumber) {
        this.customerNumber = customerNumber;
    }

    /**
     * Getter for CustomerCode.
     * The customer code
     * @return Returns the String
     */
    @JsonGetter("CustomerCode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCustomerCode() {
        return customerCode;
    }

    /**
     * Setter for CustomerCode.
     * The customer code
     * @param customerCode Value for String
     */
    @JsonSetter("CustomerCode")
    public void setCustomerCode(String customerCode) {
        this.customerCode = customerCode;
    }

    /**
     * Getter for Status.
     * The status update. See [Status
     * codes](https://developer.postnl.nl/docs/#/http/reference-data/error-codes) for possible
     * values.
     * @return Returns the UpdatedShipmentStatus
     */
    @JsonGetter("Status")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public UpdatedShipmentStatus getStatus() {
        return status;
    }

    /**
     * Setter for Status.
     * The status update. See [Status
     * codes](https://developer.postnl.nl/docs/#/http/reference-data/error-codes) for possible
     * values.
     * @param status Value for UpdatedShipmentStatus
     */
    @JsonSetter("Status")
    public void setStatus(UpdatedShipmentStatus status) {
        this.status = status;
    }

    /**
     * Converts this ShippingstatusResponseUpdatedShipment into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "ShippingstatusResponseUpdatedShipment [" + "barcode=" + barcode + ", creationDate="
                + creationDate + ", customerNumber=" + customerNumber + ", customerCode="
                + customerCode + ", status=" + status + "]";
    }

    /**
     * Builds a new {@link ShippingstatusResponseUpdatedShipment.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link ShippingstatusResponseUpdatedShipment.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .barcode(getBarcode())
                .creationDate(getCreationDate())
                .customerNumber(getCustomerNumber())
                .customerCode(getCustomerCode())
                .status(getStatus());
        return builder;
    }

    /**
     * Class to build instances of {@link ShippingstatusResponseUpdatedShipment}.
     */
    public static class Builder {
        private String barcode;
        private String creationDate;
        private String customerNumber;
        private String customerCode;
        private UpdatedShipmentStatus status;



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
         * Setter for creationDate.
         * @param  creationDate  String value for creationDate.
         * @return Builder
         */
        public Builder creationDate(String creationDate) {
            this.creationDate = creationDate;
            return this;
        }

        /**
         * Setter for customerNumber.
         * @param  customerNumber  String value for customerNumber.
         * @return Builder
         */
        public Builder customerNumber(String customerNumber) {
            this.customerNumber = customerNumber;
            return this;
        }

        /**
         * Setter for customerCode.
         * @param  customerCode  String value for customerCode.
         * @return Builder
         */
        public Builder customerCode(String customerCode) {
            this.customerCode = customerCode;
            return this;
        }

        /**
         * Setter for status.
         * @param  status  UpdatedShipmentStatus value for status.
         * @return Builder
         */
        public Builder status(UpdatedShipmentStatus status) {
            this.status = status;
            return this;
        }

        /**
         * Builds a new {@link ShippingstatusResponseUpdatedShipment} object using the set fields.
         * @return {@link ShippingstatusResponseUpdatedShipment}
         */
        public ShippingstatusResponseUpdatedShipment build() {
            return new ShippingstatusResponseUpdatedShipment(barcode, creationDate, customerNumber,
                    customerCode, status);
        }
    }
}

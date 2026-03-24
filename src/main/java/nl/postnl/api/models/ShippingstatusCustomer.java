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
 * This is a model class for ShippingstatusCustomer type.
 */
public class ShippingstatusCustomer {
    private String customerCode;
    private String customerNumber;
    private String name;

    /**
     * Default constructor.
     */
    public ShippingstatusCustomer() {
    }

    /**
     * Initialization constructor.
     * @param  customerCode  String value for customerCode.
     * @param  customerNumber  String value for customerNumber.
     * @param  name  String value for name.
     */
    public ShippingstatusCustomer(
            String customerCode,
            String customerNumber,
            String name) {
        this.customerCode = customerCode;
        this.customerNumber = customerNumber;
        this.name = name;
    }

    /**
     * Getter for CustomerCode.
     * The customer code of the shipment
     * @return Returns the String
     */
    @JsonGetter("CustomerCode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCustomerCode() {
        return customerCode;
    }

    /**
     * Setter for CustomerCode.
     * The customer code of the shipment
     * @param customerCode Value for String
     */
    @JsonSetter("CustomerCode")
    public void setCustomerCode(String customerCode) {
        this.customerCode = customerCode;
    }

    /**
     * Getter for CustomerNumber.
     * The customer number of the shipment
     * @return Returns the String
     */
    @JsonGetter("CustomerNumber")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCustomerNumber() {
        return customerNumber;
    }

    /**
     * Setter for CustomerNumber.
     * The customer number of the shipment
     * @param customerNumber Value for String
     */
    @JsonSetter("CustomerNumber")
    public void setCustomerNumber(String customerNumber) {
        this.customerNumber = customerNumber;
    }

    /**
     * Getter for Name.
     * The customer name
     * @return Returns the String
     */
    @JsonGetter("Name")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getName() {
        return name;
    }

    /**
     * Setter for Name.
     * The customer name
     * @param name Value for String
     */
    @JsonSetter("Name")
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Converts this ShippingstatusCustomer into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "ShippingstatusCustomer [" + "customerCode=" + customerCode + ", customerNumber="
                + customerNumber + ", name=" + name + "]";
    }

    /**
     * Builds a new {@link ShippingstatusCustomer.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link ShippingstatusCustomer.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .customerCode(getCustomerCode())
                .customerNumber(getCustomerNumber())
                .name(getName());
        return builder;
    }

    /**
     * Class to build instances of {@link ShippingstatusCustomer}.
     */
    public static class Builder {
        private String customerCode;
        private String customerNumber;
        private String name;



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
         * Setter for customerNumber.
         * @param  customerNumber  String value for customerNumber.
         * @return Builder
         */
        public Builder customerNumber(String customerNumber) {
            this.customerNumber = customerNumber;
            return this;
        }

        /**
         * Setter for name.
         * @param  name  String value for name.
         * @return Builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Builds a new {@link ShippingstatusCustomer} object using the set fields.
         * @return {@link ShippingstatusCustomer}
         */
        public ShippingstatusCustomer build() {
            return new ShippingstatusCustomer(customerCode, customerNumber, name);
        }
    }
}

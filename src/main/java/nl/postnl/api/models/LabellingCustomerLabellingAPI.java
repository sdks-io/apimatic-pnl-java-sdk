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
 * This is a model class for LabellingCustomerLabellingAPI type.
 */
public class LabellingCustomerLabellingAPI {
    private CustomerAddress address;
    private String collectionLocation;
    private String contactPerson;
    private String customerCode;
    private String customerNumber;
    private String email;
    private String name;

    /**
     * Default constructor.
     */
    public LabellingCustomerLabellingAPI() {
    }

    /**
     * Initialization constructor.
     * @param  customerCode  String value for customerCode.
     * @param  customerNumber  String value for customerNumber.
     * @param  address  CustomerAddress value for address.
     * @param  collectionLocation  String value for collectionLocation.
     * @param  contactPerson  String value for contactPerson.
     * @param  email  String value for email.
     * @param  name  String value for name.
     */
    public LabellingCustomerLabellingAPI(
            String customerCode,
            String customerNumber,
            CustomerAddress address,
            String collectionLocation,
            String contactPerson,
            String email,
            String name) {
        this.address = address;
        this.collectionLocation = collectionLocation;
        this.contactPerson = contactPerson;
        this.customerCode = customerCode;
        this.customerNumber = customerNumber;
        this.email = email;
        this.name = name;
    }

    /**
     * Getter for Address.
     * @return Returns the CustomerAddress
     */
    @JsonGetter("Address")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public CustomerAddress getAddress() {
        return address;
    }

    /**
     * Setter for Address.
     * @param address Value for CustomerAddress
     */
    @JsonSetter("Address")
    public void setAddress(CustomerAddress address) {
        this.address = address;
    }

    /**
     * Getter for CollectionLocation.
     * Code of delivery location at PostNL Pakketten
     * @return Returns the String
     */
    @JsonGetter("CollectionLocation")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCollectionLocation() {
        return collectionLocation;
    }

    /**
     * Setter for CollectionLocation.
     * Code of delivery location at PostNL Pakketten
     * @param collectionLocation Value for String
     */
    @JsonSetter("CollectionLocation")
    public void setCollectionLocation(String collectionLocation) {
        this.collectionLocation = collectionLocation;
    }

    /**
     * Getter for ContactPerson.
     * Name of customer contact person
     * @return Returns the String
     */
    @JsonGetter("ContactPerson")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getContactPerson() {
        return contactPerson;
    }

    /**
     * Setter for ContactPerson.
     * Name of customer contact person
     * @param contactPerson Value for String
     */
    @JsonSetter("ContactPerson")
    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }

    /**
     * Getter for CustomerCode.
     * Customer code as known at PostNL Pakketten
     * @return Returns the String
     */
    @JsonGetter("CustomerCode")
    public String getCustomerCode() {
        return customerCode;
    }

    /**
     * Setter for CustomerCode.
     * Customer code as known at PostNL Pakketten
     * @param customerCode Value for String
     */
    @JsonSetter("CustomerCode")
    public void setCustomerCode(String customerCode) {
        this.customerCode = customerCode;
    }

    /**
     * Getter for CustomerNumber.
     * Name of customer contact person
     * @return Returns the String
     */
    @JsonGetter("CustomerNumber")
    public String getCustomerNumber() {
        return customerNumber;
    }

    /**
     * Setter for CustomerNumber.
     * Name of customer contact person
     * @param customerNumber Value for String
     */
    @JsonSetter("CustomerNumber")
    public void setCustomerNumber(String customerNumber) {
        this.customerNumber = customerNumber;
    }

    /**
     * Getter for Email.
     * E-mail address of the customer
     * @return Returns the String
     */
    @JsonGetter("Email")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getEmail() {
        return email;
    }

    /**
     * Setter for Email.
     * E-mail address of the customer
     * @param email Value for String
     */
    @JsonSetter("Email")
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Getter for Name.
     * Customer name
     * @return Returns the String
     */
    @JsonGetter("Name")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getName() {
        return name;
    }

    /**
     * Setter for Name.
     * Customer name
     * @param name Value for String
     */
    @JsonSetter("Name")
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Converts this LabellingCustomerLabellingAPI into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "LabellingCustomerLabellingAPI [" + "customerCode=" + customerCode
                + ", customerNumber=" + customerNumber + ", address=" + address
                + ", collectionLocation=" + collectionLocation + ", contactPerson=" + contactPerson
                + ", email=" + email + ", name=" + name + "]";
    }

    /**
     * Builds a new {@link LabellingCustomerLabellingAPI.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link LabellingCustomerLabellingAPI.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder(customerCode, customerNumber)
                .address(getAddress())
                .collectionLocation(getCollectionLocation())
                .contactPerson(getContactPerson())
                .email(getEmail())
                .name(getName());
        return builder;
    }

    /**
     * Class to build instances of {@link LabellingCustomerLabellingAPI}.
     */
    public static class Builder {
        private String customerCode;
        private String customerNumber;
        private CustomerAddress address;
        private String collectionLocation;
        private String contactPerson;
        private String email;
        private String name;

        /**
         * Initialization constructor.
         */
        public Builder() {
        }

        /**
         * Initialization constructor.
         * @param  customerCode  String value for customerCode.
         * @param  customerNumber  String value for customerNumber.
         */
        public Builder(String customerCode, String customerNumber) {
            this.customerCode = customerCode;
            this.customerNumber = customerNumber;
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
         * Setter for customerNumber.
         * @param  customerNumber  String value for customerNumber.
         * @return Builder
         */
        public Builder customerNumber(String customerNumber) {
            this.customerNumber = customerNumber;
            return this;
        }

        /**
         * Setter for address.
         * @param  address  CustomerAddress value for address.
         * @return Builder
         */
        public Builder address(CustomerAddress address) {
            this.address = address;
            return this;
        }

        /**
         * Setter for collectionLocation.
         * @param  collectionLocation  String value for collectionLocation.
         * @return Builder
         */
        public Builder collectionLocation(String collectionLocation) {
            this.collectionLocation = collectionLocation;
            return this;
        }

        /**
         * Setter for contactPerson.
         * @param  contactPerson  String value for contactPerson.
         * @return Builder
         */
        public Builder contactPerson(String contactPerson) {
            this.contactPerson = contactPerson;
            return this;
        }

        /**
         * Setter for email.
         * @param  email  String value for email.
         * @return Builder
         */
        public Builder email(String email) {
            this.email = email;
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
         * Builds a new {@link LabellingCustomerLabellingAPI} object using the set fields.
         * @return {@link LabellingCustomerLabellingAPI}
         */
        public LabellingCustomerLabellingAPI build() {
            return new LabellingCustomerLabellingAPI(customerCode, customerNumber, address,
                    collectionLocation, contactPerson, email, name);
        }
    }
}

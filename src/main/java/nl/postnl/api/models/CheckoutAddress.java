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
 * This is a model class for CheckoutAddress type.
 */
public class CheckoutAddress {
    private AddressTypeEnum addressType;
    private String street;
    private int houseNr;
    private String houseNrExt;
    private String zipcode;
    private String city;
    private CountrycodeEnum countrycode;

    /**
     * Default constructor.
     */
    public CheckoutAddress() {
    }

    /**
     * Initialization constructor.
     * @param  addressType  AddressTypeEnum value for addressType.
     * @param  houseNr  int value for houseNr.
     * @param  zipcode  String value for zipcode.
     * @param  countrycode  CountrycodeEnum value for countrycode.
     * @param  street  String value for street.
     * @param  houseNrExt  String value for houseNrExt.
     * @param  city  String value for city.
     */
    public CheckoutAddress(
            AddressTypeEnum addressType,
            int houseNr,
            String zipcode,
            CountrycodeEnum countrycode,
            String street,
            String houseNrExt,
            String city) {
        this.addressType = addressType;
        this.street = street;
        this.houseNr = houseNr;
        this.houseNrExt = houseNrExt;
        this.zipcode = zipcode;
        this.city = city;
        this.countrycode = countrycode;
    }

    /**
     * Getter for AddressType.
     * Address type. 01 is for the receiver address, 02 is for the sender address.
     * @return Returns the AddressTypeEnum
     */
    @JsonGetter("AddressType")
    public AddressTypeEnum getAddressType() {
        return addressType;
    }

    /**
     * Setter for AddressType.
     * Address type. 01 is for the receiver address, 02 is for the sender address.
     * @param addressType Value for AddressTypeEnum
     */
    @JsonSetter("AddressType")
    public void setAddressType(AddressTypeEnum addressType) {
        this.addressType = addressType;
    }

    /**
     * Getter for Street.
     * Street name; for Belgian addresses, it is strongly recommended to fill in the street value
     * @return Returns the String
     */
    @JsonGetter("Street")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getStreet() {
        return street;
    }

    /**
     * Setter for Street.
     * Street name; for Belgian addresses, it is strongly recommended to fill in the street value
     * @param street Value for String
     */
    @JsonSetter("Street")
    public void setStreet(String street) {
        this.street = street;
    }

    /**
     * Getter for HouseNr.
     * The house number of the delivery address
     * @return Returns the int
     */
    @JsonGetter("HouseNr")
    public int getHouseNr() {
        return houseNr;
    }

    /**
     * Setter for HouseNr.
     * The house number of the delivery address
     * @param houseNr Value for int
     */
    @JsonSetter("HouseNr")
    public void setHouseNr(int houseNr) {
        this.houseNr = houseNr;
    }

    /**
     * Getter for HouseNrExt.
     * House number extension
     * @return Returns the String
     */
    @JsonGetter("HouseNrExt")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getHouseNrExt() {
        return houseNrExt;
    }

    /**
     * Setter for HouseNrExt.
     * House number extension
     * @param houseNrExt Value for String
     */
    @JsonSetter("HouseNrExt")
    public void setHouseNrExt(String houseNrExt) {
        this.houseNrExt = houseNrExt;
    }

    /**
     * Getter for Zipcode.
     * Zipcode of the address
     * @return Returns the String
     */
    @JsonGetter("Zipcode")
    public String getZipcode() {
        return zipcode;
    }

    /**
     * Setter for Zipcode.
     * Zipcode of the address
     * @param zipcode Value for String
     */
    @JsonSetter("Zipcode")
    public void setZipcode(String zipcode) {
        this.zipcode = zipcode;
    }

    /**
     * Getter for City.
     * City of the address
     * @return Returns the String
     */
    @JsonGetter("City")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCity() {
        return city;
    }

    /**
     * Setter for City.
     * City of the address
     * @param city Value for String
     */
    @JsonSetter("City")
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Getter for Countrycode.
     * ISO2 country code. Limited to NL and BE.
     * @return Returns the CountrycodeEnum
     */
    @JsonGetter("Countrycode")
    public CountrycodeEnum getCountrycode() {
        return countrycode;
    }

    /**
     * Setter for Countrycode.
     * ISO2 country code. Limited to NL and BE.
     * @param countrycode Value for CountrycodeEnum
     */
    @JsonSetter("Countrycode")
    public void setCountrycode(CountrycodeEnum countrycode) {
        this.countrycode = countrycode;
    }

    /**
     * Converts this CheckoutAddress into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "CheckoutAddress [" + "addressType=" + addressType + ", houseNr=" + houseNr
                + ", zipcode=" + zipcode + ", countrycode=" + countrycode + ", street=" + street
                + ", houseNrExt=" + houseNrExt + ", city=" + city + "]";
    }

    /**
     * Builds a new {@link CheckoutAddress.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link CheckoutAddress.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder(addressType, houseNr, zipcode, countrycode)
                .street(getStreet())
                .houseNrExt(getHouseNrExt())
                .city(getCity());
        return builder;
    }

    /**
     * Class to build instances of {@link CheckoutAddress}.
     */
    public static class Builder {
        private AddressTypeEnum addressType;
        private int houseNr;
        private String zipcode;
        private CountrycodeEnum countrycode;
        private String street;
        private String houseNrExt;
        private String city;

        /**
         * Initialization constructor.
         */
        public Builder() {
        }

        /**
         * Initialization constructor.
         * @param  addressType  AddressTypeEnum value for addressType.
         * @param  houseNr  int value for houseNr.
         * @param  zipcode  String value for zipcode.
         * @param  countrycode  CountrycodeEnum value for countrycode.
         */
        public Builder(AddressTypeEnum addressType, int houseNr, String zipcode,
                CountrycodeEnum countrycode) {
            this.addressType = addressType;
            this.houseNr = houseNr;
            this.zipcode = zipcode;
            this.countrycode = countrycode;
        }

        /**
         * Setter for addressType.
         * @param  addressType  AddressTypeEnum value for addressType.
         * @return Builder
         */
        public Builder addressType(AddressTypeEnum addressType) {
            this.addressType = addressType;
            return this;
        }

        /**
         * Setter for houseNr.
         * @param  houseNr  int value for houseNr.
         * @return Builder
         */
        public Builder houseNr(int houseNr) {
            this.houseNr = houseNr;
            return this;
        }

        /**
         * Setter for zipcode.
         * @param  zipcode  String value for zipcode.
         * @return Builder
         */
        public Builder zipcode(String zipcode) {
            this.zipcode = zipcode;
            return this;
        }

        /**
         * Setter for countrycode.
         * @param  countrycode  CountrycodeEnum value for countrycode.
         * @return Builder
         */
        public Builder countrycode(CountrycodeEnum countrycode) {
            this.countrycode = countrycode;
            return this;
        }

        /**
         * Setter for street.
         * @param  street  String value for street.
         * @return Builder
         */
        public Builder street(String street) {
            this.street = street;
            return this;
        }

        /**
         * Setter for houseNrExt.
         * @param  houseNrExt  String value for houseNrExt.
         * @return Builder
         */
        public Builder houseNrExt(String houseNrExt) {
            this.houseNrExt = houseNrExt;
            return this;
        }

        /**
         * Setter for city.
         * @param  city  String value for city.
         * @return Builder
         */
        public Builder city(String city) {
            this.city = city;
            return this;
        }

        /**
         * Builds a new {@link CheckoutAddress} object using the set fields.
         * @return {@link CheckoutAddress}
         */
        public CheckoutAddress build() {
            return new CheckoutAddress(addressType, houseNr, zipcode, countrycode, street,
                    houseNrExt, city);
        }
    }
}

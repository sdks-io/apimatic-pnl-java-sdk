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
 * This is a model class for CheckoutPickupAddress type.
 */
public class CheckoutPickupAddress {
    private String street;
    private String zipcode;
    private Integer houseNr;
    private String houseNrExt;
    private String countrycode;
    private String companyName;

    /**
     * Default constructor.
     */
    public CheckoutPickupAddress() {
    }

    /**
     * Initialization constructor.
     * @param  street  String value for street.
     * @param  zipcode  String value for zipcode.
     * @param  houseNr  Integer value for houseNr.
     * @param  houseNrExt  String value for houseNrExt.
     * @param  countrycode  String value for countrycode.
     * @param  companyName  String value for companyName.
     */
    public CheckoutPickupAddress(
            String street,
            String zipcode,
            Integer houseNr,
            String houseNrExt,
            String countrycode,
            String companyName) {
        this.street = street;
        this.zipcode = zipcode;
        this.houseNr = houseNr;
        this.houseNrExt = houseNrExt;
        this.countrycode = countrycode;
        this.companyName = companyName;
    }

    /**
     * Getter for Street.
     * The pickup location street
     * @return Returns the String
     */
    @JsonGetter("Street")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getStreet() {
        return street;
    }

    /**
     * Setter for Street.
     * The pickup location street
     * @param street Value for String
     */
    @JsonSetter("Street")
    public void setStreet(String street) {
        this.street = street;
    }

    /**
     * Getter for Zipcode.
     * The pickup location zipcode
     * @return Returns the String
     */
    @JsonGetter("Zipcode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getZipcode() {
        return zipcode;
    }

    /**
     * Setter for Zipcode.
     * The pickup location zipcode
     * @param zipcode Value for String
     */
    @JsonSetter("Zipcode")
    public void setZipcode(String zipcode) {
        this.zipcode = zipcode;
    }

    /**
     * Getter for HouseNr.
     * The pickup location housenumber
     * @return Returns the Integer
     */
    @JsonGetter("HouseNr")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Integer getHouseNr() {
        return houseNr;
    }

    /**
     * Setter for HouseNr.
     * The pickup location housenumber
     * @param houseNr Value for Integer
     */
    @JsonSetter("HouseNr")
    public void setHouseNr(Integer houseNr) {
        this.houseNr = houseNr;
    }

    /**
     * Getter for HouseNrExt.
     * The pickup location housenumber extension
     * @return Returns the String
     */
    @JsonGetter("HouseNrExt")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getHouseNrExt() {
        return houseNrExt;
    }

    /**
     * Setter for HouseNrExt.
     * The pickup location housenumber extension
     * @param houseNrExt Value for String
     */
    @JsonSetter("HouseNrExt")
    public void setHouseNrExt(String houseNrExt) {
        this.houseNrExt = houseNrExt;
    }

    /**
     * Getter for Countrycode.
     * The pickup location country
     * @return Returns the String
     */
    @JsonGetter("Countrycode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCountrycode() {
        return countrycode;
    }

    /**
     * Setter for Countrycode.
     * The pickup location country
     * @param countrycode Value for String
     */
    @JsonSetter("Countrycode")
    public void setCountrycode(String countrycode) {
        this.countrycode = countrycode;
    }

    /**
     * Getter for CompanyName.
     * The pickup location company name
     * @return Returns the String
     */
    @JsonGetter("CompanyName")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCompanyName() {
        return companyName;
    }

    /**
     * Setter for CompanyName.
     * The pickup location company name
     * @param companyName Value for String
     */
    @JsonSetter("CompanyName")
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    /**
     * Converts this CheckoutPickupAddress into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "CheckoutPickupAddress [" + "street=" + street + ", zipcode=" + zipcode
                + ", houseNr=" + houseNr + ", houseNrExt=" + houseNrExt + ", countrycode="
                + countrycode + ", companyName=" + companyName + "]";
    }

    /**
     * Builds a new {@link CheckoutPickupAddress.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link CheckoutPickupAddress.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .street(getStreet())
                .zipcode(getZipcode())
                .houseNr(getHouseNr())
                .houseNrExt(getHouseNrExt())
                .countrycode(getCountrycode())
                .companyName(getCompanyName());
        return builder;
    }

    /**
     * Class to build instances of {@link CheckoutPickupAddress}.
     */
    public static class Builder {
        private String street;
        private String zipcode;
        private Integer houseNr;
        private String houseNrExt;
        private String countrycode;
        private String companyName;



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
         * Setter for zipcode.
         * @param  zipcode  String value for zipcode.
         * @return Builder
         */
        public Builder zipcode(String zipcode) {
            this.zipcode = zipcode;
            return this;
        }

        /**
         * Setter for houseNr.
         * @param  houseNr  Integer value for houseNr.
         * @return Builder
         */
        public Builder houseNr(Integer houseNr) {
            this.houseNr = houseNr;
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
         * Setter for countrycode.
         * @param  countrycode  String value for countrycode.
         * @return Builder
         */
        public Builder countrycode(String countrycode) {
            this.countrycode = countrycode;
            return this;
        }

        /**
         * Setter for companyName.
         * @param  companyName  String value for companyName.
         * @return Builder
         */
        public Builder companyName(String companyName) {
            this.companyName = companyName;
            return this;
        }

        /**
         * Builds a new {@link CheckoutPickupAddress} object using the set fields.
         * @return {@link CheckoutPickupAddress}
         */
        public CheckoutPickupAddress build() {
            return new CheckoutPickupAddress(street, zipcode, houseNr, houseNrExt, countrycode,
                    companyName);
        }
    }
}

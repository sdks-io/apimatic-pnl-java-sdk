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
 * This is a model class for PostalcodeCheckAddress type.
 */
public class PostalcodeCheckAddress {
    private String city;
    private String postalCode;
    private String streetName;
    private Integer houseNumber;
    private String houseNumberAddition;
    private List<String> formattedAddress;

    /**
     * Default constructor.
     */
    public PostalcodeCheckAddress() {
    }

    /**
     * Initialization constructor.
     * @param  city  String value for city.
     * @param  postalCode  String value for postalCode.
     * @param  streetName  String value for streetName.
     * @param  houseNumber  Integer value for houseNumber.
     * @param  houseNumberAddition  String value for houseNumberAddition.
     * @param  formattedAddress  List of String value for formattedAddress.
     */
    public PostalcodeCheckAddress(
            String city,
            String postalCode,
            String streetName,
            Integer houseNumber,
            String houseNumberAddition,
            List<String> formattedAddress) {
        this.city = city;
        this.postalCode = postalCode;
        this.streetName = streetName;
        this.houseNumber = houseNumber;
        this.houseNumberAddition = houseNumberAddition;
        this.formattedAddress = formattedAddress;
    }

    /**
     * Getter for City.
     * City of requested address
     * @return Returns the String
     */
    @JsonGetter("city")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCity() {
        return city;
    }

    /**
     * Setter for City.
     * City of requested address
     * @param city Value for String
     */
    @JsonSetter("city")
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Getter for PostalCode.
     * Postalcode of requested address
     * @return Returns the String
     */
    @JsonGetter("postalCode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getPostalCode() {
        return postalCode;
    }

    /**
     * Setter for PostalCode.
     * Postalcode of requested address
     * @param postalCode Value for String
     */
    @JsonSetter("postalCode")
    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    /**
     * Getter for StreetName.
     * Street of requested address
     * @return Returns the String
     */
    @JsonGetter("streetName")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getStreetName() {
        return streetName;
    }

    /**
     * Setter for StreetName.
     * Street of requested address
     * @param streetName Value for String
     */
    @JsonSetter("streetName")
    public void setStreetName(String streetName) {
        this.streetName = streetName;
    }

    /**
     * Getter for HouseNumber.
     * Housenumber of requested address
     * @return Returns the Integer
     */
    @JsonGetter("houseNumber")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Integer getHouseNumber() {
        return houseNumber;
    }

    /**
     * Setter for HouseNumber.
     * Housenumber of requested address
     * @param houseNumber Value for Integer
     */
    @JsonSetter("houseNumber")
    public void setHouseNumber(Integer houseNumber) {
        this.houseNumber = houseNumber;
    }

    /**
     * Getter for HouseNumberAddition.
     * Housenumber addition
     * @return Returns the String
     */
    @JsonGetter("houseNumberAddition")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getHouseNumberAddition() {
        return houseNumberAddition;
    }

    /**
     * Setter for HouseNumberAddition.
     * Housenumber addition
     * @param houseNumberAddition Value for String
     */
    @JsonSetter("houseNumberAddition")
    public void setHouseNumberAddition(String houseNumberAddition) {
        this.houseNumberAddition = houseNumberAddition;
    }

    /**
     * Getter for FormattedAddress.
     * Full formatted address according to PostNL standard (returns each line as a separate string)
     * @return Returns the List of String
     */
    @JsonGetter("formattedAddress")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<String> getFormattedAddress() {
        return formattedAddress;
    }

    /**
     * Setter for FormattedAddress.
     * Full formatted address according to PostNL standard (returns each line as a separate string)
     * @param formattedAddress Value for List of String
     */
    @JsonSetter("formattedAddress")
    public void setFormattedAddress(List<String> formattedAddress) {
        this.formattedAddress = formattedAddress;
    }

    /**
     * Converts this PostalcodeCheckAddress into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "PostalcodeCheckAddress [" + "city=" + city + ", postalCode=" + postalCode
                + ", streetName=" + streetName + ", houseNumber=" + houseNumber
                + ", houseNumberAddition=" + houseNumberAddition + ", formattedAddress="
                + formattedAddress + "]";
    }

    /**
     * Builds a new {@link PostalcodeCheckAddress.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link PostalcodeCheckAddress.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .city(getCity())
                .postalCode(getPostalCode())
                .streetName(getStreetName())
                .houseNumber(getHouseNumber())
                .houseNumberAddition(getHouseNumberAddition())
                .formattedAddress(getFormattedAddress());
        return builder;
    }

    /**
     * Class to build instances of {@link PostalcodeCheckAddress}.
     */
    public static class Builder {
        private String city;
        private String postalCode;
        private String streetName;
        private Integer houseNumber;
        private String houseNumberAddition;
        private List<String> formattedAddress;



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
         * Setter for postalCode.
         * @param  postalCode  String value for postalCode.
         * @return Builder
         */
        public Builder postalCode(String postalCode) {
            this.postalCode = postalCode;
            return this;
        }

        /**
         * Setter for streetName.
         * @param  streetName  String value for streetName.
         * @return Builder
         */
        public Builder streetName(String streetName) {
            this.streetName = streetName;
            return this;
        }

        /**
         * Setter for houseNumber.
         * @param  houseNumber  Integer value for houseNumber.
         * @return Builder
         */
        public Builder houseNumber(Integer houseNumber) {
            this.houseNumber = houseNumber;
            return this;
        }

        /**
         * Setter for houseNumberAddition.
         * @param  houseNumberAddition  String value for houseNumberAddition.
         * @return Builder
         */
        public Builder houseNumberAddition(String houseNumberAddition) {
            this.houseNumberAddition = houseNumberAddition;
            return this;
        }

        /**
         * Setter for formattedAddress.
         * @param  formattedAddress  List of String value for formattedAddress.
         * @return Builder
         */
        public Builder formattedAddress(List<String> formattedAddress) {
            this.formattedAddress = formattedAddress;
            return this;
        }

        /**
         * Builds a new {@link PostalcodeCheckAddress} object using the set fields.
         * @return {@link PostalcodeCheckAddress}
         */
        public PostalcodeCheckAddress build() {
            return new PostalcodeCheckAddress(city, postalCode, streetName, houseNumber,
                    houseNumberAddition, formattedAddress);
        }
    }
}

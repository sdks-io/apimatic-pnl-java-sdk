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
 * This is a model class for LocationsAddress type.
 */
public class LocationsAddress {
    private String city;
    private String countrycode;
    private Integer houseNr;
    private String houseNrExt;
    private String remark;
    private String street;
    private String zipcode;

    /**
     * Default constructor.
     */
    public LocationsAddress() {
    }

    /**
     * Initialization constructor.
     * @param  city  String value for city.
     * @param  countrycode  String value for countrycode.
     * @param  houseNr  Integer value for houseNr.
     * @param  houseNrExt  String value for houseNrExt.
     * @param  remark  String value for remark.
     * @param  street  String value for street.
     * @param  zipcode  String value for zipcode.
     */
    public LocationsAddress(
            String city,
            String countrycode,
            Integer houseNr,
            String houseNrExt,
            String remark,
            String street,
            String zipcode) {
        this.city = city;
        this.countrycode = countrycode;
        this.houseNr = houseNr;
        this.houseNrExt = houseNrExt;
        this.remark = remark;
        this.street = street;
        this.zipcode = zipcode;
    }

    /**
     * Getter for City.
     * The city of the pickup location address
     * @return Returns the String
     */
    @JsonGetter("City")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCity() {
        return city;
    }

    /**
     * Setter for City.
     * The city of the pickup location address
     * @param city Value for String
     */
    @JsonSetter("City")
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Getter for Countrycode.
     * The country of the pickup location address
     * @return Returns the String
     */
    @JsonGetter("Countrycode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCountrycode() {
        return countrycode;
    }

    /**
     * Setter for Countrycode.
     * The country of the pickup location address
     * @param countrycode Value for String
     */
    @JsonSetter("Countrycode")
    public void setCountrycode(String countrycode) {
        this.countrycode = countrycode;
    }

    /**
     * Getter for HouseNr.
     * The house number of the pickup location address
     * @return Returns the Integer
     */
    @JsonGetter("HouseNr")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Integer getHouseNr() {
        return houseNr;
    }

    /**
     * Setter for HouseNr.
     * The house number of the pickup location address
     * @param houseNr Value for Integer
     */
    @JsonSetter("HouseNr")
    public void setHouseNr(Integer houseNr) {
        this.houseNr = houseNr;
    }

    /**
     * Getter for HouseNrExt.
     * The house number extension of the pickup location address
     * @return Returns the String
     */
    @JsonGetter("HouseNrExt")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getHouseNrExt() {
        return houseNrExt;
    }

    /**
     * Setter for HouseNrExt.
     * The house number extension of the pickup location address
     * @param houseNrExt Value for String
     */
    @JsonSetter("HouseNrExt")
    public void setHouseNrExt(String houseNrExt) {
        this.houseNrExt = houseNrExt;
    }

    /**
     * Getter for Remark.
     * Additional information about the pickup location
     * @return Returns the String
     */
    @JsonGetter("Remark")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getRemark() {
        return remark;
    }

    /**
     * Setter for Remark.
     * Additional information about the pickup location
     * @param remark Value for String
     */
    @JsonSetter("Remark")
    public void setRemark(String remark) {
        this.remark = remark;
    }

    /**
     * Getter for Street.
     * The street of the pickup location address
     * @return Returns the String
     */
    @JsonGetter("Street")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getStreet() {
        return street;
    }

    /**
     * Setter for Street.
     * The street of the pickup location address
     * @param street Value for String
     */
    @JsonSetter("Street")
    public void setStreet(String street) {
        this.street = street;
    }

    /**
     * Getter for Zipcode.
     * The zipcode of the pickup location address
     * @return Returns the String
     */
    @JsonGetter("Zipcode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getZipcode() {
        return zipcode;
    }

    /**
     * Setter for Zipcode.
     * The zipcode of the pickup location address
     * @param zipcode Value for String
     */
    @JsonSetter("Zipcode")
    public void setZipcode(String zipcode) {
        this.zipcode = zipcode;
    }

    /**
     * Converts this LocationsAddress into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "LocationsAddress [" + "city=" + city + ", countrycode=" + countrycode + ", houseNr="
                + houseNr + ", houseNrExt=" + houseNrExt + ", remark=" + remark + ", street="
                + street + ", zipcode=" + zipcode + "]";
    }

    /**
     * Builds a new {@link LocationsAddress.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link LocationsAddress.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .city(getCity())
                .countrycode(getCountrycode())
                .houseNr(getHouseNr())
                .houseNrExt(getHouseNrExt())
                .remark(getRemark())
                .street(getStreet())
                .zipcode(getZipcode());
        return builder;
    }

    /**
     * Class to build instances of {@link LocationsAddress}.
     */
    public static class Builder {
        private String city;
        private String countrycode;
        private Integer houseNr;
        private String houseNrExt;
        private String remark;
        private String street;
        private String zipcode;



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
         * Setter for countrycode.
         * @param  countrycode  String value for countrycode.
         * @return Builder
         */
        public Builder countrycode(String countrycode) {
            this.countrycode = countrycode;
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
         * Setter for remark.
         * @param  remark  String value for remark.
         * @return Builder
         */
        public Builder remark(String remark) {
            this.remark = remark;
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
         * Setter for zipcode.
         * @param  zipcode  String value for zipcode.
         * @return Builder
         */
        public Builder zipcode(String zipcode) {
            this.zipcode = zipcode;
            return this;
        }

        /**
         * Builds a new {@link LocationsAddress} object using the set fields.
         * @return {@link LocationsAddress}
         */
        public LocationsAddress build() {
            return new LocationsAddress(city, countrycode, houseNr, houseNrExt, remark, street,
                    zipcode);
        }
    }
}

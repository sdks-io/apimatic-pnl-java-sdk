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
 * This is a model class for ShippingstatusAddress type.
 */
public class ShippingstatusAddress {
    private String firstName;
    private String lastName;
    private String companyName;
    private String departmentName;
    private String countryCode;
    private String zipcode;
    private String region;
    private String district;
    private String city;
    private String street;
    private String houseNumber;
    private String houseNumberSuffix;
    private String building;
    private String floor;
    private String remark;

    /**
     * Default constructor.
     */
    public ShippingstatusAddress() {
    }

    /**
     * Initialization constructor.
     * @param  firstName  String value for firstName.
     * @param  lastName  String value for lastName.
     * @param  companyName  String value for companyName.
     * @param  departmentName  String value for departmentName.
     * @param  countryCode  String value for countryCode.
     * @param  zipcode  String value for zipcode.
     * @param  region  String value for region.
     * @param  district  String value for district.
     * @param  city  String value for city.
     * @param  street  String value for street.
     * @param  houseNumber  String value for houseNumber.
     * @param  houseNumberSuffix  String value for houseNumberSuffix.
     * @param  building  String value for building.
     * @param  floor  String value for floor.
     * @param  remark  String value for remark.
     */
    public ShippingstatusAddress(
            String firstName,
            String lastName,
            String companyName,
            String departmentName,
            String countryCode,
            String zipcode,
            String region,
            String district,
            String city,
            String street,
            String houseNumber,
            String houseNumberSuffix,
            String building,
            String floor,
            String remark) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.companyName = companyName;
        this.departmentName = departmentName;
        this.countryCode = countryCode;
        this.zipcode = zipcode;
        this.region = region;
        this.district = district;
        this.city = city;
        this.street = street;
        this.houseNumber = houseNumber;
        this.houseNumberSuffix = houseNumberSuffix;
        this.building = building;
        this.floor = floor;
        this.remark = remark;
    }

    /**
     * Getter for FirstName.
     * The first name
     * @return Returns the String
     */
    @JsonGetter("FirstName")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getFirstName() {
        return firstName;
    }

    /**
     * Setter for FirstName.
     * The first name
     * @param firstName Value for String
     */
    @JsonSetter("FirstName")
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Getter for LastName.
     * The last name
     * @return Returns the String
     */
    @JsonGetter("LastName")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getLastName() {
        return lastName;
    }

    /**
     * Setter for LastName.
     * The last name
     * @param lastName Value for String
     */
    @JsonSetter("LastName")
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Getter for CompanyName.
     * The company name
     * @return Returns the String
     */
    @JsonGetter("CompanyName")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCompanyName() {
        return companyName;
    }

    /**
     * Setter for CompanyName.
     * The company name
     * @param companyName Value for String
     */
    @JsonSetter("CompanyName")
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    /**
     * Getter for DepartmentName.
     * The department name
     * @return Returns the String
     */
    @JsonGetter("DepartmentName")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getDepartmentName() {
        return departmentName;
    }

    /**
     * Setter for DepartmentName.
     * The department name
     * @param departmentName Value for String
     */
    @JsonSetter("DepartmentName")
    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    /**
     * Getter for CountryCode.
     * The ISO2 country code
     * @return Returns the String
     */
    @JsonGetter("CountryCode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCountryCode() {
        return countryCode;
    }

    /**
     * Setter for CountryCode.
     * The ISO2 country code
     * @param countryCode Value for String
     */
    @JsonSetter("CountryCode")
    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    /**
     * Getter for Zipcode.
     * The zipcode
     * @return Returns the String
     */
    @JsonGetter("Zipcode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getZipcode() {
        return zipcode;
    }

    /**
     * Setter for Zipcode.
     * The zipcode
     * @param zipcode Value for String
     */
    @JsonSetter("Zipcode")
    public void setZipcode(String zipcode) {
        this.zipcode = zipcode;
    }

    /**
     * Getter for Region.
     * The region name
     * @return Returns the String
     */
    @JsonGetter("Region")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getRegion() {
        return region;
    }

    /**
     * Setter for Region.
     * The region name
     * @param region Value for String
     */
    @JsonSetter("Region")
    public void setRegion(String region) {
        this.region = region;
    }

    /**
     * Getter for District.
     * The district name
     * @return Returns the String
     */
    @JsonGetter("District")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getDistrict() {
        return district;
    }

    /**
     * Setter for District.
     * The district name
     * @param district Value for String
     */
    @JsonSetter("District")
    public void setDistrict(String district) {
        this.district = district;
    }

    /**
     * Getter for City.
     * The city name
     * @return Returns the String
     */
    @JsonGetter("City")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCity() {
        return city;
    }

    /**
     * Setter for City.
     * The city name
     * @param city Value for String
     */
    @JsonSetter("City")
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Getter for Street.
     * The street name
     * @return Returns the String
     */
    @JsonGetter("Street")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getStreet() {
        return street;
    }

    /**
     * Setter for Street.
     * The street name
     * @param street Value for String
     */
    @JsonSetter("Street")
    public void setStreet(String street) {
        this.street = street;
    }

    /**
     * Getter for HouseNumber.
     * The house number
     * @return Returns the String
     */
    @JsonGetter("HouseNumber")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getHouseNumber() {
        return houseNumber;
    }

    /**
     * Setter for HouseNumber.
     * The house number
     * @param houseNumber Value for String
     */
    @JsonSetter("HouseNumber")
    public void setHouseNumber(String houseNumber) {
        this.houseNumber = houseNumber;
    }

    /**
     * Getter for HouseNumberSuffix.
     * The house number suffix
     * @return Returns the String
     */
    @JsonGetter("HouseNumberSuffix")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getHouseNumberSuffix() {
        return houseNumberSuffix;
    }

    /**
     * Setter for HouseNumberSuffix.
     * The house number suffix
     * @param houseNumberSuffix Value for String
     */
    @JsonSetter("HouseNumberSuffix")
    public void setHouseNumberSuffix(String houseNumberSuffix) {
        this.houseNumberSuffix = houseNumberSuffix;
    }

    /**
     * Getter for Building.
     * The building name
     * @return Returns the String
     */
    @JsonGetter("Building")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getBuilding() {
        return building;
    }

    /**
     * Setter for Building.
     * The building name
     * @param building Value for String
     */
    @JsonSetter("Building")
    public void setBuilding(String building) {
        this.building = building;
    }

    /**
     * Getter for Floor.
     * The floor of the building
     * @return Returns the String
     */
    @JsonGetter("Floor")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getFloor() {
        return floor;
    }

    /**
     * Setter for Floor.
     * The floor of the building
     * @param floor Value for String
     */
    @JsonSetter("Floor")
    public void setFloor(String floor) {
        this.floor = floor;
    }

    /**
     * Getter for Remark.
     * An additional remark
     * @return Returns the String
     */
    @JsonGetter("Remark")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getRemark() {
        return remark;
    }

    /**
     * Setter for Remark.
     * An additional remark
     * @param remark Value for String
     */
    @JsonSetter("Remark")
    public void setRemark(String remark) {
        this.remark = remark;
    }

    /**
     * Converts this ShippingstatusAddress into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "ShippingstatusAddress [" + "firstName=" + firstName + ", lastName=" + lastName
                + ", companyName=" + companyName + ", departmentName=" + departmentName
                + ", countryCode=" + countryCode + ", zipcode=" + zipcode + ", region=" + region
                + ", district=" + district + ", city=" + city + ", street=" + street
                + ", houseNumber=" + houseNumber + ", houseNumberSuffix=" + houseNumberSuffix
                + ", building=" + building + ", floor=" + floor + ", remark=" + remark + "]";
    }

    /**
     * Builds a new {@link ShippingstatusAddress.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link ShippingstatusAddress.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .firstName(getFirstName())
                .lastName(getLastName())
                .companyName(getCompanyName())
                .departmentName(getDepartmentName())
                .countryCode(getCountryCode())
                .zipcode(getZipcode())
                .region(getRegion())
                .district(getDistrict())
                .city(getCity())
                .street(getStreet())
                .houseNumber(getHouseNumber())
                .houseNumberSuffix(getHouseNumberSuffix())
                .building(getBuilding())
                .floor(getFloor())
                .remark(getRemark());
        return builder;
    }

    /**
     * Class to build instances of {@link ShippingstatusAddress}.
     */
    public static class Builder {
        private String firstName;
        private String lastName;
        private String companyName;
        private String departmentName;
        private String countryCode;
        private String zipcode;
        private String region;
        private String district;
        private String city;
        private String street;
        private String houseNumber;
        private String houseNumberSuffix;
        private String building;
        private String floor;
        private String remark;



        /**
         * Setter for firstName.
         * @param  firstName  String value for firstName.
         * @return Builder
         */
        public Builder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        /**
         * Setter for lastName.
         * @param  lastName  String value for lastName.
         * @return Builder
         */
        public Builder lastName(String lastName) {
            this.lastName = lastName;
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
         * Setter for departmentName.
         * @param  departmentName  String value for departmentName.
         * @return Builder
         */
        public Builder departmentName(String departmentName) {
            this.departmentName = departmentName;
            return this;
        }

        /**
         * Setter for countryCode.
         * @param  countryCode  String value for countryCode.
         * @return Builder
         */
        public Builder countryCode(String countryCode) {
            this.countryCode = countryCode;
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
         * Setter for region.
         * @param  region  String value for region.
         * @return Builder
         */
        public Builder region(String region) {
            this.region = region;
            return this;
        }

        /**
         * Setter for district.
         * @param  district  String value for district.
         * @return Builder
         */
        public Builder district(String district) {
            this.district = district;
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
         * Setter for street.
         * @param  street  String value for street.
         * @return Builder
         */
        public Builder street(String street) {
            this.street = street;
            return this;
        }

        /**
         * Setter for houseNumber.
         * @param  houseNumber  String value for houseNumber.
         * @return Builder
         */
        public Builder houseNumber(String houseNumber) {
            this.houseNumber = houseNumber;
            return this;
        }

        /**
         * Setter for houseNumberSuffix.
         * @param  houseNumberSuffix  String value for houseNumberSuffix.
         * @return Builder
         */
        public Builder houseNumberSuffix(String houseNumberSuffix) {
            this.houseNumberSuffix = houseNumberSuffix;
            return this;
        }

        /**
         * Setter for building.
         * @param  building  String value for building.
         * @return Builder
         */
        public Builder building(String building) {
            this.building = building;
            return this;
        }

        /**
         * Setter for floor.
         * @param  floor  String value for floor.
         * @return Builder
         */
        public Builder floor(String floor) {
            this.floor = floor;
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
         * Builds a new {@link ShippingstatusAddress} object using the set fields.
         * @return {@link ShippingstatusAddress}
         */
        public ShippingstatusAddress build() {
            return new ShippingstatusAddress(firstName, lastName, companyName, departmentName,
                    countryCode, zipcode, region, district, city, street, houseNumber,
                    houseNumberSuffix, building, floor, remark);
        }
    }
}

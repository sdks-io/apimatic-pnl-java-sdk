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
 * This is a model class for CustomerAddress type.
 */
public class CustomerAddress {
    private String addressType;
    private String area;
    private String buildingname;
    private String city;
    private String companyName;
    private String countrycode;
    private String department;
    private String doorcode;
    private String firstName;
    private String floor;
    private String houseNr;
    private String houseNrExt;
    private String name;
    private String region;
    private String street;
    private String streetHouseNrExt;
    private String zipcode;

    /**
     * Default constructor.
     */
    public CustomerAddress() {
    }

    /**
     * Initialization constructor.
     * @param  addressType  String value for addressType.
     * @param  city  String value for city.
     * @param  countrycode  String value for countrycode.
     * @param  area  String value for area.
     * @param  buildingname  String value for buildingname.
     * @param  companyName  String value for companyName.
     * @param  department  String value for department.
     * @param  doorcode  String value for doorcode.
     * @param  firstName  String value for firstName.
     * @param  floor  String value for floor.
     * @param  houseNr  String value for houseNr.
     * @param  houseNrExt  String value for houseNrExt.
     * @param  name  String value for name.
     * @param  region  String value for region.
     * @param  street  String value for street.
     * @param  streetHouseNrExt  String value for streetHouseNrExt.
     * @param  zipcode  String value for zipcode.
     */
    public CustomerAddress(
            String addressType,
            String city,
            String countrycode,
            String area,
            String buildingname,
            String companyName,
            String department,
            String doorcode,
            String firstName,
            String floor,
            String houseNr,
            String houseNrExt,
            String name,
            String region,
            String street,
            String streetHouseNrExt,
            String zipcode) {
        this.addressType = addressType;
        this.area = area;
        this.buildingname = buildingname;
        this.city = city;
        this.companyName = companyName;
        this.countrycode = countrycode;
        this.department = department;
        this.doorcode = doorcode;
        this.firstName = firstName;
        this.floor = floor;
        this.houseNr = houseNr;
        this.houseNrExt = houseNrExt;
        this.name = name;
        this.region = region;
        this.street = street;
        this.streetHouseNrExt = streetHouseNrExt;
        this.zipcode = zipcode;
    }

    /**
     * Getter for AddressType.
     * Address 02 is mandatory. It can either be placed in the Customer segment or in the Shipment
     * segment. Note that if you put it in the Shipment segment, it should go into all Shipment
     * segments.
     * @return Returns the String
     */
    @JsonGetter("AddressType")
    public String getAddressType() {
        return addressType;
    }

    /**
     * Setter for AddressType.
     * Address 02 is mandatory. It can either be placed in the Customer segment or in the Shipment
     * segment. Note that if you put it in the Shipment segment, it should go into all Shipment
     * segments.
     * @param addressType Value for String
     */
    @JsonSetter("AddressType")
    public void setAddressType(String addressType) {
        this.addressType = addressType;
    }

    /**
     * Getter for Area.
     * Area of the address
     * @return Returns the String
     */
    @JsonGetter("Area")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getArea() {
        return area;
    }

    /**
     * Setter for Area.
     * Area of the address
     * @param area Value for String
     */
    @JsonSetter("Area")
    public void setArea(String area) {
        this.area = area;
    }

    /**
     * Getter for Buildingname.
     * Building name of the address
     * @return Returns the String
     */
    @JsonGetter("Buildingname")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getBuildingname() {
        return buildingname;
    }

    /**
     * Setter for Buildingname.
     * Building name of the address
     * @param buildingname Value for String
     */
    @JsonSetter("Buildingname")
    public void setBuildingname(String buildingname) {
        this.buildingname = buildingname;
    }

    /**
     * Getter for City.
     * City of the address
     * @return Returns the String
     */
    @JsonGetter("City")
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
     * Getter for CompanyName.
     * This field has a dependency with the field Name. One of both fields must be filled mandatory;
     * using both fields is also allowed. Mandatory when AddressType is 09.
     * @return Returns the String
     */
    @JsonGetter("CompanyName")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCompanyName() {
        return companyName;
    }

    /**
     * Setter for CompanyName.
     * This field has a dependency with the field Name. One of both fields must be filled mandatory;
     * using both fields is also allowed. Mandatory when AddressType is 09.
     * @param companyName Value for String
     */
    @JsonSetter("CompanyName")
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    /**
     * Getter for Countrycode.
     * The ISO2 country codes
     * @return Returns the String
     */
    @JsonGetter("Countrycode")
    public String getCountrycode() {
        return countrycode;
    }

    /**
     * Setter for Countrycode.
     * The ISO2 country codes
     * @param countrycode Value for String
     */
    @JsonSetter("Countrycode")
    public void setCountrycode(String countrycode) {
        this.countrycode = countrycode;
    }

    /**
     * Getter for Department.
     * Send to specific department of a company
     * @return Returns the String
     */
    @JsonGetter("Department")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getDepartment() {
        return department;
    }

    /**
     * Setter for Department.
     * Send to specific department of a company
     * @param department Value for String
     */
    @JsonSetter("Department")
    public void setDepartment(String department) {
        this.department = department;
    }

    /**
     * Getter for Doorcode.
     * Door code of address. Mandatory for some international shipments.
     * @return Returns the String
     */
    @JsonGetter("Doorcode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getDoorcode() {
        return doorcode;
    }

    /**
     * Setter for Doorcode.
     * Door code of address. Mandatory for some international shipments.
     * @param doorcode Value for String
     */
    @JsonSetter("Doorcode")
    public void setDoorcode(String doorcode) {
        this.doorcode = doorcode;
    }

    /**
     * Getter for FirstName.
     * Remark: please add FirstName and Name (lastname) of the receiver to improve the parcel
     * tracking experience of your customer.
     * @return Returns the String
     */
    @JsonGetter("FirstName")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getFirstName() {
        return firstName;
    }

    /**
     * Setter for FirstName.
     * Remark: please add FirstName and Name (lastname) of the receiver to improve the parcel
     * tracking experience of your customer.
     * @param firstName Value for String
     */
    @JsonSetter("FirstName")
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Getter for Floor.
     * Send to specific floor of a company
     * @return Returns the String
     */
    @JsonGetter("Floor")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getFloor() {
        return floor;
    }

    /**
     * Setter for Floor.
     * Send to specific floor of a company
     * @param floor Value for String
     */
    @JsonSetter("Floor")
    public void setFloor(String floor) {
        this.floor = floor;
    }

    /**
     * Getter for HouseNr.
     * Mandatory for shipments to Benelux. Max. length is 5 characters (only for Benelux addresses).
     * For Benelux addresses,this field should always be numeric.
     * @return Returns the String
     */
    @JsonGetter("HouseNr")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getHouseNr() {
        return houseNr;
    }

    /**
     * Setter for HouseNr.
     * Mandatory for shipments to Benelux. Max. length is 5 characters (only for Benelux addresses).
     * For Benelux addresses,this field should always be numeric.
     * @param houseNr Value for String
     */
    @JsonSetter("HouseNr")
    public void setHouseNr(String houseNr) {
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
     * Getter for Name.
     * Last name of person. This field has a dependency with the field CompanyName. One of both
     * fields must be filled mandatory; using both fields is also allowed. Remark: please add
     * FirstName and Name (lastname) of the receiver to improve the parcel tracking experience of
     * your customer.
     * @return Returns the String
     */
    @JsonGetter("Name")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getName() {
        return name;
    }

    /**
     * Setter for Name.
     * Last name of person. This field has a dependency with the field CompanyName. One of both
     * fields must be filled mandatory; using both fields is also allowed. Remark: please add
     * FirstName and Name (lastname) of the receiver to improve the parcel tracking experience of
     * your customer.
     * @param name Value for String
     */
    @JsonSetter("Name")
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Getter for Region.
     * Region of the address
     * @return Returns the String
     */
    @JsonGetter("Region")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getRegion() {
        return region;
    }

    /**
     * Setter for Region.
     * Region of the address
     * @param region Value for String
     */
    @JsonSetter("Region")
    public void setRegion(String region) {
        this.region = region;
    }

    /**
     * Getter for Street.
     * This field has a dependency with the field StreetHouseNrExt. One of both fields must be
     * filled mandatory; using both fields simultaneously is discouraged.
     * @return Returns the String
     */
    @JsonGetter("Street")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getStreet() {
        return street;
    }

    /**
     * Setter for Street.
     * This field has a dependency with the field StreetHouseNrExt. One of both fields must be
     * filled mandatory; using both fields simultaneously is discouraged.
     * @param street Value for String
     */
    @JsonSetter("Street")
    public void setStreet(String street) {
        this.street = street;
    }

    /**
     * Getter for StreetHouseNrExt.
     * Combination of Street, HouseNr and HouseNrExt. Please see
     * [Guidelines](https://developer.postnl.nl/docs/#/http/api-endpoints/send-track/confirming/guidelines)
     * for the explanation.
     * @return Returns the String
     */
    @JsonGetter("StreetHouseNrExt")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getStreetHouseNrExt() {
        return streetHouseNrExt;
    }

    /**
     * Setter for StreetHouseNrExt.
     * Combination of Street, HouseNr and HouseNrExt. Please see
     * [Guidelines](https://developer.postnl.nl/docs/#/http/api-endpoints/send-track/confirming/guidelines)
     * for the explanation.
     * @param streetHouseNrExt Value for String
     */
    @JsonSetter("StreetHouseNrExt")
    public void setStreetHouseNrExt(String streetHouseNrExt) {
        this.streetHouseNrExt = streetHouseNrExt;
    }

    /**
     * Getter for Zipcode.
     * Zipcode of the address. Mandatory for shipments to Benelux. Max length (NL) 6
     * characters,(BE;LU) 4 numeric characters
     * @return Returns the String
     */
    @JsonGetter("Zipcode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getZipcode() {
        return zipcode;
    }

    /**
     * Setter for Zipcode.
     * Zipcode of the address. Mandatory for shipments to Benelux. Max length (NL) 6
     * characters,(BE;LU) 4 numeric characters
     * @param zipcode Value for String
     */
    @JsonSetter("Zipcode")
    public void setZipcode(String zipcode) {
        this.zipcode = zipcode;
    }

    /**
     * Converts this CustomerAddress into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "CustomerAddress [" + "addressType=" + addressType + ", city=" + city
                + ", countrycode=" + countrycode + ", area=" + area + ", buildingname="
                + buildingname + ", companyName=" + companyName + ", department=" + department
                + ", doorcode=" + doorcode + ", firstName=" + firstName + ", floor=" + floor
                + ", houseNr=" + houseNr + ", houseNrExt=" + houseNrExt + ", name=" + name
                + ", region=" + region + ", street=" + street + ", streetHouseNrExt="
                + streetHouseNrExt + ", zipcode=" + zipcode + "]";
    }

    /**
     * Builds a new {@link CustomerAddress.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link CustomerAddress.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder(addressType, city, countrycode)
                .area(getArea())
                .buildingname(getBuildingname())
                .companyName(getCompanyName())
                .department(getDepartment())
                .doorcode(getDoorcode())
                .firstName(getFirstName())
                .floor(getFloor())
                .houseNr(getHouseNr())
                .houseNrExt(getHouseNrExt())
                .name(getName())
                .region(getRegion())
                .street(getStreet())
                .streetHouseNrExt(getStreetHouseNrExt())
                .zipcode(getZipcode());
        return builder;
    }

    /**
     * Class to build instances of {@link CustomerAddress}.
     */
    public static class Builder {
        private String addressType;
        private String city;
        private String countrycode;
        private String area;
        private String buildingname;
        private String companyName;
        private String department;
        private String doorcode;
        private String firstName;
        private String floor;
        private String houseNr;
        private String houseNrExt;
        private String name;
        private String region;
        private String street;
        private String streetHouseNrExt;
        private String zipcode;

        /**
         * Initialization constructor.
         */
        public Builder() {
        }

        /**
         * Initialization constructor.
         * @param  addressType  String value for addressType.
         * @param  city  String value for city.
         * @param  countrycode  String value for countrycode.
         */
        public Builder(String addressType, String city, String countrycode) {
            this.addressType = addressType;
            this.city = city;
            this.countrycode = countrycode;
        }

        /**
         * Setter for addressType.
         * @param  addressType  String value for addressType.
         * @return Builder
         */
        public Builder addressType(String addressType) {
            this.addressType = addressType;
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
         * Setter for countrycode.
         * @param  countrycode  String value for countrycode.
         * @return Builder
         */
        public Builder countrycode(String countrycode) {
            this.countrycode = countrycode;
            return this;
        }

        /**
         * Setter for area.
         * @param  area  String value for area.
         * @return Builder
         */
        public Builder area(String area) {
            this.area = area;
            return this;
        }

        /**
         * Setter for buildingname.
         * @param  buildingname  String value for buildingname.
         * @return Builder
         */
        public Builder buildingname(String buildingname) {
            this.buildingname = buildingname;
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
         * Setter for department.
         * @param  department  String value for department.
         * @return Builder
         */
        public Builder department(String department) {
            this.department = department;
            return this;
        }

        /**
         * Setter for doorcode.
         * @param  doorcode  String value for doorcode.
         * @return Builder
         */
        public Builder doorcode(String doorcode) {
            this.doorcode = doorcode;
            return this;
        }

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
         * Setter for floor.
         * @param  floor  String value for floor.
         * @return Builder
         */
        public Builder floor(String floor) {
            this.floor = floor;
            return this;
        }

        /**
         * Setter for houseNr.
         * @param  houseNr  String value for houseNr.
         * @return Builder
         */
        public Builder houseNr(String houseNr) {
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
         * Setter for name.
         * @param  name  String value for name.
         * @return Builder
         */
        public Builder name(String name) {
            this.name = name;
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
         * Setter for street.
         * @param  street  String value for street.
         * @return Builder
         */
        public Builder street(String street) {
            this.street = street;
            return this;
        }

        /**
         * Setter for streetHouseNrExt.
         * @param  streetHouseNrExt  String value for streetHouseNrExt.
         * @return Builder
         */
        public Builder streetHouseNrExt(String streetHouseNrExt) {
            this.streetHouseNrExt = streetHouseNrExt;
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
         * Builds a new {@link CustomerAddress} object using the set fields.
         * @return {@link CustomerAddress}
         */
        public CustomerAddress build() {
            return new CustomerAddress(addressType, city, countrycode, area, buildingname,
                    companyName, department, doorcode, firstName, floor, houseNr, houseNrExt, name,
                    region, street, streetHouseNrExt, zipcode);
        }
    }
}

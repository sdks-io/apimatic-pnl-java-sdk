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
 * This is a model class for CheckoutLocation type.
 */
public class CheckoutLocation {
    private CheckoutPickupAddress address;
    private String pickupTime;
    private OpeningHours openingHours;
    private Integer distance;
    private String locationCode;
    private String partnerID;
    private Sustainability sustainability;

    /**
     * Default constructor.
     */
    public CheckoutLocation() {
    }

    /**
     * Initialization constructor.
     * @param  address  CheckoutPickupAddress value for address.
     * @param  pickupTime  String value for pickupTime.
     * @param  openingHours  OpeningHours value for openingHours.
     * @param  distance  Integer value for distance.
     * @param  locationCode  String value for locationCode.
     * @param  partnerID  String value for partnerID.
     * @param  sustainability  Sustainability value for sustainability.
     */
    public CheckoutLocation(
            CheckoutPickupAddress address,
            String pickupTime,
            OpeningHours openingHours,
            Integer distance,
            String locationCode,
            String partnerID,
            Sustainability sustainability) {
        this.address = address;
        this.pickupTime = pickupTime;
        this.openingHours = openingHours;
        this.distance = distance;
        this.locationCode = locationCode;
        this.partnerID = partnerID;
        this.sustainability = sustainability;
    }

    /**
     * Getter for Address.
     * The pickup location address
     * @return Returns the CheckoutPickupAddress
     */
    @JsonGetter("Address")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public CheckoutPickupAddress getAddress() {
        return address;
    }

    /**
     * Setter for Address.
     * The pickup location address
     * @param address Value for CheckoutPickupAddress
     */
    @JsonSetter("Address")
    public void setAddress(CheckoutPickupAddress address) {
        this.address = address;
    }

    /**
     * Getter for PickupTime.
     * Time from when the parcel can be retrieved at the pickup location
     * @return Returns the String
     */
    @JsonGetter("PickupTime")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getPickupTime() {
        return pickupTime;
    }

    /**
     * Setter for PickupTime.
     * Time from when the parcel can be retrieved at the pickup location
     * @param pickupTime Value for String
     */
    @JsonSetter("PickupTime")
    public void setPickupTime(String pickupTime) {
        this.pickupTime = pickupTime;
    }

    /**
     * Getter for OpeningHours.
     * The standard opening hours of the pickup location
     * @return Returns the OpeningHours
     */
    @JsonGetter("OpeningHours")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public OpeningHours getOpeningHours() {
        return openingHours;
    }

    /**
     * Setter for OpeningHours.
     * The standard opening hours of the pickup location
     * @param openingHours Value for OpeningHours
     */
    @JsonSetter("OpeningHours")
    public void setOpeningHours(OpeningHours openingHours) {
        this.openingHours = openingHours;
    }

    /**
     * Getter for Distance.
     * The calculated distance (in meters) between the location specified and the address provided
     * in the request
     * @return Returns the Integer
     */
    @JsonGetter("Distance")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Integer getDistance() {
        return distance;
    }

    /**
     * Setter for Distance.
     * The calculated distance (in meters) between the location specified and the address provided
     * in the request
     * @param distance Value for Integer
     */
    @JsonSetter("Distance")
    public void setDistance(Integer distance) {
        this.distance = distance;
    }

    /**
     * Getter for LocationCode.
     * The location identifier
     * @return Returns the String
     */
    @JsonGetter("LocationCode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getLocationCode() {
        return locationCode;
    }

    /**
     * Setter for LocationCode.
     * The location identifier
     * @param locationCode Value for String
     */
    @JsonSetter("LocationCode")
    public void setLocationCode(String locationCode) {
        this.locationCode = locationCode;
    }

    /**
     * Getter for PartnerID.
     * The partner identifier; not used anymore
     * @return Returns the String
     */
    @JsonGetter("PartnerID")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getPartnerID() {
        return partnerID;
    }

    /**
     * Setter for PartnerID.
     * The partner identifier; not used anymore
     * @param partnerID Value for String
     */
    @JsonSetter("PartnerID")
    public void setPartnerID(String partnerID) {
        this.partnerID = partnerID;
    }

    /**
     * Getter for Sustainability.
     * Sustainability score; see [Sustainability
     * codes](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/sustainability-codes)
     * for possible values.
     * @return Returns the Sustainability
     */
    @JsonGetter("Sustainability")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Sustainability getSustainability() {
        return sustainability;
    }

    /**
     * Setter for Sustainability.
     * Sustainability score; see [Sustainability
     * codes](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/sustainability-codes)
     * for possible values.
     * @param sustainability Value for Sustainability
     */
    @JsonSetter("Sustainability")
    public void setSustainability(Sustainability sustainability) {
        this.sustainability = sustainability;
    }

    /**
     * Converts this CheckoutLocation into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "CheckoutLocation [" + "address=" + address + ", pickupTime=" + pickupTime
                + ", openingHours=" + openingHours + ", distance=" + distance + ", locationCode="
                + locationCode + ", partnerID=" + partnerID + ", sustainability=" + sustainability
                + "]";
    }

    /**
     * Builds a new {@link CheckoutLocation.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link CheckoutLocation.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .address(getAddress())
                .pickupTime(getPickupTime())
                .openingHours(getOpeningHours())
                .distance(getDistance())
                .locationCode(getLocationCode())
                .partnerID(getPartnerID())
                .sustainability(getSustainability());
        return builder;
    }

    /**
     * Class to build instances of {@link CheckoutLocation}.
     */
    public static class Builder {
        private CheckoutPickupAddress address;
        private String pickupTime;
        private OpeningHours openingHours;
        private Integer distance;
        private String locationCode;
        private String partnerID;
        private Sustainability sustainability;



        /**
         * Setter for address.
         * @param  address  CheckoutPickupAddress value for address.
         * @return Builder
         */
        public Builder address(CheckoutPickupAddress address) {
            this.address = address;
            return this;
        }

        /**
         * Setter for pickupTime.
         * @param  pickupTime  String value for pickupTime.
         * @return Builder
         */
        public Builder pickupTime(String pickupTime) {
            this.pickupTime = pickupTime;
            return this;
        }

        /**
         * Setter for openingHours.
         * @param  openingHours  OpeningHours value for openingHours.
         * @return Builder
         */
        public Builder openingHours(OpeningHours openingHours) {
            this.openingHours = openingHours;
            return this;
        }

        /**
         * Setter for distance.
         * @param  distance  Integer value for distance.
         * @return Builder
         */
        public Builder distance(Integer distance) {
            this.distance = distance;
            return this;
        }

        /**
         * Setter for locationCode.
         * @param  locationCode  String value for locationCode.
         * @return Builder
         */
        public Builder locationCode(String locationCode) {
            this.locationCode = locationCode;
            return this;
        }

        /**
         * Setter for partnerID.
         * @param  partnerID  String value for partnerID.
         * @return Builder
         */
        public Builder partnerID(String partnerID) {
            this.partnerID = partnerID;
            return this;
        }

        /**
         * Setter for sustainability.
         * @param  sustainability  Sustainability value for sustainability.
         * @return Builder
         */
        public Builder sustainability(Sustainability sustainability) {
            this.sustainability = sustainability;
            return this;
        }

        /**
         * Builds a new {@link CheckoutLocation} object using the set fields.
         * @return {@link CheckoutLocation}
         */
        public CheckoutLocation build() {
            return new CheckoutLocation(address, pickupTime, openingHours, distance, locationCode,
                    partnerID, sustainability);
        }
    }
}

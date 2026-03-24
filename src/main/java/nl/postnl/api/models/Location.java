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
 * This is a model class for Location type.
 */
public class Location {
    private LocationsAddress address;
    private DeliveryOptions deliveryOptions;
    private Integer distance;
    private Double latitude;
    private Integer locationCode;
    private Double longitude;
    private String name;
    private LocationsOpeningHours openingHours;
    private Sustainability sustainability;
    private String partnerName;
    private String retailNetworkID;

    /**
     * Default constructor.
     */
    public Location() {
    }

    /**
     * Initialization constructor.
     * @param  address  LocationsAddress value for address.
     * @param  deliveryOptions  DeliveryOptions value for deliveryOptions.
     * @param  distance  Integer value for distance.
     * @param  latitude  Double value for latitude.
     * @param  locationCode  Integer value for locationCode.
     * @param  longitude  Double value for longitude.
     * @param  name  String value for name.
     * @param  openingHours  LocationsOpeningHours value for openingHours.
     * @param  sustainability  Sustainability value for sustainability.
     * @param  partnerName  String value for partnerName.
     * @param  retailNetworkID  String value for retailNetworkID.
     */
    public Location(
            LocationsAddress address,
            DeliveryOptions deliveryOptions,
            Integer distance,
            Double latitude,
            Integer locationCode,
            Double longitude,
            String name,
            LocationsOpeningHours openingHours,
            Sustainability sustainability,
            String partnerName,
            String retailNetworkID) {
        this.address = address;
        this.deliveryOptions = deliveryOptions;
        this.distance = distance;
        this.latitude = latitude;
        this.locationCode = locationCode;
        this.longitude = longitude;
        this.name = name;
        this.openingHours = openingHours;
        this.sustainability = sustainability;
        this.partnerName = partnerName;
        this.retailNetworkID = retailNetworkID;
    }

    /**
     * Getter for Address.
     * @return Returns the LocationsAddress
     */
    @JsonGetter("Address")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public LocationsAddress getAddress() {
        return address;
    }

    /**
     * Setter for Address.
     * @param address Value for LocationsAddress
     */
    @JsonSetter("Address")
    public void setAddress(LocationsAddress address) {
        this.address = address;
    }

    /**
     * Getter for DeliveryOptions.
     * The options belonging to the pickup location. The delivery options RETA, UL, PU, DO, BW, RT
     * and BWUL can be shown in the response. Please ignore these codes. These codes are internal
     * PostNL codes.
     * @return Returns the DeliveryOptions
     */
    @JsonGetter("DeliveryOptions")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public DeliveryOptions getDeliveryOptions() {
        return deliveryOptions;
    }

    /**
     * Setter for DeliveryOptions.
     * The options belonging to the pickup location. The delivery options RETA, UL, PU, DO, BW, RT
     * and BWUL can be shown in the response. Please ignore these codes. These codes are internal
     * PostNL codes.
     * @param deliveryOptions Value for DeliveryOptions
     */
    @JsonSetter("DeliveryOptions")
    public void setDeliveryOptions(DeliveryOptions deliveryOptions) {
        this.deliveryOptions = deliveryOptions;
    }

    /**
     * Getter for Distance.
     * The distance from the address/coordinates provided in the request to the pickup location
     * returned. Distance in meters.
     * @return Returns the Integer
     */
    @JsonGetter("Distance")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Integer getDistance() {
        return distance;
    }

    /**
     * Setter for Distance.
     * The distance from the address/coordinates provided in the request to the pickup location
     * returned. Distance in meters.
     * @param distance Value for Integer
     */
    @JsonSetter("Distance")
    public void setDistance(Integer distance) {
        this.distance = distance;
    }

    /**
     * Getter for Latitude.
     * The latitude of the pickup location
     * @return Returns the Double
     */
    @JsonGetter("Latitude")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Double getLatitude() {
        return latitude;
    }

    /**
     * Setter for Latitude.
     * The latitude of the pickup location
     * @param latitude Value for Double
     */
    @JsonSetter("Latitude")
    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    /**
     * Getter for LocationCode.
     * The pickup location identifier
     * @return Returns the Integer
     */
    @JsonGetter("LocationCode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Integer getLocationCode() {
        return locationCode;
    }

    /**
     * Setter for LocationCode.
     * The pickup location identifier
     * @param locationCode Value for Integer
     */
    @JsonSetter("LocationCode")
    public void setLocationCode(Integer locationCode) {
        this.locationCode = locationCode;
    }

    /**
     * Getter for Longitude.
     * The longitude of the pickup location
     * @return Returns the Double
     */
    @JsonGetter("Longitude")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Double getLongitude() {
        return longitude;
    }

    /**
     * Setter for Longitude.
     * The longitude of the pickup location
     * @param longitude Value for Double
     */
    @JsonSetter("Longitude")
    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    /**
     * Getter for Name.
     * The name of the pickup location
     * @return Returns the String
     */
    @JsonGetter("Name")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getName() {
        return name;
    }

    /**
     * Setter for Name.
     * The name of the pickup location
     * @param name Value for String
     */
    @JsonSetter("Name")
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Getter for OpeningHours.
     * The standard opening times of the pickup location
     * @return Returns the LocationsOpeningHours
     */
    @JsonGetter("OpeningHours")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public LocationsOpeningHours getOpeningHours() {
        return openingHours;
    }

    /**
     * Setter for OpeningHours.
     * The standard opening times of the pickup location
     * @param openingHours Value for LocationsOpeningHours
     */
    @JsonSetter("OpeningHours")
    public void setOpeningHours(LocationsOpeningHours openingHours) {
        this.openingHours = openingHours;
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
     * Getter for PartnerName.
     * The partner name belonging to the pickup location. Can be ignored, no longer used.
     * @return Returns the String
     */
    @JsonGetter("PartnerName")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getPartnerName() {
        return partnerName;
    }

    /**
     * Setter for PartnerName.
     * The partner name belonging to the pickup location. Can be ignored, no longer used.
     * @param partnerName Value for String
     */
    @JsonSetter("PartnerName")
    public void setPartnerName(String partnerName) {
        this.partnerName = partnerName;
    }

    /**
     * Getter for RetailNetworkID.
     * The retail network belonging to the pickup location. Can be ignored, no longer used
     * @return Returns the String
     */
    @JsonGetter("RetailNetworkID")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getRetailNetworkID() {
        return retailNetworkID;
    }

    /**
     * Setter for RetailNetworkID.
     * The retail network belonging to the pickup location. Can be ignored, no longer used
     * @param retailNetworkID Value for String
     */
    @JsonSetter("RetailNetworkID")
    public void setRetailNetworkID(String retailNetworkID) {
        this.retailNetworkID = retailNetworkID;
    }

    /**
     * Converts this Location into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "Location [" + "address=" + address + ", deliveryOptions=" + deliveryOptions
                + ", distance=" + distance + ", latitude=" + latitude + ", locationCode="
                + locationCode + ", longitude=" + longitude + ", name=" + name + ", openingHours="
                + openingHours + ", sustainability=" + sustainability + ", partnerName="
                + partnerName + ", retailNetworkID=" + retailNetworkID + "]";
    }

    /**
     * Builds a new {@link Location.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link Location.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .address(getAddress())
                .deliveryOptions(getDeliveryOptions())
                .distance(getDistance())
                .latitude(getLatitude())
                .locationCode(getLocationCode())
                .longitude(getLongitude())
                .name(getName())
                .openingHours(getOpeningHours())
                .sustainability(getSustainability())
                .partnerName(getPartnerName())
                .retailNetworkID(getRetailNetworkID());
        return builder;
    }

    /**
     * Class to build instances of {@link Location}.
     */
    public static class Builder {
        private LocationsAddress address;
        private DeliveryOptions deliveryOptions;
        private Integer distance;
        private Double latitude;
        private Integer locationCode;
        private Double longitude;
        private String name;
        private LocationsOpeningHours openingHours;
        private Sustainability sustainability;
        private String partnerName;
        private String retailNetworkID;



        /**
         * Setter for address.
         * @param  address  LocationsAddress value for address.
         * @return Builder
         */
        public Builder address(LocationsAddress address) {
            this.address = address;
            return this;
        }

        /**
         * Setter for deliveryOptions.
         * @param  deliveryOptions  DeliveryOptions value for deliveryOptions.
         * @return Builder
         */
        public Builder deliveryOptions(DeliveryOptions deliveryOptions) {
            this.deliveryOptions = deliveryOptions;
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
         * Setter for latitude.
         * @param  latitude  Double value for latitude.
         * @return Builder
         */
        public Builder latitude(Double latitude) {
            this.latitude = latitude;
            return this;
        }

        /**
         * Setter for locationCode.
         * @param  locationCode  Integer value for locationCode.
         * @return Builder
         */
        public Builder locationCode(Integer locationCode) {
            this.locationCode = locationCode;
            return this;
        }

        /**
         * Setter for longitude.
         * @param  longitude  Double value for longitude.
         * @return Builder
         */
        public Builder longitude(Double longitude) {
            this.longitude = longitude;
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
         * Setter for openingHours.
         * @param  openingHours  LocationsOpeningHours value for openingHours.
         * @return Builder
         */
        public Builder openingHours(LocationsOpeningHours openingHours) {
            this.openingHours = openingHours;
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
         * Setter for partnerName.
         * @param  partnerName  String value for partnerName.
         * @return Builder
         */
        public Builder partnerName(String partnerName) {
            this.partnerName = partnerName;
            return this;
        }

        /**
         * Setter for retailNetworkID.
         * @param  retailNetworkID  String value for retailNetworkID.
         * @return Builder
         */
        public Builder retailNetworkID(String retailNetworkID) {
            this.retailNetworkID = retailNetworkID;
            return this;
        }

        /**
         * Builds a new {@link Location} object using the set fields.
         * @return {@link Location}
         */
        public Location build() {
            return new Location(address, deliveryOptions, distance, latitude, locationCode,
                    longitude, name, openingHours, sustainability, partnerName, retailNetworkID);
        }
    }
}

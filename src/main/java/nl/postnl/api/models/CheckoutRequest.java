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
 * This is a model class for CheckoutRequest type.
 */
public class CheckoutRequest {
    private String orderDate;
    private Integer shippingDuration;
    private List<CheckoutCutOffTime> cutOffTimes;
    private Boolean holidaySorting;
    private List<CheckoutOptionEnum> options;
    private int locations;
    private int days;
    private List<CheckoutAddress> addresses;

    /**
     * Default constructor.
     */
    public CheckoutRequest() {
    }

    /**
     * Initialization constructor.
     * @param  orderDate  String value for orderDate.
     * @param  cutOffTimes  List of CheckoutCutOffTime value for cutOffTimes.
     * @param  options  List of CheckoutOptionEnum value for options.
     * @param  locations  int value for locations.
     * @param  days  int value for days.
     * @param  addresses  List of CheckoutAddress value for addresses.
     * @param  shippingDuration  Integer value for shippingDuration.
     * @param  holidaySorting  Boolean value for holidaySorting.
     */
    public CheckoutRequest(
            String orderDate,
            List<CheckoutCutOffTime> cutOffTimes,
            List<CheckoutOptionEnum> options,
            int locations,
            int days,
            List<CheckoutAddress> addresses,
            Integer shippingDuration,
            Boolean holidaySorting) {
        this.orderDate = orderDate;
        this.shippingDuration = shippingDuration;
        this.cutOffTimes = cutOffTimes;
        this.holidaySorting = holidaySorting;
        this.options = options;
        this.locations = locations;
        this.days = days;
        this.addresses = addresses;
    }

    /**
     * Getter for OrderDate.
     * The order date of the shipment. Format dd-MM-YYYY HH:mm:ss
     * @return Returns the String
     */
    @JsonGetter("OrderDate")
    public String getOrderDate() {
        return orderDate;
    }

    /**
     * Setter for OrderDate.
     * The order date of the shipment. Format dd-MM-YYYY HH:mm:ss
     * @param orderDate Value for String
     */
    @JsonSetter("OrderDate")
    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate;
    }

    /**
     * Getter for ShippingDuration.
     * The amount of days it takes for a parcel to be received by PostN. If you delivery the parcel
     * the same day as the order is placed on the webshop, please use the value of 1. A value of 2
     * means the parcel will arrive at PostNL a day later etc.
     * @return Returns the Integer
     */
    @JsonGetter("ShippingDuration")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Integer getShippingDuration() {
        return shippingDuration;
    }

    /**
     * Setter for ShippingDuration.
     * The amount of days it takes for a parcel to be received by PostN. If you delivery the parcel
     * the same day as the order is placed on the webshop, please use the value of 1. A value of 2
     * means the parcel will arrive at PostNL a day later etc.
     * @param shippingDuration Value for Integer
     */
    @JsonSetter("ShippingDuration")
    public void setShippingDuration(Integer shippingDuration) {
        this.shippingDuration = shippingDuration;
    }

    /**
     * Getter for CutOffTimes.
     * Array of CutOffTimes
     * @return Returns the List of CheckoutCutOffTime
     */
    @JsonGetter("CutOffTimes")
    public List<CheckoutCutOffTime> getCutOffTimes() {
        return cutOffTimes;
    }

    /**
     * Setter for CutOffTimes.
     * Array of CutOffTimes
     * @param cutOffTimes Value for List of CheckoutCutOffTime
     */
    @JsonSetter("CutOffTimes")
    public void setCutOffTimes(List<CheckoutCutOffTime> cutOffTimes) {
        this.cutOffTimes = cutOffTimes;
    }

    /**
     * Getter for HolidaySorting.
     * Specifies whether you are available to ship parcels to PostNL during holidays
     * @return Returns the Boolean
     */
    @JsonGetter("HolidaySorting")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Boolean getHolidaySorting() {
        return holidaySorting;
    }

    /**
     * Setter for HolidaySorting.
     * Specifies whether you are available to ship parcels to PostNL during holidays
     * @param holidaySorting Value for Boolean
     */
    @JsonSetter("HolidaySorting")
    public void setHolidaySorting(Boolean holidaySorting) {
        this.holidaySorting = holidaySorting;
    }

    /**
     * Getter for Options.
     * Specifies the delivery and pickup options.
     * @return Returns the List of CheckoutOptionEnum
     */
    @JsonGetter("Options")
    public List<CheckoutOptionEnum> getOptions() {
        return options;
    }

    /**
     * Setter for Options.
     * Specifies the delivery and pickup options.
     * @param options Value for List of CheckoutOptionEnum
     */
    @JsonSetter("Options")
    public void setOptions(List<CheckoutOptionEnum> options) {
        this.options = options;
    }

    /**
     * Getter for Locations.
     * Specifies the number of locations you want returned. This can be a value of 1-3
     * @return Returns the int
     */
    @JsonGetter("Locations")
    public int getLocations() {
        return locations;
    }

    /**
     * Setter for Locations.
     * Specifies the number of locations you want returned. This can be a value of 1-3
     * @param locations Value for int
     */
    @JsonSetter("Locations")
    public void setLocations(int locations) {
        this.locations = locations;
    }

    /**
     * Getter for Days.
     * Specifies the number of days for which the timeframes are returned. This can be a value of
     * 1-9
     * @return Returns the int
     */
    @JsonGetter("Days")
    public int getDays() {
        return days;
    }

    /**
     * Setter for Days.
     * Specifies the number of days for which the timeframes are returned. This can be a value of
     * 1-9
     * @param days Value for int
     */
    @JsonSetter("Days")
    public void setDays(int days) {
        this.days = days;
    }

    /**
     * Getter for Addresses.
     * Array of addresses
     * @return Returns the List of CheckoutAddress
     */
    @JsonGetter("Addresses")
    public List<CheckoutAddress> getAddresses() {
        return addresses;
    }

    /**
     * Setter for Addresses.
     * Array of addresses
     * @param addresses Value for List of CheckoutAddress
     */
    @JsonSetter("Addresses")
    public void setAddresses(List<CheckoutAddress> addresses) {
        this.addresses = addresses;
    }

    /**
     * Converts this CheckoutRequest into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "CheckoutRequest [" + "orderDate=" + orderDate + ", cutOffTimes=" + cutOffTimes
                + ", options=" + options + ", locations=" + locations + ", days=" + days
                + ", addresses=" + addresses + ", shippingDuration=" + shippingDuration
                + ", holidaySorting=" + holidaySorting + "]";
    }

    /**
     * Builds a new {@link CheckoutRequest.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link CheckoutRequest.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder(orderDate, cutOffTimes, options, locations, days, addresses)
                .shippingDuration(getShippingDuration())
                .holidaySorting(getHolidaySorting());
        return builder;
    }

    /**
     * Class to build instances of {@link CheckoutRequest}.
     */
    public static class Builder {
        private String orderDate;
        private List<CheckoutCutOffTime> cutOffTimes;
        private List<CheckoutOptionEnum> options;
        private int locations;
        private int days;
        private List<CheckoutAddress> addresses;
        private Integer shippingDuration;
        private Boolean holidaySorting;

        /**
         * Initialization constructor.
         */
        public Builder() {
        }

        /**
         * Initialization constructor.
         * @param  orderDate  String value for orderDate.
         * @param  cutOffTimes  List of CheckoutCutOffTime value for cutOffTimes.
         * @param  options  List of CheckoutOptionEnum value for options.
         * @param  locations  int value for locations.
         * @param  days  int value for days.
         * @param  addresses  List of CheckoutAddress value for addresses.
         */
        public Builder(String orderDate, List<CheckoutCutOffTime> cutOffTimes,
                List<CheckoutOptionEnum> options, int locations, int days,
                List<CheckoutAddress> addresses) {
            this.orderDate = orderDate;
            this.cutOffTimes = cutOffTimes;
            this.options = options;
            this.locations = locations;
            this.days = days;
            this.addresses = addresses;
        }

        /**
         * Setter for orderDate.
         * @param  orderDate  String value for orderDate.
         * @return Builder
         */
        public Builder orderDate(String orderDate) {
            this.orderDate = orderDate;
            return this;
        }

        /**
         * Setter for cutOffTimes.
         * @param  cutOffTimes  List of CheckoutCutOffTime value for cutOffTimes.
         * @return Builder
         */
        public Builder cutOffTimes(List<CheckoutCutOffTime> cutOffTimes) {
            this.cutOffTimes = cutOffTimes;
            return this;
        }

        /**
         * Setter for options.
         * @param  options  List of CheckoutOptionEnum value for options.
         * @return Builder
         */
        public Builder options(List<CheckoutOptionEnum> options) {
            this.options = options;
            return this;
        }

        /**
         * Setter for locations.
         * @param  locations  int value for locations.
         * @return Builder
         */
        public Builder locations(int locations) {
            this.locations = locations;
            return this;
        }

        /**
         * Setter for days.
         * @param  days  int value for days.
         * @return Builder
         */
        public Builder days(int days) {
            this.days = days;
            return this;
        }

        /**
         * Setter for addresses.
         * @param  addresses  List of CheckoutAddress value for addresses.
         * @return Builder
         */
        public Builder addresses(List<CheckoutAddress> addresses) {
            this.addresses = addresses;
            return this;
        }

        /**
         * Setter for shippingDuration.
         * @param  shippingDuration  Integer value for shippingDuration.
         * @return Builder
         */
        public Builder shippingDuration(Integer shippingDuration) {
            this.shippingDuration = shippingDuration;
            return this;
        }

        /**
         * Setter for holidaySorting.
         * @param  holidaySorting  Boolean value for holidaySorting.
         * @return Builder
         */
        public Builder holidaySorting(Boolean holidaySorting) {
            this.holidaySorting = holidaySorting;
            return this;
        }

        /**
         * Builds a new {@link CheckoutRequest} object using the set fields.
         * @return {@link CheckoutRequest}
         */
        public CheckoutRequest build() {
            return new CheckoutRequest(orderDate, cutOffTimes, options, locations, days, addresses,
                    shippingDuration, holidaySorting);
        }
    }
}

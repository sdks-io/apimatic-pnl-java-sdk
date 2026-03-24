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
 * This is a model class for CheckoutPickupOption type.
 */
public class CheckoutPickupOption {
    private String pickupDate;
    private String shippingDate;
    private String option;
    private List<CheckoutLocation> locations;

    /**
     * Default constructor.
     */
    public CheckoutPickupOption() {
    }

    /**
     * Initialization constructor.
     * @param  pickupDate  String value for pickupDate.
     * @param  shippingDate  String value for shippingDate.
     * @param  option  String value for option.
     * @param  locations  List of CheckoutLocation value for locations.
     */
    public CheckoutPickupOption(
            String pickupDate,
            String shippingDate,
            String option,
            List<CheckoutLocation> locations) {
        this.pickupDate = pickupDate;
        this.shippingDate = shippingDate;
        this.option = option;
        this.locations = locations;
    }

    /**
     * Getter for PickupDate.
     * Date from which the parcel can be picked up at the PostNL location
     * @return Returns the String
     */
    @JsonGetter("PickupDate")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getPickupDate() {
        return pickupDate;
    }

    /**
     * Setter for PickupDate.
     * Date from which the parcel can be picked up at the PostNL location
     * @param pickupDate Value for String
     */
    @JsonSetter("PickupDate")
    public void setPickupDate(String pickupDate) {
        this.pickupDate = pickupDate;
    }

    /**
     * Getter for ShippingDate.
     * The date when you need to deliver the shipment to PostNL to ensure the expected delivery date
     * is achieved. Will be returned as 'null' if not calculated
     * @return Returns the String
     */
    @JsonGetter("ShippingDate")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getShippingDate() {
        return shippingDate;
    }

    /**
     * Setter for ShippingDate.
     * The date when you need to deliver the shipment to PostNL to ensure the expected delivery date
     * is achieved. Will be returned as 'null' if not calculated
     * @param shippingDate Value for String
     */
    @JsonSetter("ShippingDate")
    public void setShippingDate(String shippingDate) {
        this.shippingDate = shippingDate;
    }

    /**
     * Getter for Option.
     * The pickup option
     * @return Returns the String
     */
    @JsonGetter("Option")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getOption() {
        return option;
    }

    /**
     * Setter for Option.
     * The pickup option
     * @param option Value for String
     */
    @JsonSetter("Option")
    public void setOption(String option) {
        this.option = option;
    }

    /**
     * Getter for Locations.
     * Array of pickup locations
     * @return Returns the List of CheckoutLocation
     */
    @JsonGetter("Locations")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<CheckoutLocation> getLocations() {
        return locations;
    }

    /**
     * Setter for Locations.
     * Array of pickup locations
     * @param locations Value for List of CheckoutLocation
     */
    @JsonSetter("Locations")
    public void setLocations(List<CheckoutLocation> locations) {
        this.locations = locations;
    }

    /**
     * Converts this CheckoutPickupOption into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "CheckoutPickupOption [" + "pickupDate=" + pickupDate + ", shippingDate="
                + shippingDate + ", option=" + option + ", locations=" + locations + "]";
    }

    /**
     * Builds a new {@link CheckoutPickupOption.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link CheckoutPickupOption.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .pickupDate(getPickupDate())
                .shippingDate(getShippingDate())
                .option(getOption())
                .locations(getLocations());
        return builder;
    }

    /**
     * Class to build instances of {@link CheckoutPickupOption}.
     */
    public static class Builder {
        private String pickupDate;
        private String shippingDate;
        private String option;
        private List<CheckoutLocation> locations;



        /**
         * Setter for pickupDate.
         * @param  pickupDate  String value for pickupDate.
         * @return Builder
         */
        public Builder pickupDate(String pickupDate) {
            this.pickupDate = pickupDate;
            return this;
        }

        /**
         * Setter for shippingDate.
         * @param  shippingDate  String value for shippingDate.
         * @return Builder
         */
        public Builder shippingDate(String shippingDate) {
            this.shippingDate = shippingDate;
            return this;
        }

        /**
         * Setter for option.
         * @param  option  String value for option.
         * @return Builder
         */
        public Builder option(String option) {
            this.option = option;
            return this;
        }

        /**
         * Setter for locations.
         * @param  locations  List of CheckoutLocation value for locations.
         * @return Builder
         */
        public Builder locations(List<CheckoutLocation> locations) {
            this.locations = locations;
            return this;
        }

        /**
         * Builds a new {@link CheckoutPickupOption} object using the set fields.
         * @return {@link CheckoutPickupOption}
         */
        public CheckoutPickupOption build() {
            return new CheckoutPickupOption(pickupDate, shippingDate, option, locations);
        }
    }
}

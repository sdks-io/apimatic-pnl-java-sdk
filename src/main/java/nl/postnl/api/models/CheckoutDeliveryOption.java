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
 * This is a model class for CheckoutDeliveryOption type.
 */
public class CheckoutDeliveryOption {
    private String deliveryDate;
    private List<CheckoutTimeFrame> timeframe;

    /**
     * Default constructor.
     */
    public CheckoutDeliveryOption() {
    }

    /**
     * Initialization constructor.
     * @param  deliveryDate  String value for deliveryDate.
     * @param  timeframe  List of CheckoutTimeFrame value for timeframe.
     */
    public CheckoutDeliveryOption(
            String deliveryDate,
            List<CheckoutTimeFrame> timeframe) {
        this.deliveryDate = deliveryDate;
        this.timeframe = timeframe;
    }

    /**
     * Getter for DeliveryDate.
     * The possible delivery date
     * @return Returns the String
     */
    @JsonGetter("DeliveryDate")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getDeliveryDate() {
        return deliveryDate;
    }

    /**
     * Setter for DeliveryDate.
     * The possible delivery date
     * @param deliveryDate Value for String
     */
    @JsonSetter("DeliveryDate")
    public void setDeliveryDate(String deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    /**
     * Getter for Timeframe.
     * Array of timeframes
     * @return Returns the List of CheckoutTimeFrame
     */
    @JsonGetter("Timeframe")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<CheckoutTimeFrame> getTimeframe() {
        return timeframe;
    }

    /**
     * Setter for Timeframe.
     * Array of timeframes
     * @param timeframe Value for List of CheckoutTimeFrame
     */
    @JsonSetter("Timeframe")
    public void setTimeframe(List<CheckoutTimeFrame> timeframe) {
        this.timeframe = timeframe;
    }

    /**
     * Converts this CheckoutDeliveryOption into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "CheckoutDeliveryOption [" + "deliveryDate=" + deliveryDate + ", timeframe="
                + timeframe + "]";
    }

    /**
     * Builds a new {@link CheckoutDeliveryOption.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link CheckoutDeliveryOption.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .deliveryDate(getDeliveryDate())
                .timeframe(getTimeframe());
        return builder;
    }

    /**
     * Class to build instances of {@link CheckoutDeliveryOption}.
     */
    public static class Builder {
        private String deliveryDate;
        private List<CheckoutTimeFrame> timeframe;



        /**
         * Setter for deliveryDate.
         * @param  deliveryDate  String value for deliveryDate.
         * @return Builder
         */
        public Builder deliveryDate(String deliveryDate) {
            this.deliveryDate = deliveryDate;
            return this;
        }

        /**
         * Setter for timeframe.
         * @param  timeframe  List of CheckoutTimeFrame value for timeframe.
         * @return Builder
         */
        public Builder timeframe(List<CheckoutTimeFrame> timeframe) {
            this.timeframe = timeframe;
            return this;
        }

        /**
         * Builds a new {@link CheckoutDeliveryOption} object using the set fields.
         * @return {@link CheckoutDeliveryOption}
         */
        public CheckoutDeliveryOption build() {
            return new CheckoutDeliveryOption(deliveryDate, timeframe);
        }
    }
}

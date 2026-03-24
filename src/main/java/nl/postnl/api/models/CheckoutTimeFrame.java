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
 * This is a model class for CheckoutTimeFrame type.
 */
public class CheckoutTimeFrame {
    private String from;
    private String to;
    private List<CheckoutOptionEnum> options;
    private String shippingDate;
    private Sustainability sustainability;

    /**
     * Default constructor.
     */
    public CheckoutTimeFrame() {
    }

    /**
     * Initialization constructor.
     * @param  from  String value for from.
     * @param  to  String value for to.
     * @param  options  List of CheckoutOptionEnum value for options.
     * @param  shippingDate  String value for shippingDate.
     * @param  sustainability  Sustainability value for sustainability.
     */
    public CheckoutTimeFrame(
            String from,
            String to,
            List<CheckoutOptionEnum> options,
            String shippingDate,
            Sustainability sustainability) {
        this.from = from;
        this.to = to;
        this.options = options;
        this.shippingDate = shippingDate;
        this.sustainability = sustainability;
    }

    /**
     * Getter for From.
     * Format hh:mm:ss
     * @return Returns the String
     */
    @JsonGetter("From")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getFrom() {
        return from;
    }

    /**
     * Setter for From.
     * Format hh:mm:ss
     * @param from Value for String
     */
    @JsonSetter("From")
    public void setFrom(String from) {
        this.from = from;
    }

    /**
     * Getter for To.
     * Format hh:mm:ss
     * @return Returns the String
     */
    @JsonGetter("To")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getTo() {
        return to;
    }

    /**
     * Setter for To.
     * Format hh:mm:ss
     * @param to Value for String
     */
    @JsonSetter("To")
    public void setTo(String to) {
        this.to = to;
    }

    /**
     * Getter for Options.
     * The delivery options applicable to the timeframe information. See [Delivery
     * Options](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/delivery-options)
     * for possible values.
     * @return Returns the List of CheckoutOptionEnum
     */
    @JsonGetter("Options")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<CheckoutOptionEnum> getOptions() {
        return options;
    }

    /**
     * Setter for Options.
     * The delivery options applicable to the timeframe information. See [Delivery
     * Options](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/delivery-options)
     * for possible values.
     * @param options Value for List of CheckoutOptionEnum
     */
    @JsonSetter("Options")
    public void setOptions(List<CheckoutOptionEnum> options) {
        this.options = options;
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
     * Converts this CheckoutTimeFrame into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "CheckoutTimeFrame [" + "from=" + from + ", to=" + to + ", options=" + options
                + ", shippingDate=" + shippingDate + ", sustainability=" + sustainability + "]";
    }

    /**
     * Builds a new {@link CheckoutTimeFrame.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link CheckoutTimeFrame.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .from(getFrom())
                .to(getTo())
                .options(getOptions())
                .shippingDate(getShippingDate())
                .sustainability(getSustainability());
        return builder;
    }

    /**
     * Class to build instances of {@link CheckoutTimeFrame}.
     */
    public static class Builder {
        private String from;
        private String to;
        private List<CheckoutOptionEnum> options;
        private String shippingDate;
        private Sustainability sustainability;



        /**
         * Setter for from.
         * @param  from  String value for from.
         * @return Builder
         */
        public Builder from(String from) {
            this.from = from;
            return this;
        }

        /**
         * Setter for to.
         * @param  to  String value for to.
         * @return Builder
         */
        public Builder to(String to) {
            this.to = to;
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
         * Setter for shippingDate.
         * @param  shippingDate  String value for shippingDate.
         * @return Builder
         */
        public Builder shippingDate(String shippingDate) {
            this.shippingDate = shippingDate;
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
         * Builds a new {@link CheckoutTimeFrame} object using the set fields.
         * @return {@link CheckoutTimeFrame}
         */
        public CheckoutTimeFrame build() {
            return new CheckoutTimeFrame(from, to, options, shippingDate, sustainability);
        }
    }
}

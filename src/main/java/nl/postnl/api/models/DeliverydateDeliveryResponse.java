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
 * This is a model class for DeliverydateDeliveryResponse type.
 */
public class DeliverydateDeliveryResponse {
    private String deliveryDate;
    private DeliverydateOptions options;
    private Sustainability sustainability;

    /**
     * Default constructor.
     */
    public DeliverydateDeliveryResponse() {
    }

    /**
     * Initialization constructor.
     * @param  deliveryDate  String value for deliveryDate.
     * @param  options  DeliverydateOptions value for options.
     * @param  sustainability  Sustainability value for sustainability.
     */
    public DeliverydateDeliveryResponse(
            String deliveryDate,
            DeliverydateOptions options,
            Sustainability sustainability) {
        this.deliveryDate = deliveryDate;
        this.options = options;
        this.sustainability = sustainability;
    }

    /**
     * Getter for DeliveryDate.
     * @return Returns the String
     */
    @JsonGetter("DeliveryDate")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getDeliveryDate() {
        return deliveryDate;
    }

    /**
     * Setter for DeliveryDate.
     * @param deliveryDate Value for String
     */
    @JsonSetter("DeliveryDate")
    public void setDeliveryDate(String deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    /**
     * Getter for Options.
     * The delivery options for which a delivery date is returned. Only one delivery option is
     * specified. See [Delivery
     * Options](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/delivery-options)
     * for possible values.
     * @return Returns the DeliverydateOptions
     */
    @JsonGetter("Options")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public DeliverydateOptions getOptions() {
        return options;
    }

    /**
     * Setter for Options.
     * The delivery options for which a delivery date is returned. Only one delivery option is
     * specified. See [Delivery
     * Options](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/delivery-options)
     * for possible values.
     * @param options Value for DeliverydateOptions
     */
    @JsonSetter("Options")
    public void setOptions(DeliverydateOptions options) {
        this.options = options;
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
     * Converts this DeliverydateDeliveryResponse into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "DeliverydateDeliveryResponse [" + "deliveryDate=" + deliveryDate + ", options="
                + options + ", sustainability=" + sustainability + "]";
    }

    /**
     * Builds a new {@link DeliverydateDeliveryResponse.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link DeliverydateDeliveryResponse.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .deliveryDate(getDeliveryDate())
                .options(getOptions())
                .sustainability(getSustainability());
        return builder;
    }

    /**
     * Class to build instances of {@link DeliverydateDeliveryResponse}.
     */
    public static class Builder {
        private String deliveryDate;
        private DeliverydateOptions options;
        private Sustainability sustainability;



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
         * Setter for options.
         * @param  options  DeliverydateOptions value for options.
         * @return Builder
         */
        public Builder options(DeliverydateOptions options) {
            this.options = options;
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
         * Builds a new {@link DeliverydateDeliveryResponse} object using the set fields.
         * @return {@link DeliverydateDeliveryResponse}
         */
        public DeliverydateDeliveryResponse build() {
            return new DeliverydateDeliveryResponse(deliveryDate, options, sustainability);
        }
    }
}

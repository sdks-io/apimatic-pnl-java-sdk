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
 * This is a model class for CheckoutResponse type.
 */
public class CheckoutResponse {
    private List<CheckoutDeliveryOption> deliveryOptions;
    private List<CheckoutPickupOption> pickupOptions;
    private List<CheckoutWarning> warnings;

    /**
     * Default constructor.
     */
    public CheckoutResponse() {
    }

    /**
     * Initialization constructor.
     * @param  deliveryOptions  List of CheckoutDeliveryOption value for deliveryOptions.
     * @param  pickupOptions  List of CheckoutPickupOption value for pickupOptions.
     * @param  warnings  List of CheckoutWarning value for warnings.
     */
    public CheckoutResponse(
            List<CheckoutDeliveryOption> deliveryOptions,
            List<CheckoutPickupOption> pickupOptions,
            List<CheckoutWarning> warnings) {
        this.deliveryOptions = deliveryOptions;
        this.pickupOptions = pickupOptions;
        this.warnings = warnings;
    }

    /**
     * Getter for DeliveryOptions.
     * Array of delivery options
     * @return Returns the List of CheckoutDeliveryOption
     */
    @JsonGetter("DeliveryOptions")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<CheckoutDeliveryOption> getDeliveryOptions() {
        return deliveryOptions;
    }

    /**
     * Setter for DeliveryOptions.
     * Array of delivery options
     * @param deliveryOptions Value for List of CheckoutDeliveryOption
     */
    @JsonSetter("DeliveryOptions")
    public void setDeliveryOptions(List<CheckoutDeliveryOption> deliveryOptions) {
        this.deliveryOptions = deliveryOptions;
    }

    /**
     * Getter for PickupOptions.
     * Array of possible pickup options
     * @return Returns the List of CheckoutPickupOption
     */
    @JsonGetter("PickupOptions")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<CheckoutPickupOption> getPickupOptions() {
        return pickupOptions;
    }

    /**
     * Setter for PickupOptions.
     * Array of possible pickup options
     * @param pickupOptions Value for List of CheckoutPickupOption
     */
    @JsonSetter("PickupOptions")
    public void setPickupOptions(List<CheckoutPickupOption> pickupOptions) {
        this.pickupOptions = pickupOptions;
    }

    /**
     * Getter for Warnings.
     * An array of warnings
     * @return Returns the List of CheckoutWarning
     */
    @JsonGetter("Warnings")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<CheckoutWarning> getWarnings() {
        return warnings;
    }

    /**
     * Setter for Warnings.
     * An array of warnings
     * @param warnings Value for List of CheckoutWarning
     */
    @JsonSetter("Warnings")
    public void setWarnings(List<CheckoutWarning> warnings) {
        this.warnings = warnings;
    }

    /**
     * Converts this CheckoutResponse into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "CheckoutResponse [" + "deliveryOptions=" + deliveryOptions + ", pickupOptions="
                + pickupOptions + ", warnings=" + warnings + "]";
    }

    /**
     * Builds a new {@link CheckoutResponse.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link CheckoutResponse.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .deliveryOptions(getDeliveryOptions())
                .pickupOptions(getPickupOptions())
                .warnings(getWarnings());
        return builder;
    }

    /**
     * Class to build instances of {@link CheckoutResponse}.
     */
    public static class Builder {
        private List<CheckoutDeliveryOption> deliveryOptions;
        private List<CheckoutPickupOption> pickupOptions;
        private List<CheckoutWarning> warnings;



        /**
         * Setter for deliveryOptions.
         * @param  deliveryOptions  List of CheckoutDeliveryOption value for deliveryOptions.
         * @return Builder
         */
        public Builder deliveryOptions(List<CheckoutDeliveryOption> deliveryOptions) {
            this.deliveryOptions = deliveryOptions;
            return this;
        }

        /**
         * Setter for pickupOptions.
         * @param  pickupOptions  List of CheckoutPickupOption value for pickupOptions.
         * @return Builder
         */
        public Builder pickupOptions(List<CheckoutPickupOption> pickupOptions) {
            this.pickupOptions = pickupOptions;
            return this;
        }

        /**
         * Setter for warnings.
         * @param  warnings  List of CheckoutWarning value for warnings.
         * @return Builder
         */
        public Builder warnings(List<CheckoutWarning> warnings) {
            this.warnings = warnings;
            return this;
        }

        /**
         * Builds a new {@link CheckoutResponse} object using the set fields.
         * @return {@link CheckoutResponse}
         */
        public CheckoutResponse build() {
            return new CheckoutResponse(deliveryOptions, pickupOptions, warnings);
        }
    }
}

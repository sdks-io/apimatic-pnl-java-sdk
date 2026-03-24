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
 * This is a model class for ShippingstatusProductOptions type.
 */
public class ShippingstatusProductOptions {
    private ShippingstatusProductOption productOption;

    /**
     * Default constructor.
     */
    public ShippingstatusProductOptions() {
    }

    /**
     * Initialization constructor.
     * @param  productOption  ShippingstatusProductOption value for productOption.
     */
    public ShippingstatusProductOptions(
            ShippingstatusProductOption productOption) {
        this.productOption = productOption;
    }

    /**
     * Getter for ProductOption.
     * @return Returns the ShippingstatusProductOption
     */
    @JsonGetter("ProductOption")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public ShippingstatusProductOption getProductOption() {
        return productOption;
    }

    /**
     * Setter for ProductOption.
     * @param productOption Value for ShippingstatusProductOption
     */
    @JsonSetter("ProductOption")
    public void setProductOption(ShippingstatusProductOption productOption) {
        this.productOption = productOption;
    }

    /**
     * Converts this ShippingstatusProductOptions into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "ShippingstatusProductOptions [" + "productOption=" + productOption + "]";
    }

    /**
     * Builds a new {@link ShippingstatusProductOptions.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link ShippingstatusProductOptions.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .productOption(getProductOption());
        return builder;
    }

    /**
     * Class to build instances of {@link ShippingstatusProductOptions}.
     */
    public static class Builder {
        private ShippingstatusProductOption productOption;



        /**
         * Setter for productOption.
         * @param  productOption  ShippingstatusProductOption value for productOption.
         * @return Builder
         */
        public Builder productOption(ShippingstatusProductOption productOption) {
            this.productOption = productOption;
            return this;
        }

        /**
         * Builds a new {@link ShippingstatusProductOptions} object using the set fields.
         * @return {@link ShippingstatusProductOptions}
         */
        public ShippingstatusProductOptions build() {
            return new ShippingstatusProductOptions(productOption);
        }
    }
}

/*
 * PostnlEcommerceLib
 *
 * This file was automatically generated for PostNL by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package nl.postnl.api.models;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonSetter;

/**
 * This is a model class for ProductOption type.
 */
public class ProductOption {
    private String characteristic;
    private String option;

    /**
     * Default constructor.
     */
    public ProductOption() {
        characteristic = "118";
        option = "006";
    }

    /**
     * Initialization constructor.
     * @param  characteristic  String value for characteristic.
     * @param  option  String value for option.
     */
    public ProductOption(
            String characteristic,
            String option) {
        this.characteristic = characteristic;
        this.option = option;
    }

    /**
     * Getter for Characteristic.
     * The characteristic of the ProductOption. Mandatory for some products, please see the
     * [Products
     * page](https://developer.postnl.nl/docs/#/http/reference-data/product-codes-dutch-domestic)
     * @return Returns the String
     */
    @JsonGetter("Characteristic")
    public String getCharacteristic() {
        return characteristic;
    }

    /**
     * Setter for Characteristic.
     * The characteristic of the ProductOption. Mandatory for some products, please see the
     * [Products
     * page](https://developer.postnl.nl/docs/#/http/reference-data/product-codes-dutch-domestic)
     * @param characteristic Value for String
     */
    @JsonSetter("Characteristic")
    public void setCharacteristic(String characteristic) {
        this.characteristic = characteristic;
    }

    /**
     * Getter for Option.
     * The product option code for this ProductOption. Mandatory for some products, please see the
     * [Products
     * page](https://developer.postnl.nl/docs/#/http/reference-data/product-codes-dutch-domestic)
     * @return Returns the String
     */
    @JsonGetter("Option")
    public String getOption() {
        return option;
    }

    /**
     * Setter for Option.
     * The product option code for this ProductOption. Mandatory for some products, please see the
     * [Products
     * page](https://developer.postnl.nl/docs/#/http/reference-data/product-codes-dutch-domestic)
     * @param option Value for String
     */
    @JsonSetter("Option")
    public void setOption(String option) {
        this.option = option;
    }

    /**
     * Converts this ProductOption into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "ProductOption [" + "characteristic=" + characteristic + ", option=" + option + "]";
    }

    /**
     * Builds a new {@link ProductOption.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link ProductOption.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder(characteristic, option);
        return builder;
    }

    /**
     * Class to build instances of {@link ProductOption}.
     */
    public static class Builder {
        private String characteristic = "118";
        private String option = "006";

        /**
         * Initialization constructor.
         */
        public Builder() {
        }

        /**
         * Initialization constructor.
         * @param  characteristic  String value for characteristic.
         * @param  option  String value for option.
         */
        public Builder(String characteristic, String option) {
            this.characteristic = characteristic;
            this.option = option;
        }

        /**
         * Setter for characteristic.
         * @param  characteristic  String value for characteristic.
         * @return Builder
         */
        public Builder characteristic(String characteristic) {
            this.characteristic = characteristic;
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
         * Builds a new {@link ProductOption} object using the set fields.
         * @return {@link ProductOption}
         */
        public ProductOption build() {
            return new ProductOption(characteristic, option);
        }
    }
}

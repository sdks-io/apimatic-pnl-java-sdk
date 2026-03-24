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
 * This is a model class for ShippingstatusProductOption type.
 */
public class ShippingstatusProductOption {
    private String optionCode;
    private String characteristicCode;

    /**
     * Default constructor.
     */
    public ShippingstatusProductOption() {
    }

    /**
     * Initialization constructor.
     * @param  optionCode  String value for optionCode.
     * @param  characteristicCode  String value for characteristicCode.
     */
    public ShippingstatusProductOption(
            String optionCode,
            String characteristicCode) {
        this.optionCode = optionCode;
        this.characteristicCode = characteristicCode;
    }

    /**
     * Getter for OptionCode.
     * The product option code for this ProductOption.
     * @return Returns the String
     */
    @JsonGetter("OptionCode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getOptionCode() {
        return optionCode;
    }

    /**
     * Setter for OptionCode.
     * The product option code for this ProductOption.
     * @param optionCode Value for String
     */
    @JsonSetter("OptionCode")
    public void setOptionCode(String optionCode) {
        this.optionCode = optionCode;
    }

    /**
     * Getter for CharacteristicCode.
     * The characteristic of the ProductOption.
     * @return Returns the String
     */
    @JsonGetter("CharacteristicCode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCharacteristicCode() {
        return characteristicCode;
    }

    /**
     * Setter for CharacteristicCode.
     * The characteristic of the ProductOption.
     * @param characteristicCode Value for String
     */
    @JsonSetter("CharacteristicCode")
    public void setCharacteristicCode(String characteristicCode) {
        this.characteristicCode = characteristicCode;
    }

    /**
     * Converts this ShippingstatusProductOption into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "ShippingstatusProductOption [" + "optionCode=" + optionCode
                + ", characteristicCode=" + characteristicCode + "]";
    }

    /**
     * Builds a new {@link ShippingstatusProductOption.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link ShippingstatusProductOption.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .optionCode(getOptionCode())
                .characteristicCode(getCharacteristicCode());
        return builder;
    }

    /**
     * Class to build instances of {@link ShippingstatusProductOption}.
     */
    public static class Builder {
        private String optionCode;
        private String characteristicCode;



        /**
         * Setter for optionCode.
         * @param  optionCode  String value for optionCode.
         * @return Builder
         */
        public Builder optionCode(String optionCode) {
            this.optionCode = optionCode;
            return this;
        }

        /**
         * Setter for characteristicCode.
         * @param  characteristicCode  String value for characteristicCode.
         * @return Builder
         */
        public Builder characteristicCode(String characteristicCode) {
            this.characteristicCode = characteristicCode;
            return this;
        }

        /**
         * Builds a new {@link ShippingstatusProductOption} object using the set fields.
         * @return {@link ShippingstatusProductOption}
         */
        public ShippingstatusProductOption build() {
            return new ShippingstatusProductOption(optionCode, characteristicCode);
        }
    }
}

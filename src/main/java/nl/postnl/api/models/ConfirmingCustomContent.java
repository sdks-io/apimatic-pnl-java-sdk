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
 * This is a model class for ConfirmingCustomContent type.
 */
public class ConfirmingCustomContent {
    private String description;
    private int quantity;
    private int weight;
    private double value;
    private String hSTariffNr;
    private String countryOfOrigin;

    /**
     * Default constructor.
     */
    public ConfirmingCustomContent() {
    }

    /**
     * Initialization constructor.
     * @param  description  String value for description.
     * @param  quantity  int value for quantity.
     * @param  weight  int value for weight.
     * @param  value  double value for value.
     * @param  hSTariffNr  String value for hSTariffNr.
     * @param  countryOfOrigin  String value for countryOfOrigin.
     */
    public ConfirmingCustomContent(
            String description,
            int quantity,
            int weight,
            double value,
            String hSTariffNr,
            String countryOfOrigin) {
        this.description = description;
        this.quantity = quantity;
        this.weight = weight;
        this.value = value;
        this.hSTariffNr = hSTariffNr;
        this.countryOfOrigin = countryOfOrigin;
    }

    /**
     * Getter for Description.
     * Description of goods
     * @return Returns the String
     */
    @JsonGetter("Description")
    public String getDescription() {
        return description;
    }

    /**
     * Setter for Description.
     * Description of goods
     * @param description Value for String
     */
    @JsonSetter("Description")
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Getter for Quantity.
     * Fill in the total of the item(s)
     * @return Returns the int
     */
    @JsonGetter("Quantity")
    public int getQuantity() {
        return quantity;
    }

    /**
     * Setter for Quantity.
     * Fill in the total of the item(s)
     * @param quantity Value for int
     */
    @JsonSetter("Quantity")
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Getter for Weight.
     * Net weight of goods in gram(gr)
     * @return Returns the int
     */
    @JsonGetter("Weight")
    public int getWeight() {
        return weight;
    }

    /**
     * Setter for Weight.
     * Net weight of goods in gram(gr)
     * @param weight Value for int
     */
    @JsonSetter("Weight")
    public void setWeight(int weight) {
        this.weight = weight;
    }

    /**
     * Getter for Value.
     * Commercial (customs) value of goods. Fill in the value of the item(s).
     * @return Returns the double
     */
    @JsonGetter("Value")
    public double getValue() {
        return value;
    }

    /**
     * Setter for Value.
     * Commercial (customs) value of goods. Fill in the value of the item(s).
     * @param value Value for double
     */
    @JsonSetter("Value")
    public void setValue(double value) {
        this.value = value;
    }

    /**
     * Getter for HSTariffNr.
     * Specify every item with the standard HS commodity code (6-8-10 digits HS-code), [more
     * information](https://tarief.douane.nl/ite-tariff-public/#/home). Note: punctuation marks and
     * symbols are not allowed.
     * @return Returns the String
     */
    @JsonGetter("HSTariffNr")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getHSTariffNr() {
        return hSTariffNr;
    }

    /**
     * Setter for HSTariffNr.
     * Specify every item with the standard HS commodity code (6-8-10 digits HS-code), [more
     * information](https://tarief.douane.nl/ite-tariff-public/#/home). Note: punctuation marks and
     * symbols are not allowed.
     * @param hSTariffNr Value for String
     */
    @JsonSetter("HSTariffNr")
    public void setHSTariffNr(String hSTariffNr) {
        this.hSTariffNr = hSTariffNr;
    }

    /**
     * Getter for CountryOfOrigin.
     * Fill in the code of the country where the item was produced (ISO-code), [more
     * information](https://www.iso.org/home.html)
     * @return Returns the String
     */
    @JsonGetter("CountryOfOrigin")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCountryOfOrigin() {
        return countryOfOrigin;
    }

    /**
     * Setter for CountryOfOrigin.
     * Fill in the code of the country where the item was produced (ISO-code), [more
     * information](https://www.iso.org/home.html)
     * @param countryOfOrigin Value for String
     */
    @JsonSetter("CountryOfOrigin")
    public void setCountryOfOrigin(String countryOfOrigin) {
        this.countryOfOrigin = countryOfOrigin;
    }

    /**
     * Converts this ConfirmingCustomContent into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "ConfirmingCustomContent [" + "description=" + description + ", quantity=" + quantity
                + ", weight=" + weight + ", value=" + value + ", hSTariffNr=" + hSTariffNr
                + ", countryOfOrigin=" + countryOfOrigin + "]";
    }

    /**
     * Builds a new {@link ConfirmingCustomContent.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link ConfirmingCustomContent.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder(description, quantity, weight, value)
                .hSTariffNr(getHSTariffNr())
                .countryOfOrigin(getCountryOfOrigin());
        return builder;
    }

    /**
     * Class to build instances of {@link ConfirmingCustomContent}.
     */
    public static class Builder {
        private String description;
        private int quantity;
        private int weight;
        private double value;
        private String hSTariffNr;
        private String countryOfOrigin;

        /**
         * Initialization constructor.
         */
        public Builder() {
        }

        /**
         * Initialization constructor.
         * @param  description  String value for description.
         * @param  quantity  int value for quantity.
         * @param  weight  int value for weight.
         * @param  value  double value for value.
         */
        public Builder(String description, int quantity, int weight, double value) {
            this.description = description;
            this.quantity = quantity;
            this.weight = weight;
            this.value = value;
        }

        /**
         * Setter for description.
         * @param  description  String value for description.
         * @return Builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * Setter for quantity.
         * @param  quantity  int value for quantity.
         * @return Builder
         */
        public Builder quantity(int quantity) {
            this.quantity = quantity;
            return this;
        }

        /**
         * Setter for weight.
         * @param  weight  int value for weight.
         * @return Builder
         */
        public Builder weight(int weight) {
            this.weight = weight;
            return this;
        }

        /**
         * Setter for value.
         * @param  value  double value for value.
         * @return Builder
         */
        public Builder value(double value) {
            this.value = value;
            return this;
        }

        /**
         * Setter for hSTariffNr.
         * @param  hSTariffNr  String value for hSTariffNr.
         * @return Builder
         */
        public Builder hSTariffNr(String hSTariffNr) {
            this.hSTariffNr = hSTariffNr;
            return this;
        }

        /**
         * Setter for countryOfOrigin.
         * @param  countryOfOrigin  String value for countryOfOrigin.
         * @return Builder
         */
        public Builder countryOfOrigin(String countryOfOrigin) {
            this.countryOfOrigin = countryOfOrigin;
            return this;
        }

        /**
         * Builds a new {@link ConfirmingCustomContent} object using the set fields.
         * @return {@link ConfirmingCustomContent}
         */
        public ConfirmingCustomContent build() {
            return new ConfirmingCustomContent(description, quantity, weight, value, hSTariffNr,
                    countryOfOrigin);
        }
    }
}

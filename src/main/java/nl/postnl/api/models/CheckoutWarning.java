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
 * This is a model class for CheckoutWarning type.
 */
public class CheckoutWarning {
    private String deliveryDate;
    private String code;
    private String description;
    private CheckoutWarningOptionEnum options;

    /**
     * Default constructor.
     */
    public CheckoutWarning() {
    }

    /**
     * Initialization constructor.
     * @param  deliveryDate  String value for deliveryDate.
     * @param  code  String value for code.
     * @param  description  String value for description.
     * @param  options  CheckoutWarningOptionEnum value for options.
     */
    public CheckoutWarning(
            String deliveryDate,
            String code,
            String description,
            CheckoutWarningOptionEnum options) {
        this.deliveryDate = deliveryDate;
        this.code = code;
        this.description = description;
        this.options = options;
    }

    /**
     * Getter for DeliveryDate.
     * Deliverydate that triggered the warning
     * @return Returns the String
     */
    @JsonGetter("DeliveryDate")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getDeliveryDate() {
        return deliveryDate;
    }

    /**
     * Setter for DeliveryDate.
     * Deliverydate that triggered the warning
     * @param deliveryDate Value for String
     */
    @JsonSetter("DeliveryDate")
    public void setDeliveryDate(String deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    /**
     * Getter for Code.
     * Warning code (for a possible list of warnings, see the generic error codes page)
     * @return Returns the String
     */
    @JsonGetter("Code")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCode() {
        return code;
    }

    /**
     * Setter for Code.
     * Warning code (for a possible list of warnings, see the generic error codes page)
     * @param code Value for String
     */
    @JsonSetter("Code")
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Getter for Description.
     * Warning description (for a possible list of warnings, see the generic error codes page)
     * @return Returns the String
     */
    @JsonGetter("Description")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getDescription() {
        return description;
    }

    /**
     * Setter for Description.
     * Warning description (for a possible list of warnings, see the generic error codes page)
     * @param description Value for String
     */
    @JsonSetter("Description")
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Getter for Options.
     * @return Returns the CheckoutWarningOptionEnum
     */
    @JsonGetter("Options")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public CheckoutWarningOptionEnum getOptions() {
        return options;
    }

    /**
     * Setter for Options.
     * @param options Value for CheckoutWarningOptionEnum
     */
    @JsonSetter("Options")
    public void setOptions(CheckoutWarningOptionEnum options) {
        this.options = options;
    }

    /**
     * Converts this CheckoutWarning into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "CheckoutWarning [" + "deliveryDate=" + deliveryDate + ", code=" + code
                + ", description=" + description + ", options=" + options + "]";
    }

    /**
     * Builds a new {@link CheckoutWarning.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link CheckoutWarning.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .deliveryDate(getDeliveryDate())
                .code(getCode())
                .description(getDescription())
                .options(getOptions());
        return builder;
    }

    /**
     * Class to build instances of {@link CheckoutWarning}.
     */
    public static class Builder {
        private String deliveryDate;
        private String code;
        private String description;
        private CheckoutWarningOptionEnum options;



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
         * Setter for code.
         * @param  code  String value for code.
         * @return Builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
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
         * Setter for options.
         * @param  options  CheckoutWarningOptionEnum value for options.
         * @return Builder
         */
        public Builder options(CheckoutWarningOptionEnum options) {
            this.options = options;
            return this;
        }

        /**
         * Builds a new {@link CheckoutWarning} object using the set fields.
         * @return {@link CheckoutWarning}
         */
        public CheckoutWarning build() {
            return new CheckoutWarning(deliveryDate, code, description, options);
        }
    }
}

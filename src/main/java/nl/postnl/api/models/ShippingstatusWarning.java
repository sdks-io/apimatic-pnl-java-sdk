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
 * This is a model class for ShippingstatusWarning type.
 */
public class ShippingstatusWarning {
    private String message;
    private String code;

    /**
     * Default constructor.
     */
    public ShippingstatusWarning() {
    }

    /**
     * Initialization constructor.
     * @param  message  String value for message.
     * @param  code  String value for code.
     */
    public ShippingstatusWarning(
            String message,
            String code) {
        this.message = message;
        this.code = code;
    }

    /**
     * Getter for Message.
     * Warning message
     * @return Returns the String
     */
    @JsonGetter("Message")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getMessage() {
        return message;
    }

    /**
     * Setter for Message.
     * Warning message
     * @param message Value for String
     */
    @JsonSetter("Message")
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * Getter for Code.
     * Warning code
     * @return Returns the String
     */
    @JsonGetter("Code")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCode() {
        return code;
    }

    /**
     * Setter for Code.
     * Warning code
     * @param code Value for String
     */
    @JsonSetter("Code")
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Converts this ShippingstatusWarning into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "ShippingstatusWarning [" + "message=" + message + ", code=" + code + "]";
    }

    /**
     * Builds a new {@link ShippingstatusWarning.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link ShippingstatusWarning.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .message(getMessage())
                .code(getCode());
        return builder;
    }

    /**
     * Class to build instances of {@link ShippingstatusWarning}.
     */
    public static class Builder {
        private String message;
        private String code;



        /**
         * Setter for message.
         * @param  message  String value for message.
         * @return Builder
         */
        public Builder message(String message) {
            this.message = message;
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
         * Builds a new {@link ShippingstatusWarning} object using the set fields.
         * @return {@link ShippingstatusWarning}
         */
        public ShippingstatusWarning build() {
            return new ShippingstatusWarning(message, code);
        }
    }
}

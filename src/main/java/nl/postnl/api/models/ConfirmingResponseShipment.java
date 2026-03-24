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
 * This is a model class for ConfirmingResponseShipment type.
 */
public class ConfirmingResponseShipment {
    private List<ConfirmingError> errors;
    private List<Warning> warnings;
    private String barcode;

    /**
     * Default constructor.
     */
    public ConfirmingResponseShipment() {
    }

    /**
     * Initialization constructor.
     * @param  errors  List of ConfirmingError value for errors.
     * @param  warnings  List of Warning value for warnings.
     * @param  barcode  String value for barcode.
     */
    public ConfirmingResponseShipment(
            List<ConfirmingError> errors,
            List<Warning> warnings,
            String barcode) {
        this.errors = errors;
        this.warnings = warnings;
        this.barcode = barcode;
    }

    /**
     * Getter for Errors.
     * Possible errors. See the [Error
     * Codes](https://developer.postnl.nl/docs/#/http/reference-data/error-codes) for possible
     * values
     * @return Returns the List of ConfirmingError
     */
    @JsonGetter("Errors")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<ConfirmingError> getErrors() {
        return errors;
    }

    /**
     * Setter for Errors.
     * Possible errors. See the [Error
     * Codes](https://developer.postnl.nl/docs/#/http/reference-data/error-codes) for possible
     * values
     * @param errors Value for List of ConfirmingError
     */
    @JsonSetter("Errors")
    public void setErrors(List<ConfirmingError> errors) {
        this.errors = errors;
    }

    /**
     * Getter for Warnings.
     * Possible warnings. See the [Error
     * Codes](https://developer.postnl.nl/docs/#/http/reference-data/error-codes) for possible
     * values
     * @return Returns the List of Warning
     */
    @JsonGetter("Warnings")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<Warning> getWarnings() {
        return warnings;
    }

    /**
     * Setter for Warnings.
     * Possible warnings. See the [Error
     * Codes](https://developer.postnl.nl/docs/#/http/reference-data/error-codes) for possible
     * values
     * @param warnings Value for List of Warning
     */
    @JsonSetter("Warnings")
    public void setWarnings(List<Warning> warnings) {
        this.warnings = warnings;
    }

    /**
     * Getter for Barcode.
     * The barcode used
     * @return Returns the String
     */
    @JsonGetter("Barcode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getBarcode() {
        return barcode;
    }

    /**
     * Setter for Barcode.
     * The barcode used
     * @param barcode Value for String
     */
    @JsonSetter("Barcode")
    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    /**
     * Converts this ConfirmingResponseShipment into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "ConfirmingResponseShipment [" + "errors=" + errors + ", warnings=" + warnings
                + ", barcode=" + barcode + "]";
    }

    /**
     * Builds a new {@link ConfirmingResponseShipment.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link ConfirmingResponseShipment.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .errors(getErrors())
                .warnings(getWarnings())
                .barcode(getBarcode());
        return builder;
    }

    /**
     * Class to build instances of {@link ConfirmingResponseShipment}.
     */
    public static class Builder {
        private List<ConfirmingError> errors;
        private List<Warning> warnings;
        private String barcode;



        /**
         * Setter for errors.
         * @param  errors  List of ConfirmingError value for errors.
         * @return Builder
         */
        public Builder errors(List<ConfirmingError> errors) {
            this.errors = errors;
            return this;
        }

        /**
         * Setter for warnings.
         * @param  warnings  List of Warning value for warnings.
         * @return Builder
         */
        public Builder warnings(List<Warning> warnings) {
            this.warnings = warnings;
            return this;
        }

        /**
         * Setter for barcode.
         * @param  barcode  String value for barcode.
         * @return Builder
         */
        public Builder barcode(String barcode) {
            this.barcode = barcode;
            return this;
        }

        /**
         * Builds a new {@link ConfirmingResponseShipment} object using the set fields.
         * @return {@link ConfirmingResponseShipment}
         */
        public ConfirmingResponseShipment build() {
            return new ConfirmingResponseShipment(errors, warnings, barcode);
        }
    }
}

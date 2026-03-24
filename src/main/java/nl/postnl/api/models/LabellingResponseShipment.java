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
 * This is a model class for LabellingResponseShipment type.
 */
public class LabellingResponseShipment {
    private String productCodeDelivery;
    private List<LabellingLabel> labels;
    private String barcode;
    private List<Object> errors;
    private List<Warning> warnings;

    /**
     * Default constructor.
     */
    public LabellingResponseShipment() {
    }

    /**
     * Initialization constructor.
     * @param  productCodeDelivery  String value for productCodeDelivery.
     * @param  labels  List of LabellingLabel value for labels.
     * @param  barcode  String value for barcode.
     * @param  errors  List of Object value for errors.
     * @param  warnings  List of Warning value for warnings.
     */
    public LabellingResponseShipment(
            String productCodeDelivery,
            List<LabellingLabel> labels,
            String barcode,
            List<Object> errors,
            List<Warning> warnings) {
        this.productCodeDelivery = productCodeDelivery;
        this.labels = labels;
        this.barcode = barcode;
        this.errors = errors;
        this.warnings = warnings;
    }

    /**
     * Getter for ProductCodeDelivery.
     * The product code of the shipment
     * @return Returns the String
     */
    @JsonGetter("ProductCodeDelivery")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getProductCodeDelivery() {
        return productCodeDelivery;
    }

    /**
     * Setter for ProductCodeDelivery.
     * The product code of the shipment
     * @param productCodeDelivery Value for String
     */
    @JsonSetter("ProductCodeDelivery")
    public void setProductCodeDelivery(String productCodeDelivery) {
        this.productCodeDelivery = productCodeDelivery;
    }

    /**
     * Getter for Labels.
     * All labels belonging to the selected product
     * @return Returns the List of LabellingLabel
     */
    @JsonGetter("Labels")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<LabellingLabel> getLabels() {
        return labels;
    }

    /**
     * Setter for Labels.
     * All labels belonging to the selected product
     * @param labels Value for List of LabellingLabel
     */
    @JsonSetter("Labels")
    public void setLabels(List<LabellingLabel> labels) {
        this.labels = labels;
    }

    /**
     * Getter for Barcode.
     * The barcode used on the label
     * @return Returns the String
     */
    @JsonGetter("Barcode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getBarcode() {
        return barcode;
    }

    /**
     * Setter for Barcode.
     * The barcode used on the label
     * @param barcode Value for String
     */
    @JsonSetter("Barcode")
    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    /**
     * Getter for Errors.
     * @return Returns the List of Object
     */
    @JsonGetter("Errors")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<Object> getErrors() {
        return errors;
    }

    /**
     * Setter for Errors.
     * @param errors Value for List of Object
     */
    @JsonSetter("Errors")
    public void setErrors(List<Object> errors) {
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
     * Converts this LabellingResponseShipment into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "LabellingResponseShipment [" + "productCodeDelivery=" + productCodeDelivery
                + ", labels=" + labels + ", barcode=" + barcode + ", errors=" + errors
                + ", warnings=" + warnings + "]";
    }

    /**
     * Builds a new {@link LabellingResponseShipment.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link LabellingResponseShipment.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .productCodeDelivery(getProductCodeDelivery())
                .labels(getLabels())
                .barcode(getBarcode())
                .errors(getErrors())
                .warnings(getWarnings());
        return builder;
    }

    /**
     * Class to build instances of {@link LabellingResponseShipment}.
     */
    public static class Builder {
        private String productCodeDelivery;
        private List<LabellingLabel> labels;
        private String barcode;
        private List<Object> errors;
        private List<Warning> warnings;



        /**
         * Setter for productCodeDelivery.
         * @param  productCodeDelivery  String value for productCodeDelivery.
         * @return Builder
         */
        public Builder productCodeDelivery(String productCodeDelivery) {
            this.productCodeDelivery = productCodeDelivery;
            return this;
        }

        /**
         * Setter for labels.
         * @param  labels  List of LabellingLabel value for labels.
         * @return Builder
         */
        public Builder labels(List<LabellingLabel> labels) {
            this.labels = labels;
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
         * Setter for errors.
         * @param  errors  List of Object value for errors.
         * @return Builder
         */
        public Builder errors(List<Object> errors) {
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
         * Builds a new {@link LabellingResponseShipment} object using the set fields.
         * @return {@link LabellingResponseShipment}
         */
        public LabellingResponseShipment build() {
            return new LabellingResponseShipment(productCodeDelivery, labels, barcode, errors,
                    warnings);
        }
    }
}

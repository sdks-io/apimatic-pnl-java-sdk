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
 * This is a model class for BarcodeResponse type.
 */
public class BarcodeResponse {
    private String barcode;

    /**
     * Default constructor.
     */
    public BarcodeResponse() {
    }

    /**
     * Initialization constructor.
     * @param  barcode  String value for barcode.
     */
    public BarcodeResponse(
            String barcode) {
        this.barcode = barcode;
    }

    /**
     * Getter for Barcode.
     * @return Returns the String
     */
    @JsonGetter("Barcode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getBarcode() {
        return barcode;
    }

    /**
     * Setter for Barcode.
     * @param barcode Value for String
     */
    @JsonSetter("Barcode")
    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    /**
     * Converts this BarcodeResponse into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "BarcodeResponse [" + "barcode=" + barcode + "]";
    }

    /**
     * Builds a new {@link BarcodeResponse.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link BarcodeResponse.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .barcode(getBarcode());
        return builder;
    }

    /**
     * Class to build instances of {@link BarcodeResponse}.
     */
    public static class Builder {
        private String barcode;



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
         * Builds a new {@link BarcodeResponse} object using the set fields.
         * @return {@link BarcodeResponse}
         */
        public BarcodeResponse build() {
            return new BarcodeResponse(barcode);
        }
    }
}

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
 * This is a model class for Signature type.
 */
public class Signature {
    private String barcode;
    private String signatureDate;
    private String signatureImage;

    /**
     * Default constructor.
     */
    public Signature() {
    }

    /**
     * Initialization constructor.
     * @param  barcode  String value for barcode.
     * @param  signatureDate  String value for signatureDate.
     * @param  signatureImage  String value for signatureImage.
     */
    public Signature(
            String barcode,
            String signatureDate,
            String signatureImage) {
        this.barcode = barcode;
        this.signatureDate = signatureDate;
        this.signatureImage = signatureImage;
    }

    /**
     * Getter for Barcode.
     * The barcode of the shipment for which the signature is returned
     * @return Returns the String
     */
    @JsonGetter("Barcode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getBarcode() {
        return barcode;
    }

    /**
     * Setter for Barcode.
     * The barcode of the shipment for which the signature is returned
     * @param barcode Value for String
     */
    @JsonSetter("Barcode")
    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    /**
     * Getter for SignatureDate.
     * The date of the signature
     * @return Returns the String
     */
    @JsonGetter("SignatureDate")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getSignatureDate() {
        return signatureDate;
    }

    /**
     * Setter for SignatureDate.
     * The date of the signature
     * @param signatureDate Value for String
     */
    @JsonSetter("SignatureDate")
    public void setSignatureDate(String signatureDate) {
        this.signatureDate = signatureDate;
    }

    /**
     * Getter for SignatureImage.
     * The signature content; base64 encoded GIF format.
     * @return Returns the String
     */
    @JsonGetter("SignatureImage")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getSignatureImage() {
        return signatureImage;
    }

    /**
     * Setter for SignatureImage.
     * The signature content; base64 encoded GIF format.
     * @param signatureImage Value for String
     */
    @JsonSetter("SignatureImage")
    public void setSignatureImage(String signatureImage) {
        this.signatureImage = signatureImage;
    }

    /**
     * Converts this Signature into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "Signature [" + "barcode=" + barcode + ", signatureDate=" + signatureDate
                + ", signatureImage=" + signatureImage + "]";
    }

    /**
     * Builds a new {@link Signature.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link Signature.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .barcode(getBarcode())
                .signatureDate(getSignatureDate())
                .signatureImage(getSignatureImage());
        return builder;
    }

    /**
     * Class to build instances of {@link Signature}.
     */
    public static class Builder {
        private String barcode;
        private String signatureDate;
        private String signatureImage;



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
         * Setter for signatureDate.
         * @param  signatureDate  String value for signatureDate.
         * @return Builder
         */
        public Builder signatureDate(String signatureDate) {
            this.signatureDate = signatureDate;
            return this;
        }

        /**
         * Setter for signatureImage.
         * @param  signatureImage  String value for signatureImage.
         * @return Builder
         */
        public Builder signatureImage(String signatureImage) {
            this.signatureImage = signatureImage;
            return this;
        }

        /**
         * Builds a new {@link Signature} object using the set fields.
         * @return {@link Signature}
         */
        public Signature build() {
            return new Signature(barcode, signatureDate, signatureImage);
        }
    }
}

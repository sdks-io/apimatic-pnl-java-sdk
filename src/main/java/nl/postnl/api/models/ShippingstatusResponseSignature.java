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
 * This is a model class for ShippingstatusResponseSignature type.
 */
public class ShippingstatusResponseSignature {
    private Signature signature;
    private Warnings warnings;

    /**
     * Default constructor.
     */
    public ShippingstatusResponseSignature() {
    }

    /**
     * Initialization constructor.
     * @param  signature  Signature value for signature.
     * @param  warnings  Warnings value for warnings.
     */
    public ShippingstatusResponseSignature(
            Signature signature,
            Warnings warnings) {
        this.signature = signature;
        this.warnings = warnings;
    }

    /**
     * Getter for Signature.
     * @return Returns the Signature
     */
    @JsonGetter("Signature")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Signature getSignature() {
        return signature;
    }

    /**
     * Setter for Signature.
     * @param signature Value for Signature
     */
    @JsonSetter("Signature")
    public void setSignature(Signature signature) {
        this.signature = signature;
    }

    /**
     * Getter for Warnings.
     * @return Returns the Warnings
     */
    @JsonGetter("Warnings")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Warnings getWarnings() {
        return warnings;
    }

    /**
     * Setter for Warnings.
     * @param warnings Value for Warnings
     */
    @JsonSetter("Warnings")
    public void setWarnings(Warnings warnings) {
        this.warnings = warnings;
    }

    /**
     * Converts this ShippingstatusResponseSignature into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "ShippingstatusResponseSignature [" + "signature=" + signature + ", warnings="
                + warnings + "]";
    }

    /**
     * Builds a new {@link ShippingstatusResponseSignature.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link ShippingstatusResponseSignature.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .signature(getSignature())
                .warnings(getWarnings());
        return builder;
    }

    /**
     * Class to build instances of {@link ShippingstatusResponseSignature}.
     */
    public static class Builder {
        private Signature signature;
        private Warnings warnings;



        /**
         * Setter for signature.
         * @param  signature  Signature value for signature.
         * @return Builder
         */
        public Builder signature(Signature signature) {
            this.signature = signature;
            return this;
        }

        /**
         * Setter for warnings.
         * @param  warnings  Warnings value for warnings.
         * @return Builder
         */
        public Builder warnings(Warnings warnings) {
            this.warnings = warnings;
            return this;
        }

        /**
         * Builds a new {@link ShippingstatusResponseSignature} object using the set fields.
         * @return {@link ShippingstatusResponseSignature}
         */
        public ShippingstatusResponseSignature build() {
            return new ShippingstatusResponseSignature(signature, warnings);
        }
    }
}

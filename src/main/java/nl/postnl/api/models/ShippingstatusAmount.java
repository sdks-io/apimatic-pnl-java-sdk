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
 * This is a model class for ShippingstatusAmount type.
 */
public class ShippingstatusAmount {
    private String remboursBedrag;
    private String verzekerdBedrag;

    /**
     * Default constructor.
     */
    public ShippingstatusAmount() {
    }

    /**
     * Initialization constructor.
     * @param  remboursBedrag  String value for remboursBedrag.
     * @param  verzekerdBedrag  String value for verzekerdBedrag.
     */
    public ShippingstatusAmount(
            String remboursBedrag,
            String verzekerdBedrag) {
        this.remboursBedrag = remboursBedrag;
        this.verzekerdBedrag = verzekerdBedrag;
    }

    /**
     * Getter for RemboursBedrag.
     * The cash-on-delivery (COD) amount
     * @return Returns the String
     */
    @JsonGetter("RemboursBedrag")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getRemboursBedrag() {
        return remboursBedrag;
    }

    /**
     * Setter for RemboursBedrag.
     * The cash-on-delivery (COD) amount
     * @param remboursBedrag Value for String
     */
    @JsonSetter("RemboursBedrag")
    public void setRemboursBedrag(String remboursBedrag) {
        this.remboursBedrag = remboursBedrag;
    }

    /**
     * Getter for VerzekerdBedrag.
     * The insurance amount of the shipment
     * @return Returns the String
     */
    @JsonGetter("VerzekerdBedrag")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getVerzekerdBedrag() {
        return verzekerdBedrag;
    }

    /**
     * Setter for VerzekerdBedrag.
     * The insurance amount of the shipment
     * @param verzekerdBedrag Value for String
     */
    @JsonSetter("VerzekerdBedrag")
    public void setVerzekerdBedrag(String verzekerdBedrag) {
        this.verzekerdBedrag = verzekerdBedrag;
    }

    /**
     * Converts this ShippingstatusAmount into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "ShippingstatusAmount [" + "remboursBedrag=" + remboursBedrag + ", verzekerdBedrag="
                + verzekerdBedrag + "]";
    }

    /**
     * Builds a new {@link ShippingstatusAmount.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link ShippingstatusAmount.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .remboursBedrag(getRemboursBedrag())
                .verzekerdBedrag(getVerzekerdBedrag());
        return builder;
    }

    /**
     * Class to build instances of {@link ShippingstatusAmount}.
     */
    public static class Builder {
        private String remboursBedrag;
        private String verzekerdBedrag;



        /**
         * Setter for remboursBedrag.
         * @param  remboursBedrag  String value for remboursBedrag.
         * @return Builder
         */
        public Builder remboursBedrag(String remboursBedrag) {
            this.remboursBedrag = remboursBedrag;
            return this;
        }

        /**
         * Setter for verzekerdBedrag.
         * @param  verzekerdBedrag  String value for verzekerdBedrag.
         * @return Builder
         */
        public Builder verzekerdBedrag(String verzekerdBedrag) {
            this.verzekerdBedrag = verzekerdBedrag;
            return this;
        }

        /**
         * Builds a new {@link ShippingstatusAmount} object using the set fields.
         * @return {@link ShippingstatusAmount}
         */
        public ShippingstatusAmount build() {
            return new ShippingstatusAmount(remboursBedrag, verzekerdBedrag);
        }
    }
}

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
 * This is a model class for ShippingstatusDimension type.
 */
public class ShippingstatusDimension {
    private String weight;
    private String height;
    private String length;
    private String width;
    private String volume;

    /**
     * Default constructor.
     */
    public ShippingstatusDimension() {
    }

    /**
     * Initialization constructor.
     * @param  weight  String value for weight.
     * @param  height  String value for height.
     * @param  length  String value for length.
     * @param  width  String value for width.
     * @param  volume  String value for volume.
     */
    public ShippingstatusDimension(
            String weight,
            String height,
            String length,
            String width,
            String volume) {
        this.weight = weight;
        this.height = height;
        this.length = length;
        this.width = width;
        this.volume = volume;
    }

    /**
     * Getter for Weight.
     * The weight of the shipment
     * @return Returns the String
     */
    @JsonGetter("Weight")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getWeight() {
        return weight;
    }

    /**
     * Setter for Weight.
     * The weight of the shipment
     * @param weight Value for String
     */
    @JsonSetter("Weight")
    public void setWeight(String weight) {
        this.weight = weight;
    }

    /**
     * Getter for Height.
     * The height of the shipment
     * @return Returns the String
     */
    @JsonGetter("Height")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getHeight() {
        return height;
    }

    /**
     * Setter for Height.
     * The height of the shipment
     * @param height Value for String
     */
    @JsonSetter("Height")
    public void setHeight(String height) {
        this.height = height;
    }

    /**
     * Getter for Length.
     * The length of the shipment
     * @return Returns the String
     */
    @JsonGetter("Length")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getLength() {
        return length;
    }

    /**
     * Setter for Length.
     * The length of the shipment
     * @param length Value for String
     */
    @JsonSetter("Length")
    public void setLength(String length) {
        this.length = length;
    }

    /**
     * Getter for Width.
     * The width of the shipment
     * @return Returns the String
     */
    @JsonGetter("Width")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getWidth() {
        return width;
    }

    /**
     * Setter for Width.
     * The width of the shipment
     * @param width Value for String
     */
    @JsonSetter("Width")
    public void setWidth(String width) {
        this.width = width;
    }

    /**
     * Getter for Volume.
     * The volume of the shipment
     * @return Returns the String
     */
    @JsonGetter("Volume")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getVolume() {
        return volume;
    }

    /**
     * Setter for Volume.
     * The volume of the shipment
     * @param volume Value for String
     */
    @JsonSetter("Volume")
    public void setVolume(String volume) {
        this.volume = volume;
    }

    /**
     * Converts this ShippingstatusDimension into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "ShippingstatusDimension [" + "weight=" + weight + ", height=" + height + ", length="
                + length + ", width=" + width + ", volume=" + volume + "]";
    }

    /**
     * Builds a new {@link ShippingstatusDimension.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link ShippingstatusDimension.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .weight(getWeight())
                .height(getHeight())
                .length(getLength())
                .width(getWidth())
                .volume(getVolume());
        return builder;
    }

    /**
     * Class to build instances of {@link ShippingstatusDimension}.
     */
    public static class Builder {
        private String weight;
        private String height;
        private String length;
        private String width;
        private String volume;



        /**
         * Setter for weight.
         * @param  weight  String value for weight.
         * @return Builder
         */
        public Builder weight(String weight) {
            this.weight = weight;
            return this;
        }

        /**
         * Setter for height.
         * @param  height  String value for height.
         * @return Builder
         */
        public Builder height(String height) {
            this.height = height;
            return this;
        }

        /**
         * Setter for length.
         * @param  length  String value for length.
         * @return Builder
         */
        public Builder length(String length) {
            this.length = length;
            return this;
        }

        /**
         * Setter for width.
         * @param  width  String value for width.
         * @return Builder
         */
        public Builder width(String width) {
            this.width = width;
            return this;
        }

        /**
         * Setter for volume.
         * @param  volume  String value for volume.
         * @return Builder
         */
        public Builder volume(String volume) {
            this.volume = volume;
            return this;
        }

        /**
         * Builds a new {@link ShippingstatusDimension} object using the set fields.
         * @return {@link ShippingstatusDimension}
         */
        public ShippingstatusDimension build() {
            return new ShippingstatusDimension(weight, height, length, width, volume);
        }
    }
}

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
 * This is a model class for Dimension type.
 */
public class Dimension {
    private Integer height;
    private Integer length;
    private Integer volume;
    private int weight;
    private Integer width;

    /**
     * Default constructor.
     */
    public Dimension() {
    }

    /**
     * Initialization constructor.
     * @param  weight  int value for weight.
     * @param  height  Integer value for height.
     * @param  length  Integer value for length.
     * @param  volume  Integer value for volume.
     * @param  width  Integer value for width.
     */
    public Dimension(
            int weight,
            Integer height,
            Integer length,
            Integer volume,
            Integer width) {
        this.height = height;
        this.length = length;
        this.volume = volume;
        this.weight = weight;
        this.width = width;
    }

    /**
     * Getter for Height.
     * The shortest side of the shipment in millimeters (mm).
     * @return Returns the Integer
     */
    @JsonGetter("Height")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Integer getHeight() {
        return height;
    }

    /**
     * Setter for Height.
     * The shortest side of the shipment in millimeters (mm).
     * @param height Value for Integer
     */
    @JsonSetter("Height")
    public void setHeight(Integer height) {
        this.height = height;
    }

    /**
     * Getter for Length.
     * The longest side of the shipment in millimeters (mm).
     * @return Returns the Integer
     */
    @JsonGetter("Length")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Integer getLength() {
        return length;
    }

    /**
     * Setter for Length.
     * The longest side of the shipment in millimeters (mm).
     * @param length Value for Integer
     */
    @JsonSetter("Length")
    public void setLength(Integer length) {
        this.length = length;
    }

    /**
     * Getter for Volume.
     * Volume of the shipment in centimeters (cm3). Mandatory for E{@literal @}H-products.
     * @return Returns the Integer
     */
    @JsonGetter("Volume")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Integer getVolume() {
        return volume;
    }

    /**
     * Setter for Volume.
     * Volume of the shipment in centimeters (cm3). Mandatory for E{@literal @}H-products.
     * @param volume Value for Integer
     */
    @JsonSetter("Volume")
    public void setVolume(Integer volume) {
        this.volume = volume;
    }

    /**
     * Getter for Weight.
     * Weight of the shipment in grams. Approximate weight suffices
     * @return Returns the int
     */
    @JsonGetter("Weight")
    public int getWeight() {
        return weight;
    }

    /**
     * Setter for Weight.
     * Weight of the shipment in grams. Approximate weight suffices
     * @param weight Value for int
     */
    @JsonSetter("Weight")
    public void setWeight(int weight) {
        this.weight = weight;
    }

    /**
     * Getter for Width.
     * The second longest side of the shipment in millimeters (mm).
     * @return Returns the Integer
     */
    @JsonGetter("Width")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Integer getWidth() {
        return width;
    }

    /**
     * Setter for Width.
     * The second longest side of the shipment in millimeters (mm).
     * @param width Value for Integer
     */
    @JsonSetter("Width")
    public void setWidth(Integer width) {
        this.width = width;
    }

    /**
     * Converts this Dimension into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "Dimension [" + "weight=" + weight + ", height=" + height + ", length=" + length
                + ", volume=" + volume + ", width=" + width + "]";
    }

    /**
     * Builds a new {@link Dimension.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link Dimension.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder(weight)
                .height(getHeight())
                .length(getLength())
                .volume(getVolume())
                .width(getWidth());
        return builder;
    }

    /**
     * Class to build instances of {@link Dimension}.
     */
    public static class Builder {
        private int weight;
        private Integer height;
        private Integer length;
        private Integer volume;
        private Integer width;

        /**
         * Initialization constructor.
         */
        public Builder() {
        }

        /**
         * Initialization constructor.
         * @param  weight  int value for weight.
         */
        public Builder(int weight) {
            this.weight = weight;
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
         * Setter for height.
         * @param  height  Integer value for height.
         * @return Builder
         */
        public Builder height(Integer height) {
            this.height = height;
            return this;
        }

        /**
         * Setter for length.
         * @param  length  Integer value for length.
         * @return Builder
         */
        public Builder length(Integer length) {
            this.length = length;
            return this;
        }

        /**
         * Setter for volume.
         * @param  volume  Integer value for volume.
         * @return Builder
         */
        public Builder volume(Integer volume) {
            this.volume = volume;
            return this;
        }

        /**
         * Setter for width.
         * @param  width  Integer value for width.
         * @return Builder
         */
        public Builder width(Integer width) {
            this.width = width;
            return this;
        }

        /**
         * Builds a new {@link Dimension} object using the set fields.
         * @return {@link Dimension}
         */
        public Dimension build() {
            return new Dimension(weight, height, length, volume, width);
        }
    }
}

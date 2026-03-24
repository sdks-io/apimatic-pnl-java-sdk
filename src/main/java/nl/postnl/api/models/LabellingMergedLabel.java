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
 * This is a model class for LabellingMergedLabel type.
 */
public class LabellingMergedLabel {
    private List<String> barcodes;
    private List<LabellingLabel> labels;

    /**
     * Default constructor.
     */
    public LabellingMergedLabel() {
    }

    /**
     * Initialization constructor.
     * @param  barcodes  List of String value for barcodes.
     * @param  labels  List of LabellingLabel value for labels.
     */
    public LabellingMergedLabel(
            List<String> barcodes,
            List<LabellingLabel> labels) {
        this.barcodes = barcodes;
        this.labels = labels;
    }

    /**
     * Getter for Barcodes.
     * @return Returns the List of String
     */
    @JsonGetter("Barcodes")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<String> getBarcodes() {
        return barcodes;
    }

    /**
     * Setter for Barcodes.
     * @param barcodes Value for List of String
     */
    @JsonSetter("Barcodes")
    public void setBarcodes(List<String> barcodes) {
        this.barcodes = barcodes;
    }

    /**
     * Getter for Labels.
     * @return Returns the List of LabellingLabel
     */
    @JsonGetter("Labels")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<LabellingLabel> getLabels() {
        return labels;
    }

    /**
     * Setter for Labels.
     * @param labels Value for List of LabellingLabel
     */
    @JsonSetter("Labels")
    public void setLabels(List<LabellingLabel> labels) {
        this.labels = labels;
    }

    /**
     * Converts this LabellingMergedLabel into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "LabellingMergedLabel [" + "barcodes=" + barcodes + ", labels=" + labels + "]";
    }

    /**
     * Builds a new {@link LabellingMergedLabel.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link LabellingMergedLabel.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .barcodes(getBarcodes())
                .labels(getLabels());
        return builder;
    }

    /**
     * Class to build instances of {@link LabellingMergedLabel}.
     */
    public static class Builder {
        private List<String> barcodes;
        private List<LabellingLabel> labels;



        /**
         * Setter for barcodes.
         * @param  barcodes  List of String value for barcodes.
         * @return Builder
         */
        public Builder barcodes(List<String> barcodes) {
            this.barcodes = barcodes;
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
         * Builds a new {@link LabellingMergedLabel} object using the set fields.
         * @return {@link LabellingMergedLabel}
         */
        public LabellingMergedLabel build() {
            return new LabellingMergedLabel(barcodes, labels);
        }
    }
}

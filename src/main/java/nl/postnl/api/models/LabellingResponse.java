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
 * This is a model class for LabellingResponse type.
 */
public class LabellingResponse {
    private List<LabellingMergedLabel> mergedLabels;
    private List<LabellingResponseShipment> responseShipments;

    /**
     * Default constructor.
     */
    public LabellingResponse() {
    }

    /**
     * Initialization constructor.
     * @param  mergedLabels  List of LabellingMergedLabel value for mergedLabels.
     * @param  responseShipments  List of LabellingResponseShipment value for responseShipments.
     */
    public LabellingResponse(
            List<LabellingMergedLabel> mergedLabels,
            List<LabellingResponseShipment> responseShipments) {
        this.mergedLabels = mergedLabels;
        this.responseShipments = responseShipments;
    }

    /**
     * Getter for MergedLabels.
     * The merged label output; only returned if the printer type selected in your request merges
     * the pdf labels into a single file (e.g. using GraphicFile|Merge).
     * @return Returns the List of LabellingMergedLabel
     */
    @JsonGetter("MergedLabels")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<LabellingMergedLabel> getMergedLabels() {
        return mergedLabels;
    }

    /**
     * Setter for MergedLabels.
     * The merged label output; only returned if the printer type selected in your request merges
     * the pdf labels into a single file (e.g. using GraphicFile|Merge).
     * @param mergedLabels Value for List of LabellingMergedLabel
     */
    @JsonSetter("MergedLabels")
    public void setMergedLabels(List<LabellingMergedLabel> mergedLabels) {
        this.mergedLabels = mergedLabels;
    }

    /**
     * Getter for ResponseShipments.
     * @return Returns the List of LabellingResponseShipment
     */
    @JsonGetter("ResponseShipments")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<LabellingResponseShipment> getResponseShipments() {
        return responseShipments;
    }

    /**
     * Setter for ResponseShipments.
     * @param responseShipments Value for List of LabellingResponseShipment
     */
    @JsonSetter("ResponseShipments")
    public void setResponseShipments(List<LabellingResponseShipment> responseShipments) {
        this.responseShipments = responseShipments;
    }

    /**
     * Converts this LabellingResponse into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "LabellingResponse [" + "mergedLabels=" + mergedLabels + ", responseShipments="
                + responseShipments + "]";
    }

    /**
     * Builds a new {@link LabellingResponse.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link LabellingResponse.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .mergedLabels(getMergedLabels())
                .responseShipments(getResponseShipments());
        return builder;
    }

    /**
     * Class to build instances of {@link LabellingResponse}.
     */
    public static class Builder {
        private List<LabellingMergedLabel> mergedLabels;
        private List<LabellingResponseShipment> responseShipments;



        /**
         * Setter for mergedLabels.
         * @param  mergedLabels  List of LabellingMergedLabel value for mergedLabels.
         * @return Builder
         */
        public Builder mergedLabels(List<LabellingMergedLabel> mergedLabels) {
            this.mergedLabels = mergedLabels;
            return this;
        }

        /**
         * Setter for responseShipments.
         * @param  responseShipments  List of LabellingResponseShipment value for responseShipments.
         * @return Builder
         */
        public Builder responseShipments(List<LabellingResponseShipment> responseShipments) {
            this.responseShipments = responseShipments;
            return this;
        }

        /**
         * Builds a new {@link LabellingResponse} object using the set fields.
         * @return {@link LabellingResponse}
         */
        public LabellingResponse build() {
            return new LabellingResponse(mergedLabels, responseShipments);
        }
    }
}

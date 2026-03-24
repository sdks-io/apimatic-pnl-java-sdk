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
 * This is a model class for LabellingLabel type.
 */
public class LabellingLabel {
    private String content;
    private String labeltype;
    private String outputType;

    /**
     * Default constructor.
     */
    public LabellingLabel() {
    }

    /**
     * Initialization constructor.
     * @param  content  String value for content.
     * @param  labeltype  String value for labeltype.
     * @param  outputType  String value for outputType.
     */
    public LabellingLabel(
            String content,
            String labeltype,
            String outputType) {
        this.content = content;
        this.labeltype = labeltype;
        this.outputType = outputType;
    }

    /**
     * Getter for Content.
     * Base64 encoded label content
     * @return Returns the String
     */
    @JsonGetter("Content")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getContent() {
        return content;
    }

    /**
     * Setter for Content.
     * Base64 encoded label content
     * @param content Value for String
     */
    @JsonSetter("Content")
    public void setContent(String content) {
        this.content = content;
    }

    /**
     * Getter for Labeltype.
     * Type of the label. See possible [Label
     * types](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/label-types)
     * @return Returns the String
     */
    @JsonGetter("Labeltype")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getLabeltype() {
        return labeltype;
    }

    /**
     * Setter for Labeltype.
     * Type of the label. See possible [Label
     * types](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/label-types)
     * @param labeltype Value for String
     */
    @JsonSetter("Labeltype")
    public void setLabeltype(String labeltype) {
        this.labeltype = labeltype;
    }

    /**
     * Getter for OutputType.
     * Content type of the label, e.g. zebra of pdf.
     * @return Returns the String
     */
    @JsonGetter("OutputType")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getOutputType() {
        return outputType;
    }

    /**
     * Setter for OutputType.
     * Content type of the label, e.g. zebra of pdf.
     * @param outputType Value for String
     */
    @JsonSetter("OutputType")
    public void setOutputType(String outputType) {
        this.outputType = outputType;
    }

    /**
     * Converts this LabellingLabel into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "LabellingLabel [" + "content=" + content + ", labeltype=" + labeltype
                + ", outputType=" + outputType + "]";
    }

    /**
     * Builds a new {@link LabellingLabel.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link LabellingLabel.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .content(getContent())
                .labeltype(getLabeltype())
                .outputType(getOutputType());
        return builder;
    }

    /**
     * Class to build instances of {@link LabellingLabel}.
     */
    public static class Builder {
        private String content;
        private String labeltype;
        private String outputType;



        /**
         * Setter for content.
         * @param  content  String value for content.
         * @return Builder
         */
        public Builder content(String content) {
            this.content = content;
            return this;
        }

        /**
         * Setter for labeltype.
         * @param  labeltype  String value for labeltype.
         * @return Builder
         */
        public Builder labeltype(String labeltype) {
            this.labeltype = labeltype;
            return this;
        }

        /**
         * Setter for outputType.
         * @param  outputType  String value for outputType.
         * @return Builder
         */
        public Builder outputType(String outputType) {
            this.outputType = outputType;
            return this;
        }

        /**
         * Builds a new {@link LabellingLabel} object using the set fields.
         * @return {@link LabellingLabel}
         */
        public LabellingLabel build() {
            return new LabellingLabel(content, labeltype, outputType);
        }
    }
}

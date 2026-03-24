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
 * This is a model class for ReasonNoTimeframes type.
 */
public class ReasonNoTimeframes {
    private List<ReasonNoTimeframe> reasonNoTimeframe;

    /**
     * Default constructor.
     */
    public ReasonNoTimeframes() {
    }

    /**
     * Initialization constructor.
     * @param  reasonNoTimeframe  List of ReasonNoTimeframe value for reasonNoTimeframe.
     */
    public ReasonNoTimeframes(
            List<ReasonNoTimeframe> reasonNoTimeframe) {
        this.reasonNoTimeframe = reasonNoTimeframe;
    }

    /**
     * Getter for ReasonNoTimeframe.
     * The reason why no timeframe was returned
     * @return Returns the List of ReasonNoTimeframe
     */
    @JsonGetter("ReasonNoTimeframe")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<ReasonNoTimeframe> getReasonNoTimeframe() {
        return reasonNoTimeframe;
    }

    /**
     * Setter for ReasonNoTimeframe.
     * The reason why no timeframe was returned
     * @param reasonNoTimeframe Value for List of ReasonNoTimeframe
     */
    @JsonSetter("ReasonNoTimeframe")
    public void setReasonNoTimeframe(List<ReasonNoTimeframe> reasonNoTimeframe) {
        this.reasonNoTimeframe = reasonNoTimeframe;
    }

    /**
     * Converts this ReasonNoTimeframes into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "ReasonNoTimeframes [" + "reasonNoTimeframe=" + reasonNoTimeframe + "]";
    }

    /**
     * Builds a new {@link ReasonNoTimeframes.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link ReasonNoTimeframes.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .reasonNoTimeframe(getReasonNoTimeframe());
        return builder;
    }

    /**
     * Class to build instances of {@link ReasonNoTimeframes}.
     */
    public static class Builder {
        private List<ReasonNoTimeframe> reasonNoTimeframe;



        /**
         * Setter for reasonNoTimeframe.
         * @param  reasonNoTimeframe  List of ReasonNoTimeframe value for reasonNoTimeframe.
         * @return Builder
         */
        public Builder reasonNoTimeframe(List<ReasonNoTimeframe> reasonNoTimeframe) {
            this.reasonNoTimeframe = reasonNoTimeframe;
            return this;
        }

        /**
         * Builds a new {@link ReasonNoTimeframes} object using the set fields.
         * @return {@link ReasonNoTimeframes}
         */
        public ReasonNoTimeframes build() {
            return new ReasonNoTimeframes(reasonNoTimeframe);
        }
    }
}

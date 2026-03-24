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
 * This is a model class for TimeframeResponse type.
 */
public class TimeframeResponse {
    private Timeframes timeframes;
    private ReasonNoTimeframes reasonNoTimeframes;

    /**
     * Default constructor.
     */
    public TimeframeResponse() {
    }

    /**
     * Initialization constructor.
     * @param  timeframes  Timeframes value for timeframes.
     * @param  reasonNoTimeframes  ReasonNoTimeframes value for reasonNoTimeframes.
     */
    public TimeframeResponse(
            Timeframes timeframes,
            ReasonNoTimeframes reasonNoTimeframes) {
        this.timeframes = timeframes;
        this.reasonNoTimeframes = reasonNoTimeframes;
    }

    /**
     * Getter for Timeframes.
     * @return Returns the Timeframes
     */
    @JsonGetter("Timeframes")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Timeframes getTimeframes() {
        return timeframes;
    }

    /**
     * Setter for Timeframes.
     * @param timeframes Value for Timeframes
     */
    @JsonSetter("Timeframes")
    public void setTimeframes(Timeframes timeframes) {
        this.timeframes = timeframes;
    }

    /**
     * Getter for ReasonNoTimeframes.
     * @return Returns the ReasonNoTimeframes
     */
    @JsonGetter("ReasonNoTimeframes")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public ReasonNoTimeframes getReasonNoTimeframes() {
        return reasonNoTimeframes;
    }

    /**
     * Setter for ReasonNoTimeframes.
     * @param reasonNoTimeframes Value for ReasonNoTimeframes
     */
    @JsonSetter("ReasonNoTimeframes")
    public void setReasonNoTimeframes(ReasonNoTimeframes reasonNoTimeframes) {
        this.reasonNoTimeframes = reasonNoTimeframes;
    }

    /**
     * Converts this TimeframeResponse into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "TimeframeResponse [" + "timeframes=" + timeframes + ", reasonNoTimeframes="
                + reasonNoTimeframes + "]";
    }

    /**
     * Builds a new {@link TimeframeResponse.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link TimeframeResponse.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .timeframes(getTimeframes())
                .reasonNoTimeframes(getReasonNoTimeframes());
        return builder;
    }

    /**
     * Class to build instances of {@link TimeframeResponse}.
     */
    public static class Builder {
        private Timeframes timeframes;
        private ReasonNoTimeframes reasonNoTimeframes;



        /**
         * Setter for timeframes.
         * @param  timeframes  Timeframes value for timeframes.
         * @return Builder
         */
        public Builder timeframes(Timeframes timeframes) {
            this.timeframes = timeframes;
            return this;
        }

        /**
         * Setter for reasonNoTimeframes.
         * @param  reasonNoTimeframes  ReasonNoTimeframes value for reasonNoTimeframes.
         * @return Builder
         */
        public Builder reasonNoTimeframes(ReasonNoTimeframes reasonNoTimeframes) {
            this.reasonNoTimeframes = reasonNoTimeframes;
            return this;
        }

        /**
         * Builds a new {@link TimeframeResponse} object using the set fields.
         * @return {@link TimeframeResponse}
         */
        public TimeframeResponse build() {
            return new TimeframeResponse(timeframes, reasonNoTimeframes);
        }
    }
}

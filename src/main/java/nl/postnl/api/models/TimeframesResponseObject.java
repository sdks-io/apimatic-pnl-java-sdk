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
 * This is a model class for TimeframesResponseObject type.
 */
public class TimeframesResponseObject {
    private List<TimeframeTimeframe> timeframeTimeframe;

    /**
     * Default constructor.
     */
    public TimeframesResponseObject() {
    }

    /**
     * Initialization constructor.
     * @param  timeframeTimeframe  List of TimeframeTimeframe value for timeframeTimeframe.
     */
    public TimeframesResponseObject(
            List<TimeframeTimeframe> timeframeTimeframe) {
        this.timeframeTimeframe = timeframeTimeframe;
    }

    /**
     * Getter for TimeframeTimeframe.
     * @return Returns the List of TimeframeTimeframe
     */
    @JsonGetter("TimeframeTimeframe")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<TimeframeTimeframe> getTimeframeTimeframe() {
        return timeframeTimeframe;
    }

    /**
     * Setter for TimeframeTimeframe.
     * @param timeframeTimeframe Value for List of TimeframeTimeframe
     */
    @JsonSetter("TimeframeTimeframe")
    public void setTimeframeTimeframe(List<TimeframeTimeframe> timeframeTimeframe) {
        this.timeframeTimeframe = timeframeTimeframe;
    }

    /**
     * Converts this TimeframesResponseObject into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "TimeframesResponseObject [" + "timeframeTimeframe=" + timeframeTimeframe + "]";
    }

    /**
     * Builds a new {@link TimeframesResponseObject.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link TimeframesResponseObject.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .timeframeTimeframe(getTimeframeTimeframe());
        return builder;
    }

    /**
     * Class to build instances of {@link TimeframesResponseObject}.
     */
    public static class Builder {
        private List<TimeframeTimeframe> timeframeTimeframe;



        /**
         * Setter for timeframeTimeframe.
         * @param  timeframeTimeframe  List of TimeframeTimeframe value for timeframeTimeframe.
         * @return Builder
         */
        public Builder timeframeTimeframe(List<TimeframeTimeframe> timeframeTimeframe) {
            this.timeframeTimeframe = timeframeTimeframe;
            return this;
        }

        /**
         * Builds a new {@link TimeframesResponseObject} object using the set fields.
         * @return {@link TimeframesResponseObject}
         */
        public TimeframesResponseObject build() {
            return new TimeframesResponseObject(timeframeTimeframe);
        }
    }
}

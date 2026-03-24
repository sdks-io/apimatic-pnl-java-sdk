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
 * This is a model class for Timeframes type.
 */
public class Timeframes {
    private List<Timeframe> timeframe;

    /**
     * Default constructor.
     */
    public Timeframes() {
    }

    /**
     * Initialization constructor.
     * @param  timeframe  List of Timeframe value for timeframe.
     */
    public Timeframes(
            List<Timeframe> timeframe) {
        this.timeframe = timeframe;
    }

    /**
     * Getter for Timeframe.
     * A calculated delivery timeframe
     * @return Returns the List of Timeframe
     */
    @JsonGetter("Timeframe")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<Timeframe> getTimeframe() {
        return timeframe;
    }

    /**
     * Setter for Timeframe.
     * A calculated delivery timeframe
     * @param timeframe Value for List of Timeframe
     */
    @JsonSetter("Timeframe")
    public void setTimeframe(List<Timeframe> timeframe) {
        this.timeframe = timeframe;
    }

    /**
     * Converts this Timeframes into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "Timeframes [" + "timeframe=" + timeframe + "]";
    }

    /**
     * Builds a new {@link Timeframes.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link Timeframes.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .timeframe(getTimeframe());
        return builder;
    }

    /**
     * Class to build instances of {@link Timeframes}.
     */
    public static class Builder {
        private List<Timeframe> timeframe;



        /**
         * Setter for timeframe.
         * @param  timeframe  List of Timeframe value for timeframe.
         * @return Builder
         */
        public Builder timeframe(List<Timeframe> timeframe) {
            this.timeframe = timeframe;
            return this;
        }

        /**
         * Builds a new {@link Timeframes} object using the set fields.
         * @return {@link Timeframes}
         */
        public Timeframes build() {
            return new Timeframes(timeframe);
        }
    }
}

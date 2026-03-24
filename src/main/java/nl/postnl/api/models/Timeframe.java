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
 * This is a model class for Timeframe type.
 */
public class Timeframe {
    private String date;
    private TimeframesResponseObject timeframes;

    /**
     * Default constructor.
     */
    public Timeframe() {
    }

    /**
     * Initialization constructor.
     * @param  date  String value for date.
     * @param  timeframes  TimeframesResponseObject value for timeframes.
     */
    public Timeframe(
            String date,
            TimeframesResponseObject timeframes) {
        this.date = date;
        this.timeframes = timeframes;
    }

    /**
     * Getter for Date.
     * The expected date of delivery
     * @return Returns the String
     */
    @JsonGetter("Date")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getDate() {
        return date;
    }

    /**
     * Setter for Date.
     * The expected date of delivery
     * @param date Value for String
     */
    @JsonSetter("Date")
    public void setDate(String date) {
        this.date = date;
    }

    /**
     * Getter for Timeframes.
     * @return Returns the TimeframesResponseObject
     */
    @JsonGetter("Timeframes")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public TimeframesResponseObject getTimeframes() {
        return timeframes;
    }

    /**
     * Setter for Timeframes.
     * @param timeframes Value for TimeframesResponseObject
     */
    @JsonSetter("Timeframes")
    public void setTimeframes(TimeframesResponseObject timeframes) {
        this.timeframes = timeframes;
    }

    /**
     * Converts this Timeframe into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "Timeframe [" + "date=" + date + ", timeframes=" + timeframes + "]";
    }

    /**
     * Builds a new {@link Timeframe.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link Timeframe.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .date(getDate())
                .timeframes(getTimeframes());
        return builder;
    }

    /**
     * Class to build instances of {@link Timeframe}.
     */
    public static class Builder {
        private String date;
        private TimeframesResponseObject timeframes;



        /**
         * Setter for date.
         * @param  date  String value for date.
         * @return Builder
         */
        public Builder date(String date) {
            this.date = date;
            return this;
        }

        /**
         * Setter for timeframes.
         * @param  timeframes  TimeframesResponseObject value for timeframes.
         * @return Builder
         */
        public Builder timeframes(TimeframesResponseObject timeframes) {
            this.timeframes = timeframes;
            return this;
        }

        /**
         * Builds a new {@link Timeframe} object using the set fields.
         * @return {@link Timeframe}
         */
        public Timeframe build() {
            return new Timeframe(date, timeframes);
        }
    }
}

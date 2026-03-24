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
 * This is a model class for OpeningHoursPerDay type.
 */
public class OpeningHoursPerDay {
    private String from;
    private String to;

    /**
     * Default constructor.
     */
    public OpeningHoursPerDay() {
    }

    /**
     * Initialization constructor.
     * @param  from  String value for from.
     * @param  to  String value for to.
     */
    public OpeningHoursPerDay(
            String from,
            String to) {
        this.from = from;
        this.to = to;
    }

    /**
     * Getter for From.
     * @return Returns the String
     */
    @JsonGetter("From")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getFrom() {
        return from;
    }

    /**
     * Setter for From.
     * @param from Value for String
     */
    @JsonSetter("From")
    public void setFrom(String from) {
        this.from = from;
    }

    /**
     * Getter for To.
     * @return Returns the String
     */
    @JsonGetter("To")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getTo() {
        return to;
    }

    /**
     * Setter for To.
     * @param to Value for String
     */
    @JsonSetter("To")
    public void setTo(String to) {
        this.to = to;
    }

    /**
     * Converts this OpeningHoursPerDay into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "OpeningHoursPerDay [" + "from=" + from + ", to=" + to + "]";
    }

    /**
     * Builds a new {@link OpeningHoursPerDay.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link OpeningHoursPerDay.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .from(getFrom())
                .to(getTo());
        return builder;
    }

    /**
     * Class to build instances of {@link OpeningHoursPerDay}.
     */
    public static class Builder {
        private String from;
        private String to;



        /**
         * Setter for from.
         * @param  from  String value for from.
         * @return Builder
         */
        public Builder from(String from) {
            this.from = from;
            return this;
        }

        /**
         * Setter for to.
         * @param  to  String value for to.
         * @return Builder
         */
        public Builder to(String to) {
            this.to = to;
            return this;
        }

        /**
         * Builds a new {@link OpeningHoursPerDay} object using the set fields.
         * @return {@link OpeningHoursPerDay}
         */
        public OpeningHoursPerDay build() {
            return new OpeningHoursPerDay(from, to);
        }
    }
}

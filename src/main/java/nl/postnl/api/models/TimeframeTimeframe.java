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
 * This is a model class for TimeframeTimeframe type.
 */
public class TimeframeTimeframe {
    private String from;
    private Options options;
    private String to;
    private Sustainability sustainability;

    /**
     * Default constructor.
     */
    public TimeframeTimeframe() {
    }

    /**
     * Initialization constructor.
     * @param  from  String value for from.
     * @param  options  Options value for options.
     * @param  to  String value for to.
     * @param  sustainability  Sustainability value for sustainability.
     */
    public TimeframeTimeframe(
            String from,
            Options options,
            String to,
            Sustainability sustainability) {
        this.from = from;
        this.options = options;
        this.to = to;
        this.sustainability = sustainability;
    }

    /**
     * Getter for From.
     * The start time of the expected delivery window
     * @return Returns the String
     */
    @JsonGetter("From")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getFrom() {
        return from;
    }

    /**
     * Setter for From.
     * The start time of the expected delivery window
     * @param from Value for String
     */
    @JsonSetter("From")
    public void setFrom(String from) {
        this.from = from;
    }

    /**
     * Getter for Options.
     * The delivery option for which the timeframe is calculated. See [Delivery
     * Options](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/delivery-options)
     * for possible values.
     * @return Returns the Options
     */
    @JsonGetter("Options")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Options getOptions() {
        return options;
    }

    /**
     * Setter for Options.
     * The delivery option for which the timeframe is calculated. See [Delivery
     * Options](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/delivery-options)
     * for possible values.
     * @param options Value for Options
     */
    @JsonSetter("Options")
    public void setOptions(Options options) {
        this.options = options;
    }

    /**
     * Getter for To.
     * The end time of the expected delivery window
     * @return Returns the String
     */
    @JsonGetter("To")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getTo() {
        return to;
    }

    /**
     * Setter for To.
     * The end time of the expected delivery window
     * @param to Value for String
     */
    @JsonSetter("To")
    public void setTo(String to) {
        this.to = to;
    }

    /**
     * Getter for Sustainability.
     * Sustainability score; see [Sustainability
     * codes](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/sustainability-codes)
     * for possible values.
     * @return Returns the Sustainability
     */
    @JsonGetter("Sustainability")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Sustainability getSustainability() {
        return sustainability;
    }

    /**
     * Setter for Sustainability.
     * Sustainability score; see [Sustainability
     * codes](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/sustainability-codes)
     * for possible values.
     * @param sustainability Value for Sustainability
     */
    @JsonSetter("Sustainability")
    public void setSustainability(Sustainability sustainability) {
        this.sustainability = sustainability;
    }

    /**
     * Converts this TimeframeTimeframe into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "TimeframeTimeframe [" + "from=" + from + ", options=" + options + ", to=" + to
                + ", sustainability=" + sustainability + "]";
    }

    /**
     * Builds a new {@link TimeframeTimeframe.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link TimeframeTimeframe.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .from(getFrom())
                .options(getOptions())
                .to(getTo())
                .sustainability(getSustainability());
        return builder;
    }

    /**
     * Class to build instances of {@link TimeframeTimeframe}.
     */
    public static class Builder {
        private String from;
        private Options options;
        private String to;
        private Sustainability sustainability;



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
         * Setter for options.
         * @param  options  Options value for options.
         * @return Builder
         */
        public Builder options(Options options) {
            this.options = options;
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
         * Setter for sustainability.
         * @param  sustainability  Sustainability value for sustainability.
         * @return Builder
         */
        public Builder sustainability(Sustainability sustainability) {
            this.sustainability = sustainability;
            return this;
        }

        /**
         * Builds a new {@link TimeframeTimeframe} object using the set fields.
         * @return {@link TimeframeTimeframe}
         */
        public TimeframeTimeframe build() {
            return new TimeframeTimeframe(from, options, to, sustainability);
        }
    }
}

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
 * This is a model class for ReasonNoTimeframe type.
 */
public class ReasonNoTimeframe {
    private String code;
    private String date;
    private String description;
    private NoTimeframesOptions options;
    private Sustainability sustainability;

    /**
     * Default constructor.
     */
    public ReasonNoTimeframe() {
    }

    /**
     * Initialization constructor.
     * @param  code  String value for code.
     * @param  date  String value for date.
     * @param  description  String value for description.
     * @param  options  NoTimeframesOptions value for options.
     * @param  sustainability  Sustainability value for sustainability.
     */
    public ReasonNoTimeframe(
            String code,
            String date,
            String description,
            NoTimeframesOptions options,
            Sustainability sustainability) {
        this.code = code;
        this.date = date;
        this.description = description;
        this.options = options;
        this.sustainability = sustainability;
    }

    /**
     * Getter for Code.
     * The reason code
     * @return Returns the String
     */
    @JsonGetter("Code")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCode() {
        return code;
    }

    /**
     * Setter for Code.
     * The reason code
     * @param code Value for String
     */
    @JsonSetter("Code")
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Getter for Date.
     * The date associated with the reason no timeframe was calculated
     * @return Returns the String
     */
    @JsonGetter("Date")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getDate() {
        return date;
    }

    /**
     * Setter for Date.
     * The date associated with the reason no timeframe was calculated
     * @param date Value for String
     */
    @JsonSetter("Date")
    public void setDate(String date) {
        this.date = date;
    }

    /**
     * Getter for Description.
     * The description associated with the reason no timeframe was calculated
     * @return Returns the String
     */
    @JsonGetter("Description")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getDescription() {
        return description;
    }

    /**
     * Setter for Description.
     * The description associated with the reason no timeframe was calculated
     * @param description Value for String
     */
    @JsonSetter("Description")
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Getter for Options.
     * The option for which no timeframe was calculated for a specific date
     * @return Returns the NoTimeframesOptions
     */
    @JsonGetter("Options")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public NoTimeframesOptions getOptions() {
        return options;
    }

    /**
     * Setter for Options.
     * The option for which no timeframe was calculated for a specific date
     * @param options Value for NoTimeframesOptions
     */
    @JsonSetter("Options")
    public void setOptions(NoTimeframesOptions options) {
        this.options = options;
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
     * Converts this ReasonNoTimeframe into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "ReasonNoTimeframe [" + "code=" + code + ", date=" + date + ", description="
                + description + ", options=" + options + ", sustainability=" + sustainability + "]";
    }

    /**
     * Builds a new {@link ReasonNoTimeframe.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link ReasonNoTimeframe.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .code(getCode())
                .date(getDate())
                .description(getDescription())
                .options(getOptions())
                .sustainability(getSustainability());
        return builder;
    }

    /**
     * Class to build instances of {@link ReasonNoTimeframe}.
     */
    public static class Builder {
        private String code;
        private String date;
        private String description;
        private NoTimeframesOptions options;
        private Sustainability sustainability;



        /**
         * Setter for code.
         * @param  code  String value for code.
         * @return Builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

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
         * Setter for description.
         * @param  description  String value for description.
         * @return Builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * Setter for options.
         * @param  options  NoTimeframesOptions value for options.
         * @return Builder
         */
        public Builder options(NoTimeframesOptions options) {
            this.options = options;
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
         * Builds a new {@link ReasonNoTimeframe} object using the set fields.
         * @return {@link ReasonNoTimeframe}
         */
        public ReasonNoTimeframe build() {
            return new ReasonNoTimeframe(code, date, description, options, sustainability);
        }
    }
}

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
 * This is a model class for CheckoutCutOffTime type.
 */
public class CheckoutCutOffTime {
    private CheckoutCutOffDayEnum day;
    private Boolean available;
    private CheckoutCutOffTypeEnum type;
    private String time;

    /**
     * Default constructor.
     */
    public CheckoutCutOffTime() {
    }

    /**
     * Initialization constructor.
     * @param  day  CheckoutCutOffDayEnum value for day.
     * @param  available  Boolean value for available.
     * @param  type  CheckoutCutOffTypeEnum value for type.
     * @param  time  String value for time.
     */
    public CheckoutCutOffTime(
            CheckoutCutOffDayEnum day,
            Boolean available,
            CheckoutCutOffTypeEnum type,
            String time) {
        this.day = day;
        this.available = available;
        this.type = type;
        this.time = time;
    }

    /**
     * Getter for Day.
     * The day for which the cutoff time applies. 00 is your default cutoff that applies to all
     * otherwise not specified days, 01 to 07 is Monday to Sunday.
     * @return Returns the CheckoutCutOffDayEnum
     */
    @JsonGetter("Day")
    public CheckoutCutOffDayEnum getDay() {
        return day;
    }

    /**
     * Setter for Day.
     * The day for which the cutoff time applies. 00 is your default cutoff that applies to all
     * otherwise not specified days, 01 to 07 is Monday to Sunday.
     * @param day Value for CheckoutCutOffDayEnum
     */
    @JsonSetter("Day")
    public void setDay(CheckoutCutOffDayEnum day) {
        this.day = day;
    }

    /**
     * Getter for Available.
     * Specifies whether you are available to process shipments during the selected day
     * @return Returns the Boolean
     */
    @JsonGetter("Available")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Boolean getAvailable() {
        return available;
    }

    /**
     * Setter for Available.
     * Specifies whether you are available to process shipments during the selected day
     * @param available Value for Boolean
     */
    @JsonSetter("Available")
    public void setAvailable(Boolean available) {
        this.available = available;
    }

    /**
     * Getter for Type.
     * Specifies the type belonging to the cutoff time.
     * @return Returns the CheckoutCutOffTypeEnum
     */
    @JsonGetter("Type")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public CheckoutCutOffTypeEnum getType() {
        return type;
    }

    /**
     * Setter for Type.
     * Specifies the type belonging to the cutoff time.
     * @param type Value for CheckoutCutOffTypeEnum
     */
    @JsonSetter("Type")
    public void setType(CheckoutCutOffTypeEnum type) {
        this.type = type;
    }

    /**
     * Getter for Time.
     * Specifies the cutoff time (mandatory when Available is true)
     * @return Returns the String
     */
    @JsonGetter("Time")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getTime() {
        return time;
    }

    /**
     * Setter for Time.
     * Specifies the cutoff time (mandatory when Available is true)
     * @param time Value for String
     */
    @JsonSetter("Time")
    public void setTime(String time) {
        this.time = time;
    }

    /**
     * Converts this CheckoutCutOffTime into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "CheckoutCutOffTime [" + "day=" + day + ", available=" + available + ", type=" + type
                + ", time=" + time + "]";
    }

    /**
     * Builds a new {@link CheckoutCutOffTime.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link CheckoutCutOffTime.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder(day)
                .available(getAvailable())
                .type(getType())
                .time(getTime());
        return builder;
    }

    /**
     * Class to build instances of {@link CheckoutCutOffTime}.
     */
    public static class Builder {
        private CheckoutCutOffDayEnum day;
        private Boolean available;
        private CheckoutCutOffTypeEnum type;
        private String time;

        /**
         * Initialization constructor.
         */
        public Builder() {
        }

        /**
         * Initialization constructor.
         * @param  day  CheckoutCutOffDayEnum value for day.
         */
        public Builder(CheckoutCutOffDayEnum day) {
            this.day = day;
        }

        /**
         * Setter for day.
         * @param  day  CheckoutCutOffDayEnum value for day.
         * @return Builder
         */
        public Builder day(CheckoutCutOffDayEnum day) {
            this.day = day;
            return this;
        }

        /**
         * Setter for available.
         * @param  available  Boolean value for available.
         * @return Builder
         */
        public Builder available(Boolean available) {
            this.available = available;
            return this;
        }

        /**
         * Setter for type.
         * @param  type  CheckoutCutOffTypeEnum value for type.
         * @return Builder
         */
        public Builder type(CheckoutCutOffTypeEnum type) {
            this.type = type;
            return this;
        }

        /**
         * Setter for time.
         * @param  time  String value for time.
         * @return Builder
         */
        public Builder time(String time) {
            this.time = time;
            return this;
        }

        /**
         * Builds a new {@link CheckoutCutOffTime} object using the set fields.
         * @return {@link CheckoutCutOffTime}
         */
        public CheckoutCutOffTime build() {
            return new CheckoutCutOffTime(day, available, type, time);
        }
    }
}

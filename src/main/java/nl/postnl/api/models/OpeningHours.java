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
 * This is a model class for OpeningHours type.
 */
public class OpeningHours {
    private OpeningHoursPerDay monday;
    private OpeningHoursPerDay tuesday;
    private OpeningHoursPerDay wednesday;
    private OpeningHoursPerDay thursday;
    private OpeningHoursPerDay friday;
    private OpeningHoursPerDay saturday;
    private OpeningHoursPerDay sunday;

    /**
     * Default constructor.
     */
    public OpeningHours() {
    }

    /**
     * Initialization constructor.
     * @param  monday  OpeningHoursPerDay value for monday.
     * @param  tuesday  OpeningHoursPerDay value for tuesday.
     * @param  wednesday  OpeningHoursPerDay value for wednesday.
     * @param  thursday  OpeningHoursPerDay value for thursday.
     * @param  friday  OpeningHoursPerDay value for friday.
     * @param  saturday  OpeningHoursPerDay value for saturday.
     * @param  sunday  OpeningHoursPerDay value for sunday.
     */
    public OpeningHours(
            OpeningHoursPerDay monday,
            OpeningHoursPerDay tuesday,
            OpeningHoursPerDay wednesday,
            OpeningHoursPerDay thursday,
            OpeningHoursPerDay friday,
            OpeningHoursPerDay saturday,
            OpeningHoursPerDay sunday) {
        this.monday = monday;
        this.tuesday = tuesday;
        this.wednesday = wednesday;
        this.thursday = thursday;
        this.friday = friday;
        this.saturday = saturday;
        this.sunday = sunday;
    }

    /**
     * Getter for Monday.
     * @return Returns the OpeningHoursPerDay
     */
    @JsonGetter("Monday")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public OpeningHoursPerDay getMonday() {
        return monday;
    }

    /**
     * Setter for Monday.
     * @param monday Value for OpeningHoursPerDay
     */
    @JsonSetter("Monday")
    public void setMonday(OpeningHoursPerDay monday) {
        this.monday = monday;
    }

    /**
     * Getter for Tuesday.
     * @return Returns the OpeningHoursPerDay
     */
    @JsonGetter("Tuesday")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public OpeningHoursPerDay getTuesday() {
        return tuesday;
    }

    /**
     * Setter for Tuesday.
     * @param tuesday Value for OpeningHoursPerDay
     */
    @JsonSetter("Tuesday")
    public void setTuesday(OpeningHoursPerDay tuesday) {
        this.tuesday = tuesday;
    }

    /**
     * Getter for Wednesday.
     * @return Returns the OpeningHoursPerDay
     */
    @JsonGetter("Wednesday")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public OpeningHoursPerDay getWednesday() {
        return wednesday;
    }

    /**
     * Setter for Wednesday.
     * @param wednesday Value for OpeningHoursPerDay
     */
    @JsonSetter("Wednesday")
    public void setWednesday(OpeningHoursPerDay wednesday) {
        this.wednesday = wednesday;
    }

    /**
     * Getter for Thursday.
     * @return Returns the OpeningHoursPerDay
     */
    @JsonGetter("Thursday")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public OpeningHoursPerDay getThursday() {
        return thursday;
    }

    /**
     * Setter for Thursday.
     * @param thursday Value for OpeningHoursPerDay
     */
    @JsonSetter("Thursday")
    public void setThursday(OpeningHoursPerDay thursday) {
        this.thursday = thursday;
    }

    /**
     * Getter for Friday.
     * @return Returns the OpeningHoursPerDay
     */
    @JsonGetter("Friday")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public OpeningHoursPerDay getFriday() {
        return friday;
    }

    /**
     * Setter for Friday.
     * @param friday Value for OpeningHoursPerDay
     */
    @JsonSetter("Friday")
    public void setFriday(OpeningHoursPerDay friday) {
        this.friday = friday;
    }

    /**
     * Getter for Saturday.
     * @return Returns the OpeningHoursPerDay
     */
    @JsonGetter("Saturday")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public OpeningHoursPerDay getSaturday() {
        return saturday;
    }

    /**
     * Setter for Saturday.
     * @param saturday Value for OpeningHoursPerDay
     */
    @JsonSetter("Saturday")
    public void setSaturday(OpeningHoursPerDay saturday) {
        this.saturday = saturday;
    }

    /**
     * Getter for Sunday.
     * @return Returns the OpeningHoursPerDay
     */
    @JsonGetter("Sunday")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public OpeningHoursPerDay getSunday() {
        return sunday;
    }

    /**
     * Setter for Sunday.
     * @param sunday Value for OpeningHoursPerDay
     */
    @JsonSetter("Sunday")
    public void setSunday(OpeningHoursPerDay sunday) {
        this.sunday = sunday;
    }

    /**
     * Converts this OpeningHours into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "OpeningHours [" + "monday=" + monday + ", tuesday=" + tuesday + ", wednesday="
                + wednesday + ", thursday=" + thursday + ", friday=" + friday + ", saturday="
                + saturday + ", sunday=" + sunday + "]";
    }

    /**
     * Builds a new {@link OpeningHours.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link OpeningHours.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .monday(getMonday())
                .tuesday(getTuesday())
                .wednesday(getWednesday())
                .thursday(getThursday())
                .friday(getFriday())
                .saturday(getSaturday())
                .sunday(getSunday());
        return builder;
    }

    /**
     * Class to build instances of {@link OpeningHours}.
     */
    public static class Builder {
        private OpeningHoursPerDay monday;
        private OpeningHoursPerDay tuesday;
        private OpeningHoursPerDay wednesday;
        private OpeningHoursPerDay thursday;
        private OpeningHoursPerDay friday;
        private OpeningHoursPerDay saturday;
        private OpeningHoursPerDay sunday;



        /**
         * Setter for monday.
         * @param  monday  OpeningHoursPerDay value for monday.
         * @return Builder
         */
        public Builder monday(OpeningHoursPerDay monday) {
            this.monday = monday;
            return this;
        }

        /**
         * Setter for tuesday.
         * @param  tuesday  OpeningHoursPerDay value for tuesday.
         * @return Builder
         */
        public Builder tuesday(OpeningHoursPerDay tuesday) {
            this.tuesday = tuesday;
            return this;
        }

        /**
         * Setter for wednesday.
         * @param  wednesday  OpeningHoursPerDay value for wednesday.
         * @return Builder
         */
        public Builder wednesday(OpeningHoursPerDay wednesday) {
            this.wednesday = wednesday;
            return this;
        }

        /**
         * Setter for thursday.
         * @param  thursday  OpeningHoursPerDay value for thursday.
         * @return Builder
         */
        public Builder thursday(OpeningHoursPerDay thursday) {
            this.thursday = thursday;
            return this;
        }

        /**
         * Setter for friday.
         * @param  friday  OpeningHoursPerDay value for friday.
         * @return Builder
         */
        public Builder friday(OpeningHoursPerDay friday) {
            this.friday = friday;
            return this;
        }

        /**
         * Setter for saturday.
         * @param  saturday  OpeningHoursPerDay value for saturday.
         * @return Builder
         */
        public Builder saturday(OpeningHoursPerDay saturday) {
            this.saturday = saturday;
            return this;
        }

        /**
         * Setter for sunday.
         * @param  sunday  OpeningHoursPerDay value for sunday.
         * @return Builder
         */
        public Builder sunday(OpeningHoursPerDay sunday) {
            this.sunday = sunday;
            return this;
        }

        /**
         * Builds a new {@link OpeningHours} object using the set fields.
         * @return {@link OpeningHours}
         */
        public OpeningHours build() {
            return new OpeningHours(monday, tuesday, wednesday, thursday, friday, saturday, sunday);
        }
    }
}

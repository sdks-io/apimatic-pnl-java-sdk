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
 * This is a model class for LocationsOpeningHours type.
 */
public class LocationsOpeningHours {
    private Monday monday;
    private Tuesday tuesday;
    private Wednesday wednesday;
    private Thursday thursday;
    private Friday friday;
    private Saturday saturday;
    private Sunday sunday;

    /**
     * Default constructor.
     */
    public LocationsOpeningHours() {
    }

    /**
     * Initialization constructor.
     * @param  monday  Monday value for monday.
     * @param  tuesday  Tuesday value for tuesday.
     * @param  wednesday  Wednesday value for wednesday.
     * @param  thursday  Thursday value for thursday.
     * @param  friday  Friday value for friday.
     * @param  saturday  Saturday value for saturday.
     * @param  sunday  Sunday value for sunday.
     */
    public LocationsOpeningHours(
            Monday monday,
            Tuesday tuesday,
            Wednesday wednesday,
            Thursday thursday,
            Friday friday,
            Saturday saturday,
            Sunday sunday) {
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
     * @return Returns the Monday
     */
    @JsonGetter("Monday")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Monday getMonday() {
        return monday;
    }

    /**
     * Setter for Monday.
     * @param monday Value for Monday
     */
    @JsonSetter("Monday")
    public void setMonday(Monday monday) {
        this.monday = monday;
    }

    /**
     * Getter for Tuesday.
     * @return Returns the Tuesday
     */
    @JsonGetter("Tuesday")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Tuesday getTuesday() {
        return tuesday;
    }

    /**
     * Setter for Tuesday.
     * @param tuesday Value for Tuesday
     */
    @JsonSetter("Tuesday")
    public void setTuesday(Tuesday tuesday) {
        this.tuesday = tuesday;
    }

    /**
     * Getter for Wednesday.
     * @return Returns the Wednesday
     */
    @JsonGetter("Wednesday")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Wednesday getWednesday() {
        return wednesday;
    }

    /**
     * Setter for Wednesday.
     * @param wednesday Value for Wednesday
     */
    @JsonSetter("Wednesday")
    public void setWednesday(Wednesday wednesday) {
        this.wednesday = wednesday;
    }

    /**
     * Getter for Thursday.
     * @return Returns the Thursday
     */
    @JsonGetter("Thursday")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Thursday getThursday() {
        return thursday;
    }

    /**
     * Setter for Thursday.
     * @param thursday Value for Thursday
     */
    @JsonSetter("Thursday")
    public void setThursday(Thursday thursday) {
        this.thursday = thursday;
    }

    /**
     * Getter for Friday.
     * @return Returns the Friday
     */
    @JsonGetter("Friday")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Friday getFriday() {
        return friday;
    }

    /**
     * Setter for Friday.
     * @param friday Value for Friday
     */
    @JsonSetter("Friday")
    public void setFriday(Friday friday) {
        this.friday = friday;
    }

    /**
     * Getter for Saturday.
     * @return Returns the Saturday
     */
    @JsonGetter("Saturday")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Saturday getSaturday() {
        return saturday;
    }

    /**
     * Setter for Saturday.
     * @param saturday Value for Saturday
     */
    @JsonSetter("Saturday")
    public void setSaturday(Saturday saturday) {
        this.saturday = saturday;
    }

    /**
     * Getter for Sunday.
     * @return Returns the Sunday
     */
    @JsonGetter("Sunday")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Sunday getSunday() {
        return sunday;
    }

    /**
     * Setter for Sunday.
     * @param sunday Value for Sunday
     */
    @JsonSetter("Sunday")
    public void setSunday(Sunday sunday) {
        this.sunday = sunday;
    }

    /**
     * Converts this LocationsOpeningHours into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "LocationsOpeningHours [" + "monday=" + monday + ", tuesday=" + tuesday
                + ", wednesday=" + wednesday + ", thursday=" + thursday + ", friday=" + friday
                + ", saturday=" + saturday + ", sunday=" + sunday + "]";
    }

    /**
     * Builds a new {@link LocationsOpeningHours.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link LocationsOpeningHours.Builder} object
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
     * Class to build instances of {@link LocationsOpeningHours}.
     */
    public static class Builder {
        private Monday monday;
        private Tuesday tuesday;
        private Wednesday wednesday;
        private Thursday thursday;
        private Friday friday;
        private Saturday saturday;
        private Sunday sunday;



        /**
         * Setter for monday.
         * @param  monday  Monday value for monday.
         * @return Builder
         */
        public Builder monday(Monday monday) {
            this.monday = monday;
            return this;
        }

        /**
         * Setter for tuesday.
         * @param  tuesday  Tuesday value for tuesday.
         * @return Builder
         */
        public Builder tuesday(Tuesday tuesday) {
            this.tuesday = tuesday;
            return this;
        }

        /**
         * Setter for wednesday.
         * @param  wednesday  Wednesday value for wednesday.
         * @return Builder
         */
        public Builder wednesday(Wednesday wednesday) {
            this.wednesday = wednesday;
            return this;
        }

        /**
         * Setter for thursday.
         * @param  thursday  Thursday value for thursday.
         * @return Builder
         */
        public Builder thursday(Thursday thursday) {
            this.thursday = thursday;
            return this;
        }

        /**
         * Setter for friday.
         * @param  friday  Friday value for friday.
         * @return Builder
         */
        public Builder friday(Friday friday) {
            this.friday = friday;
            return this;
        }

        /**
         * Setter for saturday.
         * @param  saturday  Saturday value for saturday.
         * @return Builder
         */
        public Builder saturday(Saturday saturday) {
            this.saturday = saturday;
            return this;
        }

        /**
         * Setter for sunday.
         * @param  sunday  Sunday value for sunday.
         * @return Builder
         */
        public Builder sunday(Sunday sunday) {
            this.sunday = sunday;
            return this;
        }

        /**
         * Builds a new {@link LocationsOpeningHours} object using the set fields.
         * @return {@link LocationsOpeningHours}
         */
        public LocationsOpeningHours build() {
            return new LocationsOpeningHours(monday, tuesday, wednesday, thursday, friday, saturday,
                    sunday);
        }
    }
}

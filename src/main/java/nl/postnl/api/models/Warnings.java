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
 * This is a model class for Warnings type.
 */
public class Warnings {
    private ShippingstatusWarning warning;

    /**
     * Default constructor.
     */
    public Warnings() {
    }

    /**
     * Initialization constructor.
     * @param  warning  ShippingstatusWarning value for warning.
     */
    public Warnings(
            ShippingstatusWarning warning) {
        this.warning = warning;
    }

    /**
     * Getter for Warning.
     * @return Returns the ShippingstatusWarning
     */
    @JsonGetter("Warning")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public ShippingstatusWarning getWarning() {
        return warning;
    }

    /**
     * Setter for Warning.
     * @param warning Value for ShippingstatusWarning
     */
    @JsonSetter("Warning")
    public void setWarning(ShippingstatusWarning warning) {
        this.warning = warning;
    }

    /**
     * Converts this Warnings into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "Warnings [" + "warning=" + warning + "]";
    }

    /**
     * Builds a new {@link Warnings.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link Warnings.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .warning(getWarning());
        return builder;
    }

    /**
     * Class to build instances of {@link Warnings}.
     */
    public static class Builder {
        private ShippingstatusWarning warning;



        /**
         * Setter for warning.
         * @param  warning  ShippingstatusWarning value for warning.
         * @return Builder
         */
        public Builder warning(ShippingstatusWarning warning) {
            this.warning = warning;
            return this;
        }

        /**
         * Builds a new {@link Warnings} object using the set fields.
         * @return {@link Warnings}
         */
        public Warnings build() {
            return new Warnings(warning);
        }
    }
}

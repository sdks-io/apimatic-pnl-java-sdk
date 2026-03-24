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
 * This is a model class for DeliverydateShippingResponse type.
 */
public class DeliverydateShippingResponse {
    private String sentDate;

    /**
     * Default constructor.
     */
    public DeliverydateShippingResponse() {
    }

    /**
     * Initialization constructor.
     * @param  sentDate  String value for sentDate.
     */
    public DeliverydateShippingResponse(
            String sentDate) {
        this.sentDate = sentDate;
    }

    /**
     * Getter for SentDate.
     * @return Returns the String
     */
    @JsonGetter("SentDate")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getSentDate() {
        return sentDate;
    }

    /**
     * Setter for SentDate.
     * @param sentDate Value for String
     */
    @JsonSetter("SentDate")
    public void setSentDate(String sentDate) {
        this.sentDate = sentDate;
    }

    /**
     * Converts this DeliverydateShippingResponse into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "DeliverydateShippingResponse [" + "sentDate=" + sentDate + "]";
    }

    /**
     * Builds a new {@link DeliverydateShippingResponse.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link DeliverydateShippingResponse.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .sentDate(getSentDate());
        return builder;
    }

    /**
     * Class to build instances of {@link DeliverydateShippingResponse}.
     */
    public static class Builder {
        private String sentDate;



        /**
         * Setter for sentDate.
         * @param  sentDate  String value for sentDate.
         * @return Builder
         */
        public Builder sentDate(String sentDate) {
            this.sentDate = sentDate;
            return this;
        }

        /**
         * Builds a new {@link DeliverydateShippingResponse} object using the set fields.
         * @return {@link DeliverydateShippingResponse}
         */
        public DeliverydateShippingResponse build() {
            return new DeliverydateShippingResponse(sentDate);
        }
    }
}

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
 * This is a model class for ConfirmingResponse type.
 */
public class ConfirmingResponse {
    private List<ConfirmingResponseShipment> responseShipments;

    /**
     * Default constructor.
     */
    public ConfirmingResponse() {
    }

    /**
     * Initialization constructor.
     * @param  responseShipments  List of ConfirmingResponseShipment value for responseShipments.
     */
    public ConfirmingResponse(
            List<ConfirmingResponseShipment> responseShipments) {
        this.responseShipments = responseShipments;
    }

    /**
     * Getter for ResponseShipments.
     * @return Returns the List of ConfirmingResponseShipment
     */
    @JsonGetter("ResponseShipments")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<ConfirmingResponseShipment> getResponseShipments() {
        return responseShipments;
    }

    /**
     * Setter for ResponseShipments.
     * @param responseShipments Value for List of ConfirmingResponseShipment
     */
    @JsonSetter("ResponseShipments")
    public void setResponseShipments(List<ConfirmingResponseShipment> responseShipments) {
        this.responseShipments = responseShipments;
    }

    /**
     * Converts this ConfirmingResponse into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "ConfirmingResponse [" + "responseShipments=" + responseShipments + "]";
    }

    /**
     * Builds a new {@link ConfirmingResponse.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link ConfirmingResponse.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .responseShipments(getResponseShipments());
        return builder;
    }

    /**
     * Class to build instances of {@link ConfirmingResponse}.
     */
    public static class Builder {
        private List<ConfirmingResponseShipment> responseShipments;



        /**
         * Setter for responseShipments.
         * @param  responseShipments  List of ConfirmingResponseShipment value for
         *         responseShipments.
         * @return Builder
         */
        public Builder responseShipments(List<ConfirmingResponseShipment> responseShipments) {
            this.responseShipments = responseShipments;
            return this;
        }

        /**
         * Builds a new {@link ConfirmingResponse} object using the set fields.
         * @return {@link ConfirmingResponse}
         */
        public ConfirmingResponse build() {
            return new ConfirmingResponse(responseShipments);
        }
    }
}

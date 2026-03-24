/*
 * PostnlEcommerceLib
 *
 * This file was automatically generated for PostNL by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package nl.postnl.api.exceptions;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonSetter;
import io.apimatic.coreinterfaces.http.Context;
import java.util.List;
import nl.postnl.api.models.ConfirmingResponseShipment;

/**
 * This is a model class for ConfirmingResponseErrorException type.
 */
public class ConfirmingResponseErrorException extends ApiException {
    private static final long serialVersionUID = 45636632547169959L;
    private List<ConfirmingResponseShipment> responseShipments;

    /**
     * Initialization constructor.
     * @param   reason  The reason for throwing exception
     * @param   context The context of the API exception
     */
    public ConfirmingResponseErrorException(String reason, Context context) {
        super(reason, context);
    }


    /**
     * Getter for ResponseShipments.
     * @return Returns the List of ConfirmingResponseShipment
     */
    @JsonGetter("ResponseShipments")
    public List<ConfirmingResponseShipment> getResponseShipments() {
        return this.responseShipments;
    }

    /**
     * Setter for ResponseShipments.
     * @param responseShipments Value for List of ConfirmingResponseShipment
     */
    @JsonSetter("ResponseShipments")
    private void setResponseShipments(List<ConfirmingResponseShipment> responseShipments) {
        this.responseShipments = responseShipments;
    }

    /**
     * Converts this ConfirmingResponseErrorException into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "ConfirmingResponseErrorException [" + "statusCode=" + getResponseCode()
                + ", message=" + getMessage() + ", responseShipments=" + responseShipments + "]";
    }
}

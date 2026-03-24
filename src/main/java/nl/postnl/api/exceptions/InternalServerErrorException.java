/*
 * PostnlEcommerceLib
 *
 * This file was automatically generated for PostNL by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package nl.postnl.api.exceptions;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonSetter;
import io.apimatic.coreinterfaces.http.Context;
import nl.postnl.api.models.Fault;

/**
 * This is a model class for InternalServerErrorException type.
 */
public class InternalServerErrorException extends ApiException {
    private static final long serialVersionUID = -35980268065573608L;
    private Fault fault;

    /**
     * Initialization constructor.
     * @param   reason  The reason for throwing exception
     * @param   context The context of the API exception
     */
    public InternalServerErrorException(String reason, Context context) {
        super(reason, context);
    }


    /**
     * Getter for Fault.
     * @return Returns the Fault
     */
    @JsonGetter("fault")
    public Fault getFault() {
        return this.fault;
    }

    /**
     * Setter for Fault.
     * @param fault Value for Fault
     */
    @JsonSetter("fault")
    private void setFault(Fault fault) {
        this.fault = fault;
    }

    /**
     * Converts this InternalServerErrorException into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "InternalServerErrorException [" + "statusCode=" + getResponseCode() + ", message="
                + getMessage() + ", fault=" + fault + "]";
    }
}

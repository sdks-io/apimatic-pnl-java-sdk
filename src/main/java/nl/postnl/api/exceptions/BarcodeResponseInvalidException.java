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
import nl.postnl.api.models.BarcodeError;

/**
 * This is a model class for BarcodeResponseInvalidException type.
 */
public class BarcodeResponseInvalidException extends ApiException {
    private static final long serialVersionUID = -3781343850257L;
    private List<BarcodeError> errors;

    /**
     * Initialization constructor.
     * @param   reason  The reason for throwing exception
     * @param   context The context of the API exception
     */
    public BarcodeResponseInvalidException(String reason, Context context) {
        super(reason, context);
    }


    /**
     * Getter for Errors.
     * A list of errors. See [Error
     * codes](https://developer.postnl.nl/docs/#/http/reference-data/error-codes) for possible
     * values.
     * @return Returns the List of BarcodeError
     */
    @JsonGetter("errors")
    public List<BarcodeError> getErrors() {
        return this.errors;
    }

    /**
     * Setter for Errors.
     * A list of errors. See [Error
     * codes](https://developer.postnl.nl/docs/#/http/reference-data/error-codes) for possible
     * values.
     * @param errors Value for List of BarcodeError
     */
    @JsonSetter("errors")
    private void setErrors(List<BarcodeError> errors) {
        this.errors = errors;
    }

    /**
     * Converts this BarcodeResponseInvalidException into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "BarcodeResponseInvalidException [" + "statusCode=" + getResponseCode()
                + ", message=" + getMessage() + ", errors=" + errors + "]";
    }
}

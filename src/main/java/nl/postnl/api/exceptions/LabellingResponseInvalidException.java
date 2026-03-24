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
import nl.postnl.api.models.LabellingError;

/**
 * This is a model class for LabellingResponseInvalidException type.
 */
public class LabellingResponseInvalidException extends ApiException {
    private static final long serialVersionUID = -4669921529947905L;
    private List<LabellingError> errors;

    /**
     * Initialization constructor.
     * @param   reason  The reason for throwing exception
     * @param   context The context of the API exception
     */
    public LabellingResponseInvalidException(String reason, Context context) {
        super(reason, context);
    }


    /**
     * Getter for Errors.
     * A list of errors returned from the webservice. See the [Error
     * codes](https://developer.postnl.nl/docs/#/http/reference-data/error-codes) for possible
     * values.
     * @return Returns the List of LabellingError
     */
    @JsonGetter("Errors")
    public List<LabellingError> getErrors() {
        return this.errors;
    }

    /**
     * Setter for Errors.
     * A list of errors returned from the webservice. See the [Error
     * codes](https://developer.postnl.nl/docs/#/http/reference-data/error-codes) for possible
     * values.
     * @param errors Value for List of LabellingError
     */
    @JsonSetter("Errors")
    private void setErrors(List<LabellingError> errors) {
        this.errors = errors;
    }

    /**
     * Converts this LabellingResponseInvalidException into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "LabellingResponseInvalidException [" + "statusCode=" + getResponseCode()
                + ", message=" + getMessage() + ", errors=" + errors + "]";
    }
}

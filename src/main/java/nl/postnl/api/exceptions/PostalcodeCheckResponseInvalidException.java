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
import nl.postnl.api.models.PostalcodeCheckError;

/**
 * This is a model class for PostalcodeCheckResponseInvalidException type.
 */
public class PostalcodeCheckResponseInvalidException extends ApiException {
    private static final long serialVersionUID = -99053646185847513L;
    private List<PostalcodeCheckError> errors;

    /**
     * Initialization constructor.
     * @param   reason  The reason for throwing exception
     * @param   context The context of the API exception
     */
    public PostalcodeCheckResponseInvalidException(String reason, Context context) {
        super(reason, context);
    }


    /**
     * Getter for Errors.
     * @return Returns the List of PostalcodeCheckError
     */
    @JsonGetter("errors")
    public List<PostalcodeCheckError> getErrors() {
        return this.errors;
    }

    /**
     * Setter for Errors.
     * @param errors Value for List of PostalcodeCheckError
     */
    @JsonSetter("errors")
    private void setErrors(List<PostalcodeCheckError> errors) {
        this.errors = errors;
    }

    /**
     * Converts this PostalcodeCheckResponseInvalidException into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "PostalcodeCheckResponseInvalidException [" + "statusCode=" + getResponseCode()
                + ", message=" + getMessage() + ", errors=" + errors + "]";
    }
}

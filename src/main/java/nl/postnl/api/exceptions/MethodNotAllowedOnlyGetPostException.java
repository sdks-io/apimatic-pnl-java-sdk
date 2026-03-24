/*
 * PostnlEcommerceLib
 *
 * This file was automatically generated for PostNL by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package nl.postnl.api.exceptions;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonSetter;
import io.apimatic.coreinterfaces.http.Context;

/**
 * This is a model class for MethodNotAllowedOnlyGetPostException type.
 */
public class MethodNotAllowedOnlyGetPostException extends ApiException {
    private static final long serialVersionUID = 8549266400861504484L;
    private String message;
    private Double httpStatusCode;

    /**
     * Initialization constructor.
     * @param   reason  The reason for throwing exception
     * @param   context The context of the API exception
     */
    public MethodNotAllowedOnlyGetPostException(String reason, Context context) {
        super(reason, context);
    }


    /**
     * Getter for Message.
     * @return Returns the String
     */
    @JsonGetter("message")
    public String getMessageField() {
        return this.message;
    }

    /**
     * Setter for Message.
     * @param messageField Value for String
     */
    @JsonSetter("message")
    private void setMessageField(String messageField) {
        this.message = messageField;
    }

    /**
     * Getter for HttpStatusCode.
     * @return Returns the Double
     */
    @JsonGetter("http_status_code")
    public Double getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * Setter for HttpStatusCode.
     * @param httpStatusCode Value for Double
     */
    @JsonSetter("http_status_code")
    private void setHttpStatusCode(Double httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
    }

    /**
     * Converts this MethodNotAllowedOnlyGetPostException into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "MethodNotAllowedOnlyGetPostException [" + "statusCode=" + getResponseCode()
                + ", message=" + getMessage() + ", message=" + message + ", httpStatusCode="
                + httpStatusCode + "]";
    }
}

/*
 * PostnlEcommerceLib
 *
 * This file was automatically generated for PostNL by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package nl.postnl.api.exceptions;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import io.apimatic.coreinterfaces.http.Context;
import java.time.LocalDateTime;
import nl.postnl.api.DateTimeHelper;
import nl.postnl.api.models.Error;

/**
 * This is a model class for InvalidRequestException type.
 */
public class InvalidRequestException extends ApiException {
    private static final long serialVersionUID = -402526378519026971L;
    private LocalDateTime date;
    private Error error;
    private String requestId;

    /**
     * Initialization constructor.
     * @param   reason  The reason for throwing exception
     * @param   context The context of the API exception
     */
    public InvalidRequestException(String reason, Context context) {
        super(reason, context);
    }


    /**
     * Getter for Date.
     * @return Returns the LocalDateTime
     */
    @JsonGetter("Date")
    @JsonSerialize(using = DateTimeHelper.Rfc8601DateTimeSerializer.class)
    public LocalDateTime getDate() {
        return this.date;
    }

    /**
     * Setter for Date.
     * @param date Value for LocalDateTime
     */
    @JsonSetter("Date")
    @JsonDeserialize(using = DateTimeHelper.Rfc8601DateTimeDeserializer.class)
    private void setDate(LocalDateTime date) {
        this.date = date;
    }

    /**
     * Getter for Error.
     * @return Returns the Error
     */
    @JsonGetter("Error")
    public Error getError() {
        return this.error;
    }

    /**
     * Setter for Error.
     * @param error Value for Error
     */
    @JsonSetter("Error")
    private void setError(Error error) {
        this.error = error;
    }

    /**
     * Getter for RequestId.
     * @return Returns the String
     */
    @JsonGetter("RequestId")
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * Setter for RequestId.
     * @param requestId Value for String
     */
    @JsonSetter("RequestId")
    private void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    /**
     * Converts this InvalidRequestException into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "InvalidRequestException [" + "statusCode=" + getResponseCode() + ", message="
                + getMessage() + ", date=" + date + ", error=" + error + ", requestId=" + requestId
                + "]";
    }
}

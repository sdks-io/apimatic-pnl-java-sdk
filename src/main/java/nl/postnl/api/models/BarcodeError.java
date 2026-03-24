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
 * This is a model class for BarcodeError type.
 */
public class BarcodeError {
    private String errorMsg;
    private String errorNumber;

    /**
     * Default constructor.
     */
    public BarcodeError() {
    }

    /**
     * Initialization constructor.
     * @param  errorMsg  String value for errorMsg.
     * @param  errorNumber  String value for errorNumber.
     */
    public BarcodeError(
            String errorMsg,
            String errorNumber) {
        this.errorMsg = errorMsg;
        this.errorNumber = errorNumber;
    }

    /**
     * Getter for ErrorMsg.
     * The error message
     * @return Returns the String
     */
    @JsonGetter("ErrorMsg")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getErrorMsg() {
        return errorMsg;
    }

    /**
     * Setter for ErrorMsg.
     * The error message
     * @param errorMsg Value for String
     */
    @JsonSetter("ErrorMsg")
    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    /**
     * Getter for ErrorNumber.
     * The error code
     * @return Returns the String
     */
    @JsonGetter("ErrorNumber")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getErrorNumber() {
        return errorNumber;
    }

    /**
     * Setter for ErrorNumber.
     * The error code
     * @param errorNumber Value for String
     */
    @JsonSetter("ErrorNumber")
    public void setErrorNumber(String errorNumber) {
        this.errorNumber = errorNumber;
    }

    /**
     * Converts this BarcodeError into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "BarcodeError [" + "errorMsg=" + errorMsg + ", errorNumber=" + errorNumber + "]";
    }

    /**
     * Builds a new {@link BarcodeError.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link BarcodeError.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .errorMsg(getErrorMsg())
                .errorNumber(getErrorNumber());
        return builder;
    }

    /**
     * Class to build instances of {@link BarcodeError}.
     */
    public static class Builder {
        private String errorMsg;
        private String errorNumber;



        /**
         * Setter for errorMsg.
         * @param  errorMsg  String value for errorMsg.
         * @return Builder
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * Setter for errorNumber.
         * @param  errorNumber  String value for errorNumber.
         * @return Builder
         */
        public Builder errorNumber(String errorNumber) {
            this.errorNumber = errorNumber;
            return this;
        }

        /**
         * Builds a new {@link BarcodeError} object using the set fields.
         * @return {@link BarcodeError}
         */
        public BarcodeError build() {
            return new BarcodeError(errorMsg, errorNumber);
        }
    }
}

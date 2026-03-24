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
 * This is a model class for PostalcodeCheckError type.
 */
public class PostalcodeCheckError {
    private String status;
    private String title;
    private String detail;

    /**
     * Default constructor.
     */
    public PostalcodeCheckError() {
    }

    /**
     * Initialization constructor.
     * @param  status  String value for status.
     * @param  title  String value for title.
     * @param  detail  String value for detail.
     */
    public PostalcodeCheckError(
            String status,
            String title,
            String detail) {
        this.status = status;
        this.title = title;
        this.detail = detail;
    }

    /**
     * Getter for Status.
     * @return Returns the String
     */
    @JsonGetter("status")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getStatus() {
        return status;
    }

    /**
     * Setter for Status.
     * @param status Value for String
     */
    @JsonSetter("status")
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Getter for Title.
     * @return Returns the String
     */
    @JsonGetter("title")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getTitle() {
        return title;
    }

    /**
     * Setter for Title.
     * @param title Value for String
     */
    @JsonSetter("title")
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Getter for Detail.
     * @return Returns the String
     */
    @JsonGetter("detail")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getDetail() {
        return detail;
    }

    /**
     * Setter for Detail.
     * @param detail Value for String
     */
    @JsonSetter("detail")
    public void setDetail(String detail) {
        this.detail = detail;
    }

    /**
     * Converts this PostalcodeCheckError into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "PostalcodeCheckError [" + "status=" + status + ", title=" + title + ", detail="
                + detail + "]";
    }

    /**
     * Builds a new {@link PostalcodeCheckError.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link PostalcodeCheckError.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .status(getStatus())
                .title(getTitle())
                .detail(getDetail());
        return builder;
    }

    /**
     * Class to build instances of {@link PostalcodeCheckError}.
     */
    public static class Builder {
        private String status;
        private String title;
        private String detail;



        /**
         * Setter for status.
         * @param  status  String value for status.
         * @return Builder
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * Setter for title.
         * @param  title  String value for title.
         * @return Builder
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * Setter for detail.
         * @param  detail  String value for detail.
         * @return Builder
         */
        public Builder detail(String detail) {
            this.detail = detail;
            return this;
        }

        /**
         * Builds a new {@link PostalcodeCheckError} object using the set fields.
         * @return {@link PostalcodeCheckError}
         */
        public PostalcodeCheckError build() {
            return new PostalcodeCheckError(status, title, detail);
        }
    }
}

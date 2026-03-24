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
 * This is a model class for Contact type.
 */
public class Contact {
    private String contactType;
    private String email;
    private String sMSNr;
    private String telNr;

    /**
     * Default constructor.
     */
    public Contact() {
    }

    /**
     * Initialization constructor.
     * @param  contactType  String value for contactType.
     * @param  email  String value for email.
     * @param  sMSNr  String value for sMSNr.
     * @param  telNr  String value for telNr.
     */
    public Contact(
            String contactType,
            String email,
            String sMSNr,
            String telNr) {
        this.contactType = contactType;
        this.email = email;
        this.sMSNr = sMSNr;
        this.telNr = telNr;
    }

    /**
     * Getter for ContactType.
     * Type of the contact. This is a code. Please refer to the available [Contact
     * types](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/contact-types)
     * for the possible values.
     * @return Returns the String
     */
    @JsonGetter("ContactType")
    public String getContactType() {
        return contactType;
    }

    /**
     * Setter for ContactType.
     * Type of the contact. This is a code. Please refer to the available [Contact
     * types](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/contact-types)
     * for the possible values.
     * @param contactType Value for String
     */
    @JsonSetter("ContactType")
    public void setContactType(String contactType) {
        this.contactType = contactType;
    }

    /**
     * Getter for Email.
     * Email address of the contact. Mandatory in some cases. Either the Email or Telnr needs to be
     * filled in for Non EU destinations. Please see
     * [Guidelines](https://developer.postnl.nl/docs/#/http/api-endpoints/send-track/confirming/guidelines).
     * @return Returns the String
     */
    @JsonGetter("Email")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getEmail() {
        return email;
    }

    /**
     * Setter for Email.
     * Email address of the contact. Mandatory in some cases. Either the Email or Telnr needs to be
     * filled in for Non EU destinations. Please see
     * [Guidelines](https://developer.postnl.nl/docs/#/http/api-endpoints/send-track/confirming/guidelines).
     * @param email Value for String
     */
    @JsonSetter("Email")
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Getter for SMSNr.
     * Mobile phone number of the contact. Mandatory in some cases. Please see
     * [Guidelines](https://developer.postnl.nl/docs/#/http/api-endpoints/send-track/confirming/guidelines).
     * @return Returns the String
     */
    @JsonGetter("SMSNr")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getSMSNr() {
        return sMSNr;
    }

    /**
     * Setter for SMSNr.
     * Mobile phone number of the contact. Mandatory in some cases. Please see
     * [Guidelines](https://developer.postnl.nl/docs/#/http/api-endpoints/send-track/confirming/guidelines).
     * @param sMSNr Value for String
     */
    @JsonSetter("SMSNr")
    public void setSMSNr(String sMSNr) {
        this.sMSNr = sMSNr;
    }

    /**
     * Getter for TelNr.
     * Phone number of the contact. Either the Email or Telnr needs to be filled in for Non EU
     * destinations. Preferably prefixed with “+” and the international dialling code.
     * @return Returns the String
     */
    @JsonGetter("TelNr")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getTelNr() {
        return telNr;
    }

    /**
     * Setter for TelNr.
     * Phone number of the contact. Either the Email or Telnr needs to be filled in for Non EU
     * destinations. Preferably prefixed with “+” and the international dialling code.
     * @param telNr Value for String
     */
    @JsonSetter("TelNr")
    public void setTelNr(String telNr) {
        this.telNr = telNr;
    }

    /**
     * Converts this Contact into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "Contact [" + "contactType=" + contactType + ", email=" + email + ", sMSNr=" + sMSNr
                + ", telNr=" + telNr + "]";
    }

    /**
     * Builds a new {@link Contact.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link Contact.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder(contactType)
                .email(getEmail())
                .sMSNr(getSMSNr())
                .telNr(getTelNr());
        return builder;
    }

    /**
     * Class to build instances of {@link Contact}.
     */
    public static class Builder {
        private String contactType;
        private String email;
        private String sMSNr;
        private String telNr;

        /**
         * Initialization constructor.
         */
        public Builder() {
        }

        /**
         * Initialization constructor.
         * @param  contactType  String value for contactType.
         */
        public Builder(String contactType) {
            this.contactType = contactType;
        }

        /**
         * Setter for contactType.
         * @param  contactType  String value for contactType.
         * @return Builder
         */
        public Builder contactType(String contactType) {
            this.contactType = contactType;
            return this;
        }

        /**
         * Setter for email.
         * @param  email  String value for email.
         * @return Builder
         */
        public Builder email(String email) {
            this.email = email;
            return this;
        }

        /**
         * Setter for sMSNr.
         * @param  sMSNr  String value for sMSNr.
         * @return Builder
         */
        public Builder sMSNr(String sMSNr) {
            this.sMSNr = sMSNr;
            return this;
        }

        /**
         * Setter for telNr.
         * @param  telNr  String value for telNr.
         * @return Builder
         */
        public Builder telNr(String telNr) {
            this.telNr = telNr;
            return this;
        }

        /**
         * Builds a new {@link Contact} object using the set fields.
         * @return {@link Contact}
         */
        public Contact build() {
            return new Contact(contactType, email, sMSNr, telNr);
        }
    }
}

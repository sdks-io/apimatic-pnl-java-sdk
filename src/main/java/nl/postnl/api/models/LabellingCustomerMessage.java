/*
 * PostnlEcommerceLib
 *
 * This file was automatically generated for PostNL by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package nl.postnl.api.models;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonSetter;

/**
 * This is a model class for LabellingCustomerMessage type.
 */
public class LabellingCustomerMessage {
    private String messageID;
    private String messageTimeStamp;
    private String printertype;

    /**
     * Default constructor.
     */
    public LabellingCustomerMessage() {
    }

    /**
     * Initialization constructor.
     * @param  messageID  String value for messageID.
     * @param  messageTimeStamp  String value for messageTimeStamp.
     * @param  printertype  String value for printertype.
     */
    public LabellingCustomerMessage(
            String messageID,
            String messageTimeStamp,
            String printertype) {
        this.messageID = messageID;
        this.messageTimeStamp = messageTimeStamp;
        this.printertype = printertype;
    }

    /**
     * Getter for MessageID.
     * ID of the message
     * @return Returns the String
     */
    @JsonGetter("MessageID")
    public String getMessageID() {
        return messageID;
    }

    /**
     * Setter for MessageID.
     * ID of the message
     * @param messageID Value for String
     */
    @JsonSetter("MessageID")
    public void setMessageID(String messageID) {
        this.messageID = messageID;
    }

    /**
     * Getter for MessageTimeStamp.
     * Date/time of sending the message. Format: dd-mm-yyyy hh:mm:ss
     * @return Returns the String
     */
    @JsonGetter("MessageTimeStamp")
    public String getMessageTimeStamp() {
        return messageTimeStamp;
    }

    /**
     * Setter for MessageTimeStamp.
     * Date/time of sending the message. Format: dd-mm-yyyy hh:mm:ss
     * @param messageTimeStamp Value for String
     */
    @JsonSetter("MessageTimeStamp")
    public void setMessageTimeStamp(String messageTimeStamp) {
        this.messageTimeStamp = messageTimeStamp;
    }

    /**
     * Getter for Printertype.
     * Printer type that will be used to process the label, e.g. Zebra printer or PDF See [Printer
     * types](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/printer-types)
     * for the available printer types.
     * @return Returns the String
     */
    @JsonGetter("Printertype")
    public String getPrintertype() {
        return printertype;
    }

    /**
     * Setter for Printertype.
     * Printer type that will be used to process the label, e.g. Zebra printer or PDF See [Printer
     * types](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/printer-types)
     * for the available printer types.
     * @param printertype Value for String
     */
    @JsonSetter("Printertype")
    public void setPrintertype(String printertype) {
        this.printertype = printertype;
    }

    /**
     * Converts this LabellingCustomerMessage into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "LabellingCustomerMessage [" + "messageID=" + messageID + ", messageTimeStamp="
                + messageTimeStamp + ", printertype=" + printertype + "]";
    }

    /**
     * Builds a new {@link LabellingCustomerMessage.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link LabellingCustomerMessage.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder(messageID, messageTimeStamp, printertype);
        return builder;
    }

    /**
     * Class to build instances of {@link LabellingCustomerMessage}.
     */
    public static class Builder {
        private String messageID;
        private String messageTimeStamp;
        private String printertype;

        /**
         * Initialization constructor.
         */
        public Builder() {
        }

        /**
         * Initialization constructor.
         * @param  messageID  String value for messageID.
         * @param  messageTimeStamp  String value for messageTimeStamp.
         * @param  printertype  String value for printertype.
         */
        public Builder(String messageID, String messageTimeStamp, String printertype) {
            this.messageID = messageID;
            this.messageTimeStamp = messageTimeStamp;
            this.printertype = printertype;
        }

        /**
         * Setter for messageID.
         * @param  messageID  String value for messageID.
         * @return Builder
         */
        public Builder messageID(String messageID) {
            this.messageID = messageID;
            return this;
        }

        /**
         * Setter for messageTimeStamp.
         * @param  messageTimeStamp  String value for messageTimeStamp.
         * @return Builder
         */
        public Builder messageTimeStamp(String messageTimeStamp) {
            this.messageTimeStamp = messageTimeStamp;
            return this;
        }

        /**
         * Setter for printertype.
         * @param  printertype  String value for printertype.
         * @return Builder
         */
        public Builder printertype(String printertype) {
            this.printertype = printertype;
            return this;
        }

        /**
         * Builds a new {@link LabellingCustomerMessage} object using the set fields.
         * @return {@link LabellingCustomerMessage}
         */
        public LabellingCustomerMessage build() {
            return new LabellingCustomerMessage(messageID, messageTimeStamp, printertype);
        }
    }
}

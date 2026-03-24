/*
 * PostnlEcommerceLib
 *
 * This file was automatically generated for PostNL by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package nl.postnl.api.models;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonSetter;

/**
 * This is a model class for ConfirmingMessage type.
 */
public class ConfirmingMessage {
    private String messageID;
    private String messageTimeStamp;

    /**
     * Default constructor.
     */
    public ConfirmingMessage() {
    }

    /**
     * Initialization constructor.
     * @param  messageID  String value for messageID.
     * @param  messageTimeStamp  String value for messageTimeStamp.
     */
    public ConfirmingMessage(
            String messageID,
            String messageTimeStamp) {
        this.messageID = messageID;
        this.messageTimeStamp = messageTimeStamp;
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
     * Converts this ConfirmingMessage into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "ConfirmingMessage [" + "messageID=" + messageID + ", messageTimeStamp="
                + messageTimeStamp + "]";
    }

    /**
     * Builds a new {@link ConfirmingMessage.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link ConfirmingMessage.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder(messageID, messageTimeStamp);
        return builder;
    }

    /**
     * Class to build instances of {@link ConfirmingMessage}.
     */
    public static class Builder {
        private String messageID;
        private String messageTimeStamp;

        /**
         * Initialization constructor.
         */
        public Builder() {
        }

        /**
         * Initialization constructor.
         * @param  messageID  String value for messageID.
         * @param  messageTimeStamp  String value for messageTimeStamp.
         */
        public Builder(String messageID, String messageTimeStamp) {
            this.messageID = messageID;
            this.messageTimeStamp = messageTimeStamp;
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
         * Builds a new {@link ConfirmingMessage} object using the set fields.
         * @return {@link ConfirmingMessage}
         */
        public ConfirmingMessage build() {
            return new ConfirmingMessage(messageID, messageTimeStamp);
        }
    }
}

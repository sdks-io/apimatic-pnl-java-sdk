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
 * This is a model class for Amount type.
 */
public class Amount {
    private String amountType;
    private String accountName;
    private String bIC;
    private String currency;
    private String iBAN;
    private String reference;
    private String transactionNumber;
    private double value;

    /**
     * Default constructor.
     */
    public Amount() {
    }

    /**
     * Initialization constructor.
     * @param  amountType  String value for amountType.
     * @param  value  double value for value.
     * @param  accountName  String value for accountName.
     * @param  bIC  String value for bIC.
     * @param  currency  String value for currency.
     * @param  iBAN  String value for iBAN.
     * @param  reference  String value for reference.
     * @param  transactionNumber  String value for transactionNumber.
     */
    public Amount(
            String amountType,
            double value,
            String accountName,
            String bIC,
            String currency,
            String iBAN,
            String reference,
            String transactionNumber) {
        this.amountType = amountType;
        this.accountName = accountName;
        this.bIC = bIC;
        this.currency = currency;
        this.iBAN = iBAN;
        this.reference = reference;
        this.transactionNumber = transactionNumber;
        this.value = value;
    }

    /**
     * Getter for AmountType.
     * Amount type. Please see [Amount
     * types](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/amount-types)
     * for the available types.
     * @return Returns the String
     */
    @JsonGetter("AmountType")
    public String getAmountType() {
        return amountType;
    }

    /**
     * Setter for AmountType.
     * Amount type. Please see [Amount
     * types](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/amount-types)
     * for the available types.
     * @param amountType Value for String
     */
    @JsonSetter("AmountType")
    public void setAmountType(String amountType) {
        this.amountType = amountType;
    }

    /**
     * Getter for AccountName.
     * Name of bank account owner
     * @return Returns the String
     */
    @JsonGetter("AccountName")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getAccountName() {
        return accountName;
    }

    /**
     * Setter for AccountName.
     * Name of bank account owner
     * @param accountName Value for String
     */
    @JsonSetter("AccountName")
    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    /**
     * Getter for BIC.
     * BIC number,optional for COD shipments (mandatory for bank account number other than
     * originating in The Netherlands)
     * @return Returns the String
     */
    @JsonGetter("BIC")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getBIC() {
        return bIC;
    }

    /**
     * Setter for BIC.
     * BIC number,optional for COD shipments (mandatory for bank account number other than
     * originating in The Netherlands)
     * @param bIC Value for String
     */
    @JsonSetter("BIC")
    public void setBIC(String bIC) {
        this.bIC = bIC;
    }

    /**
     * Getter for Currency.
     * Currency code. only EUR, GBP, USD and CNY are allowed.
     * @return Returns the String
     */
    @JsonGetter("Currency")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCurrency() {
        return currency;
    }

    /**
     * Setter for Currency.
     * Currency code. only EUR, GBP, USD and CNY are allowed.
     * @param currency Value for String
     */
    @JsonSetter("Currency")
    public void setCurrency(String currency) {
        this.currency = currency;
    }

    /**
     * Getter for IBAN.
     * IBAN bank account number,mandatory for COD shipments. Dutch IBAN numbers are 18 characters
     * @return Returns the String
     */
    @JsonGetter("IBAN")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getIBAN() {
        return iBAN;
    }

    /**
     * Setter for IBAN.
     * IBAN bank account number,mandatory for COD shipments. Dutch IBAN numbers are 18 characters
     * @param iBAN Value for String
     */
    @JsonSetter("IBAN")
    public void setIBAN(String iBAN) {
        this.iBAN = iBAN;
    }

    /**
     * Getter for Reference.
     * Personal payment reference
     * @return Returns the String
     */
    @JsonGetter("Reference")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getReference() {
        return reference;
    }

    /**
     * Setter for Reference.
     * Personal payment reference
     * @param reference Value for String
     */
    @JsonSetter("Reference")
    public void setReference(String reference) {
        this.reference = reference;
    }

    /**
     * Getter for TransactionNumber.
     * Transaction number
     * @return Returns the String
     */
    @JsonGetter("TransactionNumber")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getTransactionNumber() {
        return transactionNumber;
    }

    /**
     * Setter for TransactionNumber.
     * Transaction number
     * @param transactionNumber Value for String
     */
    @JsonSetter("TransactionNumber")
    public void setTransactionNumber(String transactionNumber) {
        this.transactionNumber = transactionNumber;
    }

    /**
     * Getter for Value.
     * Money value in EUR (unless value Currency is specified for another currency). Value format
     * (N6.2): #####0.00 (2 digits behind decimal dot). Mandatory for COD, Insured products (with
     * the exception of certain productcodes with a standard insured amount).
     * @return Returns the double
     */
    @JsonGetter("Value")
    public double getValue() {
        return value;
    }

    /**
     * Setter for Value.
     * Money value in EUR (unless value Currency is specified for another currency). Value format
     * (N6.2): #####0.00 (2 digits behind decimal dot). Mandatory for COD, Insured products (with
     * the exception of certain productcodes with a standard insured amount).
     * @param value Value for double
     */
    @JsonSetter("Value")
    public void setValue(double value) {
        this.value = value;
    }

    /**
     * Converts this Amount into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "Amount [" + "amountType=" + amountType + ", value=" + value + ", accountName="
                + accountName + ", bIC=" + bIC + ", currency=" + currency + ", iBAN=" + iBAN
                + ", reference=" + reference + ", transactionNumber=" + transactionNumber + "]";
    }

    /**
     * Builds a new {@link Amount.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link Amount.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder(amountType, value)
                .accountName(getAccountName())
                .bIC(getBIC())
                .currency(getCurrency())
                .iBAN(getIBAN())
                .reference(getReference())
                .transactionNumber(getTransactionNumber());
        return builder;
    }

    /**
     * Class to build instances of {@link Amount}.
     */
    public static class Builder {
        private String amountType;
        private double value;
        private String accountName;
        private String bIC;
        private String currency;
        private String iBAN;
        private String reference;
        private String transactionNumber;

        /**
         * Initialization constructor.
         */
        public Builder() {
        }

        /**
         * Initialization constructor.
         * @param  amountType  String value for amountType.
         * @param  value  double value for value.
         */
        public Builder(String amountType, double value) {
            this.amountType = amountType;
            this.value = value;
        }

        /**
         * Setter for amountType.
         * @param  amountType  String value for amountType.
         * @return Builder
         */
        public Builder amountType(String amountType) {
            this.amountType = amountType;
            return this;
        }

        /**
         * Setter for value.
         * @param  value  double value for value.
         * @return Builder
         */
        public Builder value(double value) {
            this.value = value;
            return this;
        }

        /**
         * Setter for accountName.
         * @param  accountName  String value for accountName.
         * @return Builder
         */
        public Builder accountName(String accountName) {
            this.accountName = accountName;
            return this;
        }

        /**
         * Setter for bIC.
         * @param  bIC  String value for bIC.
         * @return Builder
         */
        public Builder bIC(String bIC) {
            this.bIC = bIC;
            return this;
        }

        /**
         * Setter for currency.
         * @param  currency  String value for currency.
         * @return Builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * Setter for iBAN.
         * @param  iBAN  String value for iBAN.
         * @return Builder
         */
        public Builder iBAN(String iBAN) {
            this.iBAN = iBAN;
            return this;
        }

        /**
         * Setter for reference.
         * @param  reference  String value for reference.
         * @return Builder
         */
        public Builder reference(String reference) {
            this.reference = reference;
            return this;
        }

        /**
         * Setter for transactionNumber.
         * @param  transactionNumber  String value for transactionNumber.
         * @return Builder
         */
        public Builder transactionNumber(String transactionNumber) {
            this.transactionNumber = transactionNumber;
            return this;
        }

        /**
         * Builds a new {@link Amount} object using the set fields.
         * @return {@link Amount}
         */
        public Amount build() {
            return new Amount(amountType, value, accountName, bIC, currency, iBAN, reference,
                    transactionNumber);
        }
    }
}

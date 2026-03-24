/*
 * PostnlEcommerceLib
 *
 * This file was automatically generated for PostNL by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package nl.postnl.api.models;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonSetter;
import java.util.List;

/**
 * This is a model class for ConfirmingCustom type.
 */
public class ConfirmingCustom {
    private Boolean certificate;
    private String certificateNr;
    private Boolean license;
    private String licenseNr;
    private Boolean invoice;
    private String invoiceNr;
    private Boolean handleAsNonDeliverable;
    private CurrencyEnum currency;
    private ShipmentTypeEnum shipmentType;
    private String trustedShipperID;
    private String importerReferenceCode;
    private String transactionCode;
    private String transactionDescription;
    private List<ConfirmingCustomContent> content;

    /**
     * Default constructor.
     */
    public ConfirmingCustom() {
    }

    /**
     * Initialization constructor.
     * @param  currency  CurrencyEnum value for currency.
     * @param  shipmentType  ShipmentTypeEnum value for shipmentType.
     * @param  content  List of ConfirmingCustomContent value for content.
     * @param  certificate  Boolean value for certificate.
     * @param  certificateNr  String value for certificateNr.
     * @param  license  Boolean value for license.
     * @param  licenseNr  String value for licenseNr.
     * @param  invoice  Boolean value for invoice.
     * @param  invoiceNr  String value for invoiceNr.
     * @param  handleAsNonDeliverable  Boolean value for handleAsNonDeliverable.
     * @param  trustedShipperID  String value for trustedShipperID.
     * @param  importerReferenceCode  String value for importerReferenceCode.
     * @param  transactionCode  String value for transactionCode.
     * @param  transactionDescription  String value for transactionDescription.
     */
    public ConfirmingCustom(
            CurrencyEnum currency,
            ShipmentTypeEnum shipmentType,
            List<ConfirmingCustomContent> content,
            Boolean certificate,
            String certificateNr,
            Boolean license,
            String licenseNr,
            Boolean invoice,
            String invoiceNr,
            Boolean handleAsNonDeliverable,
            String trustedShipperID,
            String importerReferenceCode,
            String transactionCode,
            String transactionDescription) {
        this.certificate = certificate;
        this.certificateNr = certificateNr;
        this.license = license;
        this.licenseNr = licenseNr;
        this.invoice = invoice;
        this.invoiceNr = invoiceNr;
        this.handleAsNonDeliverable = handleAsNonDeliverable;
        this.currency = currency;
        this.shipmentType = shipmentType;
        this.trustedShipperID = trustedShipperID;
        this.importerReferenceCode = importerReferenceCode;
        this.transactionCode = transactionCode;
        this.transactionDescription = transactionDescription;
        this.content = content;
    }

    /**
     * Getter for Certificate.
     * Fill in if applicable, for specific items a export certificate is obliged, as proof that the
     * item complies to the sanity regulations, [more
     * information](https://ondernemersplein.kvk.nl/fytosanitair-of-veterinair-exportcertificaat-aanvragen/).
     * Mandatory for Parcel shipments in the category type Commercial Goods, Commercial Sample and
     * Returned Goods (Certificate, Invoice or License; at least 1 out of 3 must be selected)
     * @return Returns the Boolean
     */
    @JsonGetter("Certificate")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Boolean getCertificate() {
        return certificate;
    }

    /**
     * Setter for Certificate.
     * Fill in if applicable, for specific items a export certificate is obliged, as proof that the
     * item complies to the sanity regulations, [more
     * information](https://ondernemersplein.kvk.nl/fytosanitair-of-veterinair-exportcertificaat-aanvragen/).
     * Mandatory for Parcel shipments in the category type Commercial Goods, Commercial Sample and
     * Returned Goods (Certificate, Invoice or License; at least 1 out of 3 must be selected)
     * @param certificate Value for Boolean
     */
    @JsonSetter("Certificate")
    public void setCertificate(Boolean certificate) {
        this.certificate = certificate;
    }

    /**
     * Getter for CertificateNr.
     * Mandatory when Certificate is true.
     * @return Returns the String
     */
    @JsonGetter("CertificateNr")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCertificateNr() {
        return certificateNr;
    }

    /**
     * Setter for CertificateNr.
     * Mandatory when Certificate is true.
     * @param certificateNr Value for String
     */
    @JsonSetter("CertificateNr")
    public void setCertificateNr(String certificateNr) {
        this.certificateNr = certificateNr;
    }

    /**
     * Getter for License.
     * Fill in if applicable. Mandatory for Parcel shipments in the category type Commercial Goods,
     * Commercial Sample and Returned Goods (Certificate, Invoice or License; at least 1 out of 3
     * must be selected).
     * @return Returns the Boolean
     */
    @JsonGetter("License")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Boolean getLicense() {
        return license;
    }

    /**
     * Setter for License.
     * Fill in if applicable. Mandatory for Parcel shipments in the category type Commercial Goods,
     * Commercial Sample and Returned Goods (Certificate, Invoice or License; at least 1 out of 3
     * must be selected).
     * @param license Value for Boolean
     */
    @JsonSetter("License")
    public void setLicense(Boolean license) {
        this.license = license;
    }

    /**
     * Getter for LicenseNr.
     * Mandatory when License is true.
     * @return Returns the String
     */
    @JsonGetter("LicenseNr")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getLicenseNr() {
        return licenseNr;
    }

    /**
     * Setter for LicenseNr.
     * Mandatory when License is true.
     * @param licenseNr Value for String
     */
    @JsonSetter("LicenseNr")
    public void setLicenseNr(String licenseNr) {
        this.licenseNr = licenseNr;
    }

    /**
     * Getter for Invoice.
     * Fill in the invoice number of the shipment. For a faster customs clearing process apply the
     * invoice on the outside of the shipment. Mandatory for Parcel shipments in the category type
     * Commercial Goods, Commercial Sample and Returned Goods (Certificate, Invoice or License; at
     * least 1 out of 3 must be selected).
     * @return Returns the Boolean
     */
    @JsonGetter("Invoice")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Boolean getInvoice() {
        return invoice;
    }

    /**
     * Setter for Invoice.
     * Fill in the invoice number of the shipment. For a faster customs clearing process apply the
     * invoice on the outside of the shipment. Mandatory for Parcel shipments in the category type
     * Commercial Goods, Commercial Sample and Returned Goods (Certificate, Invoice or License; at
     * least 1 out of 3 must be selected).
     * @param invoice Value for Boolean
     */
    @JsonSetter("Invoice")
    public void setInvoice(Boolean invoice) {
        this.invoice = invoice;
    }

    /**
     * Getter for InvoiceNr.
     * Mandatory when Invoice is true
     * @return Returns the String
     */
    @JsonGetter("InvoiceNr")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getInvoiceNr() {
        return invoiceNr;
    }

    /**
     * Setter for InvoiceNr.
     * Mandatory when Invoice is true
     * @param invoiceNr Value for String
     */
    @JsonSetter("InvoiceNr")
    public void setInvoiceNr(String invoiceNr) {
        this.invoiceNr = invoiceNr;
    }

    /**
     * Getter for HandleAsNonDeliverable.
     * Determines what to do when the shipment cannot be delivered the first time (if this is set to
     * true,the shipment will be returned after the first failed attempt)
     * @return Returns the Boolean
     */
    @JsonGetter("HandleAsNonDeliverable")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Boolean getHandleAsNonDeliverable() {
        return handleAsNonDeliverable;
    }

    /**
     * Setter for HandleAsNonDeliverable.
     * Determines what to do when the shipment cannot be delivered the first time (if this is set to
     * true,the shipment will be returned after the first failed attempt)
     * @param handleAsNonDeliverable Value for Boolean
     */
    @JsonSetter("HandleAsNonDeliverable")
    public void setHandleAsNonDeliverable(Boolean handleAsNonDeliverable) {
        this.handleAsNonDeliverable = handleAsNonDeliverable;
    }

    /**
     * Getter for Currency.
     * Currency code. only EUR, GBP, USD and CNY are allowed.
     * @return Returns the CurrencyEnum
     */
    @JsonGetter("Currency")
    public CurrencyEnum getCurrency() {
        return currency;
    }

    /**
     * Setter for Currency.
     * Currency code. only EUR, GBP, USD and CNY are allowed.
     * @param currency Value for CurrencyEnum
     */
    @JsonSetter("Currency")
    public void setCurrency(CurrencyEnum currency) {
        this.currency = currency;
    }

    /**
     * Getter for ShipmentType.
     * Type of shipment, possible values: Gift, Documents, Commercial Goods, Commercial Sample,
     * Returned Goods. Is used to fill in the checkbox on the customs form on the shipment label.
     * @return Returns the ShipmentTypeEnum
     */
    @JsonGetter("ShipmentType")
    public ShipmentTypeEnum getShipmentType() {
        return shipmentType;
    }

    /**
     * Setter for ShipmentType.
     * Type of shipment, possible values: Gift, Documents, Commercial Goods, Commercial Sample,
     * Returned Goods. Is used to fill in the checkbox on the customs form on the shipment label.
     * @param shipmentType Value for ShipmentTypeEnum
     */
    @JsonSetter("ShipmentType")
    public void setShipmentType(ShipmentTypeEnum shipmentType) {
        this.shipmentType = shipmentType;
    }

    /**
     * Getter for TrustedShipperID.
     * Use only when available. This is the reference of the sender. Depending on the destination
     * with this ID, EORI, IOSS, TAX, VAT, VOEC*, the customs process can be faster. Only fill in
     * this customs reference number if the sender is registrated as Trusted Shipper in the country
     * of destination. *VOEC is a Norwegian VAT number.
     * @return Returns the String
     */
    @JsonGetter("TrustedShipperID")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getTrustedShipperID() {
        return trustedShipperID;
    }

    /**
     * Setter for TrustedShipperID.
     * Use only when available. This is the reference of the sender. Depending on the destination
     * with this ID, EORI, IOSS, TAX, VAT, VOEC*, the customs process can be faster. Only fill in
     * this customs reference number if the sender is registrated as Trusted Shipper in the country
     * of destination. *VOEC is a Norwegian VAT number.
     * @param trustedShipperID Value for String
     */
    @JsonSetter("TrustedShipperID")
    public void setTrustedShipperID(String trustedShipperID) {
        this.trustedShipperID = trustedShipperID;
    }

    /**
     * Getter for ImporterReferenceCode.
     * This is the reference of the recipient. Fill in a Tax Code or VAT number or Importer code.
     * Depending on the destination with this reference the customs process can be faster. For
     * example Brazil uses an TAXID number for natural persons, known as CPF.
     * @return Returns the String
     */
    @JsonGetter("ImporterReferenceCode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getImporterReferenceCode() {
        return importerReferenceCode;
    }

    /**
     * Setter for ImporterReferenceCode.
     * This is the reference of the recipient. Fill in a Tax Code or VAT number or Importer code.
     * Depending on the destination with this reference the customs process can be faster. For
     * example Brazil uses an TAXID number for natural persons, known as CPF.
     * @param importerReferenceCode Value for String
     */
    @JsonSetter("ImporterReferenceCode")
    public void setImporterReferenceCode(String importerReferenceCode) {
        this.importerReferenceCode = importerReferenceCode;
    }

    /**
     * Getter for TransactionCode.
     * See the [Reference
     * data](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/transaction-codes)
     * for possible values.
     * @return Returns the String
     */
    @JsonGetter("TransactionCode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getTransactionCode() {
        return transactionCode;
    }

    /**
     * Setter for TransactionCode.
     * See the [Reference
     * data](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/transaction-codes)
     * for possible values.
     * @param transactionCode Value for String
     */
    @JsonSetter("TransactionCode")
    public void setTransactionCode(String transactionCode) {
        this.transactionCode = transactionCode;
    }

    /**
     * Getter for TransactionDescription.
     * Transaction description; see
     * [here](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/transaction-codes)
     * for common examples.
     * @return Returns the String
     */
    @JsonGetter("TransactionDescription")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getTransactionDescription() {
        return transactionDescription;
    }

    /**
     * Setter for TransactionDescription.
     * Transaction description; see
     * [here](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/transaction-codes)
     * for common examples.
     * @param transactionDescription Value for String
     */
    @JsonSetter("TransactionDescription")
    public void setTransactionDescription(String transactionDescription) {
        this.transactionDescription = transactionDescription;
    }

    /**
     * Getter for Content.
     * The contents of the shipment. This section is mandatory (minimum once, maximum 5). Fill per
     * unique item.
     * @return Returns the List of ConfirmingCustomContent
     */
    @JsonGetter("Content")
    public List<ConfirmingCustomContent> getContent() {
        return content;
    }

    /**
     * Setter for Content.
     * The contents of the shipment. This section is mandatory (minimum once, maximum 5). Fill per
     * unique item.
     * @param content Value for List of ConfirmingCustomContent
     */
    @JsonSetter("Content")
    public void setContent(List<ConfirmingCustomContent> content) {
        this.content = content;
    }

    /**
     * Converts this ConfirmingCustom into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "ConfirmingCustom [" + "currency=" + currency + ", shipmentType=" + shipmentType
                + ", content=" + content + ", certificate=" + certificate + ", certificateNr="
                + certificateNr + ", license=" + license + ", licenseNr=" + licenseNr + ", invoice="
                + invoice + ", invoiceNr=" + invoiceNr + ", handleAsNonDeliverable="
                + handleAsNonDeliverable + ", trustedShipperID=" + trustedShipperID
                + ", importerReferenceCode=" + importerReferenceCode + ", transactionCode="
                + transactionCode + ", transactionDescription=" + transactionDescription + "]";
    }

    /**
     * Builds a new {@link ConfirmingCustom.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link ConfirmingCustom.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder(currency, shipmentType, content)
                .certificate(getCertificate())
                .certificateNr(getCertificateNr())
                .license(getLicense())
                .licenseNr(getLicenseNr())
                .invoice(getInvoice())
                .invoiceNr(getInvoiceNr())
                .handleAsNonDeliverable(getHandleAsNonDeliverable())
                .trustedShipperID(getTrustedShipperID())
                .importerReferenceCode(getImporterReferenceCode())
                .transactionCode(getTransactionCode())
                .transactionDescription(getTransactionDescription());
        return builder;
    }

    /**
     * Class to build instances of {@link ConfirmingCustom}.
     */
    public static class Builder {
        private CurrencyEnum currency;
        private ShipmentTypeEnum shipmentType;
        private List<ConfirmingCustomContent> content;
        private Boolean certificate;
        private String certificateNr;
        private Boolean license;
        private String licenseNr;
        private Boolean invoice;
        private String invoiceNr;
        private Boolean handleAsNonDeliverable;
        private String trustedShipperID;
        private String importerReferenceCode;
        private String transactionCode;
        private String transactionDescription;

        /**
         * Initialization constructor.
         */
        public Builder() {
        }

        /**
         * Initialization constructor.
         * @param  currency  CurrencyEnum value for currency.
         * @param  shipmentType  ShipmentTypeEnum value for shipmentType.
         * @param  content  List of ConfirmingCustomContent value for content.
         */
        public Builder(CurrencyEnum currency, ShipmentTypeEnum shipmentType,
                List<ConfirmingCustomContent> content) {
            this.currency = currency;
            this.shipmentType = shipmentType;
            this.content = content;
        }

        /**
         * Setter for currency.
         * @param  currency  CurrencyEnum value for currency.
         * @return Builder
         */
        public Builder currency(CurrencyEnum currency) {
            this.currency = currency;
            return this;
        }

        /**
         * Setter for shipmentType.
         * @param  shipmentType  ShipmentTypeEnum value for shipmentType.
         * @return Builder
         */
        public Builder shipmentType(ShipmentTypeEnum shipmentType) {
            this.shipmentType = shipmentType;
            return this;
        }

        /**
         * Setter for content.
         * @param  content  List of ConfirmingCustomContent value for content.
         * @return Builder
         */
        public Builder content(List<ConfirmingCustomContent> content) {
            this.content = content;
            return this;
        }

        /**
         * Setter for certificate.
         * @param  certificate  Boolean value for certificate.
         * @return Builder
         */
        public Builder certificate(Boolean certificate) {
            this.certificate = certificate;
            return this;
        }

        /**
         * Setter for certificateNr.
         * @param  certificateNr  String value for certificateNr.
         * @return Builder
         */
        public Builder certificateNr(String certificateNr) {
            this.certificateNr = certificateNr;
            return this;
        }

        /**
         * Setter for license.
         * @param  license  Boolean value for license.
         * @return Builder
         */
        public Builder license(Boolean license) {
            this.license = license;
            return this;
        }

        /**
         * Setter for licenseNr.
         * @param  licenseNr  String value for licenseNr.
         * @return Builder
         */
        public Builder licenseNr(String licenseNr) {
            this.licenseNr = licenseNr;
            return this;
        }

        /**
         * Setter for invoice.
         * @param  invoice  Boolean value for invoice.
         * @return Builder
         */
        public Builder invoice(Boolean invoice) {
            this.invoice = invoice;
            return this;
        }

        /**
         * Setter for invoiceNr.
         * @param  invoiceNr  String value for invoiceNr.
         * @return Builder
         */
        public Builder invoiceNr(String invoiceNr) {
            this.invoiceNr = invoiceNr;
            return this;
        }

        /**
         * Setter for handleAsNonDeliverable.
         * @param  handleAsNonDeliverable  Boolean value for handleAsNonDeliverable.
         * @return Builder
         */
        public Builder handleAsNonDeliverable(Boolean handleAsNonDeliverable) {
            this.handleAsNonDeliverable = handleAsNonDeliverable;
            return this;
        }

        /**
         * Setter for trustedShipperID.
         * @param  trustedShipperID  String value for trustedShipperID.
         * @return Builder
         */
        public Builder trustedShipperID(String trustedShipperID) {
            this.trustedShipperID = trustedShipperID;
            return this;
        }

        /**
         * Setter for importerReferenceCode.
         * @param  importerReferenceCode  String value for importerReferenceCode.
         * @return Builder
         */
        public Builder importerReferenceCode(String importerReferenceCode) {
            this.importerReferenceCode = importerReferenceCode;
            return this;
        }

        /**
         * Setter for transactionCode.
         * @param  transactionCode  String value for transactionCode.
         * @return Builder
         */
        public Builder transactionCode(String transactionCode) {
            this.transactionCode = transactionCode;
            return this;
        }

        /**
         * Setter for transactionDescription.
         * @param  transactionDescription  String value for transactionDescription.
         * @return Builder
         */
        public Builder transactionDescription(String transactionDescription) {
            this.transactionDescription = transactionDescription;
            return this;
        }

        /**
         * Builds a new {@link ConfirmingCustom} object using the set fields.
         * @return {@link ConfirmingCustom}
         */
        public ConfirmingCustom build() {
            return new ConfirmingCustom(currency, shipmentType, content, certificate, certificateNr,
                    license, licenseNr, invoice, invoiceNr, handleAsNonDeliverable,
                    trustedShipperID, importerReferenceCode, transactionCode,
                    transactionDescription);
        }
    }
}

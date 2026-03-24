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
 * This is a model class for LabellingCustomerShipmentLabellingAPI type.
 */
public class LabellingCustomerShipmentLabellingAPI {
    private List<Address> addresses;
    private List<Amount> amounts;
    private String barcode;
    private String codingText;
    private String collectionTimeStampStart;
    private String collectionTimeStampEnd;
    private List<Contact> contacts;
    private String content;
    private String costCenter;
    private String customerOrderNumber;
    private CustomsLabellingAPI customs;
    private String deliveryAddress;
    private String deliveryDate;
    private Dimension dimension;
    private String downPartnerBarcode;
    private String downPartnerID;
    private String downPartnerLocation;
    private List<Group> groups;
    private List<HazardousMaterial> hazardousMaterial;
    private String productCodeCollect;
    private String productCodeDelivery;
    private List<ProductOption> productOptions;
    private String receiverDateOfBirth;
    private String reference;
    private String referenceCollect;
    private String remark;
    private String returnBarcode;
    private String returnReference;
    private String timeslotID;
    private List<ExtraField> extraFields;

    /**
     * Default constructor.
     */
    public LabellingCustomerShipmentLabellingAPI() {
        productCodeDelivery = "3085";
    }

    /**
     * Initialization constructor.
     * @param  addresses  List of Address value for addresses.
     * @param  barcode  String value for barcode.
     * @param  dimension  Dimension value for dimension.
     * @param  productCodeDelivery  String value for productCodeDelivery.
     * @param  amounts  List of Amount value for amounts.
     * @param  codingText  String value for codingText.
     * @param  collectionTimeStampStart  String value for collectionTimeStampStart.
     * @param  collectionTimeStampEnd  String value for collectionTimeStampEnd.
     * @param  contacts  List of Contact value for contacts.
     * @param  content  String value for content.
     * @param  costCenter  String value for costCenter.
     * @param  customerOrderNumber  String value for customerOrderNumber.
     * @param  customs  CustomsLabellingAPI value for customs.
     * @param  deliveryAddress  String value for deliveryAddress.
     * @param  deliveryDate  String value for deliveryDate.
     * @param  downPartnerBarcode  String value for downPartnerBarcode.
     * @param  downPartnerID  String value for downPartnerID.
     * @param  downPartnerLocation  String value for downPartnerLocation.
     * @param  groups  List of Group value for groups.
     * @param  hazardousMaterial  List of HazardousMaterial value for hazardousMaterial.
     * @param  productCodeCollect  String value for productCodeCollect.
     * @param  productOptions  List of ProductOption value for productOptions.
     * @param  receiverDateOfBirth  String value for receiverDateOfBirth.
     * @param  reference  String value for reference.
     * @param  referenceCollect  String value for referenceCollect.
     * @param  remark  String value for remark.
     * @param  returnBarcode  String value for returnBarcode.
     * @param  returnReference  String value for returnReference.
     * @param  timeslotID  String value for timeslotID.
     * @param  extraFields  List of ExtraField value for extraFields.
     */
    public LabellingCustomerShipmentLabellingAPI(
            List<Address> addresses,
            String barcode,
            Dimension dimension,
            String productCodeDelivery,
            List<Amount> amounts,
            String codingText,
            String collectionTimeStampStart,
            String collectionTimeStampEnd,
            List<Contact> contacts,
            String content,
            String costCenter,
            String customerOrderNumber,
            CustomsLabellingAPI customs,
            String deliveryAddress,
            String deliveryDate,
            String downPartnerBarcode,
            String downPartnerID,
            String downPartnerLocation,
            List<Group> groups,
            List<HazardousMaterial> hazardousMaterial,
            String productCodeCollect,
            List<ProductOption> productOptions,
            String receiverDateOfBirth,
            String reference,
            String referenceCollect,
            String remark,
            String returnBarcode,
            String returnReference,
            String timeslotID,
            List<ExtraField> extraFields) {
        this.addresses = addresses;
        this.amounts = amounts;
        this.barcode = barcode;
        this.codingText = codingText;
        this.collectionTimeStampStart = collectionTimeStampStart;
        this.collectionTimeStampEnd = collectionTimeStampEnd;
        this.contacts = contacts;
        this.content = content;
        this.costCenter = costCenter;
        this.customerOrderNumber = customerOrderNumber;
        this.customs = customs;
        this.deliveryAddress = deliveryAddress;
        this.deliveryDate = deliveryDate;
        this.dimension = dimension;
        this.downPartnerBarcode = downPartnerBarcode;
        this.downPartnerID = downPartnerID;
        this.downPartnerLocation = downPartnerLocation;
        this.groups = groups;
        this.hazardousMaterial = hazardousMaterial;
        this.productCodeCollect = productCodeCollect;
        this.productCodeDelivery = productCodeDelivery;
        this.productOptions = productOptions;
        this.receiverDateOfBirth = receiverDateOfBirth;
        this.reference = reference;
        this.referenceCollect = referenceCollect;
        this.remark = remark;
        this.returnBarcode = returnBarcode;
        this.returnReference = returnReference;
        this.timeslotID = timeslotID;
        this.extraFields = extraFields;
    }

    /**
     * Getter for Addresses.
     * List of 1 or more Address type elements. At least 1 address type is mandatory. See [Address
     * types](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/address-types)
     * for the available types.
     * @return Returns the List of Address
     */
    @JsonGetter("Addresses")
    public List<Address> getAddresses() {
        return addresses;
    }

    /**
     * Setter for Addresses.
     * List of 1 or more Address type elements. At least 1 address type is mandatory. See [Address
     * types](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/address-types)
     * for the available types.
     * @param addresses Value for List of Address
     */
    @JsonSetter("Addresses")
    public void setAddresses(List<Address> addresses) {
        this.addresses = addresses;
    }

    /**
     * Getter for Amounts.
     * List of amount types. An amount represents a value of the shipment. Amount type 01 mandatory
     * for COD-shipments, Amount type 02 mandatory for domestic insured shipments. Please see
     * [Amount
     * types](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/amount-types)
     * for the available types.
     * @return Returns the List of Amount
     */
    @JsonGetter("Amounts")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<Amount> getAmounts() {
        return amounts;
    }

    /**
     * Setter for Amounts.
     * List of amount types. An amount represents a value of the shipment. Amount type 01 mandatory
     * for COD-shipments, Amount type 02 mandatory for domestic insured shipments. Please see
     * [Amount
     * types](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/amount-types)
     * for the available types.
     * @param amounts Value for List of Amount
     */
    @JsonSetter("Amounts")
    public void setAmounts(List<Amount> amounts) {
        this.amounts = amounts;
    }

    /**
     * Getter for Barcode.
     * Barcode of the shipment. This is a unique value. Note: If you leave this attribute out of
     * your request an unique barcode will be generated automatically.
     * @return Returns the String
     */
    @JsonGetter("Barcode")
    public String getBarcode() {
        return barcode;
    }

    /**
     * Setter for Barcode.
     * Barcode of the shipment. This is a unique value. Note: If you leave this attribute out of
     * your request an unique barcode will be generated automatically.
     * @param barcode Value for String
     */
    @JsonSetter("Barcode")
    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    /**
     * Getter for CodingText.
     * Code used for logistic purposes (usually generated by the service itself and returned in the
     * response). Please note that this must be provided when using the Confirm API to confirm
     * shipments where coding texts are required (e.g. letterbox parcels).
     * @return Returns the String
     */
    @JsonGetter("CodingText")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCodingText() {
        return codingText;
    }

    /**
     * Setter for CodingText.
     * Code used for logistic purposes (usually generated by the service itself and returned in the
     * response). Please note that this must be provided when using the Confirm API to confirm
     * shipments where coding texts are required (e.g. letterbox parcels).
     * @param codingText Value for String
     */
    @JsonSetter("CodingText")
    public void setCodingText(String codingText) {
        this.codingText = codingText;
    }

    /**
     * Getter for CollectionTimeStampStart.
     * Starting date/time of the collection of the shipment. Format: dd-MM-yyyy hh:mm:ss
     * @return Returns the String
     */
    @JsonGetter("CollectionTimeStampStart")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCollectionTimeStampStart() {
        return collectionTimeStampStart;
    }

    /**
     * Setter for CollectionTimeStampStart.
     * Starting date/time of the collection of the shipment. Format: dd-MM-yyyy hh:mm:ss
     * @param collectionTimeStampStart Value for String
     */
    @JsonSetter("CollectionTimeStampStart")
    public void setCollectionTimeStampStart(String collectionTimeStampStart) {
        this.collectionTimeStampStart = collectionTimeStampStart;
    }

    /**
     * Getter for CollectionTimeStampEnd.
     * Ending date/time of the collection of the shipment. Format: dd-MM-yyyy hh:mm:ss
     * @return Returns the String
     */
    @JsonGetter("CollectionTimeStampEnd")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCollectionTimeStampEnd() {
        return collectionTimeStampEnd;
    }

    /**
     * Setter for CollectionTimeStampEnd.
     * Ending date/time of the collection of the shipment. Format: dd-MM-yyyy hh:mm:ss
     * @param collectionTimeStampEnd Value for String
     */
    @JsonSetter("CollectionTimeStampEnd")
    public void setCollectionTimeStampEnd(String collectionTimeStampEnd) {
        this.collectionTimeStampEnd = collectionTimeStampEnd;
    }

    /**
     * Getter for Contacts.
     * One or more ContactType elements belonging to a shipment. Mandatory in some cases. Please
     * refer to the available [Contact
     * types](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/contact-types)
     * for the possible values.
     * @return Returns the List of Contact
     */
    @JsonGetter("Contacts")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<Contact> getContacts() {
        return contacts;
    }

    /**
     * Setter for Contacts.
     * One or more ContactType elements belonging to a shipment. Mandatory in some cases. Please
     * refer to the available [Contact
     * types](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/contact-types)
     * for the possible values.
     * @param contacts Value for List of Contact
     */
    @JsonSetter("Contacts")
    public void setContacts(List<Contact> contacts) {
        this.contacts = contacts;
    }

    /**
     * Getter for Content.
     * Content of the shipment. Mandatory for Extra{@literal @}Home shipments
     * @return Returns the String
     */
    @JsonGetter("Content")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getContent() {
        return content;
    }

    /**
     * Setter for Content.
     * Content of the shipment. Mandatory for Extra{@literal @}Home shipments
     * @param content Value for String
     */
    @JsonSetter("Content")
    public void setContent(String content) {
        this.content = content;
    }

    /**
     * Getter for CostCenter.
     * Cost center of the shipment. This value will appear on your invoice
     * @return Returns the String
     */
    @JsonGetter("CostCenter")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCostCenter() {
        return costCenter;
    }

    /**
     * Setter for CostCenter.
     * Cost center of the shipment. This value will appear on your invoice
     * @param costCenter Value for String
     */
    @JsonSetter("CostCenter")
    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    /**
     * Getter for CustomerOrderNumber.
     * Order number of the customer
     * @return Returns the String
     */
    @JsonGetter("CustomerOrderNumber")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getCustomerOrderNumber() {
        return customerOrderNumber;
    }

    /**
     * Setter for CustomerOrderNumber.
     * Order number of the customer
     * @param customerOrderNumber Value for String
     */
    @JsonSetter("CustomerOrderNumber")
    public void setCustomerOrderNumber(String customerOrderNumber) {
        this.customerOrderNumber = customerOrderNumber;
    }

    /**
     * Getter for Customs.
     * The Customs type is mandatory for non-EU shipments and not allowed for any other shipment
     * types.
     * @return Returns the CustomsLabellingAPI
     */
    @JsonGetter("Customs")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public CustomsLabellingAPI getCustoms() {
        return customs;
    }

    /**
     * Setter for Customs.
     * The Customs type is mandatory for non-EU shipments and not allowed for any other shipment
     * types.
     * @param customs Value for CustomsLabellingAPI
     */
    @JsonSetter("Customs")
    public void setCustoms(CustomsLabellingAPI customs) {
        this.customs = customs;
    }

    /**
     * Getter for DeliveryAddress.
     * Delivery address specification. This field is mandatory when AddressType on the Address is
     * 09.
     * @return Returns the String
     */
    @JsonGetter("DeliveryAddress")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    /**
     * Setter for DeliveryAddress.
     * Delivery address specification. This field is mandatory when AddressType on the Address is
     * 09.
     * @param deliveryAddress Value for String
     */
    @JsonSetter("DeliveryAddress")
    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    /**
     * Getter for DeliveryDate.
     * Mandatory when using Mailbox Parcels (for generation of the coding rule) and delivery options
     * like Evening/Morning/Sameday delivery etc.
     * @return Returns the String
     */
    @JsonGetter("DeliveryDate")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getDeliveryDate() {
        return deliveryDate;
    }

    /**
     * Setter for DeliveryDate.
     * Mandatory when using Mailbox Parcels (for generation of the coding rule) and delivery options
     * like Evening/Morning/Sameday delivery etc.
     * @param deliveryDate Value for String
     */
    @JsonSetter("DeliveryDate")
    public void setDeliveryDate(String deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    /**
     * Getter for Dimension.
     * Note: Length, Width, Height values are about the order of the size and need to be filled in
     * from the longest to the shortest value. For example: shipment's official height is 700mm,
     * width 500mm, length 300mm. The longest side (highest value) of 700mm needs to be entered at
     * Length. Width value becomes 500mm, Height value: 300mm (the lowest). Entering the dimensions
     * in the wrong order may result in incorrect shipping labels and longer delivery times. The
     * maximum dimensions can be found in your PostNL contract.
     * @return Returns the Dimension
     */
    @JsonGetter("Dimension")
    public Dimension getDimension() {
        return dimension;
    }

    /**
     * Setter for Dimension.
     * Note: Length, Width, Height values are about the order of the size and need to be filled in
     * from the longest to the shortest value. For example: shipment's official height is 700mm,
     * width 500mm, length 300mm. The longest side (highest value) of 700mm needs to be entered at
     * Length. Width value becomes 500mm, Height value: 300mm (the lowest). Entering the dimensions
     * in the wrong order may result in incorrect shipping labels and longer delivery times. The
     * maximum dimensions can be found in your PostNL contract.
     * @param dimension Value for Dimension
     */
    @JsonSetter("Dimension")
    public void setDimension(Dimension dimension) {
        this.dimension = dimension;
    }

    /**
     * Getter for DownPartnerBarcode.
     * Barcode of the downstream network partner of PostNL Parcels. Madatory for requesting Parcels
     * Non-EU combilabel product codes.
     * @return Returns the String
     */
    @JsonGetter("DownPartnerBarcode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getDownPartnerBarcode() {
        return downPartnerBarcode;
    }

    /**
     * Setter for DownPartnerBarcode.
     * Barcode of the downstream network partner of PostNL Parcels. Madatory for requesting Parcels
     * Non-EU combilabel product codes.
     * @param downPartnerBarcode Value for String
     */
    @JsonSetter("DownPartnerBarcode")
    public void setDownPartnerBarcode(String downPartnerBarcode) {
        this.downPartnerBarcode = downPartnerBarcode;
    }

    /**
     * Getter for DownPartnerID.
     * Identification of the downstream network partner of PostNL Pakketten.
     * @return Returns the String
     */
    @JsonGetter("DownPartnerID")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getDownPartnerID() {
        return downPartnerID;
    }

    /**
     * Setter for DownPartnerID.
     * Identification of the downstream network partner of PostNL Pakketten.
     * @param downPartnerID Value for String
     */
    @JsonSetter("DownPartnerID")
    public void setDownPartnerID(String downPartnerID) {
        this.downPartnerID = downPartnerID;
    }

    /**
     * Getter for DownPartnerLocation.
     * Identification of the location of the downstream network partner of PostNL Pakketten.
     * @return Returns the String
     */
    @JsonGetter("DownPartnerLocation")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getDownPartnerLocation() {
        return downPartnerLocation;
    }

    /**
     * Setter for DownPartnerLocation.
     * Identification of the location of the downstream network partner of PostNL Pakketten.
     * @param downPartnerLocation Value for String
     */
    @JsonSetter("DownPartnerLocation")
    public void setDownPartnerLocation(String downPartnerLocation) {
        this.downPartnerLocation = downPartnerLocation;
    }

    /**
     * Getter for Groups.
     * List of 0 or more Group types with data, grouping multiple shipments together. Mandatory for
     * multicollo shipments. Please see
     * [Guidelines](https://developer.postnl.nl/docs/#/http/api-endpoints/send-track/labelling/guidelines)
     * (Multiple shipments) for more information.
     * @return Returns the List of Group
     */
    @JsonGetter("Groups")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<Group> getGroups() {
        return groups;
    }

    /**
     * Setter for Groups.
     * List of 0 or more Group types with data, grouping multiple shipments together. Mandatory for
     * multicollo shipments. Please see
     * [Guidelines](https://developer.postnl.nl/docs/#/http/api-endpoints/send-track/labelling/guidelines)
     * (Multiple shipments) for more information.
     * @param groups Value for List of Group
     */
    @JsonSetter("Groups")
    public void setGroups(List<Group> groups) {
        this.groups = groups;
    }

    /**
     * Getter for HazardousMaterial.
     * Array of hazardous materials contained in the shipment
     * @return Returns the List of HazardousMaterial
     */
    @JsonGetter("HazardousMaterial")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<HazardousMaterial> getHazardousMaterial() {
        return hazardousMaterial;
    }

    /**
     * Setter for HazardousMaterial.
     * Array of hazardous materials contained in the shipment
     * @param hazardousMaterial Value for List of HazardousMaterial
     */
    @JsonSetter("HazardousMaterial")
    public void setHazardousMaterial(List<HazardousMaterial> hazardousMaterial) {
        this.hazardousMaterial = hazardousMaterial;
    }

    /**
     * Getter for ProductCodeCollect.
     * Deprecated. Collection product code of a shipment.
     * @return Returns the String
     */
    @JsonGetter("ProductCodeCollect")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getProductCodeCollect() {
        return productCodeCollect;
    }

    /**
     * Setter for ProductCodeCollect.
     * Deprecated. Collection product code of a shipment.
     * @param productCodeCollect Value for String
     */
    @JsonSetter("ProductCodeCollect")
    public void setProductCodeCollect(String productCodeCollect) {
        this.productCodeCollect = productCodeCollect;
    }

    /**
     * Getter for ProductCodeDelivery.
     * Product code of the shipment. See the [Products
     * page](https://developer.postnl.nl/docs/#/http/reference-data/product-codes-dutch-domestic)
     * for possible products.
     * @return Returns the String
     */
    @JsonGetter("ProductCodeDelivery")
    public String getProductCodeDelivery() {
        return productCodeDelivery;
    }

    /**
     * Setter for ProductCodeDelivery.
     * Product code of the shipment. See the [Products
     * page](https://developer.postnl.nl/docs/#/http/reference-data/product-codes-dutch-domestic)
     * for possible products.
     * @param productCodeDelivery Value for String
     */
    @JsonSetter("ProductCodeDelivery")
    public void setProductCodeDelivery(String productCodeDelivery) {
        this.productCodeDelivery = productCodeDelivery;
    }

    /**
     * Getter for ProductOptions.
     * Product options for the shipment, mandatory for certain products, see the [Products
     * page](https://developer.postnl.nl/docs/#/http/reference-data/product-codes-dutch-domestic).
     * @return Returns the List of ProductOption
     */
    @JsonGetter("ProductOptions")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<ProductOption> getProductOptions() {
        return productOptions;
    }

    /**
     * Setter for ProductOptions.
     * Product options for the shipment, mandatory for certain products, see the [Products
     * page](https://developer.postnl.nl/docs/#/http/reference-data/product-codes-dutch-domestic).
     * @param productOptions Value for List of ProductOption
     */
    @JsonSetter("ProductOptions")
    public void setProductOptions(List<ProductOption> productOptions) {
        this.productOptions = productOptions;
    }

    /**
     * Getter for ReceiverDateOfBirth.
     * Date of birth. Mandatory for Age check products
     * @return Returns the String
     */
    @JsonGetter("ReceiverDateOfBirth")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getReceiverDateOfBirth() {
        return receiverDateOfBirth;
    }

    /**
     * Setter for ReceiverDateOfBirth.
     * Date of birth. Mandatory for Age check products
     * @param receiverDateOfBirth Value for String
     */
    @JsonSetter("ReceiverDateOfBirth")
    public void setReceiverDateOfBirth(String receiverDateOfBirth) {
        this.receiverDateOfBirth = receiverDateOfBirth;
    }

    /**
     * Getter for Reference.
     * Your own reference of the shipment. Mandatory for Extra{@literal @}Home shipments; for E{@literal @}H this is used
     * to create your order number, so this should be unique for each request.
     * @return Returns the String
     */
    @JsonGetter("Reference")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getReference() {
        return reference;
    }

    /**
     * Setter for Reference.
     * Your own reference of the shipment. Mandatory for Extra{@literal @}Home shipments; for E{@literal @}H this is used
     * to create your order number, so this should be unique for each request.
     * @param reference Value for String
     */
    @JsonSetter("Reference")
    public void setReference(String reference) {
        this.reference = reference;
    }

    /**
     * Getter for ReferenceCollect.
     * Additional reference of the collect order of the shipment
     * @return Returns the String
     */
    @JsonGetter("ReferenceCollect")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getReferenceCollect() {
        return referenceCollect;
    }

    /**
     * Setter for ReferenceCollect.
     * Additional reference of the collect order of the shipment
     * @param referenceCollect Value for String
     */
    @JsonSetter("ReferenceCollect")
    public void setReferenceCollect(String referenceCollect) {
        this.referenceCollect = referenceCollect;
    }

    /**
     * Getter for Remark.
     * Remark of the shipment.
     * @return Returns the String
     */
    @JsonGetter("Remark")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getRemark() {
        return remark;
    }

    /**
     * Setter for Remark.
     * Remark of the shipment.
     * @param remark Value for String
     */
    @JsonSetter("Remark")
    public void setRemark(String remark) {
        this.remark = remark;
    }

    /**
     * Getter for ReturnBarcode.
     * Return barcode of the shipment. PostNL will provide you with a separate customer code
     * specifically for generating the returnBarcode. Mandatory for Label in the Box (return label)
     * shipments.
     * @return Returns the String
     */
    @JsonGetter("ReturnBarcode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getReturnBarcode() {
        return returnBarcode;
    }

    /**
     * Setter for ReturnBarcode.
     * Return barcode of the shipment. PostNL will provide you with a separate customer code
     * specifically for generating the returnBarcode. Mandatory for Label in the Box (return label)
     * shipments.
     * @param returnBarcode Value for String
     */
    @JsonSetter("ReturnBarcode")
    public void setReturnBarcode(String returnBarcode) {
        this.returnBarcode = returnBarcode;
    }

    /**
     * Getter for ReturnReference.
     * Return reference of the shipment
     * @return Returns the String
     */
    @JsonGetter("ReturnReference")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getReturnReference() {
        return returnReference;
    }

    /**
     * Setter for ReturnReference.
     * Return reference of the shipment
     * @param returnReference Value for String
     */
    @JsonSetter("ReturnReference")
    public void setReturnReference(String returnReference) {
        this.returnReference = returnReference;
    }

    /**
     * Getter for TimeslotID.
     * Deprecated. ID of the chosen timeslot as returned by the timeslot webservice
     * @return Returns the String
     */
    @JsonGetter("TimeslotID")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getTimeslotID() {
        return timeslotID;
    }

    /**
     * Setter for TimeslotID.
     * Deprecated. ID of the chosen timeslot as returned by the timeslot webservice
     * @param timeslotID Value for String
     */
    @JsonSetter("TimeslotID")
    public void setTimeslotID(String timeslotID) {
        this.timeslotID = timeslotID;
    }

    /**
     * Getter for ExtraFields.
     * Possibility to provide extra key-value pairs to the webservice. Not used at the moment.
     * @return Returns the List of ExtraField
     */
    @JsonGetter("ExtraFields")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<ExtraField> getExtraFields() {
        return extraFields;
    }

    /**
     * Setter for ExtraFields.
     * Possibility to provide extra key-value pairs to the webservice. Not used at the moment.
     * @param extraFields Value for List of ExtraField
     */
    @JsonSetter("ExtraFields")
    public void setExtraFields(List<ExtraField> extraFields) {
        this.extraFields = extraFields;
    }

    /**
     * Converts this LabellingCustomerShipmentLabellingAPI into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "LabellingCustomerShipmentLabellingAPI [" + "addresses=" + addresses + ", barcode="
                + barcode + ", dimension=" + dimension + ", productCodeDelivery="
                + productCodeDelivery + ", amounts=" + amounts + ", codingText=" + codingText
                + ", collectionTimeStampStart=" + collectionTimeStampStart
                + ", collectionTimeStampEnd=" + collectionTimeStampEnd + ", contacts=" + contacts
                + ", content=" + content + ", costCenter=" + costCenter + ", customerOrderNumber="
                + customerOrderNumber + ", customs=" + customs + ", deliveryAddress="
                + deliveryAddress + ", deliveryDate=" + deliveryDate + ", downPartnerBarcode="
                + downPartnerBarcode + ", downPartnerID=" + downPartnerID + ", downPartnerLocation="
                + downPartnerLocation + ", groups=" + groups + ", hazardousMaterial="
                + hazardousMaterial + ", productCodeCollect=" + productCodeCollect
                + ", productOptions=" + productOptions + ", receiverDateOfBirth="
                + receiverDateOfBirth + ", reference=" + reference + ", referenceCollect="
                + referenceCollect + ", remark=" + remark + ", returnBarcode=" + returnBarcode
                + ", returnReference=" + returnReference + ", timeslotID=" + timeslotID
                + ", extraFields=" + extraFields + "]";
    }

    /**
     * Builds a new {@link LabellingCustomerShipmentLabellingAPI.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link LabellingCustomerShipmentLabellingAPI.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder(addresses, barcode, dimension, productCodeDelivery)
                .amounts(getAmounts())
                .codingText(getCodingText())
                .collectionTimeStampStart(getCollectionTimeStampStart())
                .collectionTimeStampEnd(getCollectionTimeStampEnd())
                .contacts(getContacts())
                .content(getContent())
                .costCenter(getCostCenter())
                .customerOrderNumber(getCustomerOrderNumber())
                .customs(getCustoms())
                .deliveryAddress(getDeliveryAddress())
                .deliveryDate(getDeliveryDate())
                .downPartnerBarcode(getDownPartnerBarcode())
                .downPartnerID(getDownPartnerID())
                .downPartnerLocation(getDownPartnerLocation())
                .groups(getGroups())
                .hazardousMaterial(getHazardousMaterial())
                .productCodeCollect(getProductCodeCollect())
                .productOptions(getProductOptions())
                .receiverDateOfBirth(getReceiverDateOfBirth())
                .reference(getReference())
                .referenceCollect(getReferenceCollect())
                .remark(getRemark())
                .returnBarcode(getReturnBarcode())
                .returnReference(getReturnReference())
                .timeslotID(getTimeslotID())
                .extraFields(getExtraFields());
        return builder;
    }

    /**
     * Class to build instances of {@link LabellingCustomerShipmentLabellingAPI}.
     */
    public static class Builder {
        private List<Address> addresses;
        private String barcode;
        private Dimension dimension;
        private String productCodeDelivery = "3085";
        private List<Amount> amounts;
        private String codingText;
        private String collectionTimeStampStart;
        private String collectionTimeStampEnd;
        private List<Contact> contacts;
        private String content;
        private String costCenter;
        private String customerOrderNumber;
        private CustomsLabellingAPI customs;
        private String deliveryAddress;
        private String deliveryDate;
        private String downPartnerBarcode;
        private String downPartnerID;
        private String downPartnerLocation;
        private List<Group> groups;
        private List<HazardousMaterial> hazardousMaterial;
        private String productCodeCollect;
        private List<ProductOption> productOptions;
        private String receiverDateOfBirth;
        private String reference;
        private String referenceCollect;
        private String remark;
        private String returnBarcode;
        private String returnReference;
        private String timeslotID;
        private List<ExtraField> extraFields;

        /**
         * Initialization constructor.
         */
        public Builder() {
        }

        /**
         * Initialization constructor.
         * @param  addresses  List of Address value for addresses.
         * @param  barcode  String value for barcode.
         * @param  dimension  Dimension value for dimension.
         * @param  productCodeDelivery  String value for productCodeDelivery.
         */
        public Builder(List<Address> addresses, String barcode, Dimension dimension,
                String productCodeDelivery) {
            this.addresses = addresses;
            this.barcode = barcode;
            this.dimension = dimension;
            this.productCodeDelivery = productCodeDelivery;
        }

        /**
         * Setter for addresses.
         * @param  addresses  List of Address value for addresses.
         * @return Builder
         */
        public Builder addresses(List<Address> addresses) {
            this.addresses = addresses;
            return this;
        }

        /**
         * Setter for barcode.
         * @param  barcode  String value for barcode.
         * @return Builder
         */
        public Builder barcode(String barcode) {
            this.barcode = barcode;
            return this;
        }

        /**
         * Setter for dimension.
         * @param  dimension  Dimension value for dimension.
         * @return Builder
         */
        public Builder dimension(Dimension dimension) {
            this.dimension = dimension;
            return this;
        }

        /**
         * Setter for productCodeDelivery.
         * @param  productCodeDelivery  String value for productCodeDelivery.
         * @return Builder
         */
        public Builder productCodeDelivery(String productCodeDelivery) {
            this.productCodeDelivery = productCodeDelivery;
            return this;
        }

        /**
         * Setter for amounts.
         * @param  amounts  List of Amount value for amounts.
         * @return Builder
         */
        public Builder amounts(List<Amount> amounts) {
            this.amounts = amounts;
            return this;
        }

        /**
         * Setter for codingText.
         * @param  codingText  String value for codingText.
         * @return Builder
         */
        public Builder codingText(String codingText) {
            this.codingText = codingText;
            return this;
        }

        /**
         * Setter for collectionTimeStampStart.
         * @param  collectionTimeStampStart  String value for collectionTimeStampStart.
         * @return Builder
         */
        public Builder collectionTimeStampStart(String collectionTimeStampStart) {
            this.collectionTimeStampStart = collectionTimeStampStart;
            return this;
        }

        /**
         * Setter for collectionTimeStampEnd.
         * @param  collectionTimeStampEnd  String value for collectionTimeStampEnd.
         * @return Builder
         */
        public Builder collectionTimeStampEnd(String collectionTimeStampEnd) {
            this.collectionTimeStampEnd = collectionTimeStampEnd;
            return this;
        }

        /**
         * Setter for contacts.
         * @param  contacts  List of Contact value for contacts.
         * @return Builder
         */
        public Builder contacts(List<Contact> contacts) {
            this.contacts = contacts;
            return this;
        }

        /**
         * Setter for content.
         * @param  content  String value for content.
         * @return Builder
         */
        public Builder content(String content) {
            this.content = content;
            return this;
        }

        /**
         * Setter for costCenter.
         * @param  costCenter  String value for costCenter.
         * @return Builder
         */
        public Builder costCenter(String costCenter) {
            this.costCenter = costCenter;
            return this;
        }

        /**
         * Setter for customerOrderNumber.
         * @param  customerOrderNumber  String value for customerOrderNumber.
         * @return Builder
         */
        public Builder customerOrderNumber(String customerOrderNumber) {
            this.customerOrderNumber = customerOrderNumber;
            return this;
        }

        /**
         * Setter for customs.
         * @param  customs  CustomsLabellingAPI value for customs.
         * @return Builder
         */
        public Builder customs(CustomsLabellingAPI customs) {
            this.customs = customs;
            return this;
        }

        /**
         * Setter for deliveryAddress.
         * @param  deliveryAddress  String value for deliveryAddress.
         * @return Builder
         */
        public Builder deliveryAddress(String deliveryAddress) {
            this.deliveryAddress = deliveryAddress;
            return this;
        }

        /**
         * Setter for deliveryDate.
         * @param  deliveryDate  String value for deliveryDate.
         * @return Builder
         */
        public Builder deliveryDate(String deliveryDate) {
            this.deliveryDate = deliveryDate;
            return this;
        }

        /**
         * Setter for downPartnerBarcode.
         * @param  downPartnerBarcode  String value for downPartnerBarcode.
         * @return Builder
         */
        public Builder downPartnerBarcode(String downPartnerBarcode) {
            this.downPartnerBarcode = downPartnerBarcode;
            return this;
        }

        /**
         * Setter for downPartnerID.
         * @param  downPartnerID  String value for downPartnerID.
         * @return Builder
         */
        public Builder downPartnerID(String downPartnerID) {
            this.downPartnerID = downPartnerID;
            return this;
        }

        /**
         * Setter for downPartnerLocation.
         * @param  downPartnerLocation  String value for downPartnerLocation.
         * @return Builder
         */
        public Builder downPartnerLocation(String downPartnerLocation) {
            this.downPartnerLocation = downPartnerLocation;
            return this;
        }

        /**
         * Setter for groups.
         * @param  groups  List of Group value for groups.
         * @return Builder
         */
        public Builder groups(List<Group> groups) {
            this.groups = groups;
            return this;
        }

        /**
         * Setter for hazardousMaterial.
         * @param  hazardousMaterial  List of HazardousMaterial value for hazardousMaterial.
         * @return Builder
         */
        public Builder hazardousMaterial(List<HazardousMaterial> hazardousMaterial) {
            this.hazardousMaterial = hazardousMaterial;
            return this;
        }

        /**
         * Setter for productCodeCollect.
         * @param  productCodeCollect  String value for productCodeCollect.
         * @return Builder
         */
        public Builder productCodeCollect(String productCodeCollect) {
            this.productCodeCollect = productCodeCollect;
            return this;
        }

        /**
         * Setter for productOptions.
         * @param  productOptions  List of ProductOption value for productOptions.
         * @return Builder
         */
        public Builder productOptions(List<ProductOption> productOptions) {
            this.productOptions = productOptions;
            return this;
        }

        /**
         * Setter for receiverDateOfBirth.
         * @param  receiverDateOfBirth  String value for receiverDateOfBirth.
         * @return Builder
         */
        public Builder receiverDateOfBirth(String receiverDateOfBirth) {
            this.receiverDateOfBirth = receiverDateOfBirth;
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
         * Setter for referenceCollect.
         * @param  referenceCollect  String value for referenceCollect.
         * @return Builder
         */
        public Builder referenceCollect(String referenceCollect) {
            this.referenceCollect = referenceCollect;
            return this;
        }

        /**
         * Setter for remark.
         * @param  remark  String value for remark.
         * @return Builder
         */
        public Builder remark(String remark) {
            this.remark = remark;
            return this;
        }

        /**
         * Setter for returnBarcode.
         * @param  returnBarcode  String value for returnBarcode.
         * @return Builder
         */
        public Builder returnBarcode(String returnBarcode) {
            this.returnBarcode = returnBarcode;
            return this;
        }

        /**
         * Setter for returnReference.
         * @param  returnReference  String value for returnReference.
         * @return Builder
         */
        public Builder returnReference(String returnReference) {
            this.returnReference = returnReference;
            return this;
        }

        /**
         * Setter for timeslotID.
         * @param  timeslotID  String value for timeslotID.
         * @return Builder
         */
        public Builder timeslotID(String timeslotID) {
            this.timeslotID = timeslotID;
            return this;
        }

        /**
         * Setter for extraFields.
         * @param  extraFields  List of ExtraField value for extraFields.
         * @return Builder
         */
        public Builder extraFields(List<ExtraField> extraFields) {
            this.extraFields = extraFields;
            return this;
        }

        /**
         * Builds a new {@link LabellingCustomerShipmentLabellingAPI} object using the set fields.
         * @return {@link LabellingCustomerShipmentLabellingAPI}
         */
        public LabellingCustomerShipmentLabellingAPI build() {
            return new LabellingCustomerShipmentLabellingAPI(addresses, barcode, dimension,
                    productCodeDelivery, amounts, codingText, collectionTimeStampStart,
                    collectionTimeStampEnd, contacts, content, costCenter, customerOrderNumber,
                    customs, deliveryAddress, deliveryDate, downPartnerBarcode, downPartnerID,
                    downPartnerLocation, groups, hazardousMaterial, productCodeCollect,
                    productOptions, receiverDateOfBirth, reference, referenceCollect, remark,
                    returnBarcode, returnReference, timeslotID, extraFields);
        }
    }
}

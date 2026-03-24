
# Labelling Customer Labelling API

## Structure

`LabellingCustomerLabellingAPI`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Address` | [`CustomerAddress`](../../doc/models/customer-address.md) | Optional | - | CustomerAddress getAddress() | setAddress(CustomerAddress address) |
| `CollectionLocation` | `String` | Optional | Code of delivery location at PostNL Pakketten<br><br>**Constraints**: *Minimum Length*: `6`, *Maximum Length*: `6` | String getCollectionLocation() | setCollectionLocation(String collectionLocation) |
| `ContactPerson` | `String` | Optional | Name of customer contact person | String getContactPerson() | setContactPerson(String contactPerson) |
| `CustomerCode` | `String` | Required | Customer code as known at PostNL Pakketten<br><br>**Constraints**: *Minimum Length*: `1`, *Maximum Length*: `6` | String getCustomerCode() | setCustomerCode(String customerCode) |
| `CustomerNumber` | `String` | Required | Name of customer contact person<br><br>**Constraints**: *Minimum Length*: `1`, *Maximum Length*: `8` | String getCustomerNumber() | setCustomerNumber(String customerNumber) |
| `Email` | `String` | Optional | E-mail address of the customer<br><br>**Constraints**: *Minimum Length*: `0`, *Maximum Length*: `50` | String getEmail() | setEmail(String email) |
| `Name` | `String` | Optional | Customer name<br><br>**Constraints**: *Minimum Length*: `0`, *Maximum Length*: `35` | String getName() | setName(String name) |

## Example (as JSON)

```json
{
  "CollectionLocation": "123456",
  "ContactPerson": "Janssen",
  "CustomerCode": "DEVC",
  "CustomerNumber": "11223344",
  "Email": "email@company.com",
  "Name": "Janssen",
  "Address": {
    "AddressType": "AddressType6",
    "Area": "Area2",
    "Buildingname": "Buildingname6",
    "City": "City6",
    "CompanyName": "CompanyName8",
    "Countrycode": "Countrycode2",
    "Department": "Department2",
    "Doorcode": "Doorcode8"
  }
}
```



# Shippingstatus Response Updated Shipment

## Structure

`ShippingstatusResponseUpdatedShipment`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Barcode` | `String` | Optional | The barcode belonging to the status update | String getBarcode() | setBarcode(String barcode) |
| `CreationDate` | `String` | Optional | The date of the update | String getCreationDate() | setCreationDate(String creationDate) |
| `CustomerNumber` | `String` | Optional | The customer number | String getCustomerNumber() | setCustomerNumber(String customerNumber) |
| `CustomerCode` | `String` | Optional | The customer code | String getCustomerCode() | setCustomerCode(String customerCode) |
| `Status` | [`UpdatedShipmentStatus`](../../doc/models/updated-shipment-status.md) | Optional | The status update. See [Status codes](https://developer.postnl.nl/docs/#/http/reference-data/error-codes) for possible values. | UpdatedShipmentStatus getStatus() | setStatus(UpdatedShipmentStatus status) |

## Example (as JSON)

```json
{
  "Barcode": "3SDEVC5672025",
  "CreationDate": "11/07/2022 00:00:00",
  "CustomerNumber": "11223344",
  "CustomerCode": "DEVC",
  "Status": {
    "Timestamp": "Timestamp8",
    "StatusCode": "StatusCode8",
    "StatusDescription": "StatusDescription0",
    "PhaseCode": "PhaseCode2",
    "PhaseDescription": "PhaseDescription8"
  }
}
```


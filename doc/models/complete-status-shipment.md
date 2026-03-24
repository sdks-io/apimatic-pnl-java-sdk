
# Complete Status Shipment

## Structure

`CompleteStatusShipment`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `MainBarcode` | `String` | Optional | The main barcode of the shipment | String getMainBarcode() | setMainBarcode(String mainBarcode) |
| `Barcode` | `String` | Optional | The barcode of the shipment | String getBarcode() | setBarcode(String barcode) |
| `ShipmentAmount` | `String` | Optional | The amount of parcels in the multi-collo shipment | String getShipmentAmount() | setShipmentAmount(String shipmentAmount) |
| `ShipmentCounter` | `String` | Optional | The sequence of this parcel in the multi-collo shipment | String getShipmentCounter() | setShipmentCounter(String shipmentCounter) |
| `Customer` | [`ShippingstatusCustomer`](../../doc/models/shippingstatus-customer.md) | Optional | - | ShippingstatusCustomer getCustomer() | setCustomer(ShippingstatusCustomer customer) |
| `ProductCode` | `String` | Optional | The product code of the shipment | String getProductCode() | setProductCode(String productCode) |
| `ProductDescription` | `String` | Optional | The description of the product code | String getProductDescription() | setProductDescription(String productDescription) |
| `Reference` | `String` | Optional | The customer reference belonging to the shipment | String getReference() | setReference(String reference) |
| `DeliveryDate` | `String` | Optional | The expected delivery date of the shipment | String getDeliveryDate() | setDeliveryDate(String deliveryDate) |
| `Dimension` | [`ShippingstatusDimension`](../../doc/models/shippingstatus-dimension.md) | Optional | - | ShippingstatusDimension getDimension() | setDimension(ShippingstatusDimension dimension) |
| `Amount` | [`ShippingstatusAmount`](../../doc/models/shippingstatus-amount.md) | Optional | The amounts belonging to the shipment | ShippingstatusAmount getAmount() | setAmount(ShippingstatusAmount amount) |
| `Address` | [`List<ShippingstatusAddress>`](../../doc/models/shippingstatus-address.md) | Optional | A list of addresses belonging to the shipment | List<ShippingstatusAddress> getAddress() | setAddress(List<ShippingstatusAddress> address) |
| `Event` | [`List<Event>`](../../doc/models/event.md) | Optional | The events of the shipment. (see the [Event Codes](https://developer.postnl.nl/docs/#/http/reference-data/t-t-status-codes/event-codes) for possible values. | List<Event> getEvent() | setEvent(List<Event> event) |
| `Expectation` | [`Expectation`](../../doc/models/expectation.md) | Optional | The expected delivery timeframe | Expectation getExpectation() | setExpectation(Expectation expectation) |
| `ProductOptions` | [`List<ShippingstatusProductOptions>`](../../doc/models/shippingstatus-product-options.md) | Optional | A list of product options. | List<ShippingstatusProductOptions> getProductOptions() | setProductOptions(List<ShippingstatusProductOptions> productOptions) |
| `Status` | [`Status`](../../doc/models/status.md) | Optional | The current status of the shipment (see the [Status codes](https://developer.postnl.nl/docs/#/http/reference-data/t-t-status-codes/event-codes) for possible values. | Status getStatus() | setStatus(Status status) |
| `OldStatus` | [`List<OldStatus>`](../../doc/models/old-status.md) | Optional | A list of previous status codes (see the [Status codes](https://developer.postnl.nl/docs/#/http/reference-data/t-t-status-codes/event-codes) for possible values. | List<OldStatus> getOldStatus() | setOldStatus(List<OldStatus> oldStatus) |

## Example (as JSON)

```json
{
  "MainBarcode": "3SDEVC6659149",
  "Barcode": "3SDEVC6659149",
  "ShipmentAmount": "2",
  "ShipmentCounter": "1",
  "ProductCode": "003085",
  "ProductDescription": "Standaard Zending",
  "Reference": "REF-1234567",
  "DeliveryDate": "2016-04-20",
  "Customer": {
    "CustomerCode": "CustomerCode8",
    "CustomerNumber": "CustomerNumber0",
    "Name": "Name8"
  }
}
```


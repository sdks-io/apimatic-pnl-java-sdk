
# Complete Status

The current status and old statuses of the shipment

## Structure

`CompleteStatus`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Shipment` | [`CompleteStatusShipment`](../../doc/models/complete-status-shipment.md) | Optional | - | CompleteStatusShipment getShipment() | setShipment(CompleteStatusShipment shipment) |

## Example (as JSON)

```json
{
  "Shipment": {
    "MainBarcode": "MainBarcode4",
    "Barcode": "Barcode4",
    "ShipmentAmount": "ShipmentAmount0",
    "ShipmentCounter": "ShipmentCounter6",
    "Customer": {
      "CustomerCode": "CustomerCode8",
      "CustomerNumber": "CustomerNumber0",
      "Name": "Name8"
    }
  }
}
```


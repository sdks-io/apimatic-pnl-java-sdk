
# Shippingstatus Response

## Structure

`ShippingstatusResponse`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `CompleteStatus` | [`CompleteStatus`](../../doc/models/complete-status.md) | Optional | The current status and old statuses of the shipment | CompleteStatus getCompleteStatus() | setCompleteStatus(CompleteStatus completeStatus) |
| `CurrentStatus` | [`CurrentStatus`](../../doc/models/current-status.md) | Optional | The current status and old statuses of the shipment | CurrentStatus getCurrentStatus() | setCurrentStatus(CurrentStatus currentStatus) |
| `Warnings` | [`List<ShippingstatusWarning>`](../../doc/models/shippingstatus-warning.md) | Optional | Possible warnings (see [Error Codes](https://developer.postnl.nl/docs/#/http/reference-data/error-codes) for possible values) | List<ShippingstatusWarning> getWarnings() | setWarnings(List<ShippingstatusWarning> warnings) |

## Example (as JSON)

```json
{
  "CompleteStatus": {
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
  },
  "CurrentStatus": {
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
  },
  "Warnings": [
    {
      "Message": "Message0",
      "Code": "Code4"
    },
    {
      "Message": "Message0",
      "Code": "Code4"
    },
    {
      "Message": "Message0",
      "Code": "Code4"
    }
  ]
}
```


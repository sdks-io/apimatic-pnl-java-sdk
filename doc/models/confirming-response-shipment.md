
# Confirming Response Shipment

## Structure

`ConfirmingResponseShipment`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Errors` | [`List<ConfirmingError>`](../../doc/models/confirming-error.md) | Optional | Possible errors. See the [Error Codes](https://developer.postnl.nl/docs/#/http/reference-data/error-codes) for possible values | List<ConfirmingError> getErrors() | setErrors(List<ConfirmingError> errors) |
| `Warnings` | [`List<Warning>`](../../doc/models/warning.md) | Optional | Possible warnings. See the [Error Codes](https://developer.postnl.nl/docs/#/http/reference-data/error-codes) for possible values | List<Warning> getWarnings() | setWarnings(List<Warning> warnings) |
| `Barcode` | `String` | Optional | The barcode used | String getBarcode() | setBarcode(String barcode) |

## Example (as JSON)

```json
{
  "Barcode": "3SDEVC281677095",
  "Errors": [
    {
      "Code": "Code4",
      "Description": "Description2"
    },
    {
      "Code": "Code4",
      "Description": "Description2"
    }
  ],
  "Warnings": [
    {
      "Code": "Code4",
      "Description": "Description8"
    }
  ]
}
```



# Labelling Response Shipment

## Structure

`LabellingResponseShipment`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `ProductCodeDelivery` | `String` | Optional | The product code of the shipment | String getProductCodeDelivery() | setProductCodeDelivery(String productCodeDelivery) |
| `Labels` | [`List<LabellingLabel>`](../../doc/models/labelling-label.md) | Optional | All labels belonging to the selected product | List<LabellingLabel> getLabels() | setLabels(List<LabellingLabel> labels) |
| `Barcode` | `String` | Optional | The barcode used on the label | String getBarcode() | setBarcode(String barcode) |
| `Errors` | `List<Object>` | Optional | - | List<Object> getErrors() | setErrors(List<Object> errors) |
| `Warnings` | [`List<Warning>`](../../doc/models/warning.md) | Optional | Possible warnings. See the [Error Codes](https://developer.postnl.nl/docs/#/http/reference-data/error-codes) for possible values | List<Warning> getWarnings() | setWarnings(List<Warning> warnings) |

## Example (as JSON)

```json
{
  "ProductCodeDelivery": "3085",
  "Barcode": "3SDEVC281677095",
  "Labels": [
    {
      "Content": "Content4",
      "Labeltype": "Labeltype2",
      "OutputType": "OutputType4"
    }
  ],
  "Errors": [
    {
      "key1": "val1",
      "key2": "val2"
    },
    {
      "key1": "val1",
      "key2": "val2"
    },
    {
      "key1": "val1",
      "key2": "val2"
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



# Labelling Merged Label

## Structure

`LabellingMergedLabel`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Barcodes` | `List<String>` | Optional | - | List<String> getBarcodes() | setBarcodes(List<String> barcodes) |
| `Labels` | [`List<LabellingLabel>`](../../doc/models/labelling-label.md) | Optional | - | List<LabellingLabel> getLabels() | setLabels(List<LabellingLabel> labels) |

## Example (as JSON)

```json
{
  "Barcodes": [
    "Barcodes9",
    "Barcodes0",
    "Barcodes1"
  ],
  "Labels": [
    {
      "Content": "Content4",
      "Labeltype": "Labeltype2",
      "OutputType": "OutputType4"
    },
    {
      "Content": "Content4",
      "Labeltype": "Labeltype2",
      "OutputType": "OutputType4"
    },
    {
      "Content": "Content4",
      "Labeltype": "Labeltype2",
      "OutputType": "OutputType4"
    }
  ]
}
```


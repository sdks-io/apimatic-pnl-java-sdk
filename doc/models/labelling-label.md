
# Labelling Label

## Structure

`LabellingLabel`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Content` | `String` | Optional | Base64 encoded label content | String getContent() | setContent(String content) |
| `Labeltype` | `String` | Optional | Type of the label. See possible [Label types](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/label-types) | String getLabeltype() | setLabeltype(String labeltype) |
| `OutputType` | `String` | Optional | Content type of the label, e.g. zebra of pdf. | String getOutputType() | setOutputType(String outputType) |

## Example (as JSON)

```json
{
  "Content": "JVBERi0xLjMKJeLjz9MKNSAwIG9iago8PAovQ29udGVudHMg[TRUNCATED]",
  "Labeltype": "Label",
  "OutputType": "PDF"
}
```


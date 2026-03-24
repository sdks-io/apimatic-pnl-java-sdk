
# Labelling Error

## Structure

`LabellingError`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Error` | `String` | Optional | The error reason | String getError() | setError(String error) |
| `Code` | `String` | Optional | The error code | String getCode() | setCode(String code) |
| `Description` | `String` | Optional | The description of the error | String getDescription() | setDescription(String description) |

## Example (as JSON)

```json
{
  "Error": "Validation failed for shipment: 3SDEVC949511897",
  "Code": "1280202",
  "Description": "Incorrect address specified in address type Sender"
}
```


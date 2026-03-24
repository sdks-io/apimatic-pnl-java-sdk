
# Labelling Response Invalid Exception

## Structure

`LabellingResponseInvalidException`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Errors` | [`List<LabellingError>`](../../doc/models/labelling-error.md) | Optional | A list of errors returned from the webservice. See the [Error codes](https://developer.postnl.nl/docs/#/http/reference-data/error-codes) for possible values. | List<LabellingError> getErrors() | setErrors(List<LabellingError> errors) |

## Example (as JSON)

```json
{
  "Errors": [
    {
      "Error": "Error8",
      "Code": "Code4",
      "Description": "Description2"
    }
  ]
}
```


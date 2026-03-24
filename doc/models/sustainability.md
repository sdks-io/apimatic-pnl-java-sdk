
# Sustainability

Sustainability score; see [Sustainability codes](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/sustainability-codes) for possible values.

## Structure

`Sustainability`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Code` | [`CodeEnum`](../../doc/models/code-enum.md) | Optional | Sustainability score code | CodeEnum getCode() | setCode(CodeEnum code) |
| `Description` | `String` | Optional | Sustainability score code description | String getDescription() | setDescription(String description) |

## Example (as JSON)

```json
{
  "Code": "02",
  "Description": "Sustainable option"
}
```



# Postalcode Check Error

## Structure

`PostalcodeCheckError`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Status` | `String` | Optional | - | String getStatus() | setStatus(String status) |
| `Title` | `String` | Optional | - | String getTitle() | setTitle(String title) |
| `Detail` | `String` | Optional | - | String getDetail() | setDetail(String detail) |

## Example (as JSON)

```json
{
  "status": "400",
  "title": "Bad request",
  "detail": "Input field 'housenumber' must be a number"
}
```


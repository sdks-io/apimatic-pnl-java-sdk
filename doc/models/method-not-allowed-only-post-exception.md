
# Method Not Allowed Only Post Exception

## Structure

`MethodNotAllowedOnlyPostException`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Message` | `String` | Optional | - | String getMessageField() | setMessageField(String messageField) |
| `HttpStatusCode` | `Double` | Optional | - | Double getHttpStatusCode() | setHttpStatusCode(Double httpStatusCode) |

## Example (as JSON)

```json
{
  "message": "Only POST requests allowed",
  "http_status_code": 405.0
}
```



# Method Not Allowed Only Get Post Exception

## Structure

`MethodNotAllowedOnlyGetPostException`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Message` | `String` | Optional | - | String getMessageField() | setMessageField(String messageField) |
| `HttpStatusCode` | `Double` | Optional | - | Double getHttpStatusCode() | setHttpStatusCode(Double httpStatusCode) |

## Example (as JSON)

```json
{
  "message": "Only Get & POST requests allowed",
  "http_status_code": 405.0
}
```


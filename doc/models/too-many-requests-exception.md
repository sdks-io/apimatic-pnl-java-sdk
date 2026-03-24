
# Too Many Requests Exception

## Structure

`TooManyRequestsException`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Message` | `String` | Optional | - | String getMessageField() | setMessageField(String messageField) |
| `HttpStatusCode` | `Double` | Optional | - | Double getHttpStatusCode() | setHttpStatusCode(Double httpStatusCode) |

## Example (as JSON)

```json
{
  "message": "Too many requests. Rate limit exceeded!",
  "http_status_code": 429.0
}
```



# Unauthorized Exception

## Structure

`UnauthorizedException`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Message` | `String` | Optional | - | String getMessageField() | setMessageField(String messageField) |
| `HttpStatusCode` | `Double` | Optional | - | Double getHttpStatusCode() | setHttpStatusCode(Double httpStatusCode) |

## Example (as JSON)

```json
{
  "message": "Failed to resolve API Key variable 'request.header.apikey'",
  "http_status_code": 401.0
}
```


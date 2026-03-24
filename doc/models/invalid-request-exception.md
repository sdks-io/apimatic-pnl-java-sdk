
# Invalid Request Exception

## Structure

`InvalidRequestException`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Date` | `LocalDateTime` | Optional | - | LocalDateTime getDate() | setDate(LocalDateTime date) |
| `Error` | [`Error`](../../doc/models/error.md) | Optional | - | Error getError() | setError(Error error) |
| `RequestId` | `String` | Optional | - | String getRequestId() | setRequestId(String requestId) |

## Example (as JSON)

```json
{
  "RequestId": "09fd61fe-0099-4349-b71d-dce5c2472be9",
  "Date": "2016-03-13T12:52:32.123Z",
  "Error": {
    "ErrorCode": "ErrorCode6",
    "ErrorDescription": "ErrorDescription0"
  }
}
```


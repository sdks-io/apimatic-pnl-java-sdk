
# Updated Shipment Status

The status update. See [Status codes](https://developer.postnl.nl/docs/#/http/reference-data/error-codes) for possible values.

## Structure

`UpdatedShipmentStatus`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Timestamp` | `String` | Optional | The timestamp of the update | String getTimestamp() | setTimestamp(String timestamp) |
| `StatusCode` | `String` | Optional | The status code | String getStatusCode() | setStatusCode(String statusCode) |
| `StatusDescription` | `String` | Optional | The status description | String getStatusDescription() | setStatusDescription(String statusDescription) |
| `PhaseCode` | `String` | Optional | The phase code | String getPhaseCode() | setPhaseCode(String phaseCode) |
| `PhaseDescription` | `String` | Optional | The phase description | String getPhaseDescription() | setPhaseDescription(String phaseDescription) |

## Example (as JSON)

```json
{
  "Timestamp": "11/07/2022 12:36:41",
  "StatusCode": "1",
  "StatusDescription": "Zending voorgemeld",
  "PhaseCode": "1",
  "PhaseDescription": "Collectie"
}
```


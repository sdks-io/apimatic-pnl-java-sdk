
# Status

The current status of the shipment (see the [Status codes](https://developer.postnl.nl/docs/#/http/reference-data/t-t-status-codes/event-codes) for possible values.

## Structure

`Status`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `TimeStamp` | `String` | Optional | The status timestamp | String getTimeStamp() | setTimeStamp(String timeStamp) |
| `StatusCode` | `String` | Optional | The status code | String getStatusCode() | setStatusCode(String statusCode) |
| `StatusDescription` | `String` | Optional | The status description | String getStatusDescription() | setStatusDescription(String statusDescription) |
| `PhaseCode` | `String` | Optional | The phase code | String getPhaseCode() | setPhaseCode(String phaseCode) |
| `PhaseDescription` | `String` | Optional | The phase description | String getPhaseDescription() | setPhaseDescription(String phaseDescription) |

## Example (as JSON)

```json
{
  "TimeStamp": "07-11-2022 19:10:28",
  "StatusCode": "1",
  "StatusDescription": "Zending voorgemeld",
  "PhaseCode": "1",
  "PhaseDescription": "Collectie"
}
```


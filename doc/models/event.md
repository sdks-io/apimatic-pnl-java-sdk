
# Event

## Structure

`Event`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Code` | `String` | Optional | The event code | String getCode() | setCode(String code) |
| `Description` | `String` | Optional | The event description | String getDescription() | setDescription(String description) |
| `DestinationLocationCode` | `String` | Optional | Location code of the destination | String getDestinationLocationCode() | setDestinationLocationCode(String destinationLocationCode) |
| `LocationCode` | `String` | Optional | The current location code | String getLocationCode() | setLocationCode(String locationCode) |
| `RouteCode` | `String` | Optional | The route code | String getRouteCode() | setRouteCode(String routeCode) |
| `RouteNumber` | `String` | Optional | The route number | String getRouteNumber() | setRouteNumber(String routeNumber) |
| `TimeStamp` | `String` | Optional | Timestamp of the event | String getTimeStamp() | setTimeStamp(String timeStamp) |

## Example (as JSON)

```json
{
  "Code": "A01",
  "Description": "Pakket is nog niet door PostNL ontvangen of verwerkt",
  "DestinationLocationCode": "888888",
  "LocationCode": "156789",
  "RouteCode": "310",
  "RouteNumber": "310 Sittard Vrangendael",
  "TimeStamp": "07-11-2022 19:10:28"
}
```


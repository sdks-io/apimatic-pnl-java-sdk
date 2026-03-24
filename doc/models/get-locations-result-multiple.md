
# Get Locations Result Multiple

## Structure

`GetLocationsResultMultiple`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `ResponseLocation` | [`List<Location>`](../../doc/models/location.md) | Optional | - | List<Location> getResponseLocation() | setResponseLocation(List<Location> responseLocation) |

## Example (as JSON)

```json
{
  "ResponseLocation": [
    {
      "Address": {
        "City": "City6",
        "Countrycode": "Countrycode2",
        "HouseNr": 136,
        "HouseNrExt": "HouseNrExt4",
        "Remark": "Remark8"
      },
      "DeliveryOptions": {
        "string": [
          "string6",
          "string7"
        ]
      },
      "Distance": 244,
      "Latitude": 103.5,
      "LocationCode": 102
    }
  ]
}
```



# Location

## Structure

`Location`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Address` | [`LocationsAddress`](../../doc/models/locations-address.md) | Optional | - | LocationsAddress getAddress() | setAddress(LocationsAddress address) |
| `DeliveryOptions` | [`DeliveryOptions`](../../doc/models/delivery-options.md) | Optional | The options belonging to the pickup location. The delivery options RETA, UL, PU, DO, BW, RT and BWUL can be shown in the response. Please ignore these codes. These codes are internal PostNL codes. | DeliveryOptions getDeliveryOptions() | setDeliveryOptions(DeliveryOptions deliveryOptions) |
| `Distance` | `Integer` | Optional | The distance from the address/coordinates provided in the request to the pickup location returned. Distance in meters. | Integer getDistance() | setDistance(Integer distance) |
| `Latitude` | `Double` | Optional | The latitude of the pickup location | Double getLatitude() | setLatitude(Double latitude) |
| `LocationCode` | `Integer` | Optional | The pickup location identifier | Integer getLocationCode() | setLocationCode(Integer locationCode) |
| `Longitude` | `Double` | Optional | The longitude of the pickup location | Double getLongitude() | setLongitude(Double longitude) |
| `Name` | `String` | Optional | The name of the pickup location | String getName() | setName(String name) |
| `OpeningHours` | [`LocationsOpeningHours`](../../doc/models/locations-opening-hours.md) | Optional | The standard opening times of the pickup location | LocationsOpeningHours getOpeningHours() | setOpeningHours(LocationsOpeningHours openingHours) |
| `Sustainability` | [`Sustainability`](../../doc/models/sustainability.md) | Optional | Sustainability score; see [Sustainability codes](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/sustainability-codes) for possible values. | Sustainability getSustainability() | setSustainability(Sustainability sustainability) |
| `PartnerName` | `String` | Optional | The partner name belonging to the pickup location. Can be ignored, no longer used. | String getPartnerName() | setPartnerName(String partnerName) |
| `RetailNetworkID` | `String` | Optional | The retail network belonging to the pickup location. Can be ignored, no longer used | String getRetailNetworkID() | setRetailNetworkID(String retailNetworkID) |

## Example (as JSON)

```json
{
  "Distance": 102,
  "Latitude": 52.10223388,
  "LocationCode": 163043,
  "Longitude": 5.13634192,
  "Name": "Tonys Tabakszaak",
  "PartnerName": "PostNL",
  "RetailNetworkID": "PNPNL-01",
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
  }
}
```


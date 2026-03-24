
# Checkout Location

## Structure

`CheckoutLocation`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Address` | [`CheckoutPickupAddress`](../../doc/models/checkout-pickup-address.md) | Optional | The pickup location address | CheckoutPickupAddress getAddress() | setAddress(CheckoutPickupAddress address) |
| `PickupTime` | `String` | Optional | Time from when the parcel can be retrieved at the pickup location | String getPickupTime() | setPickupTime(String pickupTime) |
| `OpeningHours` | [`OpeningHours`](../../doc/models/opening-hours.md) | Optional | The standard opening hours of the pickup location | OpeningHours getOpeningHours() | setOpeningHours(OpeningHours openingHours) |
| `Distance` | `Integer` | Optional | The calculated distance (in meters) between the location specified and the address provided in the request | Integer getDistance() | setDistance(Integer distance) |
| `LocationCode` | `String` | Optional | The location identifier | String getLocationCode() | setLocationCode(String locationCode) |
| `PartnerID` | `String` | Optional | The partner identifier; not used anymore | String getPartnerID() | setPartnerID(String partnerID) |
| `Sustainability` | [`Sustainability`](../../doc/models/sustainability.md) | Optional | Sustainability score; see [Sustainability codes](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/sustainability-codes) for possible values. | Sustainability getSustainability() | setSustainability(Sustainability sustainability) |

## Example (as JSON)

```json
{
  "PickupTime": "15:00",
  "Distance": 234,
  "LocationCode": "8101163043",
  "PartnerID": "PNPNL-01",
  "Address": {
    "Street": "Street6",
    "Zipcode": "Zipcode8",
    "HouseNr": 136,
    "HouseNrExt": "HouseNrExt4",
    "Countrycode": "Countrycode2"
  },
  "OpeningHours": {
    "Monday": {
      "From": "From0",
      "To": "To0"
    },
    "Tuesday": {
      "From": "From2",
      "To": "To2"
    },
    "Wednesday": {
      "From": "From4",
      "To": "To4"
    },
    "Thursday": {
      "From": "From0",
      "To": "To0"
    },
    "Friday": {
      "From": "From6",
      "To": "To4"
    }
  }
}
```


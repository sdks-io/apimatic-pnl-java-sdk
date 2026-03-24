
# Postalcode Check Address

## Structure

`PostalcodeCheckAddress`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `City` | `String` | Optional | City of requested address | String getCity() | setCity(String city) |
| `PostalCode` | `String` | Optional | Postalcode of requested address | String getPostalCode() | setPostalCode(String postalCode) |
| `StreetName` | `String` | Optional | Street of requested address | String getStreetName() | setStreetName(String streetName) |
| `HouseNumber` | `Integer` | Optional | Housenumber of requested address | Integer getHouseNumber() | setHouseNumber(Integer houseNumber) |
| `HouseNumberAddition` | `String` | Optional | Housenumber addition | String getHouseNumberAddition() | setHouseNumberAddition(String houseNumberAddition) |
| `FormattedAddress` | `List<String>` | Optional | Full formatted address according to PostNL standard (returns each line as a separate string) | List<String> getFormattedAddress() | setFormattedAddress(List<String> formattedAddress) |

## Example (as JSON)

```json
{
  "city": "UTRECHT",
  "postalCode": "3571ZZ",
  "streetName": "Molengraaffplantsoen",
  "houseNumber": 74,
  "houseNumberAddition": "bis",
  "formattedAddress": [
    "Molengraaffplantsoen 74",
    "3571ZZ UTRECHT"
  ]
}
```



# Locations Address

## Structure

`LocationsAddress`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `City` | `String` | Optional | The city of the pickup location address | String getCity() | setCity(String city) |
| `Countrycode` | `String` | Optional | The country of the pickup location address | String getCountrycode() | setCountrycode(String countrycode) |
| `HouseNr` | `Integer` | Optional | The house number of the pickup location address | Integer getHouseNr() | setHouseNr(Integer houseNr) |
| `HouseNrExt` | `String` | Optional | The house number extension of the pickup location address | String getHouseNrExt() | setHouseNrExt(String houseNrExt) |
| `Remark` | `String` | Optional | Additional information about the pickup location | String getRemark() | setRemark(String remark) |
| `Street` | `String` | Optional | The street of the pickup location address | String getStreet() | setStreet(String street) |
| `Zipcode` | `String` | Optional | The zipcode of the pickup location address | String getZipcode() | setZipcode(String zipcode) |

## Example (as JSON)

```json
{
  "City": "Hoofddorp",
  "Countrycode": "NL",
  "HouseNr": 42,
  "HouseNrExt": "-60",
  "Remark": "Dit is een Pakketpunt. Pakketten die je op werkdagen vóór lichtingstijd afgeeft, bezorgen we binnen Nederland de volgende dag. Op zaterdag worden alléén pakketten die je afgeeft voor 15:00 uur maandag bezorgd.",
  "Street": "Siriusdreef",
  "Zipcode": "2132WT"
}
```



# Checkout Pickup Address

The pickup location address

## Structure

`CheckoutPickupAddress`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Street` | `String` | Optional | The pickup location street | String getStreet() | setStreet(String street) |
| `Zipcode` | `String` | Optional | The pickup location zipcode | String getZipcode() | setZipcode(String zipcode) |
| `HouseNr` | `Integer` | Optional | The pickup location housenumber | Integer getHouseNr() | setHouseNr(Integer houseNr) |
| `HouseNrExt` | `String` | Optional | The pickup location housenumber extension | String getHouseNrExt() | setHouseNrExt(String houseNrExt) |
| `Countrycode` | `String` | Optional | The pickup location country | String getCountrycode() | setCountrycode(String countrycode) |
| `CompanyName` | `String` | Optional | The pickup location company name | String getCompanyName() | setCompanyName(String companyName) |

## Example (as JSON)

```json
{
  "Street": "Siriusdreef",
  "Zipcode": "2132WT",
  "HouseNr": 42,
  "HouseNrExt": "-60",
  "Countrycode": "NL",
  "CompanyName": "Pickup company BV"
}
```


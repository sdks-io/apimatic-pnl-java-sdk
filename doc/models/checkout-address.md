
# Checkout Address

## Structure

`CheckoutAddress`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `AddressType` | [`AddressTypeEnum`](../../doc/models/address-type-enum.md) | Required | Address type. 01 is for the receiver address, 02 is for the sender address. | AddressTypeEnum getAddressType() | setAddressType(AddressTypeEnum addressType) |
| `Street` | `String` | Optional | Street name; for Belgian addresses, it is strongly recommended to fill in the  street value<br><br>**Constraints**: *Maximum Length*: `35` | String getStreet() | setStreet(String street) |
| `HouseNr` | `int` | Required | The house number of the delivery address | int getHouseNr() | setHouseNr(int houseNr) |
| `HouseNrExt` | `String` | Optional | House number extension<br><br>**Constraints**: *Maximum Length*: `7` | String getHouseNrExt() | setHouseNrExt(String houseNrExt) |
| `Zipcode` | `String` | Required | Zipcode of the address<br><br>**Constraints**: *Minimum Length*: `4`, *Maximum Length*: `6` | String getZipcode() | setZipcode(String zipcode) |
| `City` | `String` | Optional | City of the address<br><br>**Constraints**: *Maximum Length*: `35` | String getCity() | setCity(String city) |
| `Countrycode` | [`CountrycodeEnum`](../../doc/models/countrycode-enum.md) | Required | ISO2 country code. Limited to NL and BE. | CountrycodeEnum getCountrycode() | setCountrycode(CountrycodeEnum countrycode) |

## Example (as JSON)

```json
{
  "AddressType": "01",
  "Street": "Molengraaffplantsoen",
  "HouseNr": 74,
  "HouseNrExt": "bis",
  "Zipcode": "3571ZZ",
  "City": "Utrecht",
  "Countrycode": "NL"
}
```


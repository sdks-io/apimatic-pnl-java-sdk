
# Shippingstatus Address

## Structure

`ShippingstatusAddress`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `FirstName` | `String` | Optional | The first name | String getFirstName() | setFirstName(String firstName) |
| `LastName` | `String` | Optional | The last name | String getLastName() | setLastName(String lastName) |
| `CompanyName` | `String` | Optional | The company name | String getCompanyName() | setCompanyName(String companyName) |
| `DepartmentName` | `String` | Optional | The department name | String getDepartmentName() | setDepartmentName(String departmentName) |
| `CountryCode` | `String` | Optional | The ISO2 country code | String getCountryCode() | setCountryCode(String countryCode) |
| `Zipcode` | `String` | Optional | The zipcode | String getZipcode() | setZipcode(String zipcode) |
| `Region` | `String` | Optional | The region name | String getRegion() | setRegion(String region) |
| `District` | `String` | Optional | The district name | String getDistrict() | setDistrict(String district) |
| `City` | `String` | Optional | The city name | String getCity() | setCity(String city) |
| `Street` | `String` | Optional | The street name | String getStreet() | setStreet(String street) |
| `HouseNumber` | `String` | Optional | The house number | String getHouseNumber() | setHouseNumber(String houseNumber) |
| `HouseNumberSuffix` | `String` | Optional | The house number suffix | String getHouseNumberSuffix() | setHouseNumberSuffix(String houseNumberSuffix) |
| `Building` | `String` | Optional | The building name | String getBuilding() | setBuilding(String building) |
| `Floor` | `String` | Optional | The floor of the building | String getFloor() | setFloor(String floor) |
| `Remark` | `String` | Optional | An additional remark | String getRemark() | setRemark(String remark) |

## Example (as JSON)

```json
{
  "FirstName": "Peter",
  "LastName": "de Ruiter",
  "CompanyName": "PostNL",
  "DepartmentName": "IT",
  "CountryCode": "NL",
  "Zipcode": "2132WT",
  "Region": "Noord-Holland",
  "District": "Beukenhorst",
  "City": "Hoofddorp",
  "Street": "Siriusdreef",
  "HouseNumber": "42",
  "HouseNumberSuffix": "-60",
  "Building": "AA",
  "Floor": "4",
  "Remark": "No doorbell"
}
```


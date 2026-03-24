
# Address

## Structure

`Address`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `AddressType` | `String` | Required | Type of the address. This is a code. You can find the possible values at [Address types](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/address-types)<br><br>**Default**: `"01"`<br><br>**Constraints**: *Pattern*: `^\d{2}$` | String getAddressType() | setAddressType(String addressType) |
| `Area` | `String` | Optional | Area of the address<br><br>**Constraints**: *Minimum Length*: `0`, *Maximum Length*: `35` | String getArea() | setArea(String area) |
| `Buildingname` | `String` | Optional | Building name of the address<br><br>**Constraints**: *Minimum Length*: `0`, *Maximum Length*: `35` | String getBuildingname() | setBuildingname(String buildingname) |
| `City` | `String` | Optional | City of the address<br><br>**Constraints**: *Minimum Length*: `0`, *Maximum Length*: `35` | String getCity() | setCity(String city) |
| `CompanyName` | `String` | Optional | This field has a dependency with the field Name. One of both fields must be filled mandatory; using both fields is also allowed. Mandatory when AddressType is 09.<br><br>**Constraints**: *Minimum Length*: `0`, *Maximum Length*: `35` | String getCompanyName() | setCompanyName(String companyName) |
| `Countrycode` | `String` | Required | The ISO2 country codes<br><br>**Constraints**: *Pattern*: `^[A-Z]{2}$` | String getCountrycode() | setCountrycode(String countrycode) |
| `Department` | `String` | Optional | Send to specific department of a company<br><br>**Constraints**: *Minimum Length*: `0`, *Maximum Length*: `35` | String getDepartment() | setDepartment(String department) |
| `Doorcode` | `String` | Optional | Door code of address. Mandatory for some international shipments.<br><br>**Constraints**: *Minimum Length*: `0`, *Maximum Length*: `35` | String getDoorcode() | setDoorcode(String doorcode) |
| `FirstName` | `String` | Optional | Remark: please add FirstName and Name (lastname) of the receiver to improve the parcel tracking experience of your customer.<br><br>**Constraints**: *Minimum Length*: `0`, *Maximum Length*: `35` | String getFirstName() | setFirstName(String firstName) |
| `Floor` | `String` | Optional | Send to specific floor of a company<br><br>**Constraints**: *Minimum Length*: `0`, *Maximum Length*: `35` | String getFloor() | setFloor(String floor) |
| `HouseNr` | `String` | Optional | Mandatory for shipments to Benelux. Max. length is 5 characters (only for Benelux addresses). For Benelux addresses,this field should always be numeric.<br><br>**Constraints**: *Minimum Length*: `0`, *Maximum Length*: `35` | String getHouseNr() | setHouseNr(String houseNr) |
| `HouseNrExt` | `String` | Optional | House number extension<br><br>**Constraints**: *Minimum Length*: `0`, *Maximum Length*: `35` | String getHouseNrExt() | setHouseNrExt(String houseNrExt) |
| `Name` | `String` | Optional | Last name of person. This field has a dependency with the field CompanyName. One of both fields must be filled mandatory; using both fields is also allowed. Remark: please add FirstName and Name (lastname) of the receiver to improve the parcel tracking experience of your customer.<br><br>**Constraints**: *Minimum Length*: `0`, *Maximum Length*: `35` | String getName() | setName(String name) |
| `Region` | `String` | Optional | Region of the address. Mandatory for Non EU destinations where a region is applicable.<br><br>**Constraints**: *Minimum Length*: `0`, *Maximum Length*: `35` | String getRegion() | setRegion(String region) |
| `Street` | `String` | Optional | This field has a dependency with the field StreetHouseNrExt. One of both fields must be filled mandatory. Using both fields simultaneously is discouraged.<br><br>**Constraints**: *Minimum Length*: `0`, *Maximum Length*: `95` | String getStreet() | setStreet(String street) |
| `StreetHouseNrExt` | `String` | Optional | Combination of Street, HouseNr and HouseNrExt. Please see [Guidelines](https://developer.postnl.nl/docs/#/http/api-endpoints/send-track/confirming/guidelines) for the explanation. | String getStreetHouseNrExt() | setStreetHouseNrExt(String streetHouseNrExt) |
| `Zipcode` | `String` | Optional | Zipcode of the address. Mandatory for shipments to Benelux. Max length (NL) 6 characters,(BE;LU) 4 numeric characters<br><br>**Constraints**: *Minimum Length*: `0`, *Maximum Length*: `17` | String getZipcode() | setZipcode(String zipcode) |

## Example (as JSON)

```json
{
  "AddressType": "01",
  "Area": "Tuindorp-Oost",
  "Buildingname": "Gebouw 1",
  "City": "Utrecht",
  "CompanyName": "Janssen B.V.",
  "Countrycode": "NL",
  "Department": "Finance",
  "Doorcode": "3345",
  "FirstName": "Henk",
  "Floor": "2nd floor",
  "HouseNr": "74",
  "HouseNrExt": "A",
  "Name": "de Graaff",
  "Region": "Utrecht",
  "Street": "Molengraaffplantsoen",
  "Zipcode": "3571ZZ"
}
```



# Confirming Custom Content

## Structure

`ConfirmingCustomContent`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Description` | `String` | Required | Description of goods<br><br>**Constraints**: *Minimum Length*: `1`, *Maximum Length*: `35` | String getDescription() | setDescription(String description) |
| `Quantity` | `int` | Required | Fill in the total of the item(s)<br><br>**Constraints**: `>= 1` | int getQuantity() | setQuantity(int quantity) |
| `Weight` | `int` | Required | Net weight of goods in gram(gr) | int getWeight() | setWeight(int weight) |
| `Value` | `double` | Required | Commercial (customs) value of goods. Fill in the value of the item(s). | double getValue() | setValue(double value) |
| `HSTariffNr` | `String` | Optional | Specify every item with the standard HS commodity code (6-8-10 digits HS-code), [more information](https://tarief.douane.nl/ite-tariff-public/#/home). Note: punctuation marks and symbols are not allowed.<br><br>**Constraints**: *Minimum Length*: `6`, *Maximum Length*: `10` | String getHSTariffNr() | setHSTariffNr(String hSTariffNr) |
| `CountryOfOrigin` | `String` | Optional | Fill in the code of the country where the item was produced (ISO-code), [more information](https://www.iso.org/home.html)<br><br>**Constraints**: *Pattern*: `^[A-Z]{2}$` | String getCountryOfOrigin() | setCountryOfOrigin(String countryOfOrigin) |

## Example (as JSON)

```json
{
  "Description": "Powdered milk",
  "Quantity": 2,
  "Weight": 2600,
  "Value": 119.99,
  "HSTariffNr": "100878",
  "CountryOfOrigin": "NL"
}
```


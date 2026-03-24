
# Product Option

## Structure

`ProductOption`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Characteristic` | `String` | Required | The characteristic of the ProductOption. Mandatory for some products, please see the [Products page](https://developer.postnl.nl/docs/#/http/reference-data/product-codes-dutch-domestic)<br><br>**Default**: `"118"`<br><br>**Constraints**: *Pattern*: `^\d{3}$` | String getCharacteristic() | setCharacteristic(String characteristic) |
| `Option` | `String` | Required | The product option code for this ProductOption. Mandatory for some products, please see the [Products page](https://developer.postnl.nl/docs/#/http/reference-data/product-codes-dutch-domestic)<br><br>**Default**: `"006"`<br><br>**Constraints**: *Pattern*: `^\d{3}$` | String getOption() | setOption(String option) |

## Example (as JSON)

```json
{
  "Characteristic": "118",
  "Option": "006"
}
```


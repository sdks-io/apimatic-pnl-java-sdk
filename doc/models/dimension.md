
# Dimension

Note: Length, Width, Height values are about the order of the size and need to be filled in from the longest to the shortest value. For example: shipment's official height is 700mm, width 500mm, length 300mm. The longest side (highest value) of 700mm needs to be entered at Length. Width value becomes 500mm, Height value: 300mm (the lowest). Entering the dimensions in the wrong order may result in incorrect shipping labels and longer delivery times. The maximum dimensions can be found in your PostNL contract.

## Structure

`Dimension`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Height` | `Integer` | Optional | The shortest side of the shipment in millimeters (mm).<br><br>**Constraints**: `>= 1` | Integer getHeight() | setHeight(Integer height) |
| `Length` | `Integer` | Optional | The longest side of the shipment in millimeters (mm).<br><br>**Constraints**: `>= 1` | Integer getLength() | setLength(Integer length) |
| `Volume` | `Integer` | Optional | Volume of the shipment in centimeters (cm3). Mandatory for E@H-products.<br><br>**Constraints**: `>= 1` | Integer getVolume() | setVolume(Integer volume) |
| `Weight` | `int` | Required | Weight of the shipment in grams. Approximate weight suffices<br><br>**Constraints**: `>= 1` | int getWeight() | setWeight(int weight) |
| `Width` | `Integer` | Optional | The second longest side of the shipment in millimeters (mm).<br><br>**Constraints**: `>= 1` | Integer getWidth() | setWidth(Integer width) |

## Example (as JSON)

```json
{
  "Height": 300,
  "Length": 700,
  "Volume": 30000,
  "Weight": 4300,
  "Width": 500
}
```


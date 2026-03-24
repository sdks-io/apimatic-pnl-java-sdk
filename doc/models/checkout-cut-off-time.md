
# Checkout Cut Off Time

## Structure

`CheckoutCutOffTime`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Day` | [`CheckoutCutOffDayEnum`](../../doc/models/checkout-cut-off-day-enum.md) | Required | The day for which the cutoff time applies. 00 is your default cutoff that applies to all otherwise not specified days, 01 to 07 is Monday to Sunday. | CheckoutCutOffDayEnum getDay() | setDay(CheckoutCutOffDayEnum day) |
| `Available` | `Boolean` | Optional | Specifies whether you are available to process shipments during the selected day | Boolean getAvailable() | setAvailable(Boolean available) |
| `Type` | [`CheckoutCutOffTypeEnum`](../../doc/models/checkout-cut-off-type-enum.md) | Optional | Specifies the type belonging to the cutoff time. | CheckoutCutOffTypeEnum getType() | setType(CheckoutCutOffTypeEnum type) |
| `Time` | `String` | Optional | Specifies the cutoff time (mandatory when Available is true)<br><br>**Constraints**: *Pattern*: `^[0-2]\d:[0-5]\d:[0-5]\d$` | String getTime() | setTime(String time) |

## Example (as JSON)

```json
{
  "Day": "00",
  "Available": true,
  "Type": "Regular",
  "Time": "23:00:00"
}
```



# Checkout Warning

## Structure

`CheckoutWarning`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `DeliveryDate` | `String` | Optional | Deliverydate that triggered the warning | String getDeliveryDate() | setDeliveryDate(String deliveryDate) |
| `Code` | `String` | Optional | Warning code (for a possible list of warnings, see the generic error codes page) | String getCode() | setCode(String code) |
| `Description` | `String` | Optional | Warning description (for a possible list of warnings, see the generic error codes page) | String getDescription() | setDescription(String description) |
| `Options` | [`CheckoutWarningOptionEnum`](../../doc/models/checkout-warning-option-enum.md) | Optional | - | CheckoutWarningOptionEnum getOptions() | setOptions(CheckoutWarningOptionEnum options) |

## Example (as JSON)

```json
{
  "DeliveryDate": "07-07-2019",
  "Code": "5034",
  "Description": "No delivery option found on date",
  "Options": "Daytime"
}
```


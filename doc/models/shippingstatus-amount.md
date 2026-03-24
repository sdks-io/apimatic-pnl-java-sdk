
# Shippingstatus Amount

The amounts belonging to the shipment

## Structure

`ShippingstatusAmount`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `RemboursBedrag` | `String` | Optional | The cash-on-delivery (COD) amount | String getRemboursBedrag() | setRemboursBedrag(String remboursBedrag) |
| `VerzekerdBedrag` | `String` | Optional | The insurance amount of the shipment | String getVerzekerdBedrag() | setVerzekerdBedrag(String verzekerdBedrag) |

## Example (as JSON)

```json
{
  "RemboursBedrag": "EUR1079.00",
  "VerzekerdBedrag": "EUR500.00"
}
```


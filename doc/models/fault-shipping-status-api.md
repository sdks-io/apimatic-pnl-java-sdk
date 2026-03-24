
# Fault Shipping Status API

## Structure

`FaultShippingStatusAPI`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Faultstring` | `String` | Optional | - | String getFaultstring() | setFaultstring(String faultstring) |
| `Detail` | [`Detail`](../../doc/models/detail.md) | Optional | - | Detail getDetail() | setDetail(Detail detail) |

## Example (as JSON)

```json
{
  "faultstring": "no barcode supplied in path",
  "detail": {
    "errorcode": "errorcode6"
  }
}
```


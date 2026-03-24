
# Shippingstatus Response Signature

## Structure

`ShippingstatusResponseSignature`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Signature` | [`Signature`](../../doc/models/signature.md) | Optional | - | Signature getSignature() | setSignature(Signature signature) |
| `Warnings` | [`Warnings`](../../doc/models/warnings.md) | Optional | - | Warnings getWarnings() | setWarnings(Warnings warnings) |

## Example (as JSON)

```json
{
  "Signature": {
    "Barcode": "Barcode2",
    "SignatureDate": "SignatureDate0",
    "SignatureImage": "SignatureImage6"
  },
  "Warnings": {
    "Warning": {
      "Message": "Message0",
      "Code": "Code4"
    }
  }
}
```


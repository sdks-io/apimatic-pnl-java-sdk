
# Signature

## Structure

`Signature`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Barcode` | `String` | Optional | The barcode of the shipment for which the signature is returned | String getBarcode() | setBarcode(String barcode) |
| `SignatureDate` | `String` | Optional | The date of the signature | String getSignatureDate() | setSignatureDate(String signatureDate) |
| `SignatureImage` | `String` | Optional | The signature content; base64 encoded GIF format. | String getSignatureImage() | setSignatureImage(String signatureImage) |

## Example (as JSON)

```json
{
  "Barcode": "3SDEVC317858754",
  "SignatureDate": "11/07/2022 19:28:16",
  "SignatureImage": "iVBORw0KGgoAAAANSUhEUgAAAogAAAGTCAYAAACrs[TRUNCATED]"
}
```


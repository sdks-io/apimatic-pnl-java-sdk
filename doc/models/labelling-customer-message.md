
# Labelling Customer Message

## Structure

`LabellingCustomerMessage`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `MessageID` | `String` | Required | ID of the message<br><br>**Constraints**: *Minimum Length*: `1`, *Maximum Length*: `12` | String getMessageID() | setMessageID(String messageID) |
| `MessageTimeStamp` | `String` | Required | Date/time of sending the message. Format: dd-mm-yyyy hh:mm:ss<br><br>**Constraints**: *Pattern*: `^[0-3]\d-[01]\d-[12]\d{3}\s[0-2]\d:[0-5]\d:[0-5]\d$` | String getMessageTimeStamp() | setMessageTimeStamp(String messageTimeStamp) |
| `Printertype` | `String` | Required | Printer type that will be used to process the label, e.g. Zebra printer or PDF See [Printer types](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/printer-types) for the available printer types. | String getPrintertype() | setPrintertype(String printertype) |

## Example (as JSON)

```json
{
  "MessageID": "1",
  "MessageTimeStamp": "29-06-2016 12:00:00",
  "Printertype": "GraphicFile|PDF"
}
```



# Confirming Message

## Structure

`ConfirmingMessage`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `MessageID` | `String` | Required | ID of the message<br><br>**Constraints**: *Minimum Length*: `1`, *Maximum Length*: `12` | String getMessageID() | setMessageID(String messageID) |
| `MessageTimeStamp` | `String` | Required | Date/time of sending the message. Format: dd-mm-yyyy hh:mm:ss<br><br>**Constraints**: *Pattern*: `^[0-3]\d-[01]\d-[12]\d{3}\s[0-2]\d:[0-5]\d:[0-5]\d$` | String getMessageTimeStamp() | setMessageTimeStamp(String messageTimeStamp) |

## Example (as JSON)

```json
{
  "MessageID": "1",
  "MessageTimeStamp": "29-06-2016 12:00:00"
}
```



# Timeframe Timeframe

## Structure

`TimeframeTimeframe`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `From` | `String` | Optional | The start time of the expected delivery window | String getFrom() | setFrom(String from) |
| `Options` | [`Options`](../../doc/models/options.md) | Optional | The delivery option for which the timeframe is calculated. See [Delivery Options](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/delivery-options) for possible values. | Options getOptions() | setOptions(Options options) |
| `To` | `String` | Optional | The end time of the expected delivery window | String getTo() | setTo(String to) |
| `Sustainability` | [`Sustainability`](../../doc/models/sustainability.md) | Optional | Sustainability score; see [Sustainability codes](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/sustainability-codes) for possible values. | Sustainability getSustainability() | setSustainability(Sustainability sustainability) |

## Example (as JSON)

```json
{
  "From": "12:30:00",
  "To": "14:30:00",
  "Options": {
    "string": "Morning"
  },
  "Sustainability": {
    "Code": "02",
    "Description": "Description4"
  }
}
```


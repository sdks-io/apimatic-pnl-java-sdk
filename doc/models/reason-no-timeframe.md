
# Reason No Timeframe

## Structure

`ReasonNoTimeframe`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Code` | `String` | Optional | The reason code | String getCode() | setCode(String code) |
| `Date` | `String` | Optional | The date associated with the reason no timeframe was calculated | String getDate() | setDate(String date) |
| `Description` | `String` | Optional | The description associated with the reason no timeframe was calculated | String getDescription() | setDescription(String description) |
| `Options` | [`NoTimeframesOptions`](../../doc/models/no-timeframes-options.md) | Optional | The option for which no timeframe was calculated for a specific date | NoTimeframesOptions getOptions() | setOptions(NoTimeframesOptions options) |
| `Sustainability` | [`Sustainability`](../../doc/models/sustainability.md) | Optional | Sustainability score; see [Sustainability codes](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/sustainability-codes) for possible values. | Sustainability getSustainability() | setSustainability(Sustainability sustainability) |

## Example (as JSON)

```json
{
  "Code": "1",
  "Date": "02-07-2022",
  "Description": "Delivery date not allowed",
  "Options": {
    "string": "Morning"
  },
  "Sustainability": {
    "Code": "02",
    "Description": "Description4"
  }
}
```


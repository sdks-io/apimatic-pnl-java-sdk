
# Timeframe Response

## Structure

`TimeframeResponse`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Timeframes` | [`Timeframes`](../../doc/models/timeframes.md) | Optional | - | Timeframes getTimeframes() | setTimeframes(Timeframes timeframes) |
| `ReasonNoTimeframes` | [`ReasonNoTimeframes`](../../doc/models/reason-no-timeframes.md) | Optional | - | ReasonNoTimeframes getReasonNoTimeframes() | setReasonNoTimeframes(ReasonNoTimeframes reasonNoTimeframes) |

## Example (as JSON)

```json
{
  "Timeframes": {
    "Timeframe": [
      {
        "Date": "Date2",
        "Timeframes": {
          "TimeframeTimeframe": [
            {
              "From": "From8",
              "Options": {
                "string": "Morning"
              },
              "To": "To2",
              "Sustainability": {
                "Code": "02",
                "Description": "Description4"
              }
            },
            {
              "From": "From8",
              "Options": {
                "string": "Morning"
              },
              "To": "To2",
              "Sustainability": {
                "Code": "02",
                "Description": "Description4"
              }
            }
          ]
        }
      }
    ]
  },
  "ReasonNoTimeframes": {
    "ReasonNoTimeframe": [
      {
        "Code": "Code0",
        "Date": "Date8",
        "Description": "Description6",
        "Options": {
          "string": "Morning"
        },
        "Sustainability": {
          "Code": "02",
          "Description": "Description4"
        }
      }
    ]
  }
}
```


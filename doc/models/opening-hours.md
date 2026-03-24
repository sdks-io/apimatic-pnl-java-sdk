
# Opening Hours

The standard opening hours of the pickup location

## Structure

`OpeningHours`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Monday` | [`OpeningHoursPerDay`](../../doc/models/opening-hours-per-day.md) | Optional | - | OpeningHoursPerDay getMonday() | setMonday(OpeningHoursPerDay monday) |
| `Tuesday` | [`OpeningHoursPerDay`](../../doc/models/opening-hours-per-day.md) | Optional | - | OpeningHoursPerDay getTuesday() | setTuesday(OpeningHoursPerDay tuesday) |
| `Wednesday` | [`OpeningHoursPerDay`](../../doc/models/opening-hours-per-day.md) | Optional | - | OpeningHoursPerDay getWednesday() | setWednesday(OpeningHoursPerDay wednesday) |
| `Thursday` | [`OpeningHoursPerDay`](../../doc/models/opening-hours-per-day.md) | Optional | - | OpeningHoursPerDay getThursday() | setThursday(OpeningHoursPerDay thursday) |
| `Friday` | [`OpeningHoursPerDay`](../../doc/models/opening-hours-per-day.md) | Optional | - | OpeningHoursPerDay getFriday() | setFriday(OpeningHoursPerDay friday) |
| `Saturday` | [`OpeningHoursPerDay`](../../doc/models/opening-hours-per-day.md) | Optional | - | OpeningHoursPerDay getSaturday() | setSaturday(OpeningHoursPerDay saturday) |
| `Sunday` | [`OpeningHoursPerDay`](../../doc/models/opening-hours-per-day.md) | Optional | - | OpeningHoursPerDay getSunday() | setSunday(OpeningHoursPerDay sunday) |

## Example (as JSON)

```json
{
  "Monday": {
    "From": "From0",
    "To": "To0"
  },
  "Tuesday": {
    "From": "From2",
    "To": "To2"
  },
  "Wednesday": {
    "From": "From4",
    "To": "To4"
  },
  "Thursday": {
    "From": "From0",
    "To": "To0"
  },
  "Friday": {
    "From": "From6",
    "To": "To4"
  }
}
```


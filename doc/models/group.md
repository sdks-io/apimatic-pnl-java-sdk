
# Group

## Structure

`Group`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `GroupType` | `String` | Required | Group sort that determines the type of group that is indicated. This is a code. For possible values, please see [here](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/group-types)<br><br>**Constraints**: *Pattern*: `^\d{2}$` | String getGroupType() | setGroupType(String groupType) |
| `GroupSequence` | `Integer` | Optional | Sequence number of the collo within the complete shipment (e.g. collo 2 of 4) Mandatory for multicollo shipments | Integer getGroupSequence() | setGroupSequence(Integer groupSequence) |
| `GroupCount` | `Integer` | Optional | Total number of colli in the shipment (in case of multicolli shipments) Mandatory for multicollo shipments | Integer getGroupCount() | setGroupCount(Integer groupCount) |
| `MainBarcode` | `String` | Required | Main barcode for the shipment (in case of multicolli shipments) Mandatory for multicollo shipments<br><br>**Constraints**: *Minimum Length*: `11`, *Maximum Length*: `15` | String getMainBarcode() | setMainBarcode(String mainBarcode) |

## Example (as JSON)

```json
{
  "GroupType": "03",
  "GroupSequence": 1,
  "GroupCount": 2,
  "MainBarcode": "3SDEVC7239264"
}
```


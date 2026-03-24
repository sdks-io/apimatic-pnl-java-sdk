
# Hazardous Material

## Structure

`HazardousMaterial`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `ToxicSubstanceCode` | `String` | Required | Toxic substance code as stated in the ADR agreement | String getToxicSubstanceCode() | setToxicSubstanceCode(String toxicSubstanceCode) |
| `AdditionalToxicSubstanceCode` | `List<String>` | Optional | Array of additional toxic substance codes as stated in the ADR agreement | List<String> getAdditionalToxicSubstanceCode() | setAdditionalToxicSubstanceCode(List<String> additionalToxicSubstanceCode) |
| `ADRPoints` | `String` | Optional | The amount of ADR points | String getADRPoints() | setADRPoints(String aDRPoints) |
| `TunnelCode` | `String` | Optional | The code indicating for which category of tunnels passage is prohibited with these goods. | String getTunnelCode() | setTunnelCode(String tunnelCode) |
| `PackagingGroupCode` | `String` | Optional | Code identifying the category of the packaging material. | String getPackagingGroupCode() | setPackagingGroupCode(String packagingGroupCode) |
| `PackagingGroupDescription` | `String` | Optional | Description of the packaging material | String getPackagingGroupDescription() | setPackagingGroupDescription(String packagingGroupDescription) |
| `GrossWeight` | `String` | Optional | Gross weight of the goods in grams. | String getGrossWeight() | setGrossWeight(String grossWeight) |
| `UNDGNumber` | `String` | Optional | The UNDG number | String getUNDGNumber() | setUNDGNumber(String uNDGNumber) |
| `TransportCategoryCode` | `String` | Optional | The transport category code | String getTransportCategoryCode() | setTransportCategoryCode(String transportCategoryCode) |
| `ChemicalTechnicalDescription` | `String` | Optional | The chemical technical description of the goods. | String getChemicalTechnicalDescription() | setChemicalTechnicalDescription(String chemicalTechnicalDescription) |

## Example (as JSON)

```json
{
  "ToxicSubstanceCode": "8",
  "AdditionalToxicSubstanceCode": [
    "1-11",
    "28-4"
  ],
  "ADRPoints": "30",
  "TunnelCode": "(E)",
  "PackagingGroupCode": "III",
  "PackagingGroupDescription": "Jerrycan plastic",
  "GrossWeight": "30000",
  "UNDGNumber": "UN 1760",
  "TransportCategoryCode": "3",
  "ChemicalTechnicalDescription": "FOSFORZUUR"
}
```


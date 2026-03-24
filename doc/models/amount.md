
# Amount

## Structure

`Amount`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `AmountType` | `String` | Required | Amount type. Please see [Amount types](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/amount-types) for the available types.<br><br>**Constraints**: *Pattern*: `^\d{2}$` | String getAmountType() | setAmountType(String amountType) |
| `AccountName` | `String` | Optional | Name of bank account owner<br><br>**Constraints**: *Minimum Length*: `0`, *Maximum Length*: `35` | String getAccountName() | setAccountName(String accountName) |
| `BIC` | `String` | Optional | BIC number,optional for COD shipments (mandatory for bank account number other than originating in The Netherlands)<br><br>**Constraints**: *Minimum Length*: `8`, *Maximum Length*: `11` | String getBIC() | setBIC(String bIC) |
| `Currency` | `String` | Optional | Currency code. only EUR, GBP, USD and CNY are allowed.<br><br>**Constraints**: *Pattern*: `^[A-Z]{3}$` | String getCurrency() | setCurrency(String currency) |
| `IBAN` | `String` | Optional | IBAN bank account number,mandatory for COD shipments. Dutch IBAN numbers are 18 characters<br><br>**Constraints**: *Minimum Length*: `15`, *Maximum Length*: `31` | String getIBAN() | setIBAN(String iBAN) |
| `Reference` | `String` | Optional | Personal payment reference<br><br>**Constraints**: *Minimum Length*: `0`, *Maximum Length*: `35` | String getReference() | setReference(String reference) |
| `TransactionNumber` | `String` | Optional | Transaction number<br><br>**Constraints**: *Minimum Length*: `0`, *Maximum Length*: `35` | String getTransactionNumber() | setTransactionNumber(String transactionNumber) |
| `Value` | `double` | Required | Money value in EUR (unless value Currency is specified for another currency). Value format (N6.2): #####0.00 (2 digits behind decimal dot). Mandatory for COD, Insured products (with the exception of certain productcodes with a standard insured amount).<br><br>**Constraints**: `>= 0` | double getValue() | setValue(double value) |

## Example (as JSON)

```json
{
  "AmountType": "01",
  "AccountName": "C. de Ruiter",
  "BIC": "RABONL2UXXX",
  "Currency": "EUR",
  "IBAN": "NL00RABO0123456789",
  "Reference": "1234-5678",
  "TransactionNumber": "1234",
  "Value": 20.35
}
```


# Barcode

```java
BarcodeController barcodeController = client.getBarcodeController();
```

## Class Name

`BarcodeController`


# Generate Barcode

Request example:

```
curl -X GET "https://api-sandbox.postnl.nl/shipment/v1_1/barcode?CustomerCode=DEVC&amp;CustomerNumber=11223344&amp;Type=3S&amp;Serie=000000000-999999999&amp" \
 -H "Accept: application/json" \
 -H "apikey: APIKEY-HERE" 
```

```java
CompletableFuture<ApiResponse<BarcodeResponse>> generateBarcodeAsync(
    final String customerCode,
    final String customerNumber,
    final TypeEnum type,
    final String serie,
    final String range)
```

## Parameters

| Parameter | Type | Tags | Description |
|  --- | --- | --- | --- |
| `customerCode` | `String` | Query, Required | The customer code for which you want a barcode to be generated |
| `customerNumber` | `String` | Query, Required | The customer code for which you want a barcode to be generated |
| `type` | [`TypeEnum`](../../doc/models/type-enum.md) | Query, Required | The barcode type that you want to be generated |
| `serie` | `String` | Query, Optional | Barcode serie in the format '###000000-###000000', for example 100000-20000. The range must consist of a minimal difference of 100.000. It is allowed to add extra leading zeros at the beginning of the serie. See [Guidelines](https://developer.postnl.nl/docs/#/http/api-endpoints/send-track/barcode/guidelines) for more information.<br><br>**Constraints**: *Minimum Length*: `6`, *Maximum Length*: `9` |
| `range` | `String` | Query, Optional | Only used for International Mail and Packet products (PEPS) shipments (with type LA, RI, UE). Identifying the issuing postal administration's country (NL in this case). |

## Response Type

This method returns an [`ApiResponse`](../../doc/api-response.md) instance. The `getResult()` getter of this instance returns the response data which is of type [`BarcodeResponse`](../../doc/models/barcode-response.md).

## Example Usage

```java
String customerCode = "DEVC";
String customerNumber = "11223344";
TypeEnum type = TypeEnum.ENUM_3S;
String serie = "100000000";

barcodeController.generateBarcodeAsync(customerCode, customerNumber, type, serie, null).thenAccept(result -> {
    // TODO success callback handler
    System.out.println(result);
}).exceptionally(exception -> {
    Throwable cause = exception.getCause();

    if (cause instanceof BarcodeResponseInvalidException) {
        BarcodeResponseInvalidException barcodeResponseInvalidException = (BarcodeResponseInvalidException) cause;
        barcodeResponseInvalidException.printStackTrace();
    } else if (cause instanceof UnauthorizedException) {
        UnauthorizedException unauthorizedException = (UnauthorizedException) cause;
        unauthorizedException.printStackTrace();
    } else if (cause instanceof MethodNotAllowedOnlyGetPostException) {
        MethodNotAllowedOnlyGetPostException methodNotAllowedOnlyGetPostException = (MethodNotAllowedOnlyGetPostException) cause;
        methodNotAllowedOnlyGetPostException.printStackTrace();
    } else if (cause instanceof TooManyRequestsException) {
        TooManyRequestsException tooManyRequestsException = (TooManyRequestsException) cause;
        tooManyRequestsException.printStackTrace();
    } else if (cause instanceof InternalServerErrorException) {
        InternalServerErrorException internalServerErrorException = (InternalServerErrorException) cause;
        internalServerErrorException.printStackTrace();
    } else {
        // fallback for unexpected errors
        exception.printStackTrace();
    }

    return null;
});
```

## Example Response *(as JSON)*

```json
{
  "Barcode": "3SDEVC903942795"
}
```

## Errors

| HTTP Status Code | Error Description | Exception Class |
|  --- | --- | --- |
| 400 | Invalid request | [`BarcodeResponseInvalidException`](../../doc/models/barcode-response-invalid-exception.md) |
| 401 | Invalid apikey | [`UnauthorizedException`](../../doc/models/unauthorized-exception.md) |
| 405 | Method not allowed | [`MethodNotAllowedOnlyGetPostException`](../../doc/models/method-not-allowed-only-get-post-exception.md) |
| 429 | Too many requests | [`TooManyRequestsException`](../../doc/models/too-many-requests-exception.md) |
| 500 | Internal server error | [`InternalServerErrorException`](../../doc/models/internal-server-error-exception.md) |


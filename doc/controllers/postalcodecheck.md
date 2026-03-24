# Postalcodecheck

```java
PostalcodecheckController postalcodecheckController = client.getPostalcodecheckController();
```

## Class Name

`PostalcodecheckController`


# Checkout Postalcode Check

Please note that this API is not available on the sandbox environment.

Request example:

```
curl -X GET "https://api.postnl.nl/shipment/checkout/v1/postalcodecheck?postalcode=3571ZZ&amp;housenumber=74&amp;housenumberaddition=bis" \
 -H "Accept: application/json" \
 -H "apikey: APIKEY-HERE" 
```

```java
CompletableFuture<ApiResponse<List<PostalcodeCheckAddress>>> checkoutPostalcodeCheckAsync(
    final String postalcode,
    final String housenumber,
    final String housenumberaddition)
```

## Parameters

| Parameter | Type | Tags | Description |
|  --- | --- | --- | --- |
| `postalcode` | `String` | Query, Required | **Constraints**: *Minimum Length*: `6`, *Maximum Length*: `6` |
| `housenumber` | `String` | Query, Required | **Constraints**: *Minimum Length*: `1`, *Maximum Length*: `5` |
| `housenumberaddition` | `String` | Query, Optional | **Constraints**: *Maximum Length*: `6` |

## Response Type

This method returns an [`ApiResponse`](../../doc/api-response.md) instance. The `getResult()` getter of this instance returns the response data which is of type [`List<PostalcodeCheckAddress>`](../../doc/models/postalcode-check-address.md).

## Example Usage

```java
String postalcode = "3571ZZ";
String housenumber = "74";
String housenumberaddition = "bis";

postalcodecheckController.checkoutPostalcodeCheckAsync(postalcode, housenumber, housenumberaddition).thenAccept(result -> {
    // TODO success callback handler
    System.out.println(result);
}).exceptionally(exception -> {
    Throwable cause = exception.getCause();

    if (cause instanceof PostalcodeCheckResponseInvalidException) {
        PostalcodeCheckResponseInvalidException postalcodeCheckResponseInvalidException = (PostalcodeCheckResponseInvalidException) cause;
        postalcodeCheckResponseInvalidException.printStackTrace();
    } else if (cause instanceof UnauthorizedException) {
        UnauthorizedException unauthorizedException = (UnauthorizedException) cause;
        unauthorizedException.printStackTrace();
    } else if (cause instanceof MethodNotAllowedOnlyGetException) {
        MethodNotAllowedOnlyGetException methodNotAllowedOnlyGetException = (MethodNotAllowedOnlyGetException) cause;
        methodNotAllowedOnlyGetException.printStackTrace();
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
[
  {
    "city": "UTRECHT",
    "postalCode": "3571ZZ",
    "streetName": "Molengraaffplantsoen",
    "houseNumber": 74,
    "houseNumberAddition": "bis",
    "formattedAddress": [
      "Molengraaffplantsoen 74 bis",
      "3571ZZ UTRECHT"
    ]
  }
]
```

## Errors

| HTTP Status Code | Error Description | Exception Class |
|  --- | --- | --- |
| 400 | Bad request | [`PostalcodeCheckResponseInvalidException`](../../doc/models/postalcode-check-response-invalid-exception.md) |
| 401 | Invalid apikey | [`UnauthorizedException`](../../doc/models/unauthorized-exception.md) |
| 405 | Method not allowed | [`MethodNotAllowedOnlyGetException`](../../doc/models/method-not-allowed-only-get-exception.md) |
| 429 | Too many requests | [`TooManyRequestsException`](../../doc/models/too-many-requests-exception.md) |
| 500 | Internal server error | [`InternalServerErrorException`](../../doc/models/internal-server-error-exception.md) |


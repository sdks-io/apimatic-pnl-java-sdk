# Confirming

```java
ConfirmingController confirmingController = client.getConfirmingController();
```

## Class Name

`ConfirmingController`


# Confirm Shipment

```java
CompletableFuture<ApiResponse<ConfirmingResponse>> confirmShipmentAsync(
    final ConfirmingRequest body)
```

## Parameters

| Parameter | Type | Tags | Description |
|  --- | --- | --- | --- |
| `body` | [`ConfirmingRequest`](../../doc/models/confirming-request.md) | Body, Required | - |

## Response Type

This method returns an [`ApiResponse`](../../doc/api-response.md) instance. The `getResult()` getter of this instance returns the response data which is of type [`ConfirmingResponse`](../../doc/models/confirming-response.md).

## Example Usage

```java
ConfirmingRequest body = new ConfirmingRequest.Builder(
    new Customer.Builder(
        "DEVC",
        "11223344"
    )
    .address(new CustomerAddress.Builder(
            "02",
            "Den Haag",
            "NL"
        )
        .companyName("PostNL")
        .houseNr("3")
        .street("Waldorpstraat")
        .zipcode("2521CA")
        .build())
    .collectionLocation("123456")
    .contactPerson("Janssen")
    .email("email@company.com")
    .name("Janssen")
    .build(),
    new ConfirmingMessage.Builder(
        "1",
        "08-09-2022 12:00:00"
    )
    .build(),
    Arrays.asList(
        new ConfirmingShipment.Builder(
            Arrays.asList(
                new Address.Builder(
                    "01",
                    "NL"
                )
                .city("Utrecht")
                .firstName("Peter")
                .houseNr("9")
                .houseNrExt("a bis")
                .name("de Ruiter")
                .street("Bilderdijkstraat")
                .zipcode("3532VA")
                .build()
            ),
            "3SDEVC748859096",
            new Dimension.Builder(
                2000
            )
            .build(),
            "3085"
        )
        .contacts(Arrays.asList(
                new Contact.Builder(
                    "01"
                )
                .email("receiver@email.com")
                .sMSNr("+31612345678")
                .telNr("+31301234567")
                .build()
            ))
        .build()
    )
)
.build();

confirmingController.confirmShipmentAsync(body).thenAccept(result -> {
    // TODO success callback handler
    System.out.println(result);
}).exceptionally(exception -> {
    Throwable cause = exception.getCause();

    if (cause instanceof ConfirmingResponseErrorException) {
        ConfirmingResponseErrorException confirmingResponseErrorException = (ConfirmingResponseErrorException) cause;
        confirmingResponseErrorException.printStackTrace();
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
  "ResponseShipments": [
    {
      "Errors": [],
      "Warnings": [
        {
          "Code": "1280103",
          "Description": "Address is unknown"
        }
      ],
      "Barcode": "3SDEVC281677095"
    }
  ]
}
```

## Errors

| HTTP Status Code | Error Description | Exception Class |
|  --- | --- | --- |
| 400 | Error payload | [`ConfirmingResponseErrorException`](../../doc/models/confirming-response-error-exception.md) |
| 401 | Invalid apikey | [`UnauthorizedException`](../../doc/models/unauthorized-exception.md) |
| 405 | Method not allowed | [`MethodNotAllowedOnlyGetPostException`](../../doc/models/method-not-allowed-only-get-post-exception.md) |
| 429 | Too many requests | [`TooManyRequestsException`](../../doc/models/too-many-requests-exception.md) |
| 500 | Internal server error | [`InternalServerErrorException`](../../doc/models/internal-server-error-exception.md) |


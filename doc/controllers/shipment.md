# Shipment

```java
ShipmentController shipmentController = client.getShipmentController();
```

## Class Name

`ShipmentController`


# Generate Shipment Label

```java
CompletableFuture<ApiResponse<LabellingResponse>> generateShipmentLabelAsync(
    final LabellingRequest body,
    final Boolean confirm)
```

## Parameters

| Parameter | Type | Tags | Description |
|  --- | --- | --- | --- |
| `body` | [`LabellingRequest`](../../doc/models/labelling-request.md) | Body, Required | - |
| `confirm` | `Boolean` | Query, Optional | With the Confirm boolean in the request, you can determine if you want to confirm the shipment in the same call or not. If the Boolean variable is true the shipment will be preannounced. If this is set to false, then an additional Confirming API request needs to be made.<br><br>**Default**: `true` |

## Response Type

This method returns an [`ApiResponse`](../../doc/api-response.md) instance. The `getResult()` getter of this instance returns the response data which is of type [`LabellingResponse`](../../doc/models/labelling-response.md).

## Example Usage

```java
LabellingRequest body = new LabellingRequest.Builder(
    new LabellingCustomer.Builder(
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
    new LabellingCustomerMessage.Builder(
        "1",
        "08-09-2022 12:00:00",
        "GraphicFile|PDF"
    )
    .build(),
    Arrays.asList(
        new LabellingCustomerShipment.Builder(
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


shipmentController.generateShipmentLabelAsync(body, null).thenAccept(result -> {
    // TODO success callback handler
    System.out.println(result);
}).exceptionally(exception -> {
    Throwable cause = exception.getCause();

    if (cause instanceof LabellingResponseInvalidException) {
        LabellingResponseInvalidException labellingResponseInvalidException = (LabellingResponseInvalidException) cause;
        labellingResponseInvalidException.printStackTrace();
    } else if (cause instanceof UnauthorizedException) {
        UnauthorizedException unauthorizedException = (UnauthorizedException) cause;
        unauthorizedException.printStackTrace();
    } else if (cause instanceof MethodNotAllowedOnlyPostException) {
        MethodNotAllowedOnlyPostException methodNotAllowedOnlyPostException = (MethodNotAllowedOnlyPostException) cause;
        methodNotAllowedOnlyPostException.printStackTrace();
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
  "MergedLabels": [],
  "ResponseShipments": [
    {
      "Barcode": "3SDEVC272730803",
      "Errors": [],
      "Warnings": [],
      "Labels": [
        {
          "Content": "JVBERi0xLjMKJeLjz9MKNSAwIG9iago8PAovQ29udGVudHMg[TRUNCATED]",
          "Labeltype": "Label",
          "OutputType": "PDF"
        }
      ],
      "ProductCodeDelivery": "3085"
    }
  ]
}
```

## Errors

| HTTP Status Code | Error Description | Exception Class |
|  --- | --- | --- |
| 400 | Error payload | [`LabellingResponseInvalidException`](../../doc/models/labelling-response-invalid-exception.md) |
| 401 | Invalid apikey | [`UnauthorizedException`](../../doc/models/unauthorized-exception.md) |
| 405 | Method not allowed | [`MethodNotAllowedOnlyPostException`](../../doc/models/method-not-allowed-only-post-exception.md) |
| 429 | Too many requests | [`TooManyRequestsException`](../../doc/models/too-many-requests-exception.md) |
| 500 | Internal server error | [`InternalServerErrorException`](../../doc/models/internal-server-error-exception.md) |


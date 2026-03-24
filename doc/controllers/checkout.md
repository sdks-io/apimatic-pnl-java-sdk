# Checkout

```java
CheckoutController checkoutController = client.getCheckoutController();
```

## Class Name

`CheckoutController`


# Checkout

```java
CompletableFuture<ApiResponse<CheckoutResponse>> checkoutAsync(
    final CheckoutRequest body)
```

## Parameters

| Parameter | Type | Tags | Description |
|  --- | --- | --- | --- |
| `body` | [`CheckoutRequest`](../../doc/models/checkout-request.md) | Body, Required | - |

## Response Type

This method returns an [`ApiResponse`](../../doc/api-response.md) instance. The `getResult()` getter of this instance returns the response data which is of type [`CheckoutResponse`](../../doc/models/checkout-response.md).

## Example Usage

```java
CheckoutRequest body = new CheckoutRequest.Builder(
    "24-02-2021 12:00:00",
    Arrays.asList(
        new CheckoutCutOffTime.Builder(
            CheckoutCutOffDayEnum.ENUM_00
        )
        .available(true)
        .type(CheckoutCutOffTypeEnum.REGULAR)
        .time("20:00:00")
        .build(),
        new CheckoutCutOffTime.Builder(
            CheckoutCutOffDayEnum.ENUM_00
        )
        .available(true)
        .type(CheckoutCutOffTypeEnum.TODAY)
        .time("12:00:00")
        .build()
    ),
    Arrays.asList(
        CheckoutOptionEnum.DAYTIME,
        CheckoutOptionEnum.EVENING,
        CheckoutOptionEnum.TODAY,
        CheckoutOptionEnum.SUNDAY,
        CheckoutOptionEnum.PICKUP
    ),
    2,
    3,
    Arrays.asList(
        new CheckoutAddress.Builder(
            AddressTypeEnum.ENUM_01,
            74,
            "3571ZZ",
            CountrycodeEnum.NL
        )
        .street("Molengraaffplantsoen")
        .city("Utrecht")
        .build()
    )
)
.shippingDuration(1)
.holidaySorting(true)
.build();

checkoutController.checkoutAsync(body).thenAccept(result -> {
    // TODO success callback handler
    System.out.println(result);
}).exceptionally(exception -> {
    Throwable cause = exception.getCause();

    if (cause instanceof InvalidRequestException) {
        InvalidRequestException invalidRequestException = (InvalidRequestException) cause;
        invalidRequestException.printStackTrace();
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
  "DeliveryOptions": [
    {
      "DeliveryDate": "09-07-2019",
      "Timeframe": [
        {
          "From": "18:00:00",
          "To": "22:30:00",
          "Options": [
            "Daytime"
          ],
          "ShippingDate": "08-07-2019",
          "Sustainability": {
            "Code": "02",
            "Description": "Sustainable option"
          }
        }
      ]
    }
  ],
  "PickupOptions": [
    {
      "PickupDate": "09-07-2019",
      "ShippingDate": "08-07-2019",
      "Option": "Pickup",
      "Locations": [
        {
          "Address": {
            "Street": "Siriusdreef",
            "Zipcode": "2132WT",
            "HouseNr": 42,
            "HouseNrExt": "-60",
            "Countrycode": "NL",
            "CompanyName": "Pickup company BV"
          },
          "PickupTime": "15:00",
          "OpeningHours": {
            "Monday": {
              "From": "08:30:00",
              "To": "22:30:00"
            },
            "Tuesday": {
              "From": "08:30:00",
              "To": "22:30:00"
            },
            "Wednesday": {
              "From": "08:30:00",
              "To": "22:30:00"
            },
            "Thursday": {
              "From": "08:30:00",
              "To": "22:30:00"
            },
            "Friday": {
              "From": "08:30:00",
              "To": "22:30:00"
            },
            "Saturday": {
              "From": "08:30:00",
              "To": "22:30:00"
            },
            "Sunday": {
              "From": "08:30:00",
              "To": "22:30:00"
            }
          },
          "Distance": 234,
          "LocationCode": "8101163043",
          "PartnerID": "PNPNL-01",
          "Sustainability": {
            "Code": "02",
            "Description": "Sustainable option"
          }
        }
      ]
    }
  ],
  "Warnings": [
    {
      "DeliveryDate": "07-07-2019",
      "Code": "5034",
      "Description": "No delivery option found on date",
      "Options": "Daytime"
    }
  ]
}
```

## Errors

| HTTP Status Code | Error Description | Exception Class |
|  --- | --- | --- |
| 400 | Invalid request | [`InvalidRequestException`](../../doc/models/invalid-request-exception.md) |
| 401 | Invalid apikey | [`UnauthorizedException`](../../doc/models/unauthorized-exception.md) |
| 405 | Method not allowed | [`MethodNotAllowedOnlyPostException`](../../doc/models/method-not-allowed-only-post-exception.md) |
| 429 | Too many requests | [`TooManyRequestsException`](../../doc/models/too-many-requests-exception.md) |
| 500 | Internal server error | [`InternalServerErrorException`](../../doc/models/internal-server-error-exception.md) |


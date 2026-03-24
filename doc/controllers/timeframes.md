# Timeframes

```java
TimeframesController timeframesController = client.getTimeframesController();
```

## Class Name

`TimeframesController`


# Retrieve Delivery Timeframes

Request example:

```
curl -X GET "https://api-sandbox.postnl.nl/shipment/v2_1/calculate/timeframes?AllowSundaySorting=false&StartDate=30-06-2022&EndDate=02-07-2022&CountryCode=NL&PostalCode=2132WT&HouseNumber=42&HouseNrExt=A&City=Hoofddorp&Street=Siriusdreef&Options=Daytime%2CEvening" \
 -H "Accept: application/json" \
 -H "apikey: APIKEY-HERE" \
```

```java
CompletableFuture<ApiResponse<TimeframeResponse>> retrieveDeliveryTimeframesAsync(
    final boolean allowSundaySorting,
    final String startDate,
    final String endDate,
    final CountrycodeEnum countryCode,
    final String postalCode,
    final int houseNumber,
    final List<TimeframeOptionsEnum> options,
    final String houseNrExt,
    final String city,
    final String street)
```

## Parameters

| Parameter | Type | Tags | Description |
|  --- | --- | --- | --- |
| `allowSundaySorting` | `boolean` | Query, Required | Whether or not the requesting party allows for Sunday sorting (which leads to delivery on Monday). |
| `startDate` | `String` | Query, Required | Date of the beginning of the timeframe. Format: dd-MM-yyyy<br><br>**Constraints**: *Pattern*: `^([0-3]\d-[0-1]\d-[1-2]\d{3})$` |
| `endDate` | `String` | Query, Required | Date of the enddate of the timeframe. Format:dd-MM-yyyy. Enddate may not be before StartDate.<br><br>**Constraints**: *Pattern*: `^([0-3]\d-[0-1]\d-[1-2]\d{3})$` |
| `countryCode` | [`CountrycodeEnum`](../../doc/models/countrycode-enum.md) | Query, Required | The ISO2 country code of the delivery address |
| `postalCode` | `String` | Query, Required | Zipcode of the delivery address<br><br>**Constraints**: *Pattern*: `^[0-9]{4}([A-Z]{2})?$` |
| `houseNumber` | `int` | Query, Required | The house number of the delivery address |
| `options` | [`List<TimeframeOptionsEnum>`](../../doc/models/timeframe-options-enum.md) | Query, Required | The delivery options for which expected timeframes should be calculated. At least one delivery option must be specified. Multiple values should be comma-separated. |
| `houseNrExt` | `String` | Query, Optional | House number extension of the delivery address |
| `city` | `String` | Query, Optional | City of the delivery address |
| `street` | `String` | Query, Optional | The street name of the delivery address |

## Response Type

This method returns an [`ApiResponse`](../../doc/api-response.md) instance. The `getResult()` getter of this instance returns the response data which is of type [`TimeframeResponse`](../../doc/models/timeframe-response.md).

## Example Usage

```java
boolean allowSundaySorting = false;
String startDate = "30-06-2022";
String endDate = "02-07-2022";
CountrycodeEnum countryCode = CountrycodeEnum.NL;
String postalCode = "2132WT";
int houseNumber = 42;
List<TimeframeOptionsEnum> options = Arrays.asList(
    TimeframeOptionsEnum.DAYTIME,
    TimeframeOptionsEnum.EVENING,
    TimeframeOptionsEnum.SUNDAY
);

String houseNrExt = "A";
String city = "Hoofddorp";
String street = "Siriusdreef";

timeframesController.retrieveDeliveryTimeframesAsync(allowSundaySorting, startDate, endDate, countryCode, postalCode, houseNumber, options, houseNrExt, city, street).thenAccept(result -> {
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
  "Timeframes": {
    "Timeframe": [
      {
        "Date": "02-07-2022",
        "Timeframes": {
          "TimeframeTimeframe": [
            {
              "From": "12:30:00",
              "Options": {
                "string": "Daytime"
              },
              "To": "14:30:00",
              "Sustainability": {
                "Code": "02",
                "Description": "Sustainable option"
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
        "Code": "1",
        "Date": "02-07-2022",
        "Description": "Delivery date not allowed",
        "Options": {
          "string": "Evening"
        },
        "Sustainability": {
          "Code": "02",
          "Description": "Sustainable option"
        }
      }
    ]
  }
}
```

## Errors

| HTTP Status Code | Error Description | Exception Class |
|  --- | --- | --- |
| 400 | Invalid request | [`InvalidRequestException`](../../doc/models/invalid-request-exception.md) |
| 401 | Invalid apikey | [`UnauthorizedException`](../../doc/models/unauthorized-exception.md) |
| 405 | Method not allowed | [`MethodNotAllowedOnlyGetPostException`](../../doc/models/method-not-allowed-only-get-post-exception.md) |
| 429 | Too many requests | [`TooManyRequestsException`](../../doc/models/too-many-requests-exception.md) |
| 500 | Internal server error | [`InternalServerErrorException`](../../doc/models/internal-server-error-exception.md) |


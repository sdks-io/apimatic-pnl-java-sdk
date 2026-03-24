# Deliverydate

```java
DeliverydateController deliverydateController = client.getDeliverydateController();
```

## Class Name

`DeliverydateController`

## Methods

* [Calculate Delivery Date](../../doc/controllers/deliverydate.md#calculate-delivery-date)
* [Calculate Shipping Date](../../doc/controllers/deliverydate.md#calculate-shipping-date)


# Calculate Delivery Date

Request example:

```
curl -X GET "https://api-sandbox.postnl.nl/shipment/v2_2/calculate/date/delivery?ShippingDate=29-05-2022+14%3A00%3A00&amp;ShippingDuration=1&amp;CutOffTime=17%3A00%3A00&amp;PostalCode=2132WT&amp;CountryCode=NL&amp;City=Hoofddorp&amp;Street=Siriusdreef&amp;HouseNumber=42&amp;HouseNrExt=A" \
 -H "Accept: application/json" \
 -H "apikey: APIKEY-HERE" 
```

```java
CompletableFuture<ApiResponse<DeliverydateDeliveryResponse>> calculateDeliveryDateAsync(
    final String shippingDate,
    final int shippingDuration,
    final String cutOffTime,
    final String postalCode,
    final CountrycodeEnum countryCode,
    final List<DeliverydateOptionEnum> options,
    final OriginCountryCodeEnum originCountryCode,
    final String city,
    final String street,
    final Integer houseNumber,
    final String houseNrExt,
    final String cutOffTimeMonday,
    final Boolean availableMonday,
    final String cutOffTimeTuesday,
    final Boolean availableTuesday,
    final String cutOffTimeWednesday,
    final Boolean availableWednesday,
    final String cutOffTimeThursday,
    final Boolean availableThursday,
    final String cutOffTimeFriday,
    final Boolean availableFriday,
    final String cutOffTimeSaturday,
    final Boolean availableSaturday,
    final String cutOffTimeSunday,
    final Boolean availableSunday)
```

## Parameters

| Parameter | Type | Tags | Description |
|  --- | --- | --- | --- |
| `shippingDate` | `String` | Query, Required | Date/time of preparing the shipment for sending. Format: dd-MM-yyyy hh:mm:ss<br><br>**Constraints**: *Pattern*: `^[0-3]\d-[0-1]\d-[1-2]\d{3}\s[0-2]\d:[0-5]\d:[0-5]\d$` |
| `shippingDuration` | `int` | Query, Required | The duration it takes for the shipment to be delivered to PostNL in days. A value of 1 means that the parcel will be delivered to PostNL on the same day as the date specified in ShippingDate. A value of 2 means the parcel will arrive at PostNL a day later etc. |
| `cutOffTime` | `String` | Query, Required | Default cutoff time<br><br>**Constraints**: *Pattern*: `^[0-2]\d:[0-5]\d:[0-5]\d$` |
| `postalCode` | `String` | Query, Required | Zipcode of the destination address<br><br>**Constraints**: *Pattern*: `^[0-9]{4}([A-Z]{2})?$` |
| `countryCode` | [`CountrycodeEnum`](../../doc/models/countrycode-enum.md) | Query, Required | The ISO2 destination country code |
| `options` | [`List<DeliverydateOptionEnum>`](../../doc/models/deliverydate-option-enum.md) | Query, Required | The delivery options that you want to take into account when calculating the expected delivery date |
| `originCountryCode` | [`OriginCountryCodeEnum`](../../doc/models/origin-country-code-enum.md) | Query, Optional | The ISO2 origin country code<br><br>**Default**: `OriginCountryCodeEnum.NL` |
| `city` | `String` | Query, Optional | City of the destination address |
| `street` | `String` | Query, Optional | The street name of the destination address. |
| `houseNumber` | `Integer` | Query, Optional | The house number of the destination address |
| `houseNrExt` | `String` | Query, Optional | House number extension of the delivery address |
| `cutOffTimeMonday` | `String` | Query, Optional | Overrides default cutoff time specified in the CutOffTime parameter for mondays specifically<br><br>**Constraints**: *Pattern*: `^[0-2]\d:[0-5]\d:[0-5]\d$` |
| `availableMonday` | `Boolean` | Query, Optional | Specifies if you are available to ship to PostNL on mondays |
| `cutOffTimeTuesday` | `String` | Query, Optional | Overrides default cutoff time specified in the CutOffTime parameter for tuesdays specifically<br><br>**Constraints**: *Pattern*: `^[0-2]\d:[0-5]\d:[0-5]\d$` |
| `availableTuesday` | `Boolean` | Query, Optional | Specifies if you are available to ship to PostNL on tuesdays |
| `cutOffTimeWednesday` | `String` | Query, Optional | Overrides default cutoff time specified in the CutOffTime parameter for wednesdays specifically<br><br>**Constraints**: *Pattern*: `^[0-2]\d:[0-5]\d:[0-5]\d$` |
| `availableWednesday` | `Boolean` | Query, Optional | Specifies if you are available to ship to PostNL on wednesdays |
| `cutOffTimeThursday` | `String` | Query, Optional | Overrides default cutoff time specified in the CutOffTime parameter for thursdays specifically<br><br>**Constraints**: *Pattern*: `^[0-2]\d:[0-5]\d:[0-5]\d$` |
| `availableThursday` | `Boolean` | Query, Optional | Specifies if you are available to ship to PostNL on thursdays |
| `cutOffTimeFriday` | `String` | Query, Optional | Overrides default cutoff time specified in the CutOffTime parameter for fridays specifically<br><br>**Constraints**: *Pattern*: `^[0-2]\d:[0-5]\d:[0-5]\d$` |
| `availableFriday` | `Boolean` | Query, Optional | Specifies if you are available to ship to PostNL on fridays |
| `cutOffTimeSaturday` | `String` | Query, Optional | Overrides default cutoff time specified in the CutOffTime parameter for saturdays specifically<br><br>**Constraints**: *Pattern*: `^[0-2]\d:[0-5]\d:[0-5]\d$` |
| `availableSaturday` | `Boolean` | Query, Optional | Specifies if you are available to ship to PostNL on saturdays |
| `cutOffTimeSunday` | `String` | Query, Optional | Overrides default cutoff time specified in the CutOffTime parameter for sundays specifically<br><br>**Constraints**: *Pattern*: `^[0-2]\d:[0-5]\d:[0-5]\d$` |
| `availableSunday` | `Boolean` | Query, Optional | Specifies if you are available to ship to PostNL on sundays |

## Response Type

This method returns an [`ApiResponse`](../../doc/api-response.md) instance. The `getResult()` getter of this instance returns the response data which is of type [`DeliverydateDeliveryResponse`](../../doc/models/deliverydate-delivery-response.md).

## Example Usage

```java
String shippingDate = "29-05-2022 14:00:00";
int shippingDuration = 1;
String cutOffTime = "17:00:00";
String postalCode = "2132WT";
CountrycodeEnum countryCode = CountrycodeEnum.NL;
List<DeliverydateOptionEnum> options = Arrays.asList(
    DeliverydateOptionEnum.SUNDAY,
    DeliverydateOptionEnum.TODAY,
    DeliverydateOptionEnum.AFTERNOON
);

OriginCountryCodeEnum originCountryCode = OriginCountryCodeEnum.NL;
String city = "Hoofddorp";
String street = "Siriusdreef";
Integer houseNumber = 42;
String houseNrExt = "A";

deliverydateController.calculateDeliveryDateAsync(shippingDate, shippingDuration, cutOffTime, postalCode, countryCode, options, originCountryCode, city, street, houseNumber, houseNrExt, null, null, null, null, null, null, null, null, null, null, null, null, null, null).thenAccept(result -> {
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
  "DeliveryDate": "30-05-2022",
  "Options": {
    "string": "Daytime"
  },
  "Sustainability": {
    "Code": "02",
    "Description": "Sustainable option"
  }
}
```

## Errors

| HTTP Status Code | Error Description | Exception Class |
|  --- | --- | --- |
| 400 | Bad request | [`InvalidRequestException`](../../doc/models/invalid-request-exception.md) |
| 401 | Invalid apikey | [`UnauthorizedException`](../../doc/models/unauthorized-exception.md) |
| 405 | Method not allowed | [`MethodNotAllowedOnlyGetPostException`](../../doc/models/method-not-allowed-only-get-post-exception.md) |
| 429 | Too many requests | [`TooManyRequestsException`](../../doc/models/too-many-requests-exception.md) |
| 500 | Internal server error | [`InternalServerErrorException`](../../doc/models/internal-server-error-exception.md) |


# Calculate Shipping Date

Request example:

```
curl -X GET "https://api-sandbox.postnl.nl/shipment/v2_2/calculate/date/shipping?DeliveryDate=30-05-2022&amp;ShippingDuration=1&amp;PostalCode=2132WT&amp;CountryCode=NL&amp;City=Hoofddorp&amp;Street=Siriusdreef&amp;HouseNumber=42&amp;HouseNrExt=A" \
 -H "Accept: application/json" \
 -H "apikey: APIKEY-HERE" \

```

```java
CompletableFuture<ApiResponse<DeliverydateShippingResponse>> calculateShippingDateAsync(
    final String deliveryDate,
    final int shippingDuration,
    final String postalCode,
    final CountrycodeEnum countryCode,
    final OriginCountryCodeEnum originCountryCode,
    final String city,
    final String street,
    final Integer houseNumber,
    final String houseNrExt)
```

## Parameters

| Parameter | Type | Tags | Description |
|  --- | --- | --- | --- |
| `deliveryDate` | `String` | Query, Required | Date of the expected delivery (to the final destination) of the shipment.<br><br>**Constraints**: *Pattern*: `^[0-3]\d-[0-1]\d-[1-2]\d{3}$` |
| `shippingDuration` | `int` | Query, Required | The duration it takes for the shipment to be delivered to PostNL in days. A value of 1 means that the parcel will be delivered to PostNL on the same day as the date specified in ShippingDate. A value of 2 means the parcel will arrive at PostNL a day later etc. |
| `postalCode` | `String` | Query, Required | Zipcode of the address<br><br>**Constraints**: *Pattern*: `^[0-9]{4}([A-Z]{2})?$` |
| `countryCode` | [`CountrycodeEnum`](../../doc/models/countrycode-enum.md) | Query, Required | The ISO2 destination country code |
| `originCountryCode` | [`OriginCountryCodeEnum`](../../doc/models/origin-country-code-enum.md) | Query, Optional | The ISO2 country code of the origin country<br><br>**Default**: `OriginCountryCodeEnum.NL` |
| `city` | `String` | Query, Optional | City of the destination address |
| `street` | `String` | Query, Optional | The street name of the destination address |
| `houseNumber` | `Integer` | Query, Optional | The house number of the destination address |
| `houseNrExt` | `String` | Query, Optional | House number extension of the destination address |

## Response Type

This method returns an [`ApiResponse`](../../doc/api-response.md) instance. The `getResult()` getter of this instance returns the response data which is of type [`DeliverydateShippingResponse`](../../doc/models/deliverydate-shipping-response.md).

## Example Usage

```java
String deliveryDate = "30-05-2022";
int shippingDuration = 1;
String postalCode = "2132WT";
CountrycodeEnum countryCode = CountrycodeEnum.NL;
OriginCountryCodeEnum originCountryCode = OriginCountryCodeEnum.NL;
String city = "Hoofddorp";
String street = "Siriusdreef";
Integer houseNumber = 42;
String houseNrExt = "A";

deliverydateController.calculateShippingDateAsync(deliveryDate, shippingDuration, postalCode, countryCode, originCountryCode, city, street, houseNumber, houseNrExt).thenAccept(result -> {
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
  "SentDate": "29-06-2022"
}
```

## Errors

| HTTP Status Code | Error Description | Exception Class |
|  --- | --- | --- |
| 400 | Bad request | [`InvalidRequestException`](../../doc/models/invalid-request-exception.md) |
| 401 | Invalid apikey | [`UnauthorizedException`](../../doc/models/unauthorized-exception.md) |
| 405 | Method not allowed | [`MethodNotAllowedOnlyGetPostException`](../../doc/models/method-not-allowed-only-get-post-exception.md) |
| 429 | Too many requests | [`TooManyRequestsException`](../../doc/models/too-many-requests-exception.md) |
| 500 | Internal server error | [`InternalServerErrorException`](../../doc/models/internal-server-error-exception.md) |


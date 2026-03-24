# Locations

```java
LocationsController locationsController = client.getLocationsController();
```

## Class Name

`LocationsController`

## Methods

* [Get Pickup Locations by Address](../../doc/controllers/locations.md#get-pickup-locations-by-address)
* [Get Pickup Locations by Coordinates](../../doc/controllers/locations.md#get-pickup-locations-by-coordinates)
* [Get Pickup Locations within Area](../../doc/controllers/locations.md#get-pickup-locations-within-area)
* [Get Pickup Location](../../doc/controllers/locations.md#get-pickup-location)


# Get Pickup Locations by Address

Request example:

```
curl -X GET "https://api-sandbox.postnl.nl/shipment/v2_1/locations/nearest?CountryCode=NL&PostalCode=2132WT&City=Hoofddorp&Street=Siriusdreef&HouseNumber=42&HouseNumberExtension=-60&DeliveryDate=24-12-2022&OpeningTime=09%3A00%3A00" \
 -H "Accept: application/json" \
 -H "apikey: APIKEY-HERE" \
```

```java
CompletableFuture<ApiResponse<LocationsResponseMultiple>> getPickupLocationsByAddressAsync(
    final CountrycodeEnum countryCode,
    final String postalCode,
    final String city,
    final String street,
    final Integer houseNumber,
    final String houseNumberExtension,
    final String deliveryDate,
    final String openingTime,
    final List<LocationsDeliveryOptionEnum> deliveryOptions)
```

## Parameters

| Parameter | Type | Tags | Description |
|  --- | --- | --- | --- |
| `countryCode` | [`CountrycodeEnum`](../../doc/models/countrycode-enum.md) | Query, Required | The country of the recipient's address |
| `postalCode` | `String` | Query, Required | The zipcode of the recipient's address<br><br>**Constraints**: *Pattern*: `^[0-9]{4}([A-Z]{2})?$` |
| `city` | `String` | Query, Optional | The city of the recipient's address |
| `street` | `String` | Query, Optional | The street name of the recipient's address |
| `houseNumber` | `Integer` | Query, Optional | The house number of the recipient's address |
| `houseNumberExtension` | `String` | Query, Optional | The house number extension of the recipient's address |
| `deliveryDate` | `String` | Query, Optional | The date of the earliest delivery date at the pickup location. Format:  dd-MM-yyyy. Note: this date cannot be in the past, otherwise an error is returned. If not provided, the present day is used as a default<br><br>**Constraints**: *Pattern*: `^[0-3]\d-[0-1]\d-[1-2]\d{3}$` |
| `openingTime` | `String` | Query, Optional | Opening time filter. Format: hh:mm:ss. This field will be used to filter out locations that are closed at the time provided. If no opening time is provided all locations will be returned regardless of their opening times.<br><br>**Constraints**: *Pattern*: `^[0-2]\d:[0-5]\d:[0-5]\d$` |
| `deliveryOptions` | [`List<LocationsDeliveryOptionEnum>`](../../doc/models/locations-delivery-option-enum.md) | Query, Optional | The pickup location types for which locations should be filtered. By default all location types are returned (PG = Retail points and parcel lockers). This can be used to filter on only parcel lockers (PA) or specifically exclude parcel lockers from the response (PG_EX). |

## Response Type

This method returns an [`ApiResponse`](../../doc/api-response.md) instance. The `getResult()` getter of this instance returns the response data which is of type [`LocationsResponseMultiple`](../../doc/models/locations-response-multiple.md).

## Example Usage

```java
CountrycodeEnum countryCode = CountrycodeEnum.NL;
String postalCode = "2132WT";
String city = "Hoofddorp";
String street = "Siriusdreef";
Integer houseNumber = 42;
String houseNumberExtension = "-60";
String deliveryDate = "24-12-2022";
String openingTime = "09:00:00";
locationsController.getPickupLocationsByAddressAsync(countryCode, postalCode, city, street, houseNumber, houseNumberExtension, deliveryDate, openingTime, null).thenAccept(result -> {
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
  "GetLocationsResult": {
    "ResponseLocation": [
      {
        "Address": {
          "City": "City6",
          "Countrycode": "Countrycode2",
          "HouseNr": 136,
          "HouseNrExt": "HouseNrExt4",
          "Remark": "Remark8"
        },
        "DeliveryOptions": {
          "string": [
            "string6",
            "string7"
          ]
        },
        "Distance": 244,
        "Latitude": 103.5,
        "LocationCode": 102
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


# Get Pickup Locations by Coordinates

Request example:

```
curl -X GET "https://api-sandbox.postnl.nl/shipment/v2_1/locations/nearest/geocode?Latitude=52.2864669620795&Longitude=4.68239055845954&CountryCode=NL&DeliveryDate=24-12-2022&OpeningTime=09%3A00%3A00" \
 -H "Accept: application/json" \
 -H "apikey: APIKEY-HERE" \
```

```java
CompletableFuture<ApiResponse<LocationsResponseMultiple>> getPickupLocationsByCoordinatesAsync(
    final double latitude,
    final double longitude,
    final CountrycodeEnum countryCode,
    final String deliveryDate,
    final String openingTime,
    final List<LocationsDeliveryOptionEnum> deliveryOptions)
```

## Parameters

| Parameter | Type | Tags | Description |
|  --- | --- | --- | --- |
| `latitude` | `double` | Query, Required | The latitude of the location |
| `longitude` | `double` | Query, Required | The longitude of the location |
| `countryCode` | [`CountrycodeEnum`](../../doc/models/countrycode-enum.md) | Query, Required | The coutry for which the coordinates are provided |
| `deliveryDate` | `String` | Query, Optional | The date of the earliest delivery date. Format:  dd-MM-yyyy. Note: this date cannot be in the past, otherwise an error is returned.<br><br>**Constraints**: *Pattern*: `^[0-3]\d-[0-1]\d-[1-2]\d{3}$` |
| `openingTime` | `String` | Query, Optional | Opening time filter. Format: hh:mm:ss. This field will be used to filter out locations that are closed at the time provided.<br><br>**Constraints**: *Pattern*: `^[0-2]\d:[0-5]\d:[0-5]\d$` |
| `deliveryOptions` | [`List<LocationsDeliveryOptionEnum>`](../../doc/models/locations-delivery-option-enum.md) | Query, Optional | The pickup location types for which locations should be filtered. By default all location types are returned (PG = Retail points and parcel lockers). This can be used to filter on only parcel lockers (PA) or specifically exclude parcel lockers from the response (PG_EX). |

## Response Type

This method returns an [`ApiResponse`](../../doc/api-response.md) instance. The `getResult()` getter of this instance returns the response data which is of type [`LocationsResponseMultiple`](../../doc/models/locations-response-multiple.md).

## Example Usage

```java
double latitude = 52.2864669620795D;
double longitude = 4.68239055845954D;
CountrycodeEnum countryCode = CountrycodeEnum.NL;
String deliveryDate = "24-12-2022";
String openingTime = "09:00:00";
locationsController.getPickupLocationsByCoordinatesAsync(latitude, longitude, countryCode, deliveryDate, openingTime, null).thenAccept(result -> {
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
  "GetLocationsResult": {
    "ResponseLocation": [
      {
        "Address": {
          "City": "City6",
          "Countrycode": "Countrycode2",
          "HouseNr": 136,
          "HouseNrExt": "HouseNrExt4",
          "Remark": "Remark8"
        },
        "DeliveryOptions": {
          "string": [
            "string6",
            "string7"
          ]
        },
        "Distance": 244,
        "Latitude": 103.5,
        "LocationCode": 102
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


# Get Pickup Locations within Area

Request example:

```
curl -X GET "https://api-sandbox.postnl.nl/shipment/v2_1/locations/area?LatitudeNorth=52.156439&LongitudeWest=5.015643&LatitudeSouth=52.017473&LongitudeEast=5.065254&CountryCode=NL&DeliveryDate=24-12-2023&OpeningTime=09%3A00%3A00" \
 -H "Accept: application/json" \
 -H "apikey: APIKEY-HERE" \
```

```java
CompletableFuture<ApiResponse<LocationsResponseMultiple>> getPickupLocationsWithinAreaAsync(
    final double latitudeNorth,
    final double longitudeWest,
    final double latitudeSouth,
    final double longitudeEast,
    final CountrycodeEnum countryCode,
    final String deliveryDate,
    final String openingTime,
    final List<LocationsDeliveryOptionEnum> deliveryOptions)
```

## Parameters

| Parameter | Type | Tags | Description |
|  --- | --- | --- | --- |
| `latitudeNorth` | `double` | Query, Required | The northmost coordinates of the area |
| `longitudeWest` | `double` | Query, Required | The westmost coordinates of the area |
| `latitudeSouth` | `double` | Query, Required | The southmost coordinates of the area |
| `longitudeEast` | `double` | Query, Required | The eastmost coordinates of the area |
| `countryCode` | [`CountrycodeEnum`](../../doc/models/countrycode-enum.md) | Query, Required | - |
| `deliveryDate` | `String` | Query, Optional | The date of the earliest delivery date. Format:  dd-MM-yyyy. Note: this date cannot be in the past, otherwise an error is returned.<br><br>**Constraints**: *Pattern*: `^[0-3]\d-[0-1]\d-[1-2]\d{3}$` |
| `openingTime` | `String` | Query, Optional | Opening time filter. Format: hh:mm:ss. This field will be used to filter out locations that are closed at the time provided.<br><br>**Constraints**: *Pattern*: `^[0-2]\d:[0-5]\d:[0-5]\d$` |
| `deliveryOptions` | [`List<LocationsDeliveryOptionEnum>`](../../doc/models/locations-delivery-option-enum.md) | Query, Optional | The pickup location types for which locations should be filtered. By default all location types are returned (PG = Retail points and parcel lockers). This can be used to filter on only parcel lockers (PA) or specifically exclude parcel lockers from the response (PG_EX). |

## Response Type

This method returns an [`ApiResponse`](../../doc/api-response.md) instance. The `getResult()` getter of this instance returns the response data which is of type [`LocationsResponseMultiple`](../../doc/models/locations-response-multiple.md).

## Example Usage

```java
double latitudeNorth = 52.156439D;
double longitudeWest = 5.015643D;
double latitudeSouth = 52.017473D;
double longitudeEast = 5.065254D;
CountrycodeEnum countryCode = CountrycodeEnum.NL;
String deliveryDate = "24-12-2023";
String openingTime = "09:00:00";
locationsController.getPickupLocationsWithinAreaAsync(latitudeNorth, longitudeWest, latitudeSouth, longitudeEast, countryCode, deliveryDate, openingTime, null).thenAccept(result -> {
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
  "GetLocationsResult": {
    "ResponseLocation": [
      {
        "Address": {
          "City": "City6",
          "Countrycode": "Countrycode2",
          "HouseNr": 136,
          "HouseNrExt": "HouseNrExt4",
          "Remark": "Remark8"
        },
        "DeliveryOptions": {
          "string": [
            "string6",
            "string7"
          ]
        },
        "Distance": 244,
        "Latitude": 103.5,
        "LocationCode": 102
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


# Get Pickup Location

Request example:

```
curl -X GET "https://api-sandbox.postnl.nl/shipment/v2_1/locations/lookup?LocationCode=216877" \
 -H "Accept: application/json" \
 -H "apikey: APIKEY-HERE" 
```

```java
CompletableFuture<ApiResponse<LocationResponseSingle>> getPickupLocationAsync(
    final String locationCode)
```

## Parameters

| Parameter | Type | Tags | Description |
|  --- | --- | --- | --- |
| `locationCode` | `String` | Query, Required | LocationCode information |

## Response Type

This method returns an [`ApiResponse`](../../doc/api-response.md) instance. The `getResult()` getter of this instance returns the response data which is of type [`LocationResponseSingle`](../../doc/models/location-response-single.md).

## Example Usage

```java
String locationCode = "216877";

locationsController.getPickupLocationAsync(locationCode).thenAccept(result -> {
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
  "GetLocationsResult": {
    "ResponseLocation": {
      "Address": {
        "City": "City6",
        "Countrycode": "Countrycode2",
        "HouseNr": 136,
        "HouseNrExt": "HouseNrExt4",
        "Remark": "Remark8"
      },
      "DeliveryOptions": {
        "string": [
          "string6",
          "string7"
        ]
      },
      "Distance": 244,
      "Latitude": 103.5,
      "LocationCode": 102
    }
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


/*
 * PostnlEcommerceLib
 *
 * This file was automatically generated for PostNL by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package nl.postnl.api.controllers;

import io.apimatic.core.ApiCall;
import io.apimatic.core.ErrorCase;
import io.apimatic.core.GlobalConfiguration;
import io.apimatic.coreinterfaces.http.request.ResponseClassType;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import nl.postnl.api.ApiHelper;
import nl.postnl.api.Server;
import nl.postnl.api.exceptions.ApiException;
import nl.postnl.api.exceptions.InternalServerErrorException;
import nl.postnl.api.exceptions.InvalidRequestException;
import nl.postnl.api.exceptions.MethodNotAllowedOnlyGetPostException;
import nl.postnl.api.exceptions.TooManyRequestsException;
import nl.postnl.api.exceptions.UnauthorizedException;
import nl.postnl.api.http.request.HttpMethod;
import nl.postnl.api.http.response.ApiResponse;
import nl.postnl.api.models.CountrycodeEnum;
import nl.postnl.api.models.LocationResponseSingle;
import nl.postnl.api.models.LocationsDeliveryOptionEnum;
import nl.postnl.api.models.LocationsResponseMultiple;

/**
 * This class lists all the endpoints of the groups.
 */
public final class LocationsController extends BaseController {

    /**
     * Initializes the controller.
     * @param globalConfig    Configurations added in client.
     */
    public LocationsController(GlobalConfiguration globalConfig) {
        super(globalConfig);
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v2_1/locations/nearest?CountryCode=NL&amp;PostalCode=2132WT&amp;City=Hoofddorp&amp;Street=Siriusdreef&amp;HouseNumber=42&amp;HouseNumberExtension=-60&amp;DeliveryDate=24-12-2022&amp;OpeningTime=09%3A00%3A00"
     * \\ -H "Accept: application/json" \\ -H "apikey: APIKEY-HERE" \\ ```.
     * @param  countryCode  Required parameter: The country of the recipient's address
     * @param  postalCode  Required parameter: The zipcode of the recipient's address
     * @param  city  Optional parameter: The city of the recipient's address
     * @param  street  Optional parameter: The street name of the recipient's address
     * @param  houseNumber  Optional parameter: The house number of the recipient's address
     * @param  houseNumberExtension  Optional parameter: The house number extension of the
     *         recipient's address
     * @param  deliveryDate  Optional parameter: The date of the earliest delivery date at the
     *         pickup location. Format: dd-MM-yyyy. Note: this date cannot be in the past, otherwise
     *         an error is returned. If not provided, the present day is used as a default
     * @param  openingTime  Optional parameter: Opening time filter. Format: hh:mm:ss. This field
     *         will be used to filter out locations that are closed at the time provided. If no
     *         opening time is provided all locations will be returned regardless of their opening
     *         times.
     * @param  deliveryOptions  Optional parameter: The pickup location types for which locations
     *         should be filtered. By default all location types are returned (PG = Retail points
     *         and parcel lockers). This can be used to filter on only parcel lockers (PA) or
     *         specifically exclude parcel lockers from the response (PG_EX).
     * @return    Returns the LocationsResponseMultiple wrapped in ApiResponse response from the API call
     * @throws    ApiException    Represents error response from the server.
     * @throws    IOException    Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<LocationsResponseMultiple> getPickupLocationsByAddress(
            final CountrycodeEnum countryCode,
            final String postalCode,
            final String city,
            final String street,
            final Integer houseNumber,
            final String houseNumberExtension,
            final String deliveryDate,
            final String openingTime,
            final List<LocationsDeliveryOptionEnum> deliveryOptions) throws ApiException, IOException {
        return prepareGetPickupLocationsByAddressRequest(countryCode, postalCode, city, street,
                houseNumber, houseNumberExtension, deliveryDate, openingTime,
                deliveryOptions).execute();
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v2_1/locations/nearest?CountryCode=NL&amp;PostalCode=2132WT&amp;City=Hoofddorp&amp;Street=Siriusdreef&amp;HouseNumber=42&amp;HouseNumberExtension=-60&amp;DeliveryDate=24-12-2022&amp;OpeningTime=09%3A00%3A00"
     * \\ -H "Accept: application/json" \\ -H "apikey: APIKEY-HERE" \\ ```.
     * @param  countryCode  Required parameter: The country of the recipient's address
     * @param  postalCode  Required parameter: The zipcode of the recipient's address
     * @param  city  Optional parameter: The city of the recipient's address
     * @param  street  Optional parameter: The street name of the recipient's address
     * @param  houseNumber  Optional parameter: The house number of the recipient's address
     * @param  houseNumberExtension  Optional parameter: The house number extension of the
     *         recipient's address
     * @param  deliveryDate  Optional parameter: The date of the earliest delivery date at the
     *         pickup location. Format: dd-MM-yyyy. Note: this date cannot be in the past, otherwise
     *         an error is returned. If not provided, the present day is used as a default
     * @param  openingTime  Optional parameter: Opening time filter. Format: hh:mm:ss. This field
     *         will be used to filter out locations that are closed at the time provided. If no
     *         opening time is provided all locations will be returned regardless of their opening
     *         times.
     * @param  deliveryOptions  Optional parameter: The pickup location types for which locations
     *         should be filtered. By default all location types are returned (PG = Retail points
     *         and parcel lockers). This can be used to filter on only parcel lockers (PA) or
     *         specifically exclude parcel lockers from the response (PG_EX).
     * @return    Returns the LocationsResponseMultiple wrapped in ApiResponse response from the API call
     */
    public CompletableFuture<ApiResponse<LocationsResponseMultiple>> getPickupLocationsByAddressAsync(
            final CountrycodeEnum countryCode,
            final String postalCode,
            final String city,
            final String street,
            final Integer houseNumber,
            final String houseNumberExtension,
            final String deliveryDate,
            final String openingTime,
            final List<LocationsDeliveryOptionEnum> deliveryOptions) {
        try {
            return prepareGetPickupLocationsByAddressRequest(countryCode, postalCode, city, street,
            houseNumber, houseNumberExtension, deliveryDate, openingTime,
            deliveryOptions).executeAsync();
        } catch (Exception e) {
            throw new CompletionException(e);
        }
    }

    /**
     * Builds the ApiCall object for getPickupLocationsByAddress.
     */
    private ApiCall<ApiResponse<LocationsResponseMultiple>, ApiException> prepareGetPickupLocationsByAddressRequest(
            final CountrycodeEnum countryCode,
            final String postalCode,
            final String city,
            final String street,
            final Integer houseNumber,
            final String houseNumberExtension,
            final String deliveryDate,
            final String openingTime,
            final List<LocationsDeliveryOptionEnum> deliveryOptions) {
        return new ApiCall.Builder<ApiResponse<LocationsResponseMultiple>, ApiException>()
                .globalConfig(getGlobalConfiguration())
                .requestBuilder(requestBuilder -> requestBuilder
                        .server(Server.POSTNL.value())
                        .path("/shipment/v2_1/locations/nearest")
                        .queryParam(param -> param.key("CountryCode")
                                .value((countryCode != null) ? countryCode.value() : null))
                        .queryParam(param -> param.key("PostalCode")
                                .value(postalCode))
                        .queryParam(param -> param.key("City")
                                .value(city).isRequired(false))
                        .queryParam(param -> param.key("Street")
                                .value(street).isRequired(false))
                        .queryParam(param -> param.key("HouseNumber")
                                .value(houseNumber).isRequired(false))
                        .queryParam(param -> param.key("HouseNumberExtension")
                                .value(houseNumberExtension).isRequired(false))
                        .queryParam(param -> param.key("DeliveryDate")
                                .value(deliveryDate).isRequired(false))
                        .queryParam(param -> param.key("OpeningTime")
                                .value(openingTime).isRequired(false))
                        .queryParam(param -> param.key("DeliveryOptions")
                                .value(LocationsDeliveryOptionEnum.toValue(deliveryOptions)).isRequired(false))
                        .headerParam(param -> param.key("accept").value("application/json"))
                        .withAuth(auth -> auth
                                .add("APIKeyHeader"))
                        .httpMethod(HttpMethod.GET))
                .responseHandler(responseHandler -> responseHandler
                        .responseClassType(ResponseClassType.API_RESPONSE)
                        .apiResponseDeserializer(
                                response -> ApiHelper.deserialize(response, LocationsResponseMultiple.class))
                        .nullify404(false)
                        .localErrorCase("400",
                                 ErrorCase.setReason("Invalid request",
                                (reason, context) -> new InvalidRequestException(reason, context)))
                        .localErrorCase("401",
                                 ErrorCase.setReason("Invalid apikey",
                                (reason, context) -> new UnauthorizedException(reason, context)))
                        .localErrorCase("405",
                                 ErrorCase.setReason("Method not allowed",
                                (reason, context) -> new MethodNotAllowedOnlyGetPostException(reason, context)))
                        .localErrorCase("429",
                                 ErrorCase.setReason("Too many requests",
                                (reason, context) -> new TooManyRequestsException(reason, context)))
                        .localErrorCase("500",
                                 ErrorCase.setReason("Internal server error",
                                (reason, context) -> new InternalServerErrorException(reason, context)))
                        .globalErrorCase(GLOBAL_ERROR_CASES))
                .build();
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v2_1/locations/nearest/geocode?Latitude=52.2864669620795&amp;Longitude=4.68239055845954&amp;CountryCode=NL&amp;DeliveryDate=24-12-2022&amp;OpeningTime=09%3A00%3A00"
     * \\ -H "Accept: application/json" \\ -H "apikey: APIKEY-HERE" \\ ```.
     * @param  latitude  Required parameter: The latitude of the location
     * @param  longitude  Required parameter: The longitude of the location
     * @param  countryCode  Required parameter: The coutry for which the coordinates are provided
     * @param  deliveryDate  Optional parameter: The date of the earliest delivery date. Format:
     *         dd-MM-yyyy. Note: this date cannot be in the past, otherwise an error is returned.
     * @param  openingTime  Optional parameter: Opening time filter. Format: hh:mm:ss. This field
     *         will be used to filter out locations that are closed at the time provided.
     * @param  deliveryOptions  Optional parameter: The pickup location types for which locations
     *         should be filtered. By default all location types are returned (PG = Retail points
     *         and parcel lockers). This can be used to filter on only parcel lockers (PA) or
     *         specifically exclude parcel lockers from the response (PG_EX).
     * @return    Returns the LocationsResponseMultiple wrapped in ApiResponse response from the API call
     * @throws    ApiException    Represents error response from the server.
     * @throws    IOException    Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<LocationsResponseMultiple> getPickupLocationsByCoordinates(
            final double latitude,
            final double longitude,
            final CountrycodeEnum countryCode,
            final String deliveryDate,
            final String openingTime,
            final List<LocationsDeliveryOptionEnum> deliveryOptions) throws ApiException, IOException {
        return prepareGetPickupLocationsByCoordinatesRequest(latitude, longitude, countryCode,
                deliveryDate, openingTime, deliveryOptions).execute();
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v2_1/locations/nearest/geocode?Latitude=52.2864669620795&amp;Longitude=4.68239055845954&amp;CountryCode=NL&amp;DeliveryDate=24-12-2022&amp;OpeningTime=09%3A00%3A00"
     * \\ -H "Accept: application/json" \\ -H "apikey: APIKEY-HERE" \\ ```.
     * @param  latitude  Required parameter: The latitude of the location
     * @param  longitude  Required parameter: The longitude of the location
     * @param  countryCode  Required parameter: The coutry for which the coordinates are provided
     * @param  deliveryDate  Optional parameter: The date of the earliest delivery date. Format:
     *         dd-MM-yyyy. Note: this date cannot be in the past, otherwise an error is returned.
     * @param  openingTime  Optional parameter: Opening time filter. Format: hh:mm:ss. This field
     *         will be used to filter out locations that are closed at the time provided.
     * @param  deliveryOptions  Optional parameter: The pickup location types for which locations
     *         should be filtered. By default all location types are returned (PG = Retail points
     *         and parcel lockers). This can be used to filter on only parcel lockers (PA) or
     *         specifically exclude parcel lockers from the response (PG_EX).
     * @return    Returns the LocationsResponseMultiple wrapped in ApiResponse response from the API call
     */
    public CompletableFuture<ApiResponse<LocationsResponseMultiple>> getPickupLocationsByCoordinatesAsync(
            final double latitude,
            final double longitude,
            final CountrycodeEnum countryCode,
            final String deliveryDate,
            final String openingTime,
            final List<LocationsDeliveryOptionEnum> deliveryOptions) {
        try {
            return prepareGetPickupLocationsByCoordinatesRequest(latitude, longitude, countryCode,
            deliveryDate, openingTime, deliveryOptions).executeAsync();
        } catch (Exception e) {
            throw new CompletionException(e);
        }
    }

    /**
     * Builds the ApiCall object for getPickupLocationsByCoordinates.
     */
    private ApiCall<ApiResponse<LocationsResponseMultiple>, ApiException> prepareGetPickupLocationsByCoordinatesRequest(
            final double latitude,
            final double longitude,
            final CountrycodeEnum countryCode,
            final String deliveryDate,
            final String openingTime,
            final List<LocationsDeliveryOptionEnum> deliveryOptions) {
        return new ApiCall.Builder<ApiResponse<LocationsResponseMultiple>, ApiException>()
                .globalConfig(getGlobalConfiguration())
                .requestBuilder(requestBuilder -> requestBuilder
                        .server(Server.POSTNL.value())
                        .path("/shipment/v2_1/locations/nearest/geocode")
                        .queryParam(param -> param.key("Latitude")
                                .value(latitude).isRequired(false))
                        .queryParam(param -> param.key("Longitude")
                                .value(longitude).isRequired(false))
                        .queryParam(param -> param.key("CountryCode")
                                .value((countryCode != null) ? countryCode.value() : null))
                        .queryParam(param -> param.key("DeliveryDate")
                                .value(deliveryDate).isRequired(false))
                        .queryParam(param -> param.key("OpeningTime")
                                .value(openingTime).isRequired(false))
                        .queryParam(param -> param.key("DeliveryOptions")
                                .value(LocationsDeliveryOptionEnum.toValue(deliveryOptions)).isRequired(false))
                        .headerParam(param -> param.key("accept").value("application/json"))
                        .withAuth(auth -> auth
                                .add("APIKeyHeader"))
                        .httpMethod(HttpMethod.GET))
                .responseHandler(responseHandler -> responseHandler
                        .responseClassType(ResponseClassType.API_RESPONSE)
                        .apiResponseDeserializer(
                                response -> ApiHelper.deserialize(response, LocationsResponseMultiple.class))
                        .nullify404(false)
                        .localErrorCase("400",
                                 ErrorCase.setReason("Invalid request",
                                (reason, context) -> new InvalidRequestException(reason, context)))
                        .localErrorCase("401",
                                 ErrorCase.setReason("Invalid apikey",
                                (reason, context) -> new UnauthorizedException(reason, context)))
                        .localErrorCase("405",
                                 ErrorCase.setReason("Method not allowed",
                                (reason, context) -> new MethodNotAllowedOnlyGetPostException(reason, context)))
                        .localErrorCase("429",
                                 ErrorCase.setReason("Too many requests",
                                (reason, context) -> new TooManyRequestsException(reason, context)))
                        .localErrorCase("500",
                                 ErrorCase.setReason("Internal server error",
                                (reason, context) -> new InternalServerErrorException(reason, context)))
                        .globalErrorCase(GLOBAL_ERROR_CASES))
                .build();
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v2_1/locations/area?LatitudeNorth=52.156439&amp;LongitudeWest=5.015643&amp;LatitudeSouth=52.017473&amp;LongitudeEast=5.065254&amp;CountryCode=NL&amp;DeliveryDate=24-12-2023&amp;OpeningTime=09%3A00%3A00"
     * \\ -H "Accept: application/json" \\ -H "apikey: APIKEY-HERE" \\ ```.
     * @param  latitudeNorth  Required parameter: The northmost coordinates of the area
     * @param  longitudeWest  Required parameter: The westmost coordinates of the area
     * @param  latitudeSouth  Required parameter: The southmost coordinates of the area
     * @param  longitudeEast  Required parameter: The eastmost coordinates of the area
     * @param  countryCode  Required parameter: Example:
     * @param  deliveryDate  Optional parameter: The date of the earliest delivery date. Format:
     *         dd-MM-yyyy. Note: this date cannot be in the past, otherwise an error is returned.
     * @param  openingTime  Optional parameter: Opening time filter. Format: hh:mm:ss. This field
     *         will be used to filter out locations that are closed at the time provided.
     * @param  deliveryOptions  Optional parameter: The pickup location types for which locations
     *         should be filtered. By default all location types are returned (PG = Retail points
     *         and parcel lockers). This can be used to filter on only parcel lockers (PA) or
     *         specifically exclude parcel lockers from the response (PG_EX).
     * @return    Returns the LocationsResponseMultiple wrapped in ApiResponse response from the API call
     * @throws    ApiException    Represents error response from the server.
     * @throws    IOException    Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<LocationsResponseMultiple> getPickupLocationsWithinArea(
            final double latitudeNorth,
            final double longitudeWest,
            final double latitudeSouth,
            final double longitudeEast,
            final CountrycodeEnum countryCode,
            final String deliveryDate,
            final String openingTime,
            final List<LocationsDeliveryOptionEnum> deliveryOptions) throws ApiException, IOException {
        return prepareGetPickupLocationsWithinAreaRequest(latitudeNorth, longitudeWest,
                latitudeSouth, longitudeEast, countryCode, deliveryDate, openingTime,
                deliveryOptions).execute();
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v2_1/locations/area?LatitudeNorth=52.156439&amp;LongitudeWest=5.015643&amp;LatitudeSouth=52.017473&amp;LongitudeEast=5.065254&amp;CountryCode=NL&amp;DeliveryDate=24-12-2023&amp;OpeningTime=09%3A00%3A00"
     * \\ -H "Accept: application/json" \\ -H "apikey: APIKEY-HERE" \\ ```.
     * @param  latitudeNorth  Required parameter: The northmost coordinates of the area
     * @param  longitudeWest  Required parameter: The westmost coordinates of the area
     * @param  latitudeSouth  Required parameter: The southmost coordinates of the area
     * @param  longitudeEast  Required parameter: The eastmost coordinates of the area
     * @param  countryCode  Required parameter: Example:
     * @param  deliveryDate  Optional parameter: The date of the earliest delivery date. Format:
     *         dd-MM-yyyy. Note: this date cannot be in the past, otherwise an error is returned.
     * @param  openingTime  Optional parameter: Opening time filter. Format: hh:mm:ss. This field
     *         will be used to filter out locations that are closed at the time provided.
     * @param  deliveryOptions  Optional parameter: The pickup location types for which locations
     *         should be filtered. By default all location types are returned (PG = Retail points
     *         and parcel lockers). This can be used to filter on only parcel lockers (PA) or
     *         specifically exclude parcel lockers from the response (PG_EX).
     * @return    Returns the LocationsResponseMultiple wrapped in ApiResponse response from the API call
     */
    public CompletableFuture<ApiResponse<LocationsResponseMultiple>> getPickupLocationsWithinAreaAsync(
            final double latitudeNorth,
            final double longitudeWest,
            final double latitudeSouth,
            final double longitudeEast,
            final CountrycodeEnum countryCode,
            final String deliveryDate,
            final String openingTime,
            final List<LocationsDeliveryOptionEnum> deliveryOptions) {
        try {
            return prepareGetPickupLocationsWithinAreaRequest(latitudeNorth, longitudeWest, latitudeSouth,
            longitudeEast, countryCode, deliveryDate, openingTime, deliveryOptions).executeAsync();
        } catch (Exception e) {
            throw new CompletionException(e);
        }
    }

    /**
     * Builds the ApiCall object for getPickupLocationsWithinArea.
     */
    private ApiCall<ApiResponse<LocationsResponseMultiple>, ApiException> prepareGetPickupLocationsWithinAreaRequest(
            final double latitudeNorth,
            final double longitudeWest,
            final double latitudeSouth,
            final double longitudeEast,
            final CountrycodeEnum countryCode,
            final String deliveryDate,
            final String openingTime,
            final List<LocationsDeliveryOptionEnum> deliveryOptions) {
        return new ApiCall.Builder<ApiResponse<LocationsResponseMultiple>, ApiException>()
                .globalConfig(getGlobalConfiguration())
                .requestBuilder(requestBuilder -> requestBuilder
                        .server(Server.POSTNL.value())
                        .path("/shipment/v2_1/locations/area")
                        .queryParam(param -> param.key("LatitudeNorth")
                                .value(latitudeNorth).isRequired(false))
                        .queryParam(param -> param.key("LongitudeWest")
                                .value(longitudeWest).isRequired(false))
                        .queryParam(param -> param.key("LatitudeSouth")
                                .value(latitudeSouth).isRequired(false))
                        .queryParam(param -> param.key("LongitudeEast")
                                .value(longitudeEast).isRequired(false))
                        .queryParam(param -> param.key("CountryCode")
                                .value((countryCode != null) ? countryCode.value() : null))
                        .queryParam(param -> param.key("DeliveryDate")
                                .value(deliveryDate).isRequired(false))
                        .queryParam(param -> param.key("OpeningTime")
                                .value(openingTime).isRequired(false))
                        .queryParam(param -> param.key("DeliveryOptions")
                                .value(LocationsDeliveryOptionEnum.toValue(deliveryOptions)).isRequired(false))
                        .headerParam(param -> param.key("accept").value("application/json"))
                        .withAuth(auth -> auth
                                .add("APIKeyHeader"))
                        .httpMethod(HttpMethod.GET))
                .responseHandler(responseHandler -> responseHandler
                        .responseClassType(ResponseClassType.API_RESPONSE)
                        .apiResponseDeserializer(
                                response -> ApiHelper.deserialize(response, LocationsResponseMultiple.class))
                        .nullify404(false)
                        .localErrorCase("400",
                                 ErrorCase.setReason("Invalid request",
                                (reason, context) -> new InvalidRequestException(reason, context)))
                        .localErrorCase("401",
                                 ErrorCase.setReason("Invalid apikey",
                                (reason, context) -> new UnauthorizedException(reason, context)))
                        .localErrorCase("405",
                                 ErrorCase.setReason("Method not allowed",
                                (reason, context) -> new MethodNotAllowedOnlyGetPostException(reason, context)))
                        .localErrorCase("429",
                                 ErrorCase.setReason("Too many requests",
                                (reason, context) -> new TooManyRequestsException(reason, context)))
                        .localErrorCase("500",
                                 ErrorCase.setReason("Internal server error",
                                (reason, context) -> new InternalServerErrorException(reason, context)))
                        .globalErrorCase(GLOBAL_ERROR_CASES))
                .build();
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v2_1/locations/lookup?LocationCode=216877" \\ -H
     * "Accept: application/json" \\ -H "apikey: APIKEY-HERE" ```.
     * @param  locationCode  Required parameter: LocationCode information
     * @return    Returns the LocationResponseSingle wrapped in ApiResponse response from the API call
     * @throws    ApiException    Represents error response from the server.
     * @throws    IOException    Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<LocationResponseSingle> getPickupLocation(
            final String locationCode) throws ApiException, IOException {
        return prepareGetPickupLocationRequest(locationCode).execute();
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v2_1/locations/lookup?LocationCode=216877" \\ -H
     * "Accept: application/json" \\ -H "apikey: APIKEY-HERE" ```.
     * @param  locationCode  Required parameter: LocationCode information
     * @return    Returns the LocationResponseSingle wrapped in ApiResponse response from the API call
     */
    public CompletableFuture<ApiResponse<LocationResponseSingle>> getPickupLocationAsync(
            final String locationCode) {
        try {
            return prepareGetPickupLocationRequest(locationCode).executeAsync();
        } catch (Exception e) {
            throw new CompletionException(e);
        }
    }

    /**
     * Builds the ApiCall object for getPickupLocation.
     */
    private ApiCall<ApiResponse<LocationResponseSingle>, ApiException> prepareGetPickupLocationRequest(
            final String locationCode) {
        return new ApiCall.Builder<ApiResponse<LocationResponseSingle>, ApiException>()
                .globalConfig(getGlobalConfiguration())
                .requestBuilder(requestBuilder -> requestBuilder
                        .server(Server.POSTNL.value())
                        .path("/shipment/v2_1/locations/lookup")
                        .queryParam(param -> param.key("LocationCode")
                                .value(locationCode))
                        .headerParam(param -> param.key("accept").value("application/json"))
                        .withAuth(auth -> auth
                                .add("APIKeyHeader"))
                        .httpMethod(HttpMethod.GET))
                .responseHandler(responseHandler -> responseHandler
                        .responseClassType(ResponseClassType.API_RESPONSE)
                        .apiResponseDeserializer(
                                response -> ApiHelper.deserialize(response, LocationResponseSingle.class))
                        .nullify404(false)
                        .localErrorCase("400",
                                 ErrorCase.setReason("Invalid request",
                                (reason, context) -> new InvalidRequestException(reason, context)))
                        .localErrorCase("401",
                                 ErrorCase.setReason("Invalid apikey",
                                (reason, context) -> new UnauthorizedException(reason, context)))
                        .localErrorCase("405",
                                 ErrorCase.setReason("Method not allowed",
                                (reason, context) -> new MethodNotAllowedOnlyGetPostException(reason, context)))
                        .localErrorCase("429",
                                 ErrorCase.setReason("Too many requests",
                                (reason, context) -> new TooManyRequestsException(reason, context)))
                        .localErrorCase("500",
                                 ErrorCase.setReason("Internal server error",
                                (reason, context) -> new InternalServerErrorException(reason, context)))
                        .globalErrorCase(GLOBAL_ERROR_CASES))
                .build();
    }
}
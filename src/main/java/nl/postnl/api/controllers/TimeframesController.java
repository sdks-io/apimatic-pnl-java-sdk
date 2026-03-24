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
import nl.postnl.api.models.TimeframeOptionsEnum;
import nl.postnl.api.models.TimeframeResponse;

/**
 * This class lists all the endpoints of the groups.
 */
public final class TimeframesController extends BaseController {

    /**
     * Initializes the controller.
     * @param globalConfig    Configurations added in client.
     */
    public TimeframesController(GlobalConfiguration globalConfig) {
        super(globalConfig);
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v2_1/calculate/timeframes?AllowSundaySorting=false&amp;StartDate=30-06-2022&amp;EndDate=02-07-2022&amp;CountryCode=NL&amp;PostalCode=2132WT&amp;HouseNumber=42&amp;HouseNrExt=A&amp;City=Hoofddorp&amp;Street=Siriusdreef&amp;Options=Daytime%2CEvening"
     * \\ -H "Accept: application/json" \\ -H "apikey: APIKEY-HERE" \\ ```.
     * @param  allowSundaySorting  Required parameter: Whether or not the requesting party allows
     *         for Sunday sorting (which leads to delivery on Monday).
     * @param  startDate  Required parameter: Date of the beginning of the timeframe. Format:
     *         dd-MM-yyyy
     * @param  endDate  Required parameter: Date of the enddate of the timeframe. Format:dd-MM-yyyy.
     *         Enddate may not be before StartDate.
     * @param  countryCode  Required parameter: The ISO2 country code of the delivery address
     * @param  postalCode  Required parameter: Zipcode of the delivery address
     * @param  houseNumber  Required parameter: The house number of the delivery address
     * @param  options  Required parameter: The delivery options for which expected timeframes
     *         should be calculated. At least one delivery option must be specified. Multiple values
     *         should be comma-separated.
     * @param  houseNrExt  Optional parameter: House number extension of the delivery address
     * @param  city  Optional parameter: City of the delivery address
     * @param  street  Optional parameter: The street name of the delivery address
     * @return    Returns the TimeframeResponse wrapped in ApiResponse response from the API call
     * @throws    ApiException    Represents error response from the server.
     * @throws    IOException    Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<TimeframeResponse> retrieveDeliveryTimeframes(
            final boolean allowSundaySorting,
            final String startDate,
            final String endDate,
            final CountrycodeEnum countryCode,
            final String postalCode,
            final int houseNumber,
            final List<TimeframeOptionsEnum> options,
            final String houseNrExt,
            final String city,
            final String street) throws ApiException, IOException {
        return prepareRetrieveDeliveryTimeframesRequest(allowSundaySorting, startDate, endDate,
                countryCode, postalCode, houseNumber, options, houseNrExt, city, street).execute();
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v2_1/calculate/timeframes?AllowSundaySorting=false&amp;StartDate=30-06-2022&amp;EndDate=02-07-2022&amp;CountryCode=NL&amp;PostalCode=2132WT&amp;HouseNumber=42&amp;HouseNrExt=A&amp;City=Hoofddorp&amp;Street=Siriusdreef&amp;Options=Daytime%2CEvening"
     * \\ -H "Accept: application/json" \\ -H "apikey: APIKEY-HERE" \\ ```.
     * @param  allowSundaySorting  Required parameter: Whether or not the requesting party allows
     *         for Sunday sorting (which leads to delivery on Monday).
     * @param  startDate  Required parameter: Date of the beginning of the timeframe. Format:
     *         dd-MM-yyyy
     * @param  endDate  Required parameter: Date of the enddate of the timeframe. Format:dd-MM-yyyy.
     *         Enddate may not be before StartDate.
     * @param  countryCode  Required parameter: The ISO2 country code of the delivery address
     * @param  postalCode  Required parameter: Zipcode of the delivery address
     * @param  houseNumber  Required parameter: The house number of the delivery address
     * @param  options  Required parameter: The delivery options for which expected timeframes
     *         should be calculated. At least one delivery option must be specified. Multiple values
     *         should be comma-separated.
     * @param  houseNrExt  Optional parameter: House number extension of the delivery address
     * @param  city  Optional parameter: City of the delivery address
     * @param  street  Optional parameter: The street name of the delivery address
     * @return    Returns the TimeframeResponse wrapped in ApiResponse response from the API call
     */
    public CompletableFuture<ApiResponse<TimeframeResponse>> retrieveDeliveryTimeframesAsync(
            final boolean allowSundaySorting,
            final String startDate,
            final String endDate,
            final CountrycodeEnum countryCode,
            final String postalCode,
            final int houseNumber,
            final List<TimeframeOptionsEnum> options,
            final String houseNrExt,
            final String city,
            final String street) {
        try {
            return prepareRetrieveDeliveryTimeframesRequest(allowSundaySorting, startDate, endDate,
            countryCode, postalCode, houseNumber, options, houseNrExt, city, street).executeAsync();
        } catch (Exception e) {
            throw new CompletionException(e);
        }
    }

    /**
     * Builds the ApiCall object for retrieveDeliveryTimeframes.
     */
    private ApiCall<ApiResponse<TimeframeResponse>, ApiException> prepareRetrieveDeliveryTimeframesRequest(
            final boolean allowSundaySorting,
            final String startDate,
            final String endDate,
            final CountrycodeEnum countryCode,
            final String postalCode,
            final int houseNumber,
            final List<TimeframeOptionsEnum> options,
            final String houseNrExt,
            final String city,
            final String street) {
        return new ApiCall.Builder<ApiResponse<TimeframeResponse>, ApiException>()
                .globalConfig(getGlobalConfiguration())
                .requestBuilder(requestBuilder -> requestBuilder
                        .server(Server.POSTNL.value())
                        .path("/shipment/v2_1/calculate/timeframes")
                        .queryParam(param -> param.key("AllowSundaySorting")
                                .value(allowSundaySorting).isRequired(false))
                        .queryParam(param -> param.key("StartDate")
                                .value(startDate))
                        .queryParam(param -> param.key("EndDate")
                                .value(endDate))
                        .queryParam(param -> param.key("CountryCode")
                                .value((countryCode != null) ? countryCode.value() : null))
                        .queryParam(param -> param.key("PostalCode")
                                .value(postalCode))
                        .queryParam(param -> param.key("HouseNumber")
                                .value(houseNumber).isRequired(false))
                        .queryParam(param -> param.key("Options")
                                .value(TimeframeOptionsEnum.toValue(options)))
                        .queryParam(param -> param.key("HouseNrExt")
                                .value(houseNrExt).isRequired(false))
                        .queryParam(param -> param.key("City")
                                .value(city).isRequired(false))
                        .queryParam(param -> param.key("Street")
                                .value(street).isRequired(false))
                        .headerParam(param -> param.key("accept").value("application/json"))
                        .withAuth(auth -> auth
                                .add("APIKeyHeader"))
                        .httpMethod(HttpMethod.GET))
                .responseHandler(responseHandler -> responseHandler
                        .responseClassType(ResponseClassType.API_RESPONSE)
                        .apiResponseDeserializer(
                                response -> ApiHelper.deserialize(response, TimeframeResponse.class))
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
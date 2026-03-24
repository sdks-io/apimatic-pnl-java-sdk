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
import nl.postnl.api.exceptions.MethodNotAllowedOnlyGetException;
import nl.postnl.api.exceptions.TooManyRequestsException;
import nl.postnl.api.exceptions.UnauthorizedException;
import nl.postnl.api.http.request.HttpMethod;
import nl.postnl.api.http.response.ApiResponse;
import nl.postnl.api.models.LanguageEnum;
import nl.postnl.api.models.ShippingstatusResponse;
import nl.postnl.api.models.ShippingstatusResponseSignature;
import nl.postnl.api.models.ShippingstatusResponseUpdatedShipment;

/**
 * This class lists all the endpoints of the groups.
 */
public final class ShippingStatusController extends BaseController {

    /**
     * Initializes the controller.
     * @param globalConfig    Configurations added in client.
     */
    public ShippingStatusController(GlobalConfiguration globalConfig) {
        super(globalConfig);
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v2/status/barcode/3SDEVC172649258" \\ -H "Accept:
     * application/json" \\ -H "apikey: APIKEY-HERE" \\ ```.
     * @param  barcode  Required parameter: Barcode of the shipment. This is a unique value.
     * @param  detail  Optional parameter: Option to include old statuses in the response
     * @param  language  Optional parameter: Language of the returned shipment and status
     *         descriptions (default is Dutch).
     * @param  maxDays  Optional parameter: Limit the number of days that will be searched (decrease
     *         this amount for better performance).
     * @return    Returns the ShippingstatusResponse wrapped in ApiResponse response from the API call
     * @throws    ApiException    Represents error response from the server.
     * @throws    IOException    Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<ShippingstatusResponse> getStatusByBarcode(
            final String barcode,
            final Boolean detail,
            final LanguageEnum language,
            final String maxDays) throws ApiException, IOException {
        return prepareGetStatusByBarcodeRequest(barcode, detail, language, maxDays).execute();
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v2/status/barcode/3SDEVC172649258" \\ -H "Accept:
     * application/json" \\ -H "apikey: APIKEY-HERE" \\ ```.
     * @param  barcode  Required parameter: Barcode of the shipment. This is a unique value.
     * @param  detail  Optional parameter: Option to include old statuses in the response
     * @param  language  Optional parameter: Language of the returned shipment and status
     *         descriptions (default is Dutch).
     * @param  maxDays  Optional parameter: Limit the number of days that will be searched (decrease
     *         this amount for better performance).
     * @return    Returns the ShippingstatusResponse wrapped in ApiResponse response from the API call
     */
    public CompletableFuture<ApiResponse<ShippingstatusResponse>> getStatusByBarcodeAsync(
            final String barcode,
            final Boolean detail,
            final LanguageEnum language,
            final String maxDays) {
        try {
            return prepareGetStatusByBarcodeRequest(barcode, detail, language, maxDays).executeAsync();
        } catch (Exception e) {
            throw new CompletionException(e);
        }
    }

    /**
     * Builds the ApiCall object for getStatusByBarcode.
     */
    private ApiCall<ApiResponse<ShippingstatusResponse>, ApiException> prepareGetStatusByBarcodeRequest(
            final String barcode,
            final Boolean detail,
            final LanguageEnum language,
            final String maxDays) {
        return new ApiCall.Builder<ApiResponse<ShippingstatusResponse>, ApiException>()
                .globalConfig(getGlobalConfiguration())
                .requestBuilder(requestBuilder -> requestBuilder
                        .server(Server.POSTNL.value())
                        .path("/shipment/v2/status/barcode/{barcode}")
                        .queryParam(param -> param.key("detail")
                                .value((detail != null) ? detail : false).isRequired(false))
                        .queryParam(param -> param.key("language")
                                .value((language != null) ? language.value() : null).isRequired(false))
                        .queryParam(param -> param.key("maxDays")
                                .value(maxDays).isRequired(false))
                        .templateParam(param -> param.key("barcode").value(barcode)
                                .shouldEncode(true))
                        .headerParam(param -> param.key("accept").value("application/json"))
                        .withAuth(auth -> auth
                                .add("APIKeyHeader"))
                        .httpMethod(HttpMethod.GET))
                .responseHandler(responseHandler -> responseHandler
                        .responseClassType(ResponseClassType.API_RESPONSE)
                        .apiResponseDeserializer(
                                response -> ApiHelper.deserialize(response, ShippingstatusResponse.class))
                        .nullify404(false)
                        .localErrorCase("400",
                                 ErrorCase.setReason("Invalid request",
                                (reason, context) -> new InternalServerErrorException(reason, context)))
                        .localErrorCase("401",
                                 ErrorCase.setReason("Invalid apikey",
                                (reason, context) -> new UnauthorizedException(reason, context)))
                        .localErrorCase("405",
                                 ErrorCase.setReason("Method not allowed",
                                (reason, context) -> new MethodNotAllowedOnlyGetException(reason, context)))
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
     * "https://api-sandbox.postnl.nl/shipment/v2/status/reference?detail=true&amp;language=NL&amp;customerCode={{CustomerCode}}&amp;customerNumber={{CustomerNumber}}&amp;reference=REF98173245876329"
     * \\ -H "Accept: application/json" \\ -H "apikey: APIKEY-HERE" ```.
     * @param  customerCode  Required parameter: Customer code as known at PostNL Pakketten
     * @param  customerNumber  Required parameter: Customer number as known at PostNL Pakketten
     * @param  referenceId  Required parameter: The customer reference belonging to the shipment
     * @param  detail  Optional parameter: Option to include old statuses in the response
     * @param  language  Optional parameter: Language of the returned shipment and status
     *         descriptions (default is Dutch).
     * @param  maxDays  Optional parameter: Limit the number of days that will be searched (decrease
     *         this amount for better performance). By default this is 90 days in the past.
     * @return    Returns the ShippingstatusResponse wrapped in ApiResponse response from the API call
     * @throws    ApiException    Represents error response from the server.
     * @throws    IOException    Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<ShippingstatusResponse> getStatusByReference(
            final String customerCode,
            final String customerNumber,
            final String referenceId,
            final Boolean detail,
            final LanguageEnum language,
            final String maxDays) throws ApiException, IOException {
        return prepareGetStatusByReferenceRequest(customerCode, customerNumber, referenceId, detail,
                language, maxDays).execute();
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v2/status/reference?detail=true&amp;language=NL&amp;customerCode={{CustomerCode}}&amp;customerNumber={{CustomerNumber}}&amp;reference=REF98173245876329"
     * \\ -H "Accept: application/json" \\ -H "apikey: APIKEY-HERE" ```.
     * @param  customerCode  Required parameter: Customer code as known at PostNL Pakketten
     * @param  customerNumber  Required parameter: Customer number as known at PostNL Pakketten
     * @param  referenceId  Required parameter: The customer reference belonging to the shipment
     * @param  detail  Optional parameter: Option to include old statuses in the response
     * @param  language  Optional parameter: Language of the returned shipment and status
     *         descriptions (default is Dutch).
     * @param  maxDays  Optional parameter: Limit the number of days that will be searched (decrease
     *         this amount for better performance). By default this is 90 days in the past.
     * @return    Returns the ShippingstatusResponse wrapped in ApiResponse response from the API call
     */
    public CompletableFuture<ApiResponse<ShippingstatusResponse>> getStatusByReferenceAsync(
            final String customerCode,
            final String customerNumber,
            final String referenceId,
            final Boolean detail,
            final LanguageEnum language,
            final String maxDays) {
        try {
            return prepareGetStatusByReferenceRequest(customerCode, customerNumber, referenceId, detail,
            language, maxDays).executeAsync();
        } catch (Exception e) {
            throw new CompletionException(e);
        }
    }

    /**
     * Builds the ApiCall object for getStatusByReference.
     */
    private ApiCall<ApiResponse<ShippingstatusResponse>, ApiException> prepareGetStatusByReferenceRequest(
            final String customerCode,
            final String customerNumber,
            final String referenceId,
            final Boolean detail,
            final LanguageEnum language,
            final String maxDays) {
        return new ApiCall.Builder<ApiResponse<ShippingstatusResponse>, ApiException>()
                .globalConfig(getGlobalConfiguration())
                .requestBuilder(requestBuilder -> requestBuilder
                        .server(Server.POSTNL.value())
                        .path("/shipment/v2/status/reference/{referenceId}")
                        .queryParam(param -> param.key("customerCode")
                                .value(customerCode))
                        .queryParam(param -> param.key("customerNumber")
                                .value(customerNumber))
                        .queryParam(param -> param.key("detail")
                                .value((detail != null) ? detail : false).isRequired(false))
                        .queryParam(param -> param.key("language")
                                .value((language != null) ? language.value() : null).isRequired(false))
                        .queryParam(param -> param.key("maxDays")
                                .value(maxDays).isRequired(false))
                        .templateParam(param -> param.key("referenceId").value(referenceId)
                                .shouldEncode(true))
                        .headerParam(param -> param.key("accept").value("application/json"))
                        .withAuth(auth -> auth
                                .add("APIKeyHeader"))
                        .httpMethod(HttpMethod.GET))
                .responseHandler(responseHandler -> responseHandler
                        .responseClassType(ResponseClassType.API_RESPONSE)
                        .apiResponseDeserializer(
                                response -> ApiHelper.deserialize(response, ShippingstatusResponse.class))
                        .nullify404(false)
                        .localErrorCase("400",
                                 ErrorCase.setReason("Invalid request",
                                (reason, context) -> new InternalServerErrorException(reason, context)))
                        .localErrorCase("401",
                                 ErrorCase.setReason("Invalid apikey",
                                (reason, context) -> new UnauthorizedException(reason, context)))
                        .localErrorCase("405",
                                 ErrorCase.setReason("Method not allowed",
                                (reason, context) -> new MethodNotAllowedOnlyGetException(reason, context)))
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
     * "https://api-sandbox.postnl.nl/shipment/v2/status/signature/3SDEVC172649258" \\ -H "Accept:
     * application/json" \\ -H "apikey: APIKEY-HERE" ```.
     * @param  barcode  Required parameter: Barcode of the shipment
     * @return    Returns the ShippingstatusResponseSignature wrapped in ApiResponse response from the API call
     * @throws    ApiException    Represents error response from the server.
     * @throws    IOException    Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<ShippingstatusResponseSignature> getShipmentSignature(
            final String barcode) throws ApiException, IOException {
        return prepareGetShipmentSignatureRequest(barcode).execute();
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v2/status/signature/3SDEVC172649258" \\ -H "Accept:
     * application/json" \\ -H "apikey: APIKEY-HERE" ```.
     * @param  barcode  Required parameter: Barcode of the shipment
     * @return    Returns the ShippingstatusResponseSignature wrapped in ApiResponse response from the API call
     */
    public CompletableFuture<ApiResponse<ShippingstatusResponseSignature>> getShipmentSignatureAsync(
            final String barcode) {
        try {
            return prepareGetShipmentSignatureRequest(barcode).executeAsync();
        } catch (Exception e) {
            throw new CompletionException(e);
        }
    }

    /**
     * Builds the ApiCall object for getShipmentSignature.
     */
    private ApiCall<ApiResponse<ShippingstatusResponseSignature>, ApiException> prepareGetShipmentSignatureRequest(
            final String barcode) {
        return new ApiCall.Builder<ApiResponse<ShippingstatusResponseSignature>, ApiException>()
                .globalConfig(getGlobalConfiguration())
                .requestBuilder(requestBuilder -> requestBuilder
                        .server(Server.POSTNL.value())
                        .path("/shipment/v2/status/signature/{barcode}")
                        .templateParam(param -> param.key("barcode").value(barcode)
                                .shouldEncode(true))
                        .headerParam(param -> param.key("accept").value("application/json"))
                        .withAuth(auth -> auth
                                .add("APIKeyHeader"))
                        .httpMethod(HttpMethod.GET))
                .responseHandler(responseHandler -> responseHandler
                        .responseClassType(ResponseClassType.API_RESPONSE)
                        .apiResponseDeserializer(
                                response -> ApiHelper.deserialize(response, ShippingstatusResponseSignature.class))
                        .nullify404(false)
                        .localErrorCase("400",
                                 ErrorCase.setReason("Invalid request",
                                (reason, context) -> new InternalServerErrorException(reason, context)))
                        .localErrorCase("401",
                                 ErrorCase.setReason("Invalid apikey",
                                (reason, context) -> new UnauthorizedException(reason, context)))
                        .localErrorCase("405",
                                 ErrorCase.setReason("Method not allowed",
                                (reason, context) -> new MethodNotAllowedOnlyGetException(reason, context)))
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
     * "https://api-sandbox.postnl.nl/shipment/v2/status/11223344/updatedshipments?period=2022-12-25T10:00:00&amp;period=2022-12-25T10:12:00"
     * \\ -H "Accept: application/json" \\ -H "apikey: APIKEY-HERE" \\ ```.
     * @param  customernumber  Required parameter: Your customer number
     * @param  period  Optional parameter: Optional array which defines a specific period in which
     *         to return updated shipments. For optimal results, schedule calls at a frequency
     *         between 5-15 minutes and align the requested period accordingly to ensure complete
     *         coverage of past updates. Shorter periods yield improved response times. The API
     *         accommodates a maximum requested period of 2 hours, granting access to shipment data
     *         up to 48 hours in the past. Please use the following format: YYYY-MM-DDTHH:MM:SS and
     *         repeat this variable to define the period (e.g.
     *         /updatedshipments?period=2022-11-07T12:00:00.000&amp;period=2022-11-07T12:05:00.000).
     * @return    Returns the List of ShippingstatusResponseUpdatedShipment wrapped in ApiResponse response from the API call
     * @throws    ApiException    Represents error response from the server.
     * @throws    IOException    Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<List<ShippingstatusResponseUpdatedShipment>> getUpdatedStatusByCustomerNumber(
            final String customernumber,
            final List<String> period) throws ApiException, IOException {
        return prepareGetUpdatedStatusByCustomerNumberRequest(customernumber, period).execute();
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v2/status/11223344/updatedshipments?period=2022-12-25T10:00:00&amp;period=2022-12-25T10:12:00"
     * \\ -H "Accept: application/json" \\ -H "apikey: APIKEY-HERE" \\ ```.
     * @param  customernumber  Required parameter: Your customer number
     * @param  period  Optional parameter: Optional array which defines a specific period in which
     *         to return updated shipments. For optimal results, schedule calls at a frequency
     *         between 5-15 minutes and align the requested period accordingly to ensure complete
     *         coverage of past updates. Shorter periods yield improved response times. The API
     *         accommodates a maximum requested period of 2 hours, granting access to shipment data
     *         up to 48 hours in the past. Please use the following format: YYYY-MM-DDTHH:MM:SS and
     *         repeat this variable to define the period (e.g.
     *         /updatedshipments?period=2022-11-07T12:00:00.000&amp;period=2022-11-07T12:05:00.000).
     * @return    Returns the List of ShippingstatusResponseUpdatedShipment wrapped in ApiResponse response from the API call
     */
    public CompletableFuture<ApiResponse<List<ShippingstatusResponseUpdatedShipment>>> getUpdatedStatusByCustomerNumberAsync(
            final String customernumber,
            final List<String> period) {
        try {
            return prepareGetUpdatedStatusByCustomerNumberRequest(customernumber, period).executeAsync();
        } catch (Exception e) {
            throw new CompletionException(e);
        }
    }

    /**
     * Builds the ApiCall object for getUpdatedStatusByCustomerNumber.
     */
    private ApiCall<ApiResponse<List<ShippingstatusResponseUpdatedShipment>>, ApiException> prepareGetUpdatedStatusByCustomerNumberRequest(
            final String customernumber,
            final List<String> period) {
        return new ApiCall.Builder<ApiResponse<List<ShippingstatusResponseUpdatedShipment>>, ApiException>()
                .globalConfig(getGlobalConfiguration())
                .requestBuilder(requestBuilder -> requestBuilder
                        .server(Server.POSTNL.value())
                        .path("/shipment/v2/status/{customernumber}/updatedshipments")
                        .queryParam(param -> param.key("period")
                                .value(period).isRequired(false))
                        .templateParam(param -> param.key("customernumber").value(customernumber)
                                .shouldEncode(true))
                        .headerParam(param -> param.key("accept").value("application/json"))
                        .withAuth(auth -> auth
                                .add("APIKeyHeader"))
                        .httpMethod(HttpMethod.GET))
                .responseHandler(responseHandler -> responseHandler
                        .responseClassType(ResponseClassType.API_RESPONSE)
                        .apiResponseDeserializer(
                                response -> ApiHelper.deserializeArray(response,
                                        ShippingstatusResponseUpdatedShipment[].class))
                        .nullify404(false)
                        .localErrorCase("400",
                                 ErrorCase.setReason("Invalid request",
                                (reason, context) -> new InternalServerErrorException(reason, context)))
                        .localErrorCase("401",
                                 ErrorCase.setReason("Invalid apikey",
                                (reason, context) -> new UnauthorizedException(reason, context)))
                        .localErrorCase("405",
                                 ErrorCase.setReason("Method not allowed",
                                (reason, context) -> new MethodNotAllowedOnlyGetException(reason, context)))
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
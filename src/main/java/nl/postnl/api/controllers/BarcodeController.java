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
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import nl.postnl.api.ApiHelper;
import nl.postnl.api.Server;
import nl.postnl.api.exceptions.ApiException;
import nl.postnl.api.exceptions.BarcodeResponseInvalidException;
import nl.postnl.api.exceptions.InternalServerErrorException;
import nl.postnl.api.exceptions.MethodNotAllowedOnlyGetPostException;
import nl.postnl.api.exceptions.TooManyRequestsException;
import nl.postnl.api.exceptions.UnauthorizedException;
import nl.postnl.api.http.request.HttpMethod;
import nl.postnl.api.http.response.ApiResponse;
import nl.postnl.api.models.BarcodeResponse;
import nl.postnl.api.models.TypeEnum;

/**
 * This class lists all the endpoints of the groups.
 */
public final class BarcodeController extends BaseController {

    /**
     * Initializes the controller.
     * @param globalConfig    Configurations added in client.
     */
    public BarcodeController(GlobalConfiguration globalConfig) {
        super(globalConfig);
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v1_1/barcode?CustomerCode=DEVC&amp;CustomerNumber=11223344&amp;Type=3S&amp;Serie=000000000-999999999&amp;amp"
     * \\ -H "Accept: application/json" \\ -H "apikey: APIKEY-HERE" ```.
     * @param  customerCode  Required parameter: The customer code for which you want a barcode to
     *         be generated
     * @param  customerNumber  Required parameter: The customer code for which you want a barcode to
     *         be generated
     * @param  type  Required parameter: The barcode type that you want to be generated
     * @param  serie  Optional parameter: Barcode serie in the format '###000000-###000000', for
     *         example 100000-20000. The range must consist of a minimal difference of 100.000. It
     *         is allowed to add extra leading zeros at the beginning of the serie. See
     *         [Guidelines](https://developer.postnl.nl/docs/#/http/api-endpoints/send-track/barcode/guidelines)
     *         for more information.
     * @param  range  Optional parameter: Only used for International Mail and Packet products
     *         (PEPS) shipments (with type LA, RI, UE). Identifying the issuing postal
     *         administration's country (NL in this case).
     * @return    Returns the BarcodeResponse wrapped in ApiResponse response from the API call
     * @throws    ApiException    Represents error response from the server.
     * @throws    IOException    Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<BarcodeResponse> generateBarcode(
            final String customerCode,
            final String customerNumber,
            final TypeEnum type,
            final String serie,
            final String range) throws ApiException, IOException {
        return prepareGenerateBarcodeRequest(customerCode, customerNumber, type, serie,
                range).execute();
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v1_1/barcode?CustomerCode=DEVC&amp;CustomerNumber=11223344&amp;Type=3S&amp;Serie=000000000-999999999&amp;amp"
     * \\ -H "Accept: application/json" \\ -H "apikey: APIKEY-HERE" ```.
     * @param  customerCode  Required parameter: The customer code for which you want a barcode to
     *         be generated
     * @param  customerNumber  Required parameter: The customer code for which you want a barcode to
     *         be generated
     * @param  type  Required parameter: The barcode type that you want to be generated
     * @param  serie  Optional parameter: Barcode serie in the format '###000000-###000000', for
     *         example 100000-20000. The range must consist of a minimal difference of 100.000. It
     *         is allowed to add extra leading zeros at the beginning of the serie. See
     *         [Guidelines](https://developer.postnl.nl/docs/#/http/api-endpoints/send-track/barcode/guidelines)
     *         for more information.
     * @param  range  Optional parameter: Only used for International Mail and Packet products
     *         (PEPS) shipments (with type LA, RI, UE). Identifying the issuing postal
     *         administration's country (NL in this case).
     * @return    Returns the BarcodeResponse wrapped in ApiResponse response from the API call
     */
    public CompletableFuture<ApiResponse<BarcodeResponse>> generateBarcodeAsync(
            final String customerCode,
            final String customerNumber,
            final TypeEnum type,
            final String serie,
            final String range) {
        try {
            return prepareGenerateBarcodeRequest(customerCode, customerNumber, type, serie,
            range).executeAsync();
        } catch (Exception e) {
            throw new CompletionException(e);
        }
    }

    /**
     * Builds the ApiCall object for generateBarcode.
     */
    private ApiCall<ApiResponse<BarcodeResponse>, ApiException> prepareGenerateBarcodeRequest(
            final String customerCode,
            final String customerNumber,
            final TypeEnum type,
            final String serie,
            final String range) {
        return new ApiCall.Builder<ApiResponse<BarcodeResponse>, ApiException>()
                .globalConfig(getGlobalConfiguration())
                .requestBuilder(requestBuilder -> requestBuilder
                        .server(Server.POSTNL.value())
                        .path("/shipment/v1_1/barcode")
                        .queryParam(param -> param.key("CustomerCode")
                                .value(customerCode))
                        .queryParam(param -> param.key("CustomerNumber")
                                .value(customerNumber))
                        .queryParam(param -> param.key("Type")
                                .value((type != null) ? type.value() : null))
                        .queryParam(param -> param.key("Serie")
                                .value(serie).isRequired(false))
                        .queryParam(param -> param.key("Range")
                                .value(range).isRequired(false))
                        .headerParam(param -> param.key("accept").value("application/json"))
                        .withAuth(auth -> auth
                                .add("APIKeyHeader"))
                        .httpMethod(HttpMethod.GET))
                .responseHandler(responseHandler -> responseHandler
                        .responseClassType(ResponseClassType.API_RESPONSE)
                        .apiResponseDeserializer(
                                response -> ApiHelper.deserialize(response, BarcodeResponse.class))
                        .nullify404(false)
                        .localErrorCase("400",
                                 ErrorCase.setReason("Invalid request",
                                (reason, context) -> new BarcodeResponseInvalidException(reason, context)))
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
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
import nl.postnl.api.exceptions.PostalcodeCheckResponseInvalidException;
import nl.postnl.api.exceptions.TooManyRequestsException;
import nl.postnl.api.exceptions.UnauthorizedException;
import nl.postnl.api.http.request.HttpMethod;
import nl.postnl.api.http.response.ApiResponse;
import nl.postnl.api.models.PostalcodeCheckAddress;

/**
 * This class lists all the endpoints of the groups.
 */
public final class PostalcodecheckController extends BaseController {

    /**
     * Initializes the controller.
     * @param globalConfig    Configurations added in client.
     */
    public PostalcodecheckController(GlobalConfiguration globalConfig) {
        super(globalConfig);
    }

    /**
     * Please note that this API is not available on the sandbox environment. Request example: ```
     * curl -X GET
     * "https://api.postnl.nl/shipment/checkout/v1/postalcodecheck?postalcode=3571ZZ&amp;housenumber=74&amp;housenumberaddition=bis"
     * \\ -H "Accept: application/json" \\ -H "apikey: APIKEY-HERE" ```.
     * @param  postalcode  Required parameter:
     * @param  housenumber  Required parameter:
     * @param  housenumberaddition  Optional parameter:
     * @return    Returns the List of PostalcodeCheckAddress wrapped in ApiResponse response from the API call
     * @throws    ApiException    Represents error response from the server.
     * @throws    IOException    Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<List<PostalcodeCheckAddress>> checkoutPostalcodeCheck(
            final String postalcode,
            final String housenumber,
            final String housenumberaddition) throws ApiException, IOException {
        return prepareCheckoutPostalcodeCheckRequest(postalcode, housenumber,
                housenumberaddition).execute();
    }

    /**
     * Please note that this API is not available on the sandbox environment. Request example: ```
     * curl -X GET
     * "https://api.postnl.nl/shipment/checkout/v1/postalcodecheck?postalcode=3571ZZ&amp;housenumber=74&amp;housenumberaddition=bis"
     * \\ -H "Accept: application/json" \\ -H "apikey: APIKEY-HERE" ```.
     * @param  postalcode  Required parameter:
     * @param  housenumber  Required parameter:
     * @param  housenumberaddition  Optional parameter:
     * @return    Returns the List of PostalcodeCheckAddress wrapped in ApiResponse response from the API call
     */
    public CompletableFuture<ApiResponse<List<PostalcodeCheckAddress>>> checkoutPostalcodeCheckAsync(
            final String postalcode,
            final String housenumber,
            final String housenumberaddition) {
        try {
            return prepareCheckoutPostalcodeCheckRequest(postalcode, housenumber,
            housenumberaddition).executeAsync();
        } catch (Exception e) {
            throw new CompletionException(e);
        }
    }

    /**
     * Builds the ApiCall object for checkoutPostalcodeCheck.
     */
    private ApiCall<ApiResponse<List<PostalcodeCheckAddress>>, ApiException> prepareCheckoutPostalcodeCheckRequest(
            final String postalcode,
            final String housenumber,
            final String housenumberaddition) {
        return new ApiCall.Builder<ApiResponse<List<PostalcodeCheckAddress>>, ApiException>()
                .globalConfig(getGlobalConfiguration())
                .requestBuilder(requestBuilder -> requestBuilder
                        .server(Server.POSTNL.value())
                        .path("/shipment/checkout/v1/postalcodecheck")
                        .queryParam(param -> param.key("postalcode")
                                .value(postalcode))
                        .queryParam(param -> param.key("housenumber")
                                .value(housenumber))
                        .queryParam(param -> param.key("housenumberaddition")
                                .value(housenumberaddition).isRequired(false))
                        .headerParam(param -> param.key("accept").value("application/json"))
                        .withAuth(auth -> auth
                                .add("APIKeyHeader"))
                        .httpMethod(HttpMethod.GET))
                .responseHandler(responseHandler -> responseHandler
                        .responseClassType(ResponseClassType.API_RESPONSE)
                        .apiResponseDeserializer(
                                response -> ApiHelper.deserializeArray(response,
                                        PostalcodeCheckAddress[].class))
                        .nullify404(false)
                        .localErrorCase("400",
                                 ErrorCase.setReason("Bad request",
                                (reason, context) -> new PostalcodeCheckResponseInvalidException(reason, context)))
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
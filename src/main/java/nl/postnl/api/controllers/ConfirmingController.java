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
import nl.postnl.api.exceptions.ConfirmingResponseErrorException;
import nl.postnl.api.exceptions.InternalServerErrorException;
import nl.postnl.api.exceptions.MethodNotAllowedOnlyGetPostException;
import nl.postnl.api.exceptions.TooManyRequestsException;
import nl.postnl.api.exceptions.UnauthorizedException;
import nl.postnl.api.http.request.HttpMethod;
import nl.postnl.api.http.response.ApiResponse;
import nl.postnl.api.models.ConfirmingRequest;
import nl.postnl.api.models.ConfirmingResponse;

/**
 * This class lists all the endpoints of the groups.
 */
public final class ConfirmingController extends BaseController {

    /**
     * Initializes the controller.
     * @param globalConfig    Configurations added in client.
     */
    public ConfirmingController(GlobalConfiguration globalConfig) {
        super(globalConfig);
    }

    /**
     * @param  body  Required parameter:
     * @return    Returns the ConfirmingResponse wrapped in ApiResponse response from the API call
     * @throws    ApiException    Represents error response from the server.
     * @throws    IOException    Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<ConfirmingResponse> confirmShipment(
            final ConfirmingRequest body) throws ApiException, IOException {
        return prepareConfirmShipmentRequest(body).execute();
    }

    /**
     * @param  body  Required parameter:
     * @return    Returns the ConfirmingResponse wrapped in ApiResponse response from the API call
     */
    public CompletableFuture<ApiResponse<ConfirmingResponse>> confirmShipmentAsync(
            final ConfirmingRequest body) {
        try {
            return prepareConfirmShipmentRequest(body).executeAsync();
        } catch (Exception e) {
            throw new CompletionException(e);
        }
    }

    /**
     * Builds the ApiCall object for confirmShipment.
     */
    private ApiCall<ApiResponse<ConfirmingResponse>, ApiException> prepareConfirmShipmentRequest(
            final ConfirmingRequest body) {
        return new ApiCall.Builder<ApiResponse<ConfirmingResponse>, ApiException>()
                .globalConfig(getGlobalConfiguration())
                .requestBuilder(requestBuilder -> requestBuilder
                        .server(Server.POSTNL.value())
                        .path("/shipment/v2/confirm")
                        .bodyParam(param -> param.value(body))
                        .bodySerializer(() ->  ApiHelper.serialize(body))
                        .headerParam(param -> param.key("Content-Type")
                                .value("application/json").isRequired(false))
                        .headerParam(param -> param.key("accept").value("application/json"))
                        .withAuth(auth -> auth
                                .add("APIKeyHeader"))
                        .httpMethod(HttpMethod.POST))
                .responseHandler(responseHandler -> responseHandler
                        .responseClassType(ResponseClassType.API_RESPONSE)
                        .apiResponseDeserializer(
                                response -> ApiHelper.deserialize(response, ConfirmingResponse.class))
                        .nullify404(false)
                        .localErrorCase("400",
                                 ErrorCase.setReason("Error payload",
                                (reason, context) -> new ConfirmingResponseErrorException(reason, context)))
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
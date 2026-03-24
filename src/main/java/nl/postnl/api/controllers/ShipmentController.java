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
import nl.postnl.api.exceptions.InternalServerErrorException;
import nl.postnl.api.exceptions.LabellingResponseInvalidException;
import nl.postnl.api.exceptions.MethodNotAllowedOnlyPostException;
import nl.postnl.api.exceptions.TooManyRequestsException;
import nl.postnl.api.exceptions.UnauthorizedException;
import nl.postnl.api.http.request.HttpMethod;
import nl.postnl.api.http.response.ApiResponse;
import nl.postnl.api.models.LabellingRequest;
import nl.postnl.api.models.LabellingResponse;

/**
 * This class lists all the endpoints of the groups.
 */
public final class ShipmentController extends BaseController {

    /**
     * Initializes the controller.
     * @param globalConfig    Configurations added in client.
     */
    public ShipmentController(GlobalConfiguration globalConfig) {
        super(globalConfig);
    }

    /**
     * @param  body  Required parameter:
     * @param  confirm  Optional parameter: With the Confirm boolean in the request, you can
     *         determine if you want to confirm the shipment in the same call or not. If the Boolean
     *         variable is true the shipment will be preannounced. If this is set to false, then an
     *         additional Confirming API request needs to be made.
     * @return    Returns the LabellingResponse wrapped in ApiResponse response from the API call
     * @throws    ApiException    Represents error response from the server.
     * @throws    IOException    Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<LabellingResponse> generateShipmentLabel(
            final LabellingRequest body,
            final Boolean confirm) throws ApiException, IOException {
        return prepareGenerateShipmentLabelRequest(body, confirm).execute();
    }

    /**
     * @param  body  Required parameter:
     * @param  confirm  Optional parameter: With the Confirm boolean in the request, you can
     *         determine if you want to confirm the shipment in the same call or not. If the Boolean
     *         variable is true the shipment will be preannounced. If this is set to false, then an
     *         additional Confirming API request needs to be made.
     * @return    Returns the LabellingResponse wrapped in ApiResponse response from the API call
     */
    public CompletableFuture<ApiResponse<LabellingResponse>> generateShipmentLabelAsync(
            final LabellingRequest body,
            final Boolean confirm) {
        try {
            return prepareGenerateShipmentLabelRequest(body, confirm).executeAsync();
        } catch (Exception e) {
            throw new CompletionException(e);
        }
    }

    /**
     * Builds the ApiCall object for generateShipmentLabel.
     */
    private ApiCall<ApiResponse<LabellingResponse>, ApiException> prepareGenerateShipmentLabelRequest(
            final LabellingRequest body,
            final Boolean confirm) {
        return new ApiCall.Builder<ApiResponse<LabellingResponse>, ApiException>()
                .globalConfig(getGlobalConfiguration())
                .requestBuilder(requestBuilder -> requestBuilder
                        .server(Server.POSTNL.value())
                        .path("/shipment/v2_2/label")
                        .bodyParam(param -> param.value(body))
                        .bodySerializer(() ->  ApiHelper.serialize(body))
                        .queryParam(param -> param.key("confirm")
                                .value((confirm != null) ? confirm : true).isRequired(false))
                        .headerParam(param -> param.key("Content-Type")
                                .value("application/json").isRequired(false))
                        .headerParam(param -> param.key("accept").value("application/json"))
                        .withAuth(auth -> auth
                                .add("APIKeyHeader"))
                        .httpMethod(HttpMethod.POST))
                .responseHandler(responseHandler -> responseHandler
                        .responseClassType(ResponseClassType.API_RESPONSE)
                        .apiResponseDeserializer(
                                response -> ApiHelper.deserialize(response, LabellingResponse.class))
                        .nullify404(false)
                        .localErrorCase("400",
                                 ErrorCase.setReason("Error payload",
                                (reason, context) -> new LabellingResponseInvalidException(reason, context)))
                        .localErrorCase("401",
                                 ErrorCase.setReason("Invalid apikey",
                                (reason, context) -> new UnauthorizedException(reason, context)))
                        .localErrorCase("405",
                                 ErrorCase.setReason("Method not allowed",
                                (reason, context) -> new MethodNotAllowedOnlyPostException(reason, context)))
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
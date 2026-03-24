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
import nl.postnl.api.models.DeliverydateDeliveryResponse;
import nl.postnl.api.models.DeliverydateOptionEnum;
import nl.postnl.api.models.DeliverydateShippingResponse;
import nl.postnl.api.models.OriginCountryCodeEnum;

/**
 * This class lists all the endpoints of the groups.
 */
public final class DeliverydateController extends BaseController {

    /**
     * Initializes the controller.
     * @param globalConfig    Configurations added in client.
     */
    public DeliverydateController(GlobalConfiguration globalConfig) {
        super(globalConfig);
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v2_2/calculate/date/delivery?ShippingDate=29-05-2022+14%3A00%3A00&amp;ShippingDuration=1&amp;CutOffTime=17%3A00%3A00&amp;PostalCode=2132WT&amp;CountryCode=NL&amp;City=Hoofddorp&amp;Street=Siriusdreef&amp;HouseNumber=42&amp;HouseNrExt=A"
     * \\ -H "Accept: application/json" \\ -H "apikey: APIKEY-HERE" ```.
     * @param  shippingDate  Required parameter: Date/time of preparing the shipment for sending.
     *         Format: dd-MM-yyyy hh:mm:ss
     * @param  shippingDuration  Required parameter: The duration it takes for the shipment to be
     *         delivered to PostNL in days. A value of 1 means that the parcel will be delivered to
     *         PostNL on the same day as the date specified in ShippingDate. A value of 2 means the
     *         parcel will arrive at PostNL a day later etc.
     * @param  cutOffTime  Required parameter: Default cutoff time
     * @param  postalCode  Required parameter: Zipcode of the destination address
     * @param  countryCode  Required parameter: The ISO2 destination country code
     * @param  options  Required parameter: The delivery options that you want to take into account
     *         when calculating the expected delivery date
     * @param  originCountryCode  Optional parameter: The ISO2 origin country code
     * @param  city  Optional parameter: City of the destination address
     * @param  street  Optional parameter: The street name of the destination address.
     * @param  houseNumber  Optional parameter: The house number of the destination address
     * @param  houseNrExt  Optional parameter: House number extension of the delivery address
     * @param  cutOffTimeMonday  Optional parameter: Overrides default cutoff time specified in the
     *         CutOffTime parameter for mondays specifically
     * @param  availableMonday  Optional parameter: Specifies if you are available to ship to PostNL
     *         on mondays
     * @param  cutOffTimeTuesday  Optional parameter: Overrides default cutoff time specified in the
     *         CutOffTime parameter for tuesdays specifically
     * @param  availableTuesday  Optional parameter: Specifies if you are available to ship to
     *         PostNL on tuesdays
     * @param  cutOffTimeWednesday  Optional parameter: Overrides default cutoff time specified in
     *         the CutOffTime parameter for wednesdays specifically
     * @param  availableWednesday  Optional parameter: Specifies if you are available to ship to
     *         PostNL on wednesdays
     * @param  cutOffTimeThursday  Optional parameter: Overrides default cutoff time specified in
     *         the CutOffTime parameter for thursdays specifically
     * @param  availableThursday  Optional parameter: Specifies if you are available to ship to
     *         PostNL on thursdays
     * @param  cutOffTimeFriday  Optional parameter: Overrides default cutoff time specified in the
     *         CutOffTime parameter for fridays specifically
     * @param  availableFriday  Optional parameter: Specifies if you are available to ship to PostNL
     *         on fridays
     * @param  cutOffTimeSaturday  Optional parameter: Overrides default cutoff time specified in
     *         the CutOffTime parameter for saturdays specifically
     * @param  availableSaturday  Optional parameter: Specifies if you are available to ship to
     *         PostNL on saturdays
     * @param  cutOffTimeSunday  Optional parameter: Overrides default cutoff time specified in the
     *         CutOffTime parameter for sundays specifically
     * @param  availableSunday  Optional parameter: Specifies if you are available to ship to PostNL
     *         on sundays
     * @return    Returns the DeliverydateDeliveryResponse wrapped in ApiResponse response from the API call
     * @throws    ApiException    Represents error response from the server.
     * @throws    IOException    Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<DeliverydateDeliveryResponse> calculateDeliveryDate(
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
            final Boolean availableSunday) throws ApiException, IOException {
        return prepareCalculateDeliveryDateRequest(shippingDate, shippingDuration, cutOffTime,
                postalCode, countryCode, options, originCountryCode, city, street, houseNumber,
                houseNrExt, cutOffTimeMonday, availableMonday, cutOffTimeTuesday, availableTuesday,
                cutOffTimeWednesday, availableWednesday, cutOffTimeThursday, availableThursday,
                cutOffTimeFriday, availableFriday, cutOffTimeSaturday, availableSaturday,
                cutOffTimeSunday, availableSunday).execute();
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v2_2/calculate/date/delivery?ShippingDate=29-05-2022+14%3A00%3A00&amp;ShippingDuration=1&amp;CutOffTime=17%3A00%3A00&amp;PostalCode=2132WT&amp;CountryCode=NL&amp;City=Hoofddorp&amp;Street=Siriusdreef&amp;HouseNumber=42&amp;HouseNrExt=A"
     * \\ -H "Accept: application/json" \\ -H "apikey: APIKEY-HERE" ```.
     * @param  shippingDate  Required parameter: Date/time of preparing the shipment for sending.
     *         Format: dd-MM-yyyy hh:mm:ss
     * @param  shippingDuration  Required parameter: The duration it takes for the shipment to be
     *         delivered to PostNL in days. A value of 1 means that the parcel will be delivered to
     *         PostNL on the same day as the date specified in ShippingDate. A value of 2 means the
     *         parcel will arrive at PostNL a day later etc.
     * @param  cutOffTime  Required parameter: Default cutoff time
     * @param  postalCode  Required parameter: Zipcode of the destination address
     * @param  countryCode  Required parameter: The ISO2 destination country code
     * @param  options  Required parameter: The delivery options that you want to take into account
     *         when calculating the expected delivery date
     * @param  originCountryCode  Optional parameter: The ISO2 origin country code
     * @param  city  Optional parameter: City of the destination address
     * @param  street  Optional parameter: The street name of the destination address.
     * @param  houseNumber  Optional parameter: The house number of the destination address
     * @param  houseNrExt  Optional parameter: House number extension of the delivery address
     * @param  cutOffTimeMonday  Optional parameter: Overrides default cutoff time specified in the
     *         CutOffTime parameter for mondays specifically
     * @param  availableMonday  Optional parameter: Specifies if you are available to ship to PostNL
     *         on mondays
     * @param  cutOffTimeTuesday  Optional parameter: Overrides default cutoff time specified in the
     *         CutOffTime parameter for tuesdays specifically
     * @param  availableTuesday  Optional parameter: Specifies if you are available to ship to
     *         PostNL on tuesdays
     * @param  cutOffTimeWednesday  Optional parameter: Overrides default cutoff time specified in
     *         the CutOffTime parameter for wednesdays specifically
     * @param  availableWednesday  Optional parameter: Specifies if you are available to ship to
     *         PostNL on wednesdays
     * @param  cutOffTimeThursday  Optional parameter: Overrides default cutoff time specified in
     *         the CutOffTime parameter for thursdays specifically
     * @param  availableThursday  Optional parameter: Specifies if you are available to ship to
     *         PostNL on thursdays
     * @param  cutOffTimeFriday  Optional parameter: Overrides default cutoff time specified in the
     *         CutOffTime parameter for fridays specifically
     * @param  availableFriday  Optional parameter: Specifies if you are available to ship to PostNL
     *         on fridays
     * @param  cutOffTimeSaturday  Optional parameter: Overrides default cutoff time specified in
     *         the CutOffTime parameter for saturdays specifically
     * @param  availableSaturday  Optional parameter: Specifies if you are available to ship to
     *         PostNL on saturdays
     * @param  cutOffTimeSunday  Optional parameter: Overrides default cutoff time specified in the
     *         CutOffTime parameter for sundays specifically
     * @param  availableSunday  Optional parameter: Specifies if you are available to ship to PostNL
     *         on sundays
     * @return    Returns the DeliverydateDeliveryResponse wrapped in ApiResponse response from the API call
     */
    public CompletableFuture<ApiResponse<DeliverydateDeliveryResponse>> calculateDeliveryDateAsync(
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
            final Boolean availableSunday) {
        try {
            return prepareCalculateDeliveryDateRequest(shippingDate, shippingDuration, cutOffTime,
            postalCode, countryCode, options, originCountryCode, city, street, houseNumber,
            houseNrExt, cutOffTimeMonday, availableMonday, cutOffTimeTuesday, availableTuesday,
            cutOffTimeWednesday, availableWednesday, cutOffTimeThursday, availableThursday,
            cutOffTimeFriday, availableFriday, cutOffTimeSaturday, availableSaturday,
            cutOffTimeSunday, availableSunday).executeAsync();
        } catch (Exception e) {
            throw new CompletionException(e);
        }
    }

    /**
     * Builds the ApiCall object for calculateDeliveryDate.
     */
    private ApiCall<ApiResponse<DeliverydateDeliveryResponse>, ApiException> prepareCalculateDeliveryDateRequest(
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
            final Boolean availableSunday) {
        return new ApiCall.Builder<ApiResponse<DeliverydateDeliveryResponse>, ApiException>()
                .globalConfig(getGlobalConfiguration())
                .requestBuilder(requestBuilder -> requestBuilder
                        .server(Server.POSTNL.value())
                        .path("/shipment/v2_2/calculate/date/delivery")
                        .queryParam(param -> param.key("ShippingDate")
                                .value(shippingDate))
                        .queryParam(param -> param.key("ShippingDuration")
                                .value(shippingDuration).isRequired(false))
                        .queryParam(param -> param.key("CutOffTime")
                                .value(cutOffTime))
                        .queryParam(param -> param.key("PostalCode")
                                .value(postalCode))
                        .queryParam(param -> param.key("CountryCode")
                                .value((countryCode != null) ? countryCode.value() : null))
                        .queryParam(param -> param.key("Options")
                                .value(DeliverydateOptionEnum.toValue(options)))
                        .queryParam(param -> param.key("OriginCountryCode")
                                .value((originCountryCode != null) ? originCountryCode.value() : "NL").isRequired(false))
                        .queryParam(param -> param.key("City")
                                .value(city).isRequired(false))
                        .queryParam(param -> param.key("Street")
                                .value(street).isRequired(false))
                        .queryParam(param -> param.key("HouseNumber")
                                .value(houseNumber).isRequired(false))
                        .queryParam(param -> param.key("HouseNrExt")
                                .value(houseNrExt).isRequired(false))
                        .queryParam(param -> param.key("CutOffTimeMonday")
                                .value(cutOffTimeMonday).isRequired(false))
                        .queryParam(param -> param.key("AvailableMonday")
                                .value(availableMonday).isRequired(false))
                        .queryParam(param -> param.key("CutOffTimeTuesday")
                                .value(cutOffTimeTuesday).isRequired(false))
                        .queryParam(param -> param.key("AvailableTuesday")
                                .value(availableTuesday).isRequired(false))
                        .queryParam(param -> param.key("CutOffTimeWednesday")
                                .value(cutOffTimeWednesday).isRequired(false))
                        .queryParam(param -> param.key("AvailableWednesday")
                                .value(availableWednesday).isRequired(false))
                        .queryParam(param -> param.key("CutOffTimeThursday")
                                .value(cutOffTimeThursday).isRequired(false))
                        .queryParam(param -> param.key("AvailableThursday")
                                .value(availableThursday).isRequired(false))
                        .queryParam(param -> param.key("CutOffTimeFriday")
                                .value(cutOffTimeFriday).isRequired(false))
                        .queryParam(param -> param.key("AvailableFriday")
                                .value(availableFriday).isRequired(false))
                        .queryParam(param -> param.key("CutOffTimeSaturday")
                                .value(cutOffTimeSaturday).isRequired(false))
                        .queryParam(param -> param.key("AvailableSaturday")
                                .value(availableSaturday).isRequired(false))
                        .queryParam(param -> param.key("CutOffTimeSunday")
                                .value(cutOffTimeSunday).isRequired(false))
                        .queryParam(param -> param.key("AvailableSunday")
                                .value(availableSunday).isRequired(false))
                        .headerParam(param -> param.key("accept").value("application/json"))
                        .withAuth(auth -> auth
                                .add("APIKeyHeader"))
                        .httpMethod(HttpMethod.GET))
                .responseHandler(responseHandler -> responseHandler
                        .responseClassType(ResponseClassType.API_RESPONSE)
                        .apiResponseDeserializer(
                                response -> ApiHelper.deserialize(response, DeliverydateDeliveryResponse.class))
                        .nullify404(false)
                        .localErrorCase("400",
                                 ErrorCase.setReason("Bad request",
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
     * "https://api-sandbox.postnl.nl/shipment/v2_2/calculate/date/shipping?DeliveryDate=30-05-2022&amp;ShippingDuration=1&amp;PostalCode=2132WT&amp;CountryCode=NL&amp;City=Hoofddorp&amp;Street=Siriusdreef&amp;HouseNumber=42&amp;HouseNrExt=A"
     * \\ -H "Accept: application/json" \\ -H "apikey: APIKEY-HERE" \\ ```.
     * @param  deliveryDate  Required parameter: Date of the expected delivery (to the final
     *         destination) of the shipment.
     * @param  shippingDuration  Required parameter: The duration it takes for the shipment to be
     *         delivered to PostNL in days. A value of 1 means that the parcel will be delivered to
     *         PostNL on the same day as the date specified in ShippingDate. A value of 2 means the
     *         parcel will arrive at PostNL a day later etc.
     * @param  postalCode  Required parameter: Zipcode of the address
     * @param  countryCode  Required parameter: The ISO2 destination country code
     * @param  originCountryCode  Optional parameter: The ISO2 country code of the origin country
     * @param  city  Optional parameter: City of the destination address
     * @param  street  Optional parameter: The street name of the destination address
     * @param  houseNumber  Optional parameter: The house number of the destination address
     * @param  houseNrExt  Optional parameter: House number extension of the destination address
     * @return    Returns the DeliverydateShippingResponse wrapped in ApiResponse response from the API call
     * @throws    ApiException    Represents error response from the server.
     * @throws    IOException    Signals that an I/O exception of some sort has occurred.
     */
    public ApiResponse<DeliverydateShippingResponse> calculateShippingDate(
            final String deliveryDate,
            final int shippingDuration,
            final String postalCode,
            final CountrycodeEnum countryCode,
            final OriginCountryCodeEnum originCountryCode,
            final String city,
            final String street,
            final Integer houseNumber,
            final String houseNrExt) throws ApiException, IOException {
        return prepareCalculateShippingDateRequest(deliveryDate, shippingDuration, postalCode,
                countryCode, originCountryCode, city, street, houseNumber, houseNrExt).execute();
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v2_2/calculate/date/shipping?DeliveryDate=30-05-2022&amp;ShippingDuration=1&amp;PostalCode=2132WT&amp;CountryCode=NL&amp;City=Hoofddorp&amp;Street=Siriusdreef&amp;HouseNumber=42&amp;HouseNrExt=A"
     * \\ -H "Accept: application/json" \\ -H "apikey: APIKEY-HERE" \\ ```.
     * @param  deliveryDate  Required parameter: Date of the expected delivery (to the final
     *         destination) of the shipment.
     * @param  shippingDuration  Required parameter: The duration it takes for the shipment to be
     *         delivered to PostNL in days. A value of 1 means that the parcel will be delivered to
     *         PostNL on the same day as the date specified in ShippingDate. A value of 2 means the
     *         parcel will arrive at PostNL a day later etc.
     * @param  postalCode  Required parameter: Zipcode of the address
     * @param  countryCode  Required parameter: The ISO2 destination country code
     * @param  originCountryCode  Optional parameter: The ISO2 country code of the origin country
     * @param  city  Optional parameter: City of the destination address
     * @param  street  Optional parameter: The street name of the destination address
     * @param  houseNumber  Optional parameter: The house number of the destination address
     * @param  houseNrExt  Optional parameter: House number extension of the destination address
     * @return    Returns the DeliverydateShippingResponse wrapped in ApiResponse response from the API call
     */
    public CompletableFuture<ApiResponse<DeliverydateShippingResponse>> calculateShippingDateAsync(
            final String deliveryDate,
            final int shippingDuration,
            final String postalCode,
            final CountrycodeEnum countryCode,
            final OriginCountryCodeEnum originCountryCode,
            final String city,
            final String street,
            final Integer houseNumber,
            final String houseNrExt) {
        try {
            return prepareCalculateShippingDateRequest(deliveryDate, shippingDuration, postalCode,
            countryCode, originCountryCode, city, street, houseNumber, houseNrExt).executeAsync();
        } catch (Exception e) {
            throw new CompletionException(e);
        }
    }

    /**
     * Builds the ApiCall object for calculateShippingDate.
     */
    private ApiCall<ApiResponse<DeliverydateShippingResponse>, ApiException> prepareCalculateShippingDateRequest(
            final String deliveryDate,
            final int shippingDuration,
            final String postalCode,
            final CountrycodeEnum countryCode,
            final OriginCountryCodeEnum originCountryCode,
            final String city,
            final String street,
            final Integer houseNumber,
            final String houseNrExt) {
        return new ApiCall.Builder<ApiResponse<DeliverydateShippingResponse>, ApiException>()
                .globalConfig(getGlobalConfiguration())
                .requestBuilder(requestBuilder -> requestBuilder
                        .server(Server.POSTNL.value())
                        .path("/shipment/v2_2/calculate/date/shipping")
                        .queryParam(param -> param.key("DeliveryDate")
                                .value(deliveryDate))
                        .queryParam(param -> param.key("ShippingDuration")
                                .value(shippingDuration).isRequired(false))
                        .queryParam(param -> param.key("PostalCode")
                                .value(postalCode))
                        .queryParam(param -> param.key("CountryCode")
                                .value((countryCode != null) ? countryCode.value() : "NL"))
                        .queryParam(param -> param.key("OriginCountryCode")
                                .value((originCountryCode != null) ? originCountryCode.value() : "NL").isRequired(false))
                        .queryParam(param -> param.key("City")
                                .value(city).isRequired(false))
                        .queryParam(param -> param.key("Street")
                                .value(street).isRequired(false))
                        .queryParam(param -> param.key("HouseNumber")
                                .value(houseNumber).isRequired(false))
                        .queryParam(param -> param.key("HouseNrExt")
                                .value(houseNrExt).isRequired(false))
                        .headerParam(param -> param.key("accept").value("application/json"))
                        .withAuth(auth -> auth
                                .add("APIKeyHeader"))
                        .httpMethod(HttpMethod.GET))
                .responseHandler(responseHandler -> responseHandler
                        .responseClassType(ResponseClassType.API_RESPONSE)
                        .apiResponseDeserializer(
                                response -> ApiHelper.deserialize(response, DeliverydateShippingResponse.class))
                        .nullify404(false)
                        .localErrorCase("400",
                                 ErrorCase.setReason("Bad request",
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
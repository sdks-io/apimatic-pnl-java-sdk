/*
 * PostnlEcommerceLib
 *
 * This file was automatically generated for PostNL by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package nl.postnl.api;

import io.apimatic.core.GlobalConfiguration;
import io.apimatic.coreinterfaces.authentication.Authentication;
import io.apimatic.coreinterfaces.compatibility.CompatibilityFactory;
import io.apimatic.coreinterfaces.http.HttpClient;
import io.apimatic.okhttpclient.adapter.OkClient;
import java.util.AbstractMap.SimpleEntry;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;
import nl.postnl.api.authentication.CustomHeaderAuthenticationManager;
import nl.postnl.api.authentication.CustomHeaderAuthenticationModel;
import nl.postnl.api.controllers.BarcodeController;
import nl.postnl.api.controllers.CheckoutController;
import nl.postnl.api.controllers.ConfirmingController;
import nl.postnl.api.controllers.DeliverydateController;
import nl.postnl.api.controllers.LabellingController;
import nl.postnl.api.controllers.LocationsController;
import nl.postnl.api.controllers.PostalcodecheckController;
import nl.postnl.api.controllers.ShipmentController;
import nl.postnl.api.controllers.ShippingStatusController;
import nl.postnl.api.controllers.TimeframesController;
import nl.postnl.api.http.client.HttpCallback;
import nl.postnl.api.http.client.HttpClientConfiguration;
import nl.postnl.api.http.client.ReadonlyHttpClientConfiguration;

/**
 * Gateway class for the library.
 * This class acts as a factory for Controllers.
 * It holds the state of the SDK.
 */
public final class PostnlEcommerceClient implements Configuration {

    /**
     * Private store for controllers.
     */
    private BarcodeController barcode;
    private CheckoutController checkout;
    private ConfirmingController confirming;
    private DeliverydateController deliverydate;
    private LabellingController labelling;
    private LocationsController locations;
    private PostalcodecheckController postalcodecheck;
    private ShipmentController shipment;
    private ShippingStatusController shippingStatus;
    private TimeframesController timeframes;

    private static final CompatibilityFactory compatibilityFactory = new CompatibilityFactoryImpl();

    private static String userAgent = "APIMATIC 3.0";

    /**
     * Current API environment.
     */
    private final Environment environment;

    /**
     * The HTTP Client instance to use for making HTTP requests.
     */
    private final HttpClient httpClient;

    /**
     * Http Client Configuration instance.
     */
    private final ReadonlyHttpClientConfiguration httpClientConfig;

    /**
     * CustomHeaderAuthenticationManager.
     */
    private CustomHeaderAuthenticationManager customHeaderAuthenticationManager;

    /**
     * The instance of CustomHeaderAuthenticationModel.
     */
    private CustomHeaderAuthenticationModel customHeaderAuthenticationModel;

    /**
     * Map of authentication Managers.
     */
    private Map<String, Authentication> authentications = new HashMap<String, Authentication>();

    /**
     * Callback to be called before and after the HTTP call for an endpoint is made.
     */
    private final HttpCallback httpCallback;

    private PostnlEcommerceClient(Environment environment, HttpClient httpClient,
            ReadonlyHttpClientConfiguration httpClientConfig,
            CustomHeaderAuthenticationModel customHeaderAuthenticationModel,
            HttpCallback httpCallback) {
        this.environment = environment;
        this.httpClient = httpClient;
        this.httpClientConfig = httpClientConfig;
        this.httpCallback = httpCallback;

        this.customHeaderAuthenticationModel = customHeaderAuthenticationModel;

        this.customHeaderAuthenticationManager = new CustomHeaderAuthenticationManager(
                customHeaderAuthenticationModel);
        this.authentications.put("APIKeyHeader", customHeaderAuthenticationManager);

        GlobalConfiguration globalConfig = new GlobalConfiguration.Builder()
                .httpClient(httpClient).baseUri(server -> getBaseUri(server))
                .compatibilityFactory(compatibilityFactory)
                .authentication(this.authentications)
                .callback(httpCallback)
                .userAgent(userAgent)
                .build();
        barcode = new BarcodeController(globalConfig);
        checkout = new CheckoutController(globalConfig);
        confirming = new ConfirmingController(globalConfig);
        deliverydate = new DeliverydateController(globalConfig);
        labelling = new LabellingController(globalConfig);
        locations = new LocationsController(globalConfig);
        postalcodecheck = new PostalcodecheckController(globalConfig);
        shipment = new ShipmentController(globalConfig);
        shippingStatus = new ShippingStatusController(globalConfig);
        timeframes = new TimeframesController(globalConfig);
    }

    /**
     * Shutdown the underlying HttpClient instance.
     */
    public static void shutdown() {
        OkClient.shutdown();
    }

    /**
     * Get the instance of BarcodeController.
     * @return barcode
     */
    public BarcodeController getBarcodeController() {
        return barcode;
    }

    /**
     * Get the instance of CheckoutController.
     * @return checkout
     */
    public CheckoutController getCheckoutController() {
        return checkout;
    }

    /**
     * Get the instance of ConfirmingController.
     * @return confirming
     */
    public ConfirmingController getConfirmingController() {
        return confirming;
    }

    /**
     * Get the instance of DeliverydateController.
     * @return deliverydate
     */
    public DeliverydateController getDeliverydateController() {
        return deliverydate;
    }

    /**
     * Get the instance of LabellingController.
     * @return labelling
     */
    public LabellingController getLabellingController() {
        return labelling;
    }

    /**
     * Get the instance of LocationsController.
     * @return locations
     */
    public LocationsController getLocationsController() {
        return locations;
    }

    /**
     * Get the instance of PostalcodecheckController.
     * @return postalcodecheck
     */
    public PostalcodecheckController getPostalcodecheckController() {
        return postalcodecheck;
    }

    /**
     * Get the instance of ShipmentController.
     * @return shipment
     */
    public ShipmentController getShipmentController() {
        return shipment;
    }

    /**
     * Get the instance of ShippingStatusController.
     * @return shippingStatus
     */
    public ShippingStatusController getShippingStatusController() {
        return shippingStatus;
    }

    /**
     * Get the instance of TimeframesController.
     * @return timeframes
     */
    public TimeframesController getTimeframesController() {
        return timeframes;
    }

    /**
     * Current API environment.
     * @return environment
     */
    public Environment getEnvironment() {
        return environment;
    }

    /**
     * The HTTP Client instance to use for making HTTP requests.
     * @return httpClient
     */
    private HttpClient getHttpClient() {
        return httpClient;
    }

    /**
     * Http Client Configuration instance.
     * @return httpClientConfig
     */
    public ReadonlyHttpClientConfiguration getHttpClientConfig() {
        return httpClientConfig;
    }

    /**
     * The credentials to use with CustomHeaderAuthentication.
     * @return customHeaderAuthenticationCredentials
     */
    public CustomHeaderAuthenticationCredentials getCustomHeaderAuthenticationCredentials() {
        return customHeaderAuthenticationManager;
    }

    /**
     * The auth credential model for CustomHeaderAuthentication.
     * @return the instance of CustomHeaderAuthenticationModel
     */
    public CustomHeaderAuthenticationModel getCustomHeaderAuthenticationModel() {
        return customHeaderAuthenticationModel;
    }
    /**
     * The timeout to use for making HTTP requests.
     * @deprecated This method will be removed in a future version. Use
     *             {@link #getHttpClientConfig()} instead.
     *
     * @return timeout
     */
    @Deprecated
    public long timeout() {
        return httpClientConfig.getTimeout();
    }

    /**
     * Get base URI by current environment.
     * @param server Server for which to get the base URI
     * @return Processed base URI
     */
    public String getBaseUri(Server server) {
        Map<String, SimpleEntry<Object, Boolean>> parameters = new HashMap<>();
        StringBuilder baseUrl = new StringBuilder(environmentMapper(environment, server));
        ApiHelper.appendUrlWithTemplateParameters(baseUrl, parameters);
        return baseUrl.toString();
    }

    /**
     * Get base URI by current environment.
     * @return Processed base URI
     */
    public String getBaseUri() {
        return getBaseUri(Server.POSTNL);
    }


    /**
     * Get base URI by current environment.
     * 
     * @param server string for which to get the base URI
     * @return Processed base URI
     */
    public String getBaseUri(String server) {
        return getBaseUri(Server.fromString(server));
    }


    /**
     * Base URLs by environment and server aliases.
     * @param environment Environment for which to get the base URI
     * @param server Server for which to get the base URI
     * @return base URL
     */
    private static String environmentMapper(Environment environment, Server server) {
        if (environment.equals(Environment.PRODUCTION_SERVER)) {
            if (server.equals(Server.POSTNL)) {
                return "https://api.postnl.nl";
            }
        }
        if (environment.equals(Environment.NON_PRODUCTION_SERVER)) {
            if (server.equals(Server.POSTNL)) {
                return "https://api-sandbox.postnl.nl";
            }
        }
        return "https://api.postnl.nl";
    }

    /**
     * Converts this PostnlEcommerceClient into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "PostnlEcommerceClient [" + "environment=" + environment + ", httpClientConfig="
                + httpClientConfig + ", authentications=" + authentications + "]";
    }

    /**
     * Builds a new {@link PostnlEcommerceClient.Builder} object.
     * Creates the instance with the state of the current client.
     * @return a new {@link PostnlEcommerceClient.Builder} object
     */
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.environment = getEnvironment();
        builder.httpClient = getHttpClient();
        builder.customHeaderAuthenticationCredentials(getCustomHeaderAuthenticationModel()
                .toBuilder().build());
        builder.httpCallback = httpCallback;
        builder.httpClientConfig(() -> ((HttpClientConfiguration) httpClientConfig).newBuilder());
        return builder;
    }

    /**
     * Class to build instances of {@link PostnlEcommerceClient}.
     */
    public static class Builder {

        private Environment environment = Environment.PRODUCTION_SERVER;
        private HttpClient httpClient;
        private CustomHeaderAuthenticationModel customHeaderAuthenticationModel =
                new CustomHeaderAuthenticationModel.Builder("").build();
        private HttpCallback httpCallback = null;
        private HttpClientConfiguration.Builder httpClientConfigBuilder =
                new HttpClientConfiguration.Builder();


        /**
         * Credentials setter for CustomHeaderAuthentication.
         * @param apikey String value for apikey.
         * @deprecated This builder method is deprecated.
         * Use {@link #customHeaderAuthenticationCredentials(CustomHeaderAuthenticationModel) customHeaderAuthenticationCredentials} instead.
         * @return The current instance of builder.
         */
        @Deprecated
        public Builder customHeaderAuthenticationCredentials(String apikey) {
            customHeaderAuthenticationModel = customHeaderAuthenticationModel.toBuilder()
                .apikey(apikey)
                .build();
            return this;
        }

        /**
         * Credentials setter for CustomHeaderAuthenticationCredentials.
         * @param customHeaderAuthenticationModel The instance of CustomHeaderAuthenticationModel.
         * @return The current instance of builder.
         */
        public Builder customHeaderAuthenticationCredentials(
                CustomHeaderAuthenticationModel customHeaderAuthenticationModel) {
            this.customHeaderAuthenticationModel = customHeaderAuthenticationModel;
            return this;
        }

        /**
         * Current API environment.
         * @param environment The environment for client.
         * @return Builder
         */
        public Builder environment(Environment environment) {
            this.environment = environment;
            return this;
        }

        /**
         * The timeout to use for making HTTP requests.
         * @deprecated This method will be removed in a future version. Use
         *             {@link #httpClientConfig(Consumer) httpClientConfig} instead.
         * @param timeout must be greater then 0.
         * @return Builder
         */
        @Deprecated
        public Builder timeout(long timeout) {
            this.httpClientConfigBuilder.timeout(timeout);
            return this;
        }

        /**
         * HttpCallback.
         * @param httpCallback Callback to be called before and after the HTTP call.
         * @return Builder
         */
        public Builder httpCallback(HttpCallback httpCallback) {
            this.httpCallback = httpCallback;
            return this;
        }

        /**
         * Setter for the Builder of httpClientConfiguration, takes in an operation to be performed
         * on the builder instance of HTTP client configuration.
         * 
         * @param action Consumer for the builder of httpClientConfiguration.
         * @return Builder
         */
        public Builder httpClientConfig(Consumer<HttpClientConfiguration.Builder> action) {
            action.accept(httpClientConfigBuilder);
            return this;
        }

        /**
         * Private Setter for the Builder of httpClientConfiguration, takes in an operation to be performed
         * on the builder instance of HTTP client configuration.
         * 
         * @param supplier Supplier for the builder of httpClientConfiguration.
         * @return Builder
         */
        private Builder httpClientConfig(Supplier<HttpClientConfiguration.Builder> supplier) {
            httpClientConfigBuilder = supplier.get();
            return this;
        }

        /**
         * Builds a new PostnlEcommerceClient object using the set fields.
         * @return PostnlEcommerceClient
         */
        public PostnlEcommerceClient build() {
            HttpClientConfiguration httpClientConfig = httpClientConfigBuilder.build();
            httpClient = new OkClient(httpClientConfig.getConfiguration(), compatibilityFactory);

            return new PostnlEcommerceClient(environment, httpClient, httpClientConfig,
                    customHeaderAuthenticationModel, httpCallback);
        }
    }
}
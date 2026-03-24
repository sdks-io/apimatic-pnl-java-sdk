
# Client Class Documentation

The following parameters are configurable for the API Client:

| Parameter | Type | Description |
|  --- | --- | --- |
| environment | [`Environment`](../README.md#environments) | The API environment. <br> **Default: `Environment.PRODUCTION_SERVER`** |
| httpClientConfig | [`Consumer<HttpClientConfiguration.Builder>`](../doc/http-client-configuration-builder.md) | Set up Http Client Configuration instance. |
| customHeaderAuthenticationCredentials | [`CustomHeaderAuthenticationCredentials`](auth/custom-header-signature.md) | The Credentials Setter for Custom Header Signature |

The API client can be initialized as follows:

```java
import nl.postnl.api.Environment;
import nl.postnl.api.PostnlEcommerceClient;
import nl.postnl.api.authentication.CustomHeaderAuthenticationModel;
import nl.postnl.api.exceptions.ApiException;
import nl.postnl.api.http.response.ApiResponse;

public class Program {
    public static void main(String[] args) {
        PostnlEcommerceClient client = new PostnlEcommerceClient.Builder()
            .httpClientConfig(configBuilder -> configBuilder
                    .timeout(0))
            .customHeaderAuthenticationCredentials(new CustomHeaderAuthenticationModel.Builder(
                    "apikey"
                )
                .build())
            .environment(Environment.PRODUCTION_SERVER)
            .build();

    }
}
```

## Postnl-EcommerceClient Class

The gateway for the SDK. This class acts as a factory for the Controllers and also holds the configuration of the SDK.

### Controllers

| Name | Description | Return Type |
|  --- | --- | --- |
| `getBarcodeController()` | Provides access to Barcode controller. | `BarcodeController` |
| `getCheckoutController()` | Provides access to Checkout controller. | `CheckoutController` |
| `getConfirmingController()` | Provides access to Confirming controller. | `ConfirmingController` |
| `getDeliverydateController()` | Provides access to Deliverydate controller. | `DeliverydateController` |
| `getLabellingController()` | Provides access to Labelling controller. | `LabellingController` |
| `getLocationsController()` | Provides access to Locations controller. | `LocationsController` |
| `getPostalcodecheckController()` | Provides access to Postalcodecheck controller. | `PostalcodecheckController` |
| `getShipmentController()` | Provides access to Shipment controller. | `ShipmentController` |
| `getShippingStatusController()` | Provides access to ShippingStatus controller. | `ShippingStatusController` |
| `getTimeframesController()` | Provides access to Timeframes controller. | `TimeframesController` |

### Methods

| Name | Description | Return Type |
|  --- | --- | --- |
| `shutdown()` | Shutdown the underlying HttpClient instance. | `void` |
| `getEnvironment()` | Current API environment. | `Environment` |
| `getHttpClient()` | The HTTP Client instance to use for making HTTP requests. | `HttpClient` |
| `getHttpClientConfig()` | Http Client Configuration instance. | [`ReadonlyHttpClientConfiguration`](../doc/http-client-configuration.md) |
| `getCustomHeaderAuthenticationCredentials()` | The credentials to use with CustomHeaderAuthentication. | [`CustomHeaderAuthenticationCredentials`](auth/custom-header-signature.md) |
| `getBaseUri(Server server)` | Get base URI by current environment | `String` |
| `getBaseUri()` | Get base URI by current environment | `String` |



# Getting Started with Postnl-Ecommerce

## Introduction

<div><p><b>PostNL Ecommerce APIs</b></p><p>Explore our technical documentation, test your integration and go live with PostNL service.</p><p><b>Start using PostNL APIs for e-commerce processes</b></p><p>To get to know the PostNL APIs better, read all about it in our <a href='https://developer.postnl.nl/api-overview/'>API overview</a>. Learn everything you need to about our API's before embarking on integration with PostNL.</p><p>To connect to PostNL, you can request an API key via <a href='https://mijn.postnl.nl/c/BP2_Mod_Login.app?inresponseto=&RelayState=&startURL=%2F'>Mijn PostNL</a> portal. Choose your APIs and build your integration. Explore our guides, examples, and resources to guide you through each phase of integration and start testing. Ensure that you can make successful test calls towards all endpoints used in the solution.</p><p>Contact our integrations team to have your test calls reviewed and gain access to our API production environment. Once everything is configured and validated, you'll be ready to go live and start using the PostNL service.</p><p>For help contact us via our support form: <a href='https://developer.postnl.nl/support/form/'>Need help? Submit a case | PostNL</a>.</p></div>


## Install the Package

Install the SDK by adding the following dependency in your project's pom.xml file:

```xml
<dependency>
  <groupId>io.sdks</groupId>
  <artifactId>apimatic-pnl-sdk</artifactId>
  <version>1.0.0</version>
</dependency>
```

You can also view the package at:
https://central.sonatype.com/artifact/io.sdks/apimatic-pnl-sdk/1.0.0

## Test the SDK

The generated code and the server can be tested using automatically generated test cases.
JUnit is used as the testing framework and test runner.

In Eclipse, for running the tests do the following:

1. Select the project PostnlEcommerceLib from the package explorer.
2. Select `Run -> Run as -> JUnit Test` or use `Alt + Shift + X` followed by `T` to run the Tests.

## Initialize the API Client

**_Note:_** Documentation for the client can be found [here.](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/client.md)

The following parameters are configurable for the API Client:

| Parameter | Type | Description |
|  --- | --- | --- |
| environment | [`Environment`](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/README.md#environments) | The API environment. <br> **Default: `Environment.PRODUCTION_SERVER`** |
| httpClientConfig | [`Consumer<HttpClientConfiguration.Builder>`](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/http-client-configuration-builder.md) | Set up Http Client Configuration instance. |
| customHeaderAuthenticationCredentials | [`CustomHeaderAuthenticationCredentials`](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/auth/custom-header-signature.md) | The Credentials Setter for Custom Header Signature |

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

## Environments

The SDK can be configured to use a different environment for making API calls. Available environments are:

### Fields

| Name | Description |
|  --- | --- |
| PRODUCTION_SERVER | **Default** Production server |
| NON_PRODUCTION_SERVER | Sandbox environment for testing |

## Authorization

This API uses the following authentication schemes.

* [`APIKeyHeader (Custom Header Signature)`](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/auth/custom-header-signature.md)

## List of APIs

* [Postalcodecheck](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/controllers/postalcodecheck.md)
* [Barcode](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/controllers/barcode.md)
* [Checkout](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/controllers/checkout.md)
* [Confirming](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/controllers/confirming.md)
* [Deliverydate](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/controllers/deliverydate.md)
* [Labelling](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/controllers/labelling.md)
* [Locations](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/controllers/locations.md)
* [Shipment](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/controllers/shipment.md)
* [Shipping Status](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/controllers/shipping-status.md)
* [Timeframes](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/controllers/timeframes.md)

## SDK Infrastructure

### Configuration

* [Configuration Interface](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/configuration-interface.md)
* [HttpClientConfiguration](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/http-client-configuration.md)
* [HttpClientConfiguration.Builder](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/http-client-configuration-builder.md)
* [HttpProxyConfiguration](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/http-proxy-configuration.md)
* [HttpProxyConfiguration.Builder](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/http-proxy-configuration-builder.md)

### HTTP

* [Headers](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/headers.md)
* [HttpCallback Interface](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/http-callback-interface.md)
* [HttpContext](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/http-context.md)
* [HttpBodyRequest](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/http-body-request.md)
* [HttpRequest](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/http-request.md)
* [HttpResponse](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/http-response.md)
* [HttpStringResponse](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/http-string-response.md)

### Utilities

* [ApiException](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/api-exception.md)
* [ApiResponse](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/api-response.md)
* [ApiHelper](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/api-helper.md)
* [FileWrapper](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/file-wrapper.md)
* [DateTimeHelper](https://www.github.com/sdks-io/apimatic-pnl-java-sdk/tree/1.0.0/doc/date-time-helper.md)


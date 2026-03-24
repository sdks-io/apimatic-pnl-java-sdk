
# Custom Header Signature



Documentation for accessing and setting credentials for APIKeyHeader.

## Auth Credentials

| Name | Type | Description | Setter | Getter |
|  --- | --- | --- | --- | --- |
| apikey | `String` | - | `apikey` | `getApikey()` |



**Note:** Auth credentials can be set using `customHeaderAuthenticationCredentials` in the client builder and accessed through `getCustomHeaderAuthenticationCredentials` method in the client instance.

## Usage Example

### Client Initialization

You must provide credentials in the client as shown in the following code snippet.

```java
import nl.postnl.api.PostnlEcommerceClient;
import nl.postnl.api.authentication.CustomHeaderAuthenticationModel;

public class Program {
    public static void main(String[] args) {
        PostnlEcommerceClient client = new PostnlEcommerceClient.Builder()
            .customHeaderAuthenticationCredentials(new CustomHeaderAuthenticationModel.Builder(
                    "apikey"
                )
                .build())
            .build();
    }
}
```



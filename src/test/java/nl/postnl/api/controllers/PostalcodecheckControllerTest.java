/*
 * PostnlEcommerceLib
 *
 * This file was automatically generated for PostNL by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package nl.postnl.api.controllers;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import io.apimatic.core.utilities.TestHelper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import nl.postnl.api.ApiHelper;
import nl.postnl.api.PostnlEcommerceClient;
import nl.postnl.api.exceptions.ApiException;
import nl.postnl.api.models.PostalcodeCheckAddress;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

public class PostalcodecheckControllerTest extends BaseControllerTest {

    /**
     * Client instance.
     */
    private static PostnlEcommerceClient client;
    
    /**
     * Controller instance (for all tests).
     */
    private static PostalcodecheckController controller;

    /**
     * Setup test class.
     */
    @BeforeClass
    public static void setUpClass() {
        client = createConfiguration();
        controller = client.getPostalcodecheckController();
    }

    /**
     * Tear down test class.
     */
    @AfterClass
    public static void tearDownClass() {
        controller = null;
    }

    /**
     * Please note that this API is not available on the sandbox environment. Request example: ```
     * curl -X GET
     * "https://api.postnl.nl/shipment/checkout/v1/postalcodecheck?postalcode=3571ZZ&amp;housenumber=74&amp;housenumberaddition=bis"
     * \ -H "Accept: application/json" \ -H "apikey: APIKEY-HERE" ``` .
     * @throws Throwable exception if occurs.
     */
    @Test
    public void testTestCheckoutPostalcodeCheck() throws Exception {
        // Parameters for the API call
        String postalcode = 
                "3571ZZ";
        String housenumber = 
                "74";
        String housenumberaddition = 
                "bis";

        // Set callback and perform API call
        List<PostalcodeCheckAddress> result = null;
        try {
            result = controller.checkoutPostalcodeCheck(postalcode, housenumber, housenumberaddition).getResult();
        } catch (ApiException e) {
            // Empty block
        }

        // Test whether the response is null
        assertNotNull("Response is null", 
                httpResponse.getResponse());
        // Test response code
        assertEquals("Status is not 200", 
                200, httpResponse.getResponse().getStatusCode());

        // Test headers
        Map<String, String> headers = new LinkedHashMap<String, String>();
        headers.put("Content-Type", "application/json");
        
        assertTrue("Headers do not match", TestHelper.areHeadersProperSubsetOf(
                headers, httpResponse.getResponse().getHeaders().asSimpleMap(), true));

        // Test whether the captured response is as we expected
        assertNotNull("Result does not exist", 
                result);
        assertTrue("Response body does not match in keys",
                TestHelper.isArrayOfJsonObjectsProperSubsetOf(
                "[{\"city\":\"UTRECHT\",\"postalCode\":\"3571ZZ\",\"streetName\":\"Molengraaffplant"
                + "soen\",\"houseNumber\":74,\"houseNumberAddition\":\"bis\",\"formattedAddress\":["
                + "\"Molengraaffplantsoen 74 bis\",\"3571ZZ UTRECHT\"]}]",
                TestHelper.convertStreamToString(httpResponse.getResponse().getRawBody()), 
                false, true, false));
    }

}

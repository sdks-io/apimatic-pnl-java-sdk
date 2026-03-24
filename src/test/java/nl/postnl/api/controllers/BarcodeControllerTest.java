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
import java.util.Map;
import nl.postnl.api.PostnlEcommerceClient;
import nl.postnl.api.exceptions.ApiException;
import nl.postnl.api.models.BarcodeResponse;
import nl.postnl.api.models.TypeEnum;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

public class BarcodeControllerTest extends BaseControllerTest {

    /**
     * Client instance.
     */
    private static PostnlEcommerceClient client;
    
    /**
     * Controller instance (for all tests).
     */
    private static BarcodeController controller;

    /**
     * Setup test class.
     */
    @BeforeClass
    public static void setUpClass() {
        client = createConfiguration();
        controller = client.getBarcodeController();
    }

    /**
     * Tear down test class.
     */
    @AfterClass
    public static void tearDownClass() {
        controller = null;
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v1_1/barcode?CustomerCode=DEVC&amp;CustomerNumber=11223344&amp;Type=3S&amp;Serie=000000000-999999999&amp;amp"
     * \ -H "Accept: application/json" \ -H "apikey: APIKEY-HERE" ``` .
     * @throws Throwable exception if occurs.
     */
    @Test
    public void testTestGenerateBarcode() throws Exception {
        // Parameters for the API call
        String customerCode = 
                "DEVC";
        String customerNumber = 
                "11223344";
        TypeEnum type = TypeEnum.fromString(
                "3S");
        String serie = 
                "100000000";
        String range = null;

        // Set callback and perform API call
        BarcodeResponse result = null;
        try {
            result = controller.generateBarcode(customerCode, customerNumber, type, serie, range).getResult();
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
                TestHelper.isJsonObjectProperSubsetOf(
                "{\"Barcode\":\"3SDEVC903942795\"}",
                TestHelper.convertStreamToString(httpResponse.getResponse().getRawBody()), 
                false, true, false));
    }

}

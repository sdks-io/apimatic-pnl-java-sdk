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
import nl.postnl.api.ApiHelper;
import nl.postnl.api.PostnlEcommerceClient;
import nl.postnl.api.exceptions.ApiException;
import nl.postnl.api.models.LabellingRequest;
import nl.postnl.api.models.LabellingResponse;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

public class ShipmentControllerTest extends BaseControllerTest {

    /**
     * Client instance.
     */
    private static PostnlEcommerceClient client;
    
    /**
     * Controller instance (for all tests).
     */
    private static ShipmentController controller;

    /**
     * Setup test class.
     */
    @BeforeClass
    public static void setUpClass() {
        client = createConfiguration();
        controller = client.getShipmentController();
    }

    /**
     * Tear down test class.
     */
    @AfterClass
    public static void tearDownClass() {
        controller = null;
    }

    /**
     * Generate a label and confirmation.
     * @throws Throwable exception if occurs.
     */
    @Test
    public void testTestGenerateShipmentLabel() throws Exception {
        // Parameters for the API call
        LabellingRequest body = ApiHelper.deserialize(
                "{\"Customer\":{\"Address\":{\"AddressType\":\"02\",\"City\":\"Den Haag\",\"Company"
                + "Name\":\"PostNL\",\"Countrycode\":\"NL\",\"HouseNr\":\"3\",\"Street\":\"Waldorps"
                + "traat\",\"Zipcode\":\"2521CA\"},\"CollectionLocation\":\"123456\",\"ContactPerso"
                + "n\":\"Janssen\",\"CustomerCode\":\"DEVC\",\"CustomerNumber\":\"11223344\",\"Emai"
                + "l\":\"email@company.com\",\"Name\":\"Janssen\"},\"Message\":{\"MessageID\":\"1"
                + "\",\"MessageTimeStamp\":\"08-09-2022 12:00:00\",\"Printertype\":\"GraphicFile|PD"
                + "F\"},\"Shipments\":[{\"Addresses\":[{\"AddressType\":\"01\",\"City\":\"Utrecht"
                + "\",\"Countrycode\":\"NL\",\"FirstName\":\"Peter\",\"HouseNr\":\"9\",\"HouseNrExt"
                + "\":\"a bis\",\"Name\":\"de Ruiter\",\"Street\":\"Bilderdijkstraat\",\"Zipcode\":"
                + "\"3532VA\"}],\"Barcode\":\"3SDEVC748859096\",\"Contacts\":[{\"ContactType\":\"01"
                + "\",\"Email\":\"receiver@email.com\",\"SMSNr\":\"+31612345678\",\"TelNr\":\"+3130"
                + "1234567\"}],\"Dimension\":{\"Weight\":2000},\"ProductCodeDelivery\":\"3085\"}]}",
                LabellingRequest.class);
        Boolean confirm = true;

        // Set callback and perform API call
        LabellingResponse result = null;
        try {
            result = controller.generateShipmentLabel(body, confirm).getResult();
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
                "{\"MergedLabels\":[],\"ResponseShipments\":[{\"Barcode\":\"3SDEVC272730803\",\"Err"
                + "ors\":[],\"Warnings\":[],\"Labels\":[{\"Content\":\"JVBERi0xLjMKJeLjz9MKNSAwIG9i"
                + "ago8PAovQ29udGVudHMg[TRUNCATED]\",\"Labeltype\":\"Label\",\"OutputType\":\"PDF"
                + "\"}],\"ProductCodeDelivery\":\"3085\"}]}",
                TestHelper.convertStreamToString(httpResponse.getResponse().getRawBody()), 
                false, true, false));
    }

}

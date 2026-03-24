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
import nl.postnl.api.PostnlEcommerceClient;
import nl.postnl.api.exceptions.ApiException;
import nl.postnl.api.models.CountrycodeEnum;
import nl.postnl.api.models.DeliverydateShippingResponse;
import nl.postnl.api.models.OriginCountryCodeEnum;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

public class DeliverydateControllerTest extends BaseControllerTest {

    /**
     * Client instance.
     */
    private static PostnlEcommerceClient client;
    
    /**
     * Controller instance (for all tests).
     */
    private static DeliverydateController controller;

    /**
     * Setup test class.
     */
    @BeforeClass
    public static void setUpClass() {
        client = createConfiguration();
        controller = client.getDeliverydateController();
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
     * "https://api-sandbox.postnl.nl/shipment/v2_2/calculate/date/shipping?DeliveryDate=30-05-2022&amp;ShippingDuration=1&amp;PostalCode=2132WT&amp;CountryCode=NL&amp;City=Hoofddorp&amp;Street=Siriusdreef&amp;HouseNumber=42&amp;HouseNrExt=A"
     * \ -H "Accept: application/json" \ -H "apikey: APIKEY-HERE" \ ``` .
     * @throws Throwable exception if occurs.
     */
    @Test
    public void testTestCalculateShippingDate() throws Exception {
        // Parameters for the API call
        String deliveryDate = 
                "30-05-2022";
        int shippingDuration = 1;
        String postalCode = 
                "2132WT";
        CountrycodeEnum countryCode = CountrycodeEnum.fromString(
                "NL");
        OriginCountryCodeEnum originCountryCode = OriginCountryCodeEnum.fromString(
                "NL");
        String city = 
                "Hoofddorp";
        String street = 
                "Siriusdreef";
        Integer houseNumber = 42;
        String houseNrExt = 
                "A";

        // Set callback and perform API call
        DeliverydateShippingResponse result = null;
        try {
            result = controller.calculateShippingDate(deliveryDate, shippingDuration, postalCode, countryCode, originCountryCode, city, street, houseNumber, houseNrExt).getResult();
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
                "{\"SentDate\":\"29-06-2022\"}",
                TestHelper.convertStreamToString(httpResponse.getResponse().getRawBody()), 
                false, true, false));
    }

}

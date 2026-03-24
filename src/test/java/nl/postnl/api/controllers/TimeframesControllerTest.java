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
import nl.postnl.api.models.CountrycodeEnum;
import nl.postnl.api.models.TimeframeOptionsEnum;
import nl.postnl.api.models.TimeframeResponse;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

public class TimeframesControllerTest extends BaseControllerTest {

    /**
     * Client instance.
     */
    private static PostnlEcommerceClient client;
    
    /**
     * Controller instance (for all tests).
     */
    private static TimeframesController controller;

    /**
     * Setup test class.
     */
    @BeforeClass
    public static void setUpClass() {
        client = createConfiguration();
        controller = client.getTimeframesController();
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
     * "https://api-sandbox.postnl.nl/shipment/v2_1/calculate/timeframes?AllowSundaySorting=false&amp;StartDate=30-06-2022&amp;EndDate=02-07-2022&amp;CountryCode=NL&amp;PostalCode=2132WT&amp;HouseNumber=42&amp;HouseNrExt=A&amp;City=Hoofddorp&amp;Street=Siriusdreef&amp;Options=Daytime%2CEvening"
     * \ -H "Accept: application/json" \ -H "apikey: APIKEY-HERE" \ ``` .
     * @throws Throwable exception if occurs.
     */
    @Test
    public void testTestRetrieveDeliveryTimeframes() throws Exception {
        // Parameters for the API call
        boolean allowSundaySorting = false;
        String startDate = 
                "30-06-2022";
        String endDate = 
                "02-07-2022";
        CountrycodeEnum countryCode = CountrycodeEnum.fromString(
                "NL");
        String postalCode = 
                "2132WT";
        int houseNumber = 42;
        List<TimeframeOptionsEnum> options = ApiHelper.deserializeArray(
                "[\"Daytime\",\"Evening\",\"Sunday\"]",
                TimeframeOptionsEnum[].class);
        String houseNrExt = 
                "A";
        String city = 
                "Hoofddorp";
        String street = 
                "Siriusdreef";

        // Set callback and perform API call
        TimeframeResponse result = null;
        try {
            result = controller.retrieveDeliveryTimeframes(allowSundaySorting, startDate, endDate, countryCode, postalCode, houseNumber, options, houseNrExt, city, street).getResult();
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
                "{\"Timeframes\":{\"Timeframe\":[{\"Date\":\"02-07-2022\",\"Timeframes\":{\"Timefra"
                + "meTimeframe\":[{\"From\":\"12:30:00\",\"Options\":{\"string\":\"Daytime\"},\"To"
                + "\":\"14:30:00\",\"Sustainability\":{\"Code\":\"02\",\"Description\":\"Sustainabl"
                + "e option\"}}]}}]},\"ReasonNoTimeframes\":{\"ReasonNoTimeframe\":[{\"Code\":\"1"
                + "\",\"Date\":\"02-07-2022\",\"Description\":\"Delivery date not allowed\",\"Optio"
                + "ns\":{\"string\":\"Evening\"},\"Sustainability\":{\"Code\":\"02\",\"Description"
                + "\":\"Sustainable option\"}}]}}",
                TestHelper.convertStreamToString(httpResponse.getResponse().getRawBody()), 
                false, true, false));
    }

}

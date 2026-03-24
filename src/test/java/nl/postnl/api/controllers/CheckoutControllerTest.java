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
import nl.postnl.api.models.CheckoutRequest;
import nl.postnl.api.models.CheckoutResponse;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

public class CheckoutControllerTest extends BaseControllerTest {

    /**
     * Client instance.
     */
    private static PostnlEcommerceClient client;
    
    /**
     * Controller instance (for all tests).
     */
    private static CheckoutController controller;

    /**
     * Setup test class.
     */
    @BeforeClass
    public static void setUpClass() {
        client = createConfiguration();
        controller = client.getCheckoutController();
    }

    /**
     * Tear down test class.
     */
    @AfterClass
    public static void tearDownClass() {
        controller = null;
    }

    /**
     * Checkout.
     * @throws Throwable exception if occurs.
     */
    @Test
    public void testTestCheckout() throws Exception {
        // Parameters for the API call
        CheckoutRequest body = ApiHelper.deserialize(
                "{\"OrderDate\":\"24-02-2021 12:00:00\",\"ShippingDuration\":1,\"CutOffTimes\":[{"
                + "\"Day\":\"00\",\"Available\":true,\"Type\":\"Regular\",\"Time\":\"20:00:00\"},{"
                + "\"Day\":\"00\",\"Available\":true,\"Type\":\"Today\",\"Time\":\"12:00:00\"}],\"H"
                + "olidaySorting\":true,\"Options\":[\"Daytime\",\"Evening\",\"Today\",\"Sunday\","
                + "\"Pickup\"],\"Locations\":2,\"Days\":3,\"Addresses\":[{\"AddressType\":\"01\","
                + "\"Street\":\"Molengraaffplantsoen\",\"HouseNr\":74,\"Zipcode\":\"3571ZZ\",\"City"
                + "\":\"Utrecht\",\"Countrycode\":\"NL\"}]}",
                CheckoutRequest.class);

        // Set callback and perform API call
        CheckoutResponse result = null;
        try {
            result = controller.checkout(body).getResult();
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
                "{\"DeliveryOptions\":[{\"DeliveryDate\":\"09-07-2019\",\"Timeframe\":[{\"From\":"
                + "\"18:00:00\",\"To\":\"22:30:00\",\"Options\":[\"Daytime\"],\"ShippingDate\":\"08"
                + "-07-2019\",\"Sustainability\":{\"Code\":\"02\",\"Description\":\"Sustainable opt"
                + "ion\"}}]}],\"PickupOptions\":[{\"PickupDate\":\"09-07-2019\",\"ShippingDate\":"
                + "\"08-07-2019\",\"Option\":\"Pickup\",\"Locations\":[{\"Address\":{\"Street\":\"S"
                + "iriusdreef\",\"Zipcode\":\"2132WT\",\"HouseNr\":42,\"HouseNrExt\":\"-60\",\"Coun"
                + "trycode\":\"NL\",\"CompanyName\":\"Pickup company BV\"},\"PickupTime\":\"15:00"
                + "\",\"OpeningHours\":{\"Monday\":{\"From\":\"08:30:00\",\"To\":\"22:30:00\"},\"Tu"
                + "esday\":{\"From\":\"08:30:00\",\"To\":\"22:30:00\"},\"Wednesday\":{\"From\":\"08"
                + ":30:00\",\"To\":\"22:30:00\"},\"Thursday\":{\"From\":\"08:30:00\",\"To\":\"22:30"
                + ":00\"},\"Friday\":{\"From\":\"08:30:00\",\"To\":\"22:30:00\"},\"Saturday\":{\"Fr"
                + "om\":\"08:30:00\",\"To\":\"22:30:00\"},\"Sunday\":{\"From\":\"08:30:00\",\"To\":"
                + "\"22:30:00\"}},\"Distance\":234,\"LocationCode\":\"8101163043\",\"PartnerID\":"
                + "\"PNPNL-01\",\"Sustainability\":{\"Code\":\"02\",\"Description\":\"Sustainable o"
                + "ption\"}}]}],\"Warnings\":[{\"DeliveryDate\":\"07-07-2019\",\"Code\":\"5034\","
                + "\"Description\":\"No delivery option found on date\",\"Options\":\"Daytime\"}]}",
                TestHelper.convertStreamToString(httpResponse.getResponse().getRawBody()), 
                false, true, false));
    }

}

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
import nl.postnl.api.models.LocationResponseSingle;
import nl.postnl.api.models.LocationsDeliveryOptionEnum;
import nl.postnl.api.models.LocationsResponseMultiple;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

public class LocationsControllerTest extends BaseControllerTest {

    /**
     * Client instance.
     */
    private static PostnlEcommerceClient client;
    
    /**
     * Controller instance (for all tests).
     */
    private static LocationsController controller;

    /**
     * Setup test class.
     */
    @BeforeClass
    public static void setUpClass() {
        client = createConfiguration();
        controller = client.getLocationsController();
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
     * "https://api-sandbox.postnl.nl/shipment/v2_1/locations/nearest?CountryCode=NL&amp;PostalCode=2132WT&amp;City=Hoofddorp&amp;Street=Siriusdreef&amp;HouseNumber=42&amp;HouseNumberExtension=-60&amp;DeliveryDate=24-12-2022&amp;OpeningTime=09%3A00%3A00"
     * \ -H "Accept: application/json" \ -H "apikey: APIKEY-HERE" \ ``` .
     * @throws Throwable exception if occurs.
     */
    @Test
    public void testTestGetPickupLocationsByAddress() throws Exception {
        // Parameters for the API call
        CountrycodeEnum countryCode = CountrycodeEnum.fromString(
                "NL");
        String postalCode = 
                "2132WT";
        String city = 
                "Hoofddorp";
        String street = 
                "Siriusdreef";
        Integer houseNumber = 42;
        String houseNumberExtension = 
                "-60";
        String deliveryDate = 
                "24-12-2022";
        String openingTime = 
                "09:00:00";
        List<LocationsDeliveryOptionEnum> deliveryOptions = null;

        // Set callback and perform API call
        LocationsResponseMultiple result = null;
        try {
            result = controller.getPickupLocationsByAddress(countryCode, postalCode, city, street, houseNumber, houseNumberExtension, deliveryDate, openingTime, deliveryOptions).getResult();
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
                "{\"GetLocationsResult\":{\"ResponseLocation\":[{\"Address\":{\"City\":\"City6\","
                + "\"Countrycode\":\"Countrycode2\",\"HouseNr\":136,\"HouseNrExt\":\"HouseNrExt4\","
                + "\"Remark\":\"Remark8\"},\"DeliveryOptions\":{\"string\":[\"string6\",\"string7"
                + "\"]},\"Distance\":244,\"Latitude\":103.5,\"LocationCode\":102}]}}",
                TestHelper.convertStreamToString(httpResponse.getResponse().getRawBody()), 
                false, true, false));
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v2_1/locations/nearest/geocode?Latitude=52.2864669620795&amp;Longitude=4.68239055845954&amp;CountryCode=NL&amp;DeliveryDate=24-12-2022&amp;OpeningTime=09%3A00%3A00"
     * \ -H "Accept: application/json" \ -H "apikey: APIKEY-HERE" \ ``` .
     * @throws Throwable exception if occurs.
     */
    @Test
    public void testTestGetPickupLocationsByCoordinates() throws Exception {
        // Parameters for the API call
        double latitude = 52.2864669620795d;
        double longitude = 4.68239055845954d;
        CountrycodeEnum countryCode = CountrycodeEnum.fromString(
                "NL");
        String deliveryDate = 
                "24-12-2022";
        String openingTime = 
                "09:00:00";
        List<LocationsDeliveryOptionEnum> deliveryOptions = null;

        // Set callback and perform API call
        LocationsResponseMultiple result = null;
        try {
            result = controller.getPickupLocationsByCoordinates(latitude, longitude, countryCode, deliveryDate, openingTime, deliveryOptions).getResult();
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
                "{\"GetLocationsResult\":{\"ResponseLocation\":[{\"Address\":{\"City\":\"City6\","
                + "\"Countrycode\":\"Countrycode2\",\"HouseNr\":136,\"HouseNrExt\":\"HouseNrExt4\","
                + "\"Remark\":\"Remark8\"},\"DeliveryOptions\":{\"string\":[\"string6\",\"string7"
                + "\"]},\"Distance\":244,\"Latitude\":103.5,\"LocationCode\":102}]}}",
                TestHelper.convertStreamToString(httpResponse.getResponse().getRawBody()), 
                false, true, false));
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v2_1/locations/area?LatitudeNorth=52.156439&amp;LongitudeWest=5.015643&amp;LatitudeSouth=52.017473&amp;LongitudeEast=5.065254&amp;CountryCode=NL&amp;DeliveryDate=24-12-2023&amp;OpeningTime=09%3A00%3A00"
     * \ -H "Accept: application/json" \ -H "apikey: APIKEY-HERE" \ ``` .
     * @throws Throwable exception if occurs.
     */
    @Test
    public void testTestGetPickupLocationsWithinArea() throws Exception {
        // Parameters for the API call
        double latitudeNorth = 52.156439d;
        double longitudeWest = 5.015643d;
        double latitudeSouth = 52.017473d;
        double longitudeEast = 5.065254d;
        CountrycodeEnum countryCode = CountrycodeEnum.fromString(
                "NL");
        String deliveryDate = 
                "24-12-2023";
        String openingTime = 
                "09:00:00";
        List<LocationsDeliveryOptionEnum> deliveryOptions = null;

        // Set callback and perform API call
        LocationsResponseMultiple result = null;
        try {
            result = controller.getPickupLocationsWithinArea(latitudeNorth, longitudeWest, latitudeSouth, longitudeEast, countryCode, deliveryDate, openingTime, deliveryOptions).getResult();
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
                "{\"GetLocationsResult\":{\"ResponseLocation\":[{\"Address\":{\"City\":\"City6\","
                + "\"Countrycode\":\"Countrycode2\",\"HouseNr\":136,\"HouseNrExt\":\"HouseNrExt4\","
                + "\"Remark\":\"Remark8\"},\"DeliveryOptions\":{\"string\":[\"string6\",\"string7"
                + "\"]},\"Distance\":244,\"Latitude\":103.5,\"LocationCode\":102}]}}",
                TestHelper.convertStreamToString(httpResponse.getResponse().getRawBody()), 
                false, true, false));
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v2_1/locations/lookup?LocationCode=216877" \ -H
     * "Accept: application/json" \ -H "apikey: APIKEY-HERE" ``` .
     * @throws Throwable exception if occurs.
     */
    @Test
    public void testTestGetPickupLocation() throws Exception {
        // Parameters for the API call
        String locationCode = 
                "216877";

        // Set callback and perform API call
        LocationResponseSingle result = null;
        try {
            result = controller.getPickupLocation(locationCode).getResult();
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
                "{\"GetLocationsResult\":{\"ResponseLocation\":{\"Address\":{\"City\":\"City6\",\"C"
                + "ountrycode\":\"Countrycode2\",\"HouseNr\":136,\"HouseNrExt\":\"HouseNrExt4\",\"R"
                + "emark\":\"Remark8\"},\"DeliveryOptions\":{\"string\":[\"string6\",\"string7\"]},"
                + "\"Distance\":244,\"Latitude\":103.5,\"LocationCode\":102}}}",
                TestHelper.convertStreamToString(httpResponse.getResponse().getRawBody()), 
                false, true, false));
    }

}

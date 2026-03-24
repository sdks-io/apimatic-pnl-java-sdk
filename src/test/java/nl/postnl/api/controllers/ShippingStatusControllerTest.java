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
import nl.postnl.api.models.LanguageEnum;
import nl.postnl.api.models.ShippingstatusResponse;
import nl.postnl.api.models.ShippingstatusResponseSignature;
import nl.postnl.api.models.ShippingstatusResponseUpdatedShipment;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

public class ShippingStatusControllerTest extends BaseControllerTest {

    /**
     * Client instance.
     */
    private static PostnlEcommerceClient client;
    
    /**
     * Controller instance (for all tests).
     */
    private static ShippingStatusController controller;

    /**
     * Setup test class.
     */
    @BeforeClass
    public static void setUpClass() {
        client = createConfiguration();
        controller = client.getShippingStatusController();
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
     * "https://api-sandbox.postnl.nl/shipment/v2/status/barcode/3SDEVC172649258" \ -H "Accept:
     * application/json" \ -H "apikey: APIKEY-HERE" \ ``` .
     * @throws Throwable exception if occurs.
     */
    @Test
    public void testTestGetStatusByBarcode() throws Exception {
        // Parameters for the API call
        String barcode = 
                "3SDEVC172649258";
        Boolean detail = false;
        LanguageEnum language = LanguageEnum.fromString(
                "NL");
        String maxDays = 
                "14";

        // Set callback and perform API call
        ShippingstatusResponse result = null;
        try {
            result = controller.getStatusByBarcode(barcode, detail, language, maxDays).getResult();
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
                "{\"CurrentStatus\":{\"Shipment\":{\"MainBarcode\":\"3SDEVC288882229\",\"Barcode\":"
                + "\"3SDEVC288882229\",\"ShipmentAmount\":\"1\",\"ShipmentCounter\":\"1\",\"Custome"
                + "r\":{\"CustomerCode\":\"DEVC\",\"CustomerNumber\":\"11223344\",\"Name\":\"Testac"
                + "count API PNP\"},\"ProductCode\":\"002285\",\"ProductDescription\":\"Parcels, do"
                + "mestic &lt;= 10 kg\",\"Reference\":\"202213331635095807\",\"DeliveryDate\":\"202"
                + "2-11-08\",\"Dimension\":{\"Height\":\"125\",\"Length\":\"250\",\"Volume\":\"6250"
                + "\",\"Weight\":\"180\",\"Width\":\"200\"},\"Address\":[{\"AddressType\":\"01\","
                + "\"Building\":\"{}\",\"City\":\"Utrecht\",\"CompanyName\":\"{}\",\"CountryCode\":"
                + "\"NL\",\"DepartmentName\":\"{}\",\"District\":\"{}\",\"FirstName\":\"Peter\",\"F"
                + "loor\":\"{}\",\"HouseNumber\":\"74\",\"HouseNumberSuffix\":\"{}\",\"LastName\":"
                + "\"de Ruiter\",\"Region\":\"{}\",\"Remark\":\"{}\",\"Street\":\"Molengraaffplants"
                + "oen\",\"Zipcode\":\"3571ZZ\"},{\"AddressType\":\"02\",\"Building\":\"{}\",\"City"
                + "\":\"Hoofddorp\",\"CompanyName\":\"PostNL Pakketten\",\"CountryCode\":\"NL\",\"D"
                + "epartmentName\":\"{}\",\"District\":\"{}\",\"FirstName\":\"{}\",\"Floor\":\"{}"
                + "\",\"HouseNumber\":\"42\",\"HouseNumberSuffix\":\"-60\",\"LastName\":\"{}\",\"Re"
                + "gion\":\"{}\",\"Remark\":\"{}\",\"Street\":\"Siriusdreef\",\"Zipcode\":\"2132WT"
                + "\"}],\"ProductOptions\":[{\"OptionCode\":\"6\",\"CharacteristicCode\":\"118\"}],"
                + "\"Status\":{\"TimeStamp\":\"08-11-2022 10:13:20\",\"StatusCode\":\"7\",\"StatusD"
                + "escription\":\"Shipment out for delivery\",\"PhaseCode\":\"3\",\"PhaseDescriptio"
                + "n\":\"Distribution\"}}}}",
                TestHelper.convertStreamToString(httpResponse.getResponse().getRawBody()), 
                false, true, false));
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v2/status/reference?detail=true&amp;language=NL&amp;customerCode={{CustomerCode}}&amp;customerNumber={{CustomerNumber}}&amp;reference=REF98173245876329"
     * \ -H "Accept: application/json" \ -H "apikey: APIKEY-HERE" ``` .
     * @throws Throwable exception if occurs.
     */
    @Test
    public void testTestGetStatusByReference() throws Exception {
        // Parameters for the API call
        String customerCode = 
                "DEVC";
        String customerNumber = 
                "11223344";
        String referenceId = 
                "REF-12345";
        Boolean detail = false;
        LanguageEnum language = LanguageEnum.fromString(
                "NL");
        String maxDays = 
                "14";

        // Set callback and perform API call
        ShippingstatusResponse result = null;
        try {
            result = controller.getStatusByReference(customerCode, customerNumber, referenceId, detail, language, maxDays).getResult();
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
                "{\"CurrentStatus\":{\"Shipment\":{\"MainBarcode\":\"3SDEVC288882229\",\"Barcode\":"
                + "\"3SDEVC288882229\",\"ShipmentAmount\":\"1\",\"ShipmentCounter\":\"1\",\"Custome"
                + "r\":{\"CustomerCode\":\"DEVC\",\"CustomerNumber\":\"11223344\",\"Name\":\"Testac"
                + "count API PNP\"},\"ProductCode\":\"002285\",\"ProductDescription\":\"Parcels, do"
                + "mestic &lt;= 10 kg\",\"Reference\":\"202213331635095807\",\"DeliveryDate\":\"202"
                + "2-11-08\",\"Dimension\":{\"Height\":\"125\",\"Length\":\"250\",\"Volume\":\"6250"
                + "\",\"Weight\":\"180\",\"Width\":\"200\"},\"Address\":[{\"AddressType\":\"01\","
                + "\"Building\":\"{}\",\"City\":\"Utrecht\",\"CompanyName\":\"{}\",\"CountryCode\":"
                + "\"NL\",\"DepartmentName\":\"{}\",\"District\":\"{}\",\"FirstName\":\"Peter\",\"F"
                + "loor\":\"{}\",\"HouseNumber\":\"74\",\"HouseNumberSuffix\":\"{}\",\"LastName\":"
                + "\"de Ruiter\",\"Region\":\"{}\",\"Remark\":\"{}\",\"Street\":\"Molengraaffplants"
                + "oen\",\"Zipcode\":\"3571ZZ\"},{\"AddressType\":\"02\",\"Building\":\"{}\",\"City"
                + "\":\"Hoofddorp\",\"CompanyName\":\"PostNL Pakketten\",\"CountryCode\":\"NL\",\"D"
                + "epartmentName\":\"{}\",\"District\":\"{}\",\"FirstName\":\"{}\",\"Floor\":\"{}"
                + "\",\"HouseNumber\":\"42\",\"HouseNumberSuffix\":\"-60\",\"LastName\":\"{}\",\"Re"
                + "gion\":\"{}\",\"Remark\":\"{}\",\"Street\":\"Siriusdreef\",\"Zipcode\":\"2132WT"
                + "\"}],\"ProductOptions\":[{\"OptionCode\":\"6\",\"CharacteristicCode\":\"118\"}],"
                + "\"Status\":{\"TimeStamp\":\"08-11-2022 10:13:20\",\"StatusCode\":\"7\",\"StatusD"
                + "escription\":\"Shipment out for delivery\",\"PhaseCode\":\"3\",\"PhaseDescriptio"
                + "n\":\"Distribution\"}}}}",
                TestHelper.convertStreamToString(httpResponse.getResponse().getRawBody()), 
                false, true, false));
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v2/status/signature/3SDEVC172649258" \ -H "Accept:
     * application/json" \ -H "apikey: APIKEY-HERE" ``` .
     * @throws Throwable exception if occurs.
     */
    @Test
    public void testTestGetShipmentSignature() throws Exception {
        // Parameters for the API call
        String barcode = 
                "3SDEVC172649258";

        // Set callback and perform API call
        ShippingstatusResponseSignature result = null;
        try {
            result = controller.getShipmentSignature(barcode).getResult();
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
                "{\"Signature\":{\"Barcode\":\"3SDEVC317858754\",\"SignatureDate\":\"2022-11-07T19:"
                + "28:16\",\"SignatureImage\":\"iVBORw0KGgoAAAANSUhEUgAAAogAAAGTCAYAAACrs[TRUNCATED"
                + "]\"}}",
                TestHelper.convertStreamToString(httpResponse.getResponse().getRawBody()), 
                false, true, false));
    }

    /**
     * Request example: ``` curl -X GET
     * "https://api-sandbox.postnl.nl/shipment/v2/status/11223344/updatedshipments?period=2022-12-25T10:00:00&amp;period=2022-12-25T10:12:00"
     * \ -H "Accept: application/json" \ -H "apikey: APIKEY-HERE" \ ``` .
     * @throws Throwable exception if occurs.
     */
    @Test
    public void testTestGetUpdatedStatusByCustomerNumber() throws Exception {
        // Parameters for the API call
        String customernumber = 
                "11223344";
        List<String> period = ApiHelper.deserializeArray(
                "[\"2022-11-07T12:00:00.000\",\"2022-11-07T12:05:00.000\"]",
                String[].class);

        // Set callback and perform API call
        List<ShippingstatusResponseUpdatedShipment> result = null;
        try {
            result = controller.getUpdatedStatusByCustomerNumber(customernumber, period).getResult();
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
                "[{\"Barcode\":\"3SDEVC2260332157\",\"CreationDate\":\"2022-11-07T00:00:00\",\"Cust"
                + "omerNumber\":\"11223344\",\"CustomerCode\":\"DEVC\",\"Status\":{\"Timestamp\":"
                + "\"2022-11-08T02:17:49\",\"StatusCode\":\"5\",\"StatusDescription\":\"Zending ges"
                + "orteerd\",\"PhaseCode\":\"2\",\"PhaseDescription\":\"Sortering\"}},{\"Barcode\":"
                + "\"3SDEVC775533088\",\"CreationDate\":\"2022-11-07T00:00:00\",\"CustomerNumber\":"
                + "\"11223344\",\"CustomerCode\":\"DEVC\",\"Status\":{\"Timestamp\":\"2022-11-08T04"
                + ":15:00\",\"StatusCode\":\"13\",\"StatusDescription\":\"Voorgemeld: nog niet aang"
                + "enomen\",\"PhaseCode\":\"1\",\"PhaseDescription\":\"Collectie\"}},{\"Barcode\":"
                + "\"3SDEVC563372025\",\"CreationDate\":\"2022-11-07T00:00:00\",\"CustomerNumber\":"
                + "\"11223344\",\"CustomerCode\":\"DEVC\",\"Status\":{\"Timestamp\":\"2022-11-08T04"
                + ":15:00\",\"StatusCode\":\"13\",\"StatusDescription\":\"Voorgemeld: nog niet aang"
                + "enomen\",\"PhaseCode\":\"1\",\"PhaseDescription\":\"Collectie\"}},{\"Barcode\":"
                + "\"3SDEVC336510881\",\"CreationDate\":\"2022-11-08T00:00:00\",\"CustomerNumber\":"
                + "\"11223344\",\"CustomerCode\":\"DEVC\",\"Status\":{\"Timestamp\":\"2022-11-08T01"
                + ":01:28\",\"StatusCode\":\"1\",\"StatusDescription\":\"Zending voorgemeld\",\"Pha"
                + "seCode\":\"1\",\"PhaseDescription\":\"Collectie\"}}]",
                TestHelper.convertStreamToString(httpResponse.getResponse().getRawBody()), 
                false, true, false));
    }

}

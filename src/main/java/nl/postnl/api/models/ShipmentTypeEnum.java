/*
 * PostnlEcommerceLib
 *
 * This file was automatically generated for PostNL by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package nl.postnl.api.models;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;


/**
 * ShipmentTypeEnum to be used.
 */
public enum ShipmentTypeEnum {
    GIFT,

    DOCUMENTS,

    ENUM_COMMERCIAL_GOODS,

    ENUM_COMMERCIAL_SAMPLE,

    ENUM_RETURNED_GOODS;


    private static TreeMap<String, ShipmentTypeEnum> valueMap = new TreeMap<>();
    private String value;

    static {
        GIFT.value = "Gift";
        DOCUMENTS.value = "Documents";
        ENUM_COMMERCIAL_GOODS.value = "Commercial Goods";
        ENUM_COMMERCIAL_SAMPLE.value = "Commercial Sample";
        ENUM_RETURNED_GOODS.value = "Returned Goods";

        valueMap.put("Gift", GIFT);
        valueMap.put("Documents", DOCUMENTS);
        valueMap.put("Commercial Goods", ENUM_COMMERCIAL_GOODS);
        valueMap.put("Commercial Sample", ENUM_COMMERCIAL_SAMPLE);
        valueMap.put("Returned Goods", ENUM_RETURNED_GOODS);
    }

    /**
     * Returns the enum member associated with the given string value.
     * @param toConvert String value to get enum member.
     * @return The enum member against the given string value.
     * @throws IOException when provided value is not mapped to any enum member.
     */
    @JsonCreator
    public static ShipmentTypeEnum constructFromString(String toConvert) throws IOException {
        ShipmentTypeEnum enumValue = fromString(toConvert);
        if (enumValue == null) {
            throw new IOException("Unable to create enum instance with value: " + toConvert);
        }
        return enumValue;
    }

    /**
     * Returns the enum member associated with the given string value.
     * @param toConvert String value to get enum member.
     * @return The enum member against the given string value.
     */
    public static ShipmentTypeEnum fromString(String toConvert) {
        return valueMap.get(toConvert);
    }

    /**
     * Returns the string value associated with the enum member.
     * @return The string value against enum member.
     */
    @JsonValue
    public String value() {
        return value;
    }
        
    /**
     * Get string representation of this enum.
     */
    @Override
    public String toString() {
        return value.toString();
    }

    /**
     * Convert list of ShipmentTypeEnum values to list of string values.
     * @param toConvert The list of ShipmentTypeEnum values to convert.
     * @return List of representative string values.
     */
    public static List<String> toValue(List<ShipmentTypeEnum> toConvert) {
        if (toConvert == null) {
            return null;
        }
        List<String> convertedValues = new ArrayList<>();
        for (ShipmentTypeEnum enumValue : toConvert) {
            convertedValues.add(enumValue.value);
        }
        return convertedValues;
    }
} 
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
 * CodeEnum to be used.
 */
public enum CodeEnum {
    ENUM_00,

    ENUM_01,

    ENUM_02,

    ENUM_03;


    private static TreeMap<String, CodeEnum> valueMap = new TreeMap<>();
    private String value;

    static {
        ENUM_00.value = "00";
        ENUM_01.value = "01";
        ENUM_02.value = "02";
        ENUM_03.value = "03";

        valueMap.put("00", ENUM_00);
        valueMap.put("01", ENUM_01);
        valueMap.put("02", ENUM_02);
        valueMap.put("03", ENUM_03);
    }

    /**
     * Returns the enum member associated with the given string value.
     * @param toConvert String value to get enum member.
     * @return The enum member against the given string value.
     * @throws IOException when provided value is not mapped to any enum member.
     */
    @JsonCreator
    public static CodeEnum constructFromString(String toConvert) throws IOException {
        CodeEnum enumValue = fromString(toConvert);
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
    public static CodeEnum fromString(String toConvert) {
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
     * Convert list of CodeEnum values to list of string values.
     * @param toConvert The list of CodeEnum values to convert.
     * @return List of representative string values.
     */
    public static List<String> toValue(List<CodeEnum> toConvert) {
        if (toConvert == null) {
            return null;
        }
        List<String> convertedValues = new ArrayList<>();
        for (CodeEnum enumValue : toConvert) {
            convertedValues.add(enumValue.value);
        }
        return convertedValues;
    }
} 
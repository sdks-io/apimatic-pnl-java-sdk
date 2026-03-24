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
 * LanguageEnum to be used.
 */
public enum LanguageEnum {
    NL,

    EN,

    CN,

    DE,

    FR;


    private static TreeMap<String, LanguageEnum> valueMap = new TreeMap<>();
    private String value;

    static {
        NL.value = "NL";
        EN.value = "EN";
        CN.value = "CN";
        DE.value = "DE";
        FR.value = "FR";

        valueMap.put("NL", NL);
        valueMap.put("EN", EN);
        valueMap.put("CN", CN);
        valueMap.put("DE", DE);
        valueMap.put("FR", FR);
    }

    /**
     * Returns the enum member associated with the given string value.
     * @param toConvert String value to get enum member.
     * @return The enum member against the given string value.
     * @throws IOException when provided value is not mapped to any enum member.
     */
    @JsonCreator
    public static LanguageEnum constructFromString(String toConvert) throws IOException {
        LanguageEnum enumValue = fromString(toConvert);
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
    public static LanguageEnum fromString(String toConvert) {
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
     * Convert list of LanguageEnum values to list of string values.
     * @param toConvert The list of LanguageEnum values to convert.
     * @return List of representative string values.
     */
    public static List<String> toValue(List<LanguageEnum> toConvert) {
        if (toConvert == null) {
            return null;
        }
        List<String> convertedValues = new ArrayList<>();
        for (LanguageEnum enumValue : toConvert) {
            convertedValues.add(enumValue.value);
        }
        return convertedValues;
    }
} 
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
 * CurrencyEnum to be used.
 */
public enum CurrencyEnum {
    EUR,

    GBP,

    USD,

    CNY;


    private static TreeMap<String, CurrencyEnum> valueMap = new TreeMap<>();
    private String value;

    static {
        EUR.value = "EUR";
        GBP.value = "GBP";
        USD.value = "USD";
        CNY.value = "CNY";

        valueMap.put("EUR", EUR);
        valueMap.put("GBP", GBP);
        valueMap.put("USD", USD);
        valueMap.put("CNY", CNY);
    }

    /**
     * Returns the enum member associated with the given string value.
     * @param toConvert String value to get enum member.
     * @return The enum member against the given string value.
     * @throws IOException when provided value is not mapped to any enum member.
     */
    @JsonCreator
    public static CurrencyEnum constructFromString(String toConvert) throws IOException {
        CurrencyEnum enumValue = fromString(toConvert);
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
    public static CurrencyEnum fromString(String toConvert) {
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
     * Convert list of CurrencyEnum values to list of string values.
     * @param toConvert The list of CurrencyEnum values to convert.
     * @return List of representative string values.
     */
    public static List<String> toValue(List<CurrencyEnum> toConvert) {
        if (toConvert == null) {
            return null;
        }
        List<String> convertedValues = new ArrayList<>();
        for (CurrencyEnum enumValue : toConvert) {
            convertedValues.add(enumValue.value);
        }
        return convertedValues;
    }
} 
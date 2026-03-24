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
 * CheckoutWarningOptionEnum to be used.
 */
public enum CheckoutWarningOptionEnum {
    DAYTIME,

    EVENING,

    SAMEDAY,

    SUNDAY,

    TODAY,

    ENUM_08001000,

    ENUM_08001200,

    ENUM_08001700,

    ENUM_08000900,

    PICKUP;


    private static TreeMap<String, CheckoutWarningOptionEnum> valueMap = new TreeMap<>();
    private String value;

    static {
        DAYTIME.value = "Daytime";
        EVENING.value = "Evening";
        SAMEDAY.value = "Sameday";
        SUNDAY.value = "Sunday";
        TODAY.value = "Today";
        ENUM_08001000.value = "08:00-10:00";
        ENUM_08001200.value = "08:00-12:00";
        ENUM_08001700.value = "08:00-17:00";
        ENUM_08000900.value = "08:00-09:00";
        PICKUP.value = "Pickup";

        valueMap.put("Daytime", DAYTIME);
        valueMap.put("Evening", EVENING);
        valueMap.put("Sameday", SAMEDAY);
        valueMap.put("Sunday", SUNDAY);
        valueMap.put("Today", TODAY);
        valueMap.put("08:00-10:00", ENUM_08001000);
        valueMap.put("08:00-12:00", ENUM_08001200);
        valueMap.put("08:00-17:00", ENUM_08001700);
        valueMap.put("08:00-09:00", ENUM_08000900);
        valueMap.put("Pickup", PICKUP);
    }

    /**
     * Returns the enum member associated with the given string value.
     * @param toConvert String value to get enum member.
     * @return The enum member against the given string value.
     * @throws IOException when provided value is not mapped to any enum member.
     */
    @JsonCreator
    public static CheckoutWarningOptionEnum constructFromString(String toConvert) throws IOException {
        CheckoutWarningOptionEnum enumValue = fromString(toConvert);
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
    public static CheckoutWarningOptionEnum fromString(String toConvert) {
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
     * Convert list of CheckoutWarningOptionEnum values to list of string values.
     * @param toConvert The list of CheckoutWarningOptionEnum values to convert.
     * @return List of representative string values.
     */
    public static List<String> toValue(List<CheckoutWarningOptionEnum> toConvert) {
        if (toConvert == null) {
            return null;
        }
        List<String> convertedValues = new ArrayList<>();
        for (CheckoutWarningOptionEnum enumValue : toConvert) {
            convertedValues.add(enumValue.value);
        }
        return convertedValues;
    }
} 
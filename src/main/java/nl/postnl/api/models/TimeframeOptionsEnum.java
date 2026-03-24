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
 * TimeframeOptionsEnum to be used.
 */
public enum TimeframeOptionsEnum {
    DAYTIME,

    TODAY,

    SAMEDAY,

    EVENING,

    MORNING,

    NOON,

    SUNDAY,

    AFTERNOON;


    private static TreeMap<String, TimeframeOptionsEnum> valueMap = new TreeMap<>();
    private String value;

    static {
        DAYTIME.value = "Daytime";
        TODAY.value = "Today";
        SAMEDAY.value = "Sameday";
        EVENING.value = "Evening";
        MORNING.value = "Morning";
        NOON.value = "Noon";
        SUNDAY.value = "Sunday";
        AFTERNOON.value = "Afternoon";

        valueMap.put("Daytime", DAYTIME);
        valueMap.put("Today", TODAY);
        valueMap.put("Sameday", SAMEDAY);
        valueMap.put("Evening", EVENING);
        valueMap.put("Morning", MORNING);
        valueMap.put("Noon", NOON);
        valueMap.put("Sunday", SUNDAY);
        valueMap.put("Afternoon", AFTERNOON);
    }

    /**
     * Returns the enum member associated with the given string value.
     * @param toConvert String value to get enum member.
     * @return The enum member against the given string value.
     * @throws IOException when provided value is not mapped to any enum member.
     */
    @JsonCreator
    public static TimeframeOptionsEnum constructFromString(String toConvert) throws IOException {
        TimeframeOptionsEnum enumValue = fromString(toConvert);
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
    public static TimeframeOptionsEnum fromString(String toConvert) {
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
     * Convert list of TimeframeOptionsEnum values to list of string values.
     * @param toConvert The list of TimeframeOptionsEnum values to convert.
     * @return List of representative string values.
     */
    public static List<String> toValue(List<TimeframeOptionsEnum> toConvert) {
        if (toConvert == null) {
            return null;
        }
        List<String> convertedValues = new ArrayList<>();
        for (TimeframeOptionsEnum enumValue : toConvert) {
            convertedValues.add(enumValue.value);
        }
        return convertedValues;
    }
} 
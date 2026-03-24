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
 * TypeEnum to be used.
 */
public enum TypeEnum {
    ENUM_2S,

    ENUM_3S,

    CC,

    CP,

    CD,

    CF,

    LA,

    RI,

    UE;


    private static TreeMap<String, TypeEnum> valueMap = new TreeMap<>();
    private String value;

    static {
        ENUM_2S.value = "2S";
        ENUM_3S.value = "3S";
        CC.value = "CC";
        CP.value = "CP";
        CD.value = "CD";
        CF.value = "CF";
        LA.value = "LA";
        RI.value = "RI";
        UE.value = "UE";

        valueMap.put("2S", ENUM_2S);
        valueMap.put("3S", ENUM_3S);
        valueMap.put("CC", CC);
        valueMap.put("CP", CP);
        valueMap.put("CD", CD);
        valueMap.put("CF", CF);
        valueMap.put("LA", LA);
        valueMap.put("RI", RI);
        valueMap.put("UE", UE);
    }

    /**
     * Returns the enum member associated with the given string value.
     * @param toConvert String value to get enum member.
     * @return The enum member against the given string value.
     * @throws IOException when provided value is not mapped to any enum member.
     */
    @JsonCreator
    public static TypeEnum constructFromString(String toConvert) throws IOException {
        TypeEnum enumValue = fromString(toConvert);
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
    public static TypeEnum fromString(String toConvert) {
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
     * Convert list of TypeEnum values to list of string values.
     * @param toConvert The list of TypeEnum values to convert.
     * @return List of representative string values.
     */
    public static List<String> toValue(List<TypeEnum> toConvert) {
        if (toConvert == null) {
            return null;
        }
        List<String> convertedValues = new ArrayList<>();
        for (TypeEnum enumValue : toConvert) {
            convertedValues.add(enumValue.value);
        }
        return convertedValues;
    }
} 
/*
 * PostnlEcommerceLib
 *
 * This file was automatically generated for PostNL by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package nl.postnl.api.models;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonSetter;
import java.util.List;

/**
 * This is a model class for HazardousMaterial type.
 */
public class HazardousMaterial {
    private String toxicSubstanceCode;
    private List<String> additionalToxicSubstanceCode;
    private String aDRPoints;
    private String tunnelCode;
    private String packagingGroupCode;
    private String packagingGroupDescription;
    private String grossWeight;
    private String uNDGNumber;
    private String transportCategoryCode;
    private String chemicalTechnicalDescription;

    /**
     * Default constructor.
     */
    public HazardousMaterial() {
    }

    /**
     * Initialization constructor.
     * @param  toxicSubstanceCode  String value for toxicSubstanceCode.
     * @param  additionalToxicSubstanceCode  List of String value for additionalToxicSubstanceCode.
     * @param  aDRPoints  String value for aDRPoints.
     * @param  tunnelCode  String value for tunnelCode.
     * @param  packagingGroupCode  String value for packagingGroupCode.
     * @param  packagingGroupDescription  String value for packagingGroupDescription.
     * @param  grossWeight  String value for grossWeight.
     * @param  uNDGNumber  String value for uNDGNumber.
     * @param  transportCategoryCode  String value for transportCategoryCode.
     * @param  chemicalTechnicalDescription  String value for chemicalTechnicalDescription.
     */
    public HazardousMaterial(
            String toxicSubstanceCode,
            List<String> additionalToxicSubstanceCode,
            String aDRPoints,
            String tunnelCode,
            String packagingGroupCode,
            String packagingGroupDescription,
            String grossWeight,
            String uNDGNumber,
            String transportCategoryCode,
            String chemicalTechnicalDescription) {
        this.toxicSubstanceCode = toxicSubstanceCode;
        this.additionalToxicSubstanceCode = additionalToxicSubstanceCode;
        this.aDRPoints = aDRPoints;
        this.tunnelCode = tunnelCode;
        this.packagingGroupCode = packagingGroupCode;
        this.packagingGroupDescription = packagingGroupDescription;
        this.grossWeight = grossWeight;
        this.uNDGNumber = uNDGNumber;
        this.transportCategoryCode = transportCategoryCode;
        this.chemicalTechnicalDescription = chemicalTechnicalDescription;
    }

    /**
     * Getter for ToxicSubstanceCode.
     * Toxic substance code as stated in the ADR agreement
     * @return Returns the String
     */
    @JsonGetter("ToxicSubstanceCode")
    public String getToxicSubstanceCode() {
        return toxicSubstanceCode;
    }

    /**
     * Setter for ToxicSubstanceCode.
     * Toxic substance code as stated in the ADR agreement
     * @param toxicSubstanceCode Value for String
     */
    @JsonSetter("ToxicSubstanceCode")
    public void setToxicSubstanceCode(String toxicSubstanceCode) {
        this.toxicSubstanceCode = toxicSubstanceCode;
    }

    /**
     * Getter for AdditionalToxicSubstanceCode.
     * Array of additional toxic substance codes as stated in the ADR agreement
     * @return Returns the List of String
     */
    @JsonGetter("AdditionalToxicSubstanceCode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public List<String> getAdditionalToxicSubstanceCode() {
        return additionalToxicSubstanceCode;
    }

    /**
     * Setter for AdditionalToxicSubstanceCode.
     * Array of additional toxic substance codes as stated in the ADR agreement
     * @param additionalToxicSubstanceCode Value for List of String
     */
    @JsonSetter("AdditionalToxicSubstanceCode")
    public void setAdditionalToxicSubstanceCode(List<String> additionalToxicSubstanceCode) {
        this.additionalToxicSubstanceCode = additionalToxicSubstanceCode;
    }

    /**
     * Getter for ADRPoints.
     * The amount of ADR points
     * @return Returns the String
     */
    @JsonGetter("ADRPoints")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getADRPoints() {
        return aDRPoints;
    }

    /**
     * Setter for ADRPoints.
     * The amount of ADR points
     * @param aDRPoints Value for String
     */
    @JsonSetter("ADRPoints")
    public void setADRPoints(String aDRPoints) {
        this.aDRPoints = aDRPoints;
    }

    /**
     * Getter for TunnelCode.
     * The code indicating for which category of tunnels passage is prohibited with these goods.
     * @return Returns the String
     */
    @JsonGetter("TunnelCode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getTunnelCode() {
        return tunnelCode;
    }

    /**
     * Setter for TunnelCode.
     * The code indicating for which category of tunnels passage is prohibited with these goods.
     * @param tunnelCode Value for String
     */
    @JsonSetter("TunnelCode")
    public void setTunnelCode(String tunnelCode) {
        this.tunnelCode = tunnelCode;
    }

    /**
     * Getter for PackagingGroupCode.
     * Code identifying the category of the packaging material.
     * @return Returns the String
     */
    @JsonGetter("PackagingGroupCode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getPackagingGroupCode() {
        return packagingGroupCode;
    }

    /**
     * Setter for PackagingGroupCode.
     * Code identifying the category of the packaging material.
     * @param packagingGroupCode Value for String
     */
    @JsonSetter("PackagingGroupCode")
    public void setPackagingGroupCode(String packagingGroupCode) {
        this.packagingGroupCode = packagingGroupCode;
    }

    /**
     * Getter for PackagingGroupDescription.
     * Description of the packaging material
     * @return Returns the String
     */
    @JsonGetter("PackagingGroupDescription")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getPackagingGroupDescription() {
        return packagingGroupDescription;
    }

    /**
     * Setter for PackagingGroupDescription.
     * Description of the packaging material
     * @param packagingGroupDescription Value for String
     */
    @JsonSetter("PackagingGroupDescription")
    public void setPackagingGroupDescription(String packagingGroupDescription) {
        this.packagingGroupDescription = packagingGroupDescription;
    }

    /**
     * Getter for GrossWeight.
     * Gross weight of the goods in grams.
     * @return Returns the String
     */
    @JsonGetter("GrossWeight")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getGrossWeight() {
        return grossWeight;
    }

    /**
     * Setter for GrossWeight.
     * Gross weight of the goods in grams.
     * @param grossWeight Value for String
     */
    @JsonSetter("GrossWeight")
    public void setGrossWeight(String grossWeight) {
        this.grossWeight = grossWeight;
    }

    /**
     * Getter for UNDGNumber.
     * The UNDG number
     * @return Returns the String
     */
    @JsonGetter("UNDGNumber")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getUNDGNumber() {
        return uNDGNumber;
    }

    /**
     * Setter for UNDGNumber.
     * The UNDG number
     * @param uNDGNumber Value for String
     */
    @JsonSetter("UNDGNumber")
    public void setUNDGNumber(String uNDGNumber) {
        this.uNDGNumber = uNDGNumber;
    }

    /**
     * Getter for TransportCategoryCode.
     * The transport category code
     * @return Returns the String
     */
    @JsonGetter("TransportCategoryCode")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getTransportCategoryCode() {
        return transportCategoryCode;
    }

    /**
     * Setter for TransportCategoryCode.
     * The transport category code
     * @param transportCategoryCode Value for String
     */
    @JsonSetter("TransportCategoryCode")
    public void setTransportCategoryCode(String transportCategoryCode) {
        this.transportCategoryCode = transportCategoryCode;
    }

    /**
     * Getter for ChemicalTechnicalDescription.
     * The chemical technical description of the goods.
     * @return Returns the String
     */
    @JsonGetter("ChemicalTechnicalDescription")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public String getChemicalTechnicalDescription() {
        return chemicalTechnicalDescription;
    }

    /**
     * Setter for ChemicalTechnicalDescription.
     * The chemical technical description of the goods.
     * @param chemicalTechnicalDescription Value for String
     */
    @JsonSetter("ChemicalTechnicalDescription")
    public void setChemicalTechnicalDescription(String chemicalTechnicalDescription) {
        this.chemicalTechnicalDescription = chemicalTechnicalDescription;
    }

    /**
     * Converts this HazardousMaterial into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "HazardousMaterial [" + "toxicSubstanceCode=" + toxicSubstanceCode
                + ", additionalToxicSubstanceCode=" + additionalToxicSubstanceCode + ", aDRPoints="
                + aDRPoints + ", tunnelCode=" + tunnelCode + ", packagingGroupCode="
                + packagingGroupCode + ", packagingGroupDescription=" + packagingGroupDescription
                + ", grossWeight=" + grossWeight + ", uNDGNumber=" + uNDGNumber
                + ", transportCategoryCode=" + transportCategoryCode
                + ", chemicalTechnicalDescription=" + chemicalTechnicalDescription + "]";
    }

    /**
     * Builds a new {@link HazardousMaterial.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link HazardousMaterial.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder(toxicSubstanceCode)
                .additionalToxicSubstanceCode(getAdditionalToxicSubstanceCode())
                .aDRPoints(getADRPoints())
                .tunnelCode(getTunnelCode())
                .packagingGroupCode(getPackagingGroupCode())
                .packagingGroupDescription(getPackagingGroupDescription())
                .grossWeight(getGrossWeight())
                .uNDGNumber(getUNDGNumber())
                .transportCategoryCode(getTransportCategoryCode())
                .chemicalTechnicalDescription(getChemicalTechnicalDescription());
        return builder;
    }

    /**
     * Class to build instances of {@link HazardousMaterial}.
     */
    public static class Builder {
        private String toxicSubstanceCode;
        private List<String> additionalToxicSubstanceCode;
        private String aDRPoints;
        private String tunnelCode;
        private String packagingGroupCode;
        private String packagingGroupDescription;
        private String grossWeight;
        private String uNDGNumber;
        private String transportCategoryCode;
        private String chemicalTechnicalDescription;

        /**
         * Initialization constructor.
         */
        public Builder() {
        }

        /**
         * Initialization constructor.
         * @param  toxicSubstanceCode  String value for toxicSubstanceCode.
         */
        public Builder(String toxicSubstanceCode) {
            this.toxicSubstanceCode = toxicSubstanceCode;
        }

        /**
         * Setter for toxicSubstanceCode.
         * @param  toxicSubstanceCode  String value for toxicSubstanceCode.
         * @return Builder
         */
        public Builder toxicSubstanceCode(String toxicSubstanceCode) {
            this.toxicSubstanceCode = toxicSubstanceCode;
            return this;
        }

        /**
         * Setter for additionalToxicSubstanceCode.
         * @param  additionalToxicSubstanceCode  List of String value for
         *         additionalToxicSubstanceCode.
         * @return Builder
         */
        public Builder additionalToxicSubstanceCode(List<String> additionalToxicSubstanceCode) {
            this.additionalToxicSubstanceCode = additionalToxicSubstanceCode;
            return this;
        }

        /**
         * Setter for aDRPoints.
         * @param  aDRPoints  String value for aDRPoints.
         * @return Builder
         */
        public Builder aDRPoints(String aDRPoints) {
            this.aDRPoints = aDRPoints;
            return this;
        }

        /**
         * Setter for tunnelCode.
         * @param  tunnelCode  String value for tunnelCode.
         * @return Builder
         */
        public Builder tunnelCode(String tunnelCode) {
            this.tunnelCode = tunnelCode;
            return this;
        }

        /**
         * Setter for packagingGroupCode.
         * @param  packagingGroupCode  String value for packagingGroupCode.
         * @return Builder
         */
        public Builder packagingGroupCode(String packagingGroupCode) {
            this.packagingGroupCode = packagingGroupCode;
            return this;
        }

        /**
         * Setter for packagingGroupDescription.
         * @param  packagingGroupDescription  String value for packagingGroupDescription.
         * @return Builder
         */
        public Builder packagingGroupDescription(String packagingGroupDescription) {
            this.packagingGroupDescription = packagingGroupDescription;
            return this;
        }

        /**
         * Setter for grossWeight.
         * @param  grossWeight  String value for grossWeight.
         * @return Builder
         */
        public Builder grossWeight(String grossWeight) {
            this.grossWeight = grossWeight;
            return this;
        }

        /**
         * Setter for uNDGNumber.
         * @param  uNDGNumber  String value for uNDGNumber.
         * @return Builder
         */
        public Builder uNDGNumber(String uNDGNumber) {
            this.uNDGNumber = uNDGNumber;
            return this;
        }

        /**
         * Setter for transportCategoryCode.
         * @param  transportCategoryCode  String value for transportCategoryCode.
         * @return Builder
         */
        public Builder transportCategoryCode(String transportCategoryCode) {
            this.transportCategoryCode = transportCategoryCode;
            return this;
        }

        /**
         * Setter for chemicalTechnicalDescription.
         * @param  chemicalTechnicalDescription  String value for chemicalTechnicalDescription.
         * @return Builder
         */
        public Builder chemicalTechnicalDescription(String chemicalTechnicalDescription) {
            this.chemicalTechnicalDescription = chemicalTechnicalDescription;
            return this;
        }

        /**
         * Builds a new {@link HazardousMaterial} object using the set fields.
         * @return {@link HazardousMaterial}
         */
        public HazardousMaterial build() {
            return new HazardousMaterial(toxicSubstanceCode, additionalToxicSubstanceCode,
                    aDRPoints, tunnelCode, packagingGroupCode, packagingGroupDescription,
                    grossWeight, uNDGNumber, transportCategoryCode, chemicalTechnicalDescription);
        }
    }
}

/*
 * PostnlEcommerceLib
 *
 * This file was automatically generated for PostNL by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package nl.postnl.api.models;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonSetter;

/**
 * This is a model class for Group type.
 */
public class Group {
    private String groupType;
    private Integer groupSequence;
    private Integer groupCount;
    private String mainBarcode;

    /**
     * Default constructor.
     */
    public Group() {
    }

    /**
     * Initialization constructor.
     * @param  groupType  String value for groupType.
     * @param  mainBarcode  String value for mainBarcode.
     * @param  groupSequence  Integer value for groupSequence.
     * @param  groupCount  Integer value for groupCount.
     */
    public Group(
            String groupType,
            String mainBarcode,
            Integer groupSequence,
            Integer groupCount) {
        this.groupType = groupType;
        this.groupSequence = groupSequence;
        this.groupCount = groupCount;
        this.mainBarcode = mainBarcode;
    }

    /**
     * Getter for GroupType.
     * Group sort that determines the type of group that is indicated. This is a code. For possible
     * values, please see
     * [here](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/group-types)
     * @return Returns the String
     */
    @JsonGetter("GroupType")
    public String getGroupType() {
        return groupType;
    }

    /**
     * Setter for GroupType.
     * Group sort that determines the type of group that is indicated. This is a code. For possible
     * values, please see
     * [here](https://developer.postnl.nl/docs/#/http/reference-data/reference-codes/group-types)
     * @param groupType Value for String
     */
    @JsonSetter("GroupType")
    public void setGroupType(String groupType) {
        this.groupType = groupType;
    }

    /**
     * Getter for GroupSequence.
     * Sequence number of the collo within the complete shipment (e.g. collo 2 of 4) Mandatory for
     * multicollo shipments
     * @return Returns the Integer
     */
    @JsonGetter("GroupSequence")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Integer getGroupSequence() {
        return groupSequence;
    }

    /**
     * Setter for GroupSequence.
     * Sequence number of the collo within the complete shipment (e.g. collo 2 of 4) Mandatory for
     * multicollo shipments
     * @param groupSequence Value for Integer
     */
    @JsonSetter("GroupSequence")
    public void setGroupSequence(Integer groupSequence) {
        this.groupSequence = groupSequence;
    }

    /**
     * Getter for GroupCount.
     * Total number of colli in the shipment (in case of multicolli shipments) Mandatory for
     * multicollo shipments
     * @return Returns the Integer
     */
    @JsonGetter("GroupCount")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public Integer getGroupCount() {
        return groupCount;
    }

    /**
     * Setter for GroupCount.
     * Total number of colli in the shipment (in case of multicolli shipments) Mandatory for
     * multicollo shipments
     * @param groupCount Value for Integer
     */
    @JsonSetter("GroupCount")
    public void setGroupCount(Integer groupCount) {
        this.groupCount = groupCount;
    }

    /**
     * Getter for MainBarcode.
     * Main barcode for the shipment (in case of multicolli shipments) Mandatory for multicollo
     * shipments
     * @return Returns the String
     */
    @JsonGetter("MainBarcode")
    public String getMainBarcode() {
        return mainBarcode;
    }

    /**
     * Setter for MainBarcode.
     * Main barcode for the shipment (in case of multicolli shipments) Mandatory for multicollo
     * shipments
     * @param mainBarcode Value for String
     */
    @JsonSetter("MainBarcode")
    public void setMainBarcode(String mainBarcode) {
        this.mainBarcode = mainBarcode;
    }

    /**
     * Converts this Group into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "Group [" + "groupType=" + groupType + ", mainBarcode=" + mainBarcode
                + ", groupSequence=" + groupSequence + ", groupCount=" + groupCount + "]";
    }

    /**
     * Builds a new {@link Group.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link Group.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder(groupType, mainBarcode)
                .groupSequence(getGroupSequence())
                .groupCount(getGroupCount());
        return builder;
    }

    /**
     * Class to build instances of {@link Group}.
     */
    public static class Builder {
        private String groupType;
        private String mainBarcode;
        private Integer groupSequence;
        private Integer groupCount;

        /**
         * Initialization constructor.
         */
        public Builder() {
        }

        /**
         * Initialization constructor.
         * @param  groupType  String value for groupType.
         * @param  mainBarcode  String value for mainBarcode.
         */
        public Builder(String groupType, String mainBarcode) {
            this.groupType = groupType;
            this.mainBarcode = mainBarcode;
        }

        /**
         * Setter for groupType.
         * @param  groupType  String value for groupType.
         * @return Builder
         */
        public Builder groupType(String groupType) {
            this.groupType = groupType;
            return this;
        }

        /**
         * Setter for mainBarcode.
         * @param  mainBarcode  String value for mainBarcode.
         * @return Builder
         */
        public Builder mainBarcode(String mainBarcode) {
            this.mainBarcode = mainBarcode;
            return this;
        }

        /**
         * Setter for groupSequence.
         * @param  groupSequence  Integer value for groupSequence.
         * @return Builder
         */
        public Builder groupSequence(Integer groupSequence) {
            this.groupSequence = groupSequence;
            return this;
        }

        /**
         * Setter for groupCount.
         * @param  groupCount  Integer value for groupCount.
         * @return Builder
         */
        public Builder groupCount(Integer groupCount) {
            this.groupCount = groupCount;
            return this;
        }

        /**
         * Builds a new {@link Group} object using the set fields.
         * @return {@link Group}
         */
        public Group build() {
            return new Group(groupType, mainBarcode, groupSequence, groupCount);
        }
    }
}

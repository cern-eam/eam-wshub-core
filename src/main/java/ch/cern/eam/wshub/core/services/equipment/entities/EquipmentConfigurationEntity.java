package ch.cern.eam.wshub.core.services.equipment.entities;

import ch.cern.eam.wshub.core.annotations.InforField;
import ch.cern.eam.wshub.core.services.entities.CustomField;
import ch.cern.eam.wshub.core.services.entities.UserDefinedFields;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.Entity;
import javax.persistence.Transient;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Date;
@Getter
@Setter
@Entity
public class EquipmentConfigurationEntity implements Serializable {

    @Transient
    @InforField(xpath = "EQUIPMENTCONFIGURATIONID/EQUIPMENTCONFIGURATIONCODE")
    private String equipmentConfigCode;
    @Transient
    @InforField(xpath = "EQUIPMENTCONFIGURATIONID/DESCRIPTION")
    private String equipmentConfigDesc;

    @Transient
    @InforField(xpath = "EQUIPMENTCONFIGURATIONID/ORGANIZATIONID/ORGANIZATIONCODE")
    private String organizationCode;

    @Transient
    @InforField(xpath = "EQUIPMENTCONFIGURATIONID/ORGANIZATIONID/DESCRIPTION", readOnly = true)
    private String organizationDesc;

    @Transient
    @InforField(xpath = "EQUIPMENTCONFIGSTATUS/STATUSCODE")
    private String equipmentConfigStatusCode;

    @Transient
    @InforField(xpath = "EQUIPMENTCONFIGSTATUS/DESCRIPTION", readOnly = true)
    private String equipmentConfigStatusDesc;

    @Transient
    @InforField(xpath = "DEPARTMENTID/DEPARTMENTCODE", nullifyParentLevel = 1)
    private String configurationDepartmentCode;

    @Transient
    @InforField(xpath = "DEPARTMENTID/DESCRIPTION", nullifyParentLevel = 0)
    private String configurationDepartmentDesc;

    @Transient
    @InforField(xpath = "EQUIPMENTCONFIGURATIONID/REVISIONNUM")
    private BigDecimal revisionNum;

    @Transient
    @InforField(xpath = "TYPE/TYPECODE")
    private String equipmentTypeCode;

    @Transient
    @InforField(xpath = "TYPE/DESCRIPTION")
    private String equipmentTypeDesc;

    @Transient
    @InforField(xpath = "USERDEFINEDAREA")
    private CustomField[] customFields;


    // Configuration Details
    @Transient
    @InforField(xpath = "ConfigurationDetails/CLASSID/CLASSCODE")
    private String configurationClassCode;

    @Transient
    @InforField(xpath = "ConfigurationDetails/CLASSID/DESCRIPTION", readOnly = true)
    private String configurationClassDesc;

    @Transient
    @InforField(xpath = "ConfigurationDetails/CATEGORYID/CATEGORYCODE")
    private String configurationCategoryCode;

    @Transient
    @InforField(xpath = "ConfigurationDetails/CATEGORYID/DESCRIPTION", readOnly = true)
    private String configurationCategoryDesc;

    @Transient
    @InforField(xpath = "ConfigurationDetails/CREATEDDATE")
    private Date dateCreated;

    @Transient
    @InforField(xpath = "ConfigurationDetails/DATEUPDATED")
    private Date dateUpdated;

    @Transient
    @InforField(xpath = "ConfigurationDetails/CREATEDBY/USERCODE")
    private String createdBy;

    @Transient
    @InforField(xpath = "ConfigurationDetails/UPDATEDBY/USERCODE")
    private String updatedBy;

    @Transient
    @InforField(xpath = "ConfigurationDetails/CLASSID/ORGANIZATIONID/ORGANIZATIONCODE")
    private String classOrganizationCode;

    @Transient
    @InforField(xpath = "ConfigurationDetails/CLASSID/ORGANIZATIONID/DESCRIPTION")
    private String getClassOrganizationDesc;

    @Transient
    @InforField(xpath = "ConfigurationDetails/COSTCODEID/COSTCODE")
    private String costCode;

    @Transient
    @InforField(xpath = "ConfigurationDetails/COSTCODEID/DESCRIPTION")
    private String costCodeDesc;

    @Transient
    @InforField(xpath = "ConfigurationDetails/ASSETVALUE")
    private BigDecimal equipmentValue;


    // Equipment Generation Details
    @Transient
    @InforField(xpath = "EquipmentGenerationDetails/EQUIPMENTPREFIX")
    private String equipmentPrefix;

    @Transient
    @InforField(xpath = "EquipmentGenerationDetails/EQUIPMENTSUFFIX")
    private String equipmentSuffix;

    @Transient
    @InforField(xpath = "EquipmentGenerationDetails/CREATEASSPECIFIC")
    private Boolean createAsSpecific;

    @Transient
    @InforField(xpath = "EquipmentGenerationDetails/STATUS/STATUSCODE")
    private String equipmentStatusCode;

    @Transient
    @InforField(xpath = "EquipmentGenerationDetails/STATUS/DESCRIPTION", readOnly = true)
    private String equipmentStatusDesc;

    @Transient
    @InforField(xpath = "EquipmentGenerationDetails/SEQUENCELENGTH")
    private BigInteger equipmentSequenceLength;

    @Transient
    @InforField(xpath = "EquipmentGenerationDetails/AUTONUMBER")
    private Boolean autoNumber;

    @Transient
    @InforField(xpath = "EquipmentGenerationDetails/SAMPLECODE")
    private String sampleCode;

    @Transient
    @InforField(xpath = "EquipmentGenerationDetails/COMMISSIONINGWORKORDERID/JOBNUM")
    private String commissioningWONum;

    @Transient
    @InforField(xpath = "EquipmentGenerationDetails/COMMISSIONINGWORKORDERID/DESCRIPTION", readOnly = true)
    private String commissioningWODesc;


    // Tracking Details
    @Transient
    @InforField(xpath = "TrackingDetails/MANUFACTURERCODE")
    private String manufacturerCode;

    @Transient
    @InforField(xpath = "TrackingDetails/MODEL")
    private String model;

    @Transient
    @InforField(xpath = "TrackingDetails/MODELREVISION")
    private String modelRevision;

    @Transient
    @InforField(xpath = "PARTID/PARTCODE")
    private String partCode;

    @Transient
    @InforField(xpath = "ContractAndRentalDetails/ISRENTAL")
    private Boolean isRental;

    @Transient
    @InforField(xpath = "ContractAndRentalDetails/RENTALTEMPLATEID/RENTALTEMPLATECODE")
    private String rentalTemplate;

    @Transient
    @InforField(xpath = "ContractAndRentalDetails/ISCONTRACT")
    private Boolean isContract;
    @Transient
    @InforField(xpath = "ConfigurationDetails/VEHICLETYPE/TYPECODE")
    private String vehicleType;

    @Transient
    @InforField(xpath = "UserDefinedFields")
    private UserDefinedFields userDefinedFields;

    @Override
    public String toString() {
        return "EquipmentConfigurationEntity{" +
                "equipmentConfigCode='" + equipmentConfigCode + '\'' +
                ", equipmentConfigDesc='" + equipmentConfigDesc + '\'' +
                ", organizationCode='" + organizationCode + '\'' +
                ", organizationDesc='" + organizationDesc + '\'' +
                ", equipmentConfigStatusCode='" + equipmentConfigStatusCode + '\'' +
                ", equipmentConfigStatusDesc='" + equipmentConfigStatusDesc + '\'' +
                ", configurationDepartmentCode='" + configurationDepartmentCode + '\'' +
                ", configurationDepartmentDesc='" + configurationDepartmentDesc + '\'' +
                ", revisionNum=" + revisionNum +
                ", equipmentTypeCode='" + equipmentTypeCode + '\'' +
                ", equipmentTypeDesc='" + equipmentTypeDesc + '\'' +
                ", customFields=" + Arrays.toString(customFields) +
                ", configurationClassCode='" + configurationClassCode + '\'' +
                ", configurationClassDesc='" + configurationClassDesc + '\'' +
                ", configurationCategoryCode='" + configurationCategoryCode + '\'' +
                ", configurationCategoryDesc='" + configurationCategoryDesc + '\'' +
                ", dateCreated=" + dateCreated +
                ", dateUpdated=" + dateUpdated +
                ", createdBy='" + createdBy + '\'' +
                ", updatedBy='" + updatedBy + '\'' +
                ", classOrganizationCode='" + classOrganizationCode + '\'' +
                ", getClassOrganizationDesc='" + getClassOrganizationDesc + '\'' +
                ", costCode='" + costCode + '\'' +
                ", costCodeDesc='" + costCodeDesc + '\'' +
                ", equipmentValue=" + equipmentValue +
                ", equipmentPrefix='" + equipmentPrefix + '\'' +
                ", equipmentSuffix='" + equipmentSuffix + '\'' +
                ", createAsSpecific=" + createAsSpecific +
                ", equipmentStatusCode='" + equipmentStatusCode + '\'' +
                ", equipmentStatusDesc='" + equipmentStatusDesc + '\'' +
                ", equipmentSequenceLength=" + equipmentSequenceLength +
                ", autoNumber=" + autoNumber +
                ", sampleCode='" + sampleCode + '\'' +
                ", commissioningWONum='" + commissioningWONum + '\'' +
                ", commissioningWODesc='" + commissioningWODesc + '\'' +
                ", manufacturerCode='" + manufacturerCode + '\'' +
                ", model='" + model + '\'' +
                ", modelRevision='" + modelRevision + '\'' +
                ", partCode='" + partCode + '\'' +
                ", userDefinedFields=" + userDefinedFields +
                '}';
    }
}

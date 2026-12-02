package ch.cern.eam.wshub.core.services.equipment.entities;

import ch.cern.eam.wshub.core.adapters.BigDecimalAdapter;
import ch.cern.eam.wshub.core.adapters.DateAdapter;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.Entity;
import javax.persistence.Transient;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Getter
@Setter
public class EquipmentGenerationEntity implements Serializable {

    @Transient
    private String equipmentGenerationCode;
    @Transient
    private String equipmentGenerationDesc;
    @Transient
    private String organizationCode;
    @Transient
    private String organizationDesc;
    @Transient
    private String description;
    @Transient
    private String equipmentConfigurationCode;
    @Transient
    private String equipmentConfigurationDesc;
    @Transient
    private String equipmentDepartmentCode;
    @Transient
    private String equipmentDepartmentDesc;
    @Transient
    private String equipmentLocationCode;
    @Transient
    private String equipmentLocationDesc;
    @Transient
    private String equipmentCostCode;
    @Transient
    private String equipmentCostCodeDesc;
    @Transient
    private String equipmentAssignedToCode;
    @Transient
    private String equipmentAssignedToDesc;
    @Transient
    private BigDecimal revisionNum;
    @Transient
    private Date lastUpdatedDate;
    @Transient
    private Date createdDate;
    @Transient
    private Date dateUpdated;
    @Transient
    private Date commissionDate;
    @Transient
    private String createdBy;
    @Transient
    private String updatedBy;
    @Transient
    private String equipmentStatusCode;
    @Transient
    private String equipmentStatusDesc;
    @Transient
    private String statusCode;
    @Transient
    private String statusDesc;
    @Transient
    private String storeCode;
    @Transient
    private String binCode;
    @Transient
    private String lotCode;
    @Transient
    private String partCode;
    @Transient
    private BigDecimal generateCount;
    @Transient
    private String processed;
    @Transient
    private String active;
    @Transient
    private String awaitingPurchase;
    @Transient
    private String processError;
    @Transient
    private String processRunning;
    @Transient
    private String allSpecific;
    @Transient
    private String setDueValues;
    @Transient
    private String activateMps;
    @Transient
    private String createCommissioningWO;
    @Transient
    private String topLevelOnly;
    @Transient
    private String allDependent;
    @Transient
    private String allCostRollup;
    @Transient
    private String copyComments;
    @Transient
    private String copyDocuments;
    @Transient
    private String copyCustomfields;
    @Transient
    private String copyDepreciation;
    @Transient
    private String copyMeters;
    @Transient
    private String copyPartsAssociated;
    @Transient
    private String copyWarranties;
    @Transient
    private String copyPMSchedules;
    @Transient
    private String copyMaintenancePatterns;
    @Transient
    private String copySafety;
    @Transient
    private String copyPermits;
    @Transient
    private String copyCalibration;
    @Transient
    private String copyTestPoints;
    @Transient
    private String commissioningWONumber;
    @Transient
    private String commissioningWODesc;
    @Transient
    private String commissioningWOCostCode;
    @Transient
    private String commissioningWOCostDesc;
    @Transient
    private String commissioningWOAssignedTo;
    @Transient
    private String commissioningWOStatusCode;
    @Transient
    private String commissioningWOStatusDesc;
    @Transient
    private String commissioningWOLocationCode;
    @Transient
    private String commissioningWOLocationDesc;
    @Transient
    private String commissioningWODepartmentCode;
    @Transient
    private String commissioningWODepartmentDesc;

    @XmlJavaTypeAdapter(DateAdapter.class)
    public Date getLastUpdatedDate() {
        return lastUpdatedDate;
    }

    @XmlJavaTypeAdapter(DateAdapter.class)
    public Date getCreatedDate() {
        return createdDate;
    }

    @XmlJavaTypeAdapter(DateAdapter.class)
    public Date getDateUpdated() {
        return dateUpdated;
    }

    @XmlJavaTypeAdapter(BigDecimalAdapter.class)
    public BigDecimal getRevisionNum() {
        return revisionNum;
    }

    @XmlJavaTypeAdapter(BigDecimalAdapter.class)
    public BigDecimal getGenerateCount() {
        return generateCount;
    }

    @Override
    public String toString() {
        return "EquipmentGenerationEntity{" +
                "equipmentGenerationCode='" + equipmentGenerationCode + '\'' +
                ", equipmentGenerationDesc='" + equipmentGenerationDesc + '\'' +
                ", organizationCode='" + organizationCode + '\'' +
                ", organizationDesc='" + organizationDesc + '\'' +
                ", description='" + description + '\'' +
                ", equipmentConfigurationCode='" + equipmentConfigurationCode + '\'' +
                ", equipmentConfigurationDesc='" + equipmentConfigurationDesc + '\'' +
                ", revisionNum='" + revisionNum + '\'' +
                ", lastUpdatedDate=" + lastUpdatedDate +
                ", createdDate=" + createdDate +
                ", dateUpdated=" + dateUpdated +
                ", createdBy='" + createdBy + '\'' +
                ", updatedBy='" + updatedBy + '\'' +
                ", equipmentStatusCode='" + equipmentStatusCode + '\'' +
                ", equipmentStatusDesc='" + equipmentStatusDesc + '\'' +
                ", statusCode='" + statusCode + '\'' +
                ", statusDesc='" + statusDesc + '\'' +
                ", storeCode='" + storeCode + '\'' +
                ", binCode='" + binCode + '\'' +
                ", lotCode='" + lotCode + '\'' +
                ", partCode='" + partCode + '\'' +
                ", generateCount='" + generateCount + '\'' +
                ", processed='" + processed + '\'' +
                ", active='" + active + '\'' +
                ", awaitingPurchase='" + awaitingPurchase + '\'' +
                ", processError='" + processError + '\'' +
                ", processRunning='" + processRunning + '\'' +
                ", allSpecific='" + allSpecific + '\'' +
                ", setDueValues='" + setDueValues + '\'' +
                ", activateMps='" + activateMps + '\'' +
                ", createCommissioningWO='" + createCommissioningWO + '\'' +
                ", topLevelOnly='" + topLevelOnly + '\'' +
                ", allDependent='" + allDependent + '\'' +
                ", allCostRollup='" + allCostRollup + '\'' +
                ", copyComments='" + copyComments + '\'' +
                ", copyDocuments='" + copyDocuments + '\'' +
                ", copyCustomfields='" + copyCustomfields + '\'' +
                ", copyDepreciation='" + copyDepreciation + '\'' +
                ", copyMeters='" + copyMeters + '\'' +
                ", copyPartsAssociated='" + copyPartsAssociated + '\'' +
                ", copyWarranties='" + copyWarranties + '\'' +
                ", copyPMSchedules='" + copyPMSchedules + '\'' +
                ", copyMaintenancePatterns='" + copyMaintenancePatterns + '\'' +
                ", copySafety='" + copySafety + '\'' +
                ", copyPermits='" + copyPermits + '\'' +
                ", copyCalibration='" + copyCalibration + '\'' +
                ", copyTestPoints='" + copyTestPoints + '\'' +
                ", commissioningWONumber='" + commissioningWONumber + '\'' +
                ", commissioningWODesc='" + commissioningWODesc + '\'' +
                ", commissioningWOCostCode='" + commissioningWOCostCode + '\'' +
                ", commissioningWOCostDesc='" + commissioningWOCostDesc + '\'' +
                ", commissioningWOAssignedTo='" + commissioningWOAssignedTo + '\'' +
                ", commissioningWOStatusCode='" + commissioningWOStatusCode + '\'' +
                ", commissioningWOStatusDesc='" + commissioningWOStatusDesc + '\'' +
                ", commissioningWOLocationCode='" + commissioningWOLocationCode + '\'' +
                ", commissioningWOLocationDesc='" + commissioningWOLocationDesc + '\'' +
                ", commissioningWODepartmentCode='" + commissioningWODepartmentCode + '\'' +
                ", commissioningWODepartmentDesc='" + commissioningWODepartmentDesc + '\'' +
                '}';
    }
}

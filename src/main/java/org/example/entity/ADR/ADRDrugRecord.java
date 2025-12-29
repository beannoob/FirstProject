package org.example.entity.ADR;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * ADR用药记录实体类
 * 对应数据库表: MC_ADR_DRUG
 */
public class ADRDrugRecord {

    private Long id;
    private Long adrId;
    private String medicineId;
    private String medicineName;
    private String activeIngredient;
    private BigDecimal totalDosage;
    private String totalDosageUnit;
    private LocalDateTime beginUse;
    private LocalDateTime lastUse;
    private BigDecimal lastDosage;
    private String lastDosageUnit;
    private BigDecimal lastPreDosage;
    private String dechallenge;
    private String rechallenge;
    private String freq;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    // 无参构造函数
    public ADRDrugRecord() {
    }

    // 基础构造函数
    public ADRDrugRecord(Long adrId, String medicineId, String medicineName) {
        this.adrId = adrId;
        this.medicineId = medicineId;
        this.medicineName = medicineName;
    }

    // 带剂量信息的构造函数
    public ADRDrugRecord(Long adrId, String medicineId, String medicineName,
                        BigDecimal totalDosage, String totalDosageUnit, String freq) {
        this(adrId, medicineId, medicineName);
        this.totalDosage = totalDosage;
        this.totalDosageUnit = totalDosageUnit;
        this.freq = freq;
    }

    // 完整构造函数
    public ADRDrugRecord(Long adrId, String medicineId, String medicineName,
                        String activeIngredient, BigDecimal totalDosage, String totalDosageUnit,
                        LocalDateTime beginUse, LocalDateTime lastUse,
                        BigDecimal lastDosage, String lastDosageUnit, BigDecimal lastPreDosage,
                        String dechallenge, String rechallenge, String freq) {
        this(adrId, medicineId, medicineName, totalDosage, totalDosageUnit, freq);
        this.activeIngredient = activeIngredient;
        this.beginUse = beginUse;
        this.lastUse = lastUse;
        this.lastDosage = lastDosage;
        this.lastDosageUnit = lastDosageUnit;
        this.lastPreDosage = lastPreDosage;
        this.dechallenge = dechallenge;
        this.rechallenge = rechallenge;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getAdrId() {
        return adrId;
    }

    public void setAdrId(Long adrId) {
        this.adrId = adrId;
    }

    public String getMedicineId() {
        return medicineId;
    }

    public void setMedicineId(String medicineId) {
        this.medicineId = medicineId;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public String getActiveIngredient() {
        return activeIngredient;
    }

    public void setActiveIngredient(String activeIngredient) {
        this.activeIngredient = activeIngredient;
    }

    public BigDecimal getTotalDosage() {
        return totalDosage;
    }

    public void setTotalDosage(BigDecimal totalDosage) {
        this.totalDosage = totalDosage;
    }

    public String getTotalDosageUnit() {
        return totalDosageUnit;
    }

    public void setTotalDosageUnit(String totalDosageUnit) {
        this.totalDosageUnit = totalDosageUnit;
    }

    public LocalDateTime getBeginUse() {
        return beginUse;
    }

    public void setBeginUse(LocalDateTime beginUse) {
        this.beginUse = beginUse;
    }

    public LocalDateTime getLastUse() {
        return lastUse;
    }

    public void setLastUse(LocalDateTime lastUse) {
        this.lastUse = lastUse;
    }

    public BigDecimal getLastDosage() {
        return lastDosage;
    }

    public void setLastDosage(BigDecimal lastDosage) {
        this.lastDosage = lastDosage;
    }

    public String getLastDosageUnit() {
        return lastDosageUnit;
    }

    public void setLastDosageUnit(String lastDosageUnit) {
        this.lastDosageUnit = lastDosageUnit;
    }

    public BigDecimal getLastPreDosage() {
        return lastPreDosage;
    }

    public void setLastPreDosage(BigDecimal lastPreDosage) {
        this.lastPreDosage = lastPreDosage;
    }

    public String getDechallenge() {
        return dechallenge;
    }

    public void setDechallenge(String dechallenge) {
        this.dechallenge = dechallenge;
    }

    public String getRechallenge() {
        return rechallenge;
    }

    public void setRechallenge(String rechallenge) {
        this.rechallenge = rechallenge;
    }

    public String getFreq() {
        return freq;
    }

    public void setFreq(String freq) {
        this.freq = freq;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    // =====================================
    // 业务方法
    // =====================================

    /**
     * 是否包含药品名称或ID
     */
    public boolean containNames(List<String> drugIds) {
        if (drugIds == null || drugIds.size() <= 0) {
            return false;
        }
        return drugIds.contains(medicineId) || drugIds.contains(medicineName);
    }

    // =====================================
    // 重写equals和hashCode方法
    // =====================================

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ADRDrugRecord that = (ADRDrugRecord) o;
        return id != null ? id.equals(that.id) : that.id == null &&
               adrId != null ? adrId.equals(that.adrId) : that.adrId == null &&
               medicineId != null ? medicineId.equals(that.medicineId) : that.medicineId == null &&
               medicineName != null ? medicineName.equals(that.medicineName) : that.medicineName == null;
    }

    @Override
    public int hashCode() {
        int result = id != null ? id.hashCode() : 0;
        result = 31 * result + (adrId != null ? adrId.hashCode() : 0);
        result = 31 * result + (medicineId != null ? medicineId.hashCode() : 0);
        result = 31 * result + (medicineName != null ? medicineName.hashCode() : 0);
        return result;
    }

    @Override
    public String toString() {
        return "ADRDrugRecord{" +
                "id=" + id +
                ", adrId=" + adrId +
                ", medicineId='" + medicineId + '\'' +
                ", medicineName='" + medicineName + '\'' +
                ", activeIngredient='" + activeIngredient + '\'' +
                ", totalDosage=" + totalDosage +
                ", totalDosageUnit='" + totalDosageUnit + '\'' +
                ", beginUse=" + beginUse +
                ", lastUse=" + lastUse +
                ", lastDosage=" + lastDosage +
                ", lastDosageUnit='" + lastDosageUnit + '\'' +
                ", lastPreDosage=" + lastPreDosage +
                ", dechallenge='" + dechallenge + '\'' +
                ", rechallenge='" + rechallenge + '\'' +
                ", freq='" + freq + '\'' +
                ", createTime=" + createTime +
                ", updateTime=" + updateTime +
                '}';
    }

    // =====================================
    // 便利方法
    // =====================================

    /**
     * 检查是否有有效的时间信息
     */
    public boolean hasValidTime() {
        return this.beginUse != null || this.lastUse != null;
    }

    /**
     * 获取用药持续时间（分钟）
     */
    public long getDurationInMinutes() {
        if (this.beginUse != null && this.lastUse != null) {
            return java.time.Duration.between(this.beginUse, this.lastUse).toMinutes();
        }
        return 0;
    }

    /**
     * 检查是否正在用药（当前时间在开始和结束时间之间）
     */
    public boolean isCurrentlyUsing() {
        if (this.beginUse == null) {
            return false;
        }
        LocalDateTime now = LocalDateTime.now();
        if (this.lastUse == null) {
            // 只有开始时间，没有结束时间，认为是当前用药
            return now.isAfter(this.beginUse) || now.isEqual(this.beginUse);
        }
        // 有开始和结束时间
        return (now.isAfter(this.beginUse) || now.isEqual(this.beginUse)) && 
               (now.isBefore(this.lastUse) || now.isEqual(this.lastUse));
    }

    /**
     * 获取用药时长描述
     */
    public String getDurationDescription() {
        long minutes = getDurationInMinutes();
        if (minutes < 60) {
            return minutes + "分钟";
        } else if (minutes < 1440) { // 24 * 60
            return (minutes / 60) + "小时";
        } else {
            return (minutes / 1440) + "天";
        }
    }
}
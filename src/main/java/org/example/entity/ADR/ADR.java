package org.example.entity.ADR;



import java.util.Calendar;
import java.util.Date;

/**
 * 不良反应患者总记录
 */

public class ADR  {

    /** 主键ID */
    private Long id;

    /** 病人Id */

    private Long patientId;

    /** 病人名称 */

    private String patientName;

    /** 出生日期 */

    private Date patientBirth;

    /** 病人性别 */

    private String patientGender;





    private String outcome;



    private String drugIds;

    private String drugNames;


    private String organIds;

    private String organNames;


    private String adrTypeIds;


    private String adrTypeNames;

    /**
     * ADR报告时间
     */

    private String adrReportTimes;


    /**
     * adr报告类型
     */

    private String adrReportTypes;

    /** 创建时间 */
    private java.time.LocalDateTime createTime;

    /** 更新时间 */
    private java.time.LocalDateTime updateTime;



    /**
     * 根据病人出生日期计算年龄
     * @return 年龄，如果出生日期为空则返回-1
     */
    public int getAge(){
        if (patientBirth == null) {
            return -1;
        }
        Calendar from = Calendar.getInstance();
        from.setTime(patientBirth);
        Calendar to = Calendar.getInstance();
        to.setTime(new Date());
        return to.get(Calendar.YEAR) -  from.get(Calendar.YEAR);
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Long getPatientId() {
        return patientId;
    }
    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }
    public String getPatientName() {
        return patientName;
    }
    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getOrganIds() {
        return organIds;
    }
    public void setOrganIds(String organIds) {
        this.organIds = organIds;
    }
    public String getOrganNames() {
        return organNames;
    }
    public void setOrganNames(String organNames) {
        this.organNames = organNames;
    }
    public String getAdrTypeIds() {
        return adrTypeIds;
    }
    public void setAdrTypeIds(String adrTypeIds) {
        this.adrTypeIds = adrTypeIds;
    }
    public String getAdrTypeNames() {
        return adrTypeNames;
    }
    public void setAdrTypeNames(String adrTypeNames) {
        this.adrTypeNames = adrTypeNames;
    }
    public String getDrugIds() {
        return drugIds;
    }
    public void setDrugIds(String drugIds) {
        this.drugIds = drugIds;
    }
    public String getDrugNames() {
        return drugNames;
    }
    public void setDrugNames(String drugNames) {
        this.drugNames = drugNames;
    }
    public String getOutcome() {
        return outcome;
    }
    public void setOutcome(String outcome) {
        this.outcome = outcome;
    }
    public Date getPatientBirth() {
        return patientBirth;
    }
    public void setPatientBirth(Date patientBirth) {
        this.patientBirth = patientBirth;
    }
    public String getPatientGender() {
        return patientGender;
    }
    public void setPatientGender(String patientGender) {
        this.patientGender = patientGender;
    }

    public String getAdrReportTimes() {
        return adrReportTimes;
    }

    public void setAdrReportTimes(String adrReportTimes) {
        this.adrReportTimes = adrReportTimes;
    }

    public String getAdrReportTypes() {
        return adrReportTypes;
    }

    public void setAdrReportTypes(String adrReportTypes) {
        this.adrReportTypes = adrReportTypes;
    }

    public java.time.LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(java.time.LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public java.time.LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(java.time.LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }


}

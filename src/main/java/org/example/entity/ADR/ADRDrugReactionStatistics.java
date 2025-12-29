package org.example.entity.ADR;

import java.time.LocalDateTime;

/**
 * 药品-不良反应关联统计实体类
 * 统计每对药品-不良反应的关联数量及患者分布情况
 */
public class ADRDrugReactionStatistics {
    
    private Long id;
    private String medicineName;      // 药品名称
    private String reactionName;      // 不良反应名称
    private Integer totalCount;       // 出现次数
    private Integer maleCount;        // 男性次数
    private Integer femaleCount;      // 女性次数
    private Integer childCount;       // 儿童出现次数（0-14岁）
    private Integer youthCount;       // 青年出现次数（15-34岁）
    private Integer middleCount;      // 中年出现次数（35-59岁）
    private Integer elderlyCount;     // 老年出现次数（60岁以上）
    private LocalDateTime lastUpdateTime;  // 最后更新时间
    
    // 构造函数
    public ADRDrugReactionStatistics() {}
    
    public ADRDrugReactionStatistics(String medicineName, String reactionName) {
        this.medicineName = medicineName;
        this.reactionName = reactionName;
        this.totalCount = 0;
        this.maleCount = 0;
        this.femaleCount = 0;
        this.childCount = 0;
        this.youthCount = 0;
        this.middleCount = 0;
        this.elderlyCount = 0;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getMedicineName() {
        return medicineName;
    }
    
    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }
    
    public String getReactionName() {
        return reactionName;
    }
    
    public void setReactionName(String reactionName) {
        this.reactionName = reactionName;
    }
    
    public Integer getTotalCount() {
        return totalCount;
    }
    
    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }
    
    public Integer getMaleCount() {
        return maleCount;
    }
    
    public void setMaleCount(Integer maleCount) {
        this.maleCount = maleCount;
    }
    
    public Integer getFemaleCount() {
        return femaleCount;
    }
    
    public void setFemaleCount(Integer femaleCount) {
        this.femaleCount = femaleCount;
    }
    
    public Integer getChildCount() {
        return childCount;
    }
    
    public void setChildCount(Integer childCount) {
        this.childCount = childCount;
    }
    
    public Integer getYouthCount() {
        return youthCount;
    }
    
    public void setYouthCount(Integer youthCount) {
        this.youthCount = youthCount;
    }
    
    public Integer getMiddleCount() {
        return middleCount;
    }
    
    public void setMiddleCount(Integer middleCount) {
        this.middleCount = middleCount;
    }
    
    public Integer getElderlyCount() {
        return elderlyCount;
    }
    
    public void setElderlyCount(Integer elderlyCount) {
        this.elderlyCount = elderlyCount;
    }
    
    public LocalDateTime getLastUpdateTime() {
        return lastUpdateTime;
    }
    
    public void setLastUpdateTime(LocalDateTime lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
    }
    
    // 增加计数方法
    public void incrementTotal() {
        this.totalCount = this.totalCount != null ? this.totalCount + 1 : 1;
    }
    
    public void incrementMale() {
        this.maleCount = this.maleCount != null ? this.maleCount + 1 : 1;
        incrementTotal();
    }
    
    public void incrementFemale() {
        this.femaleCount = this.femaleCount != null ? this.femaleCount + 1 : 1;
        incrementTotal();
    }
    
    public void incrementChild() {
        this.childCount = this.childCount != null ? this.childCount + 1 : 1;
        incrementTotal();
    }
    
    public void incrementYouth() {
        this.youthCount = this.youthCount != null ? this.youthCount + 1 : 1;
        incrementTotal();
    }
    
    public void incrementMiddle() {
        this.middleCount = this.middleCount != null ? this.middleCount + 1 : 1;
        incrementTotal();
    }
    
    public void incrementElderly() {
        this.elderlyCount = this.elderlyCount != null ? this.elderlyCount + 1 : 1;
        incrementTotal();
    }
    
    @Override
    public String toString() {
        return "ADRDrugReactionStatistics{" +
                "id=" + id +
                ", medicineName='" + medicineName + '\'' +
                ", reactionName='" + reactionName + '\'' +
                ", totalCount=" + totalCount +
                ", maleCount=" + maleCount +
                ", femaleCount=" + femaleCount +
                ", childCount=" + childCount +
                ", youthCount=" + youthCount +
                ", middleCount=" + middleCount +
                ", elderlyCount=" + elderlyCount +
                ", lastUpdateTime=" + lastUpdateTime +
                '}';
    }
}
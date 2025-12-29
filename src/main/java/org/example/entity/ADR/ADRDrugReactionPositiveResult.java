package org.example.entity.ADR;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 药品-不良反应阳性判定结果实体类
 */
public class ADRDrugReactionPositiveResult implements Serializable {
    private static final long serialVersionUID = 1L;
    
    // 主键
    private Long id;
    // 药品名称
    private String drugName;
    // 不良反应名称
    private String reactionName;
    // 阳性得分 (0-1之间的概率值)
    private BigDecimal positiveScore;
    // 阳性结果 (true/false)
    private Boolean isPositive;
    // 算法类型 (如: association_rule, machine_learning, statistical_significance等)
    private String algorithmType;
    // 特征值 (存储判定时使用的关键特征)
    private String features;
    // 支持度 (频繁项集的支持度)
    private BigDecimal support;
    // 置信度 (关联规则的置信度)
    private BigDecimal confidence;
    // 提升度 (关联规则的提升度)
    private BigDecimal lift;
    // 判定时间
    private Date decisionTime;
    // 数据更新时间
    private Date updateTime;
    
    // 空构造函数
    public ADRDrugReactionPositiveResult() {}
    
    // 构造函数
    public ADRDrugReactionPositiveResult(String drugName, String reactionName, 
                                        BigDecimal positiveScore, Boolean isPositive, 
                                        String algorithmType) {
        this.drugName = drugName;
        this.reactionName = reactionName;
        this.positiveScore = positiveScore;
        this.isPositive = isPositive;
        this.algorithmType = algorithmType;
        this.decisionTime = new Date();
        this.updateTime = new Date();
    }
    
    // 构造函数 (包含关联规则指标)
    public ADRDrugReactionPositiveResult(String drugName, String reactionName, 
                                        BigDecimal positiveScore, Boolean isPositive, 
                                        String algorithmType, BigDecimal support, 
                                        BigDecimal confidence, BigDecimal lift) {
        this.drugName = drugName;
        this.reactionName = reactionName;
        this.positiveScore = positiveScore;
        this.isPositive = isPositive;
        this.algorithmType = algorithmType;
        this.support = support;
        this.confidence = confidence;
        this.lift = lift;
        this.decisionTime = new Date();
        this.updateTime = new Date();
    }
    
    // Getter and Setter methods
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getDrugName() {
        return drugName;
    }
    
    public void setDrugName(String drugName) {
        this.drugName = drugName;
    }
    
    public String getReactionName() {
        return reactionName;
    }
    
    public void setReactionName(String reactionName) {
        this.reactionName = reactionName;
    }
    
    public BigDecimal getPositiveScore() {
        return positiveScore;
    }
    
    public void setPositiveScore(BigDecimal positiveScore) {
        this.positiveScore = positiveScore;
    }
    
    public Boolean getIsPositive() {
        return isPositive;
    }
    
    public void setIsPositive(Boolean isPositive) {
        this.isPositive = isPositive;
    }
    
    public String getAlgorithmType() {
        return algorithmType;
    }
    
    public void setAlgorithmType(String algorithmType) {
        this.algorithmType = algorithmType;
    }
    
    public String getFeatures() {
        return features;
    }
    
    public void setFeatures(String features) {
        this.features = features;
    }
    
    public BigDecimal getSupport() {
        return support;
    }
    
    public void setSupport(BigDecimal support) {
        this.support = support;
    }
    
    public BigDecimal getConfidence() {
        return confidence;
    }
    
    public void setConfidence(BigDecimal confidence) {
        this.confidence = confidence;
    }
    
    public BigDecimal getLift() {
        return lift;
    }
    
    public void setLift(BigDecimal lift) {
        this.lift = lift;
    }
    
    public Date getDecisionTime() {
        return decisionTime;
    }
    
    public void setDecisionTime(Date decisionTime) {
        this.decisionTime = decisionTime;
    }
    
    public Date getUpdateTime() {
        return updateTime;
    }
    
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
    
    @Override
    public String toString() {
        return "ADRDrugReactionPositiveResult{" +
                "id=" + id +
                ", drugName='" + drugName + '\'' +
                ", reactionName='" + reactionName + '\'' +
                ", positiveScore=" + positiveScore +
                ", isPositive=" + isPositive +
                ", algorithmType='" + algorithmType + '\'' +
                ", features='" + features + '\'' +
                ", support=" + support +
                ", confidence=" + confidence +
                ", lift=" + lift +
                ", decisionTime=" + decisionTime +
                ", updateTime=" + updateTime +
                '}';
    }
}
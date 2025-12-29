package org.example.entity.ADR;

import java.util.List;

/**
 * ADR不良反应症状实体类
 * 表示不良反应的具体反应类型和相关信息
 */
public class ADRReaction {

    /** 主键ID */
    private Long id;

	/** 不良反应Id */
	private Long adrId;
	
	/** 症状Id */
	private String adrTypeId;

	/** 症状名称 */
	private String adrTypeName;
	
	/** 受损器官名称 */
	private String organName;

	/** Drug Recur Action data,一个医学术语 */
	private String drugRecur;
    
    /** 创建时间 */
    private java.time.LocalDateTime createTime;

    /** 更新时间 */
    private java.time.LocalDateTime updateTime;
	
	/**
	 * 默认构造函数
	 */
	public ADRReaction() {
	}
	
	/**
	 * 构造函数
	 * @param adrId 不良反应Id
	 * @param adrTypeId 症状Id
	 * @param adrTypeName 症状名称
	 * @param organName 受损器官名称
	 * @param drugRecur 药物反应数据
	 */
	public ADRReaction(Long adrId, String adrTypeId, String adrTypeName, String organName, String drugRecur) {
		this.adrId = adrId;
		this.adrTypeId = adrTypeId;
		this.adrTypeName = adrTypeName;
		this.organName = organName;
		this.drugRecur = drugRecur;
	}

	/**
	 * 检查是否包含指定的ADR名称列表中的任意一个名称（忽略大小写）
	 * @param adrNameList ADR名称列表
	 * @return 如果包含返回true，否则返回false
	 */
	public boolean containNames(List<String> adrNameList) {
		if (adrNameList == null || adrNameList.isEmpty()) {
			return false;
		}
		return adrNameList.stream().anyMatch(n -> n.equalsIgnoreCase(adrTypeName));
	}
    
    /**
     * 获取主键ID
     * @return 主键ID
     */
    public Long getId() {
        return id;
    }
    
    /**
     * 设置主键ID
     * @param id 主键ID
     */
    public void setId(Long id) {
        this.id = id;
    }
	
	/**
	 * 获取不良反应Id
	 * @return 不良反应Id
	 */
	public Long getAdrId() {
		return adrId;
	}
	
	/**
	 * 设置不良反应Id
	 * @param adrId 不良反应Id
	 */
	public void setAdrId(Long adrId) {
		this.adrId = adrId;
	}
	
	/**
	 * 获取症状Id
	 * @return 症状Id
	 */
	public String getAdrTypeId() {
		return adrTypeId;
	}
	
	/**
	 * 设置症状Id
	 * @param adrTypeId 症状Id
	 */
	public void setAdrTypeId(String adrTypeId) {
		this.adrTypeId = adrTypeId;
	}
	
	/**
	 * 获取症状名称
	 * @return 症状名称
	 */
	public String getAdrTypeName() {
		return adrTypeName;
	}
	
	/**
	 * 设置症状名称
	 * @param adrTypeName 症状名称
	 */
	public void setAdrTypeName(String adrTypeName) {
		this.adrTypeName = adrTypeName;
	}
	
	/**
	 * 获取受损器官名称
	 * @return 受损器官名称
	 */
	public String getOrganName() {
		return organName;
	}
	
	/**
	 * 设置受损器官名称
	 * @param organName 受损器官名称
	 */
	public void setOrganName(String organName) {
		this.organName = organName;
	}
	
	/**
	 * 获取药物反应数据
	 * @return 药物反应数据
	 */
	public String getDrugRecur() {
		return drugRecur;
	}
	
	/**
	 * 设置药物反应数据
	 * @param drugRecur 药物反应数据
	 */
	public void setDrugRecur(String drugRecur) {
		this.drugRecur = drugRecur;
	}
    
    /**
     * 获取创建时间
     * @return 创建时间
     */
    public java.time.LocalDateTime getCreateTime() {
        return createTime;
    }
    
    /**
     * 设置创建时间
     * @param createTime 创建时间
     */
    public void setCreateTime(java.time.LocalDateTime createTime) {
        this.createTime = createTime;
    }
    
    /**
     * 获取更新时间
     * @return 更新时间
     */
    public java.time.LocalDateTime getUpdateTime() {
        return updateTime;
    }
    
    /**
     * 设置更新时间
     * @param updateTime 更新时间
     */
    public void setUpdateTime(java.time.LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }
	
	@Override
	public String toString() {
		return "ADRReaction{" +
				"id=" + id +
				", adrId=" + adrId +
				", adrTypeId='" + adrTypeId + '\'' +
				", adrTypeName='" + adrTypeName + '\'' +
				", organName='" + organName + '\'' +
				", drugRecur='" + drugRecur + '\'' +
				", createTime=" + createTime +
				", updateTime=" + updateTime +
				'}';
	}
}
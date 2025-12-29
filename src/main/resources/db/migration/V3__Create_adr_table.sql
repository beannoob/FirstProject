-- =============================================
-- Flyway 迁移脚本 V3
-- 创建 ADR 表
-- 不良反应患者总记录表
-- 命名规则: V{版本号}__{描述}.sql
-- =============================================

-- 删除已存在的表（如果存在）
DROP TABLE IF EXISTS MC_ADR;

-- 创建MC_ADR表
CREATE TABLE MC_ADR (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    patient_id BIGINT NOT NULL COMMENT '病人Id',
    patient_name VARCHAR(100) NOT NULL COMMENT '病人名称',
    patient_birth DATE DEFAULT NULL COMMENT '出生日期',
    patient_gender VARCHAR(10) DEFAULT NULL COMMENT '病人性别',
    outcome VARCHAR(500) DEFAULT NULL COMMENT '结局',
    drug_ids TEXT DEFAULT NULL COMMENT '药品ID集合（JSON格式）',
    drug_names TEXT DEFAULT NULL COMMENT '药品名称集合（JSON格式）',
    organ_ids TEXT DEFAULT NULL COMMENT '器官ID集合（JSON格式）',
    organ_names TEXT DEFAULT NULL COMMENT '器官名称集合（JSON格式）',
    adr_type_ids TEXT DEFAULT NULL COMMENT '不良反应类型ID集合（JSON格式）',
    adr_type_names TEXT DEFAULT NULL COMMENT '不良反应类型名称集合（JSON格式）',
    adr_report_times TEXT DEFAULT NULL COMMENT 'ADR报告时间集合',
    adr_report_types TEXT DEFAULT NULL COMMENT 'ADR报告类型集合',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    
    PRIMARY KEY (id),
    INDEX idx_patient_id (patient_id),
    INDEX idx_patient_name (patient_name),
    INDEX idx_patient_birth (patient_birth),
    INDEX idx_patient_gender (patient_gender),
    INDEX idx_create_time (create_time),
    INDEX idx_update_time (update_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ADR不良反应患者总记录表';

-- 插入测试数据
INSERT INTO MC_ADR (
    patient_id, patient_name, patient_birth, patient_gender, 
    outcome, drug_ids, drug_names, organ_ids, organ_names,
    adr_type_ids, adr_type_names, adr_report_times, adr_report_types
) VALUES
(
    1, '张三', '1980-05-15', '男', 
    '已康复', '["DRUG001","DRUG002"]', '["阿司匹林","布洛芬"]', 
    '["ORG001","ORG002"]', '["胃","肝脏"]',
    '["ADR001","ADR002"]', '["恶心","呕吐"]', 
    '["2024-01-15","2024-01-16"]', '["严重","中等"]'
),
(
    2, '李四', '1975-08-22', '女', 
    '治疗中', '["DRUG003"]', '["青霉素"]', 
    '["ORG003"]', '["皮肤"]',
    '["ADR003"]', '["皮疹"]', 
    '["2024-02-10"]', '["轻微"]'
),
(
    3, '王五', '1990-12-03', '男', 
    '已好转', '["DRUG001","DRUG004"]', '["阿司匹林","头孢"]', 
    '["ORG004","ORG005"]', '["心脏","肾脏"]',
    '["ADR004","ADR005"]', '["头晕","头痛"]', 
    '["2024-03-05","2024-03-06"]', '["严重","严重"]'
);

-- =============================================
-- 表结构说明：
-- id: 主键，自动增长
-- patient_id: 关联病人的ID
-- patient_name: 病人姓名
-- patient_birth: 出生日期
-- patient_gender: 病人性别
-- outcome: 治疗结局
-- drug_ids/drug_names: 涉及的药品信息（JSON数组格式）
-- organ_ids/organ_names: 涉及的器官信息（JSON数组格式）
-- adr_type_ids/adr_type_names: 不良反应类型信息（JSON数组格式）
-- adr_report_times: 报告时间集合
-- adr_report_types: 报告类型集合
-- create_time: 创建时间
-- update_time: 最后更新时间
-- =============================================
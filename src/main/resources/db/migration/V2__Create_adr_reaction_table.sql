-- =============================================
-- Flyway 迁移脚本 V2
-- 创建 MC_ADR_REACTION 表
-- 不良反应症状反应表
-- 命名规则: V{版本号}__{描述}.sql
-- =============================================

-- 删除已存在的表（如果存在）
DROP TABLE IF EXISTS MC_ADR_REACTION;

-- 创建MC_ADR_REACTION表
CREATE TABLE MC_ADR_REACTION (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    adr_id INT NOT NULL COMMENT '不良反应Id',
    adr_type_id VARCHAR(100) NOT NULL COMMENT '症状Id',
    adr_type_name VARCHAR(200) NOT NULL COMMENT '症状名称',
    organ_name VARCHAR(100) DEFAULT NULL COMMENT '受损器官名称',
    drug_recur VARCHAR(500) DEFAULT NULL COMMENT 'Drug Recur Action data,一个医学术语',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    
    PRIMARY KEY (id),
    INDEX idx_adr_id (adr_id),
    INDEX idx_adr_type_id (adr_type_id),
    INDEX idx_adr_type_name (adr_type_name),
    INDEX idx_organ_name (organ_name),
    INDEX idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ADR不良反应症状反应表';

-- 插入测试数据
INSERT INTO MC_ADR_REACTION (adr_id, adr_type_id, adr_type_name, organ_name, drug_recur) VALUES
(1, 'ADR001', '恶心', '消化系统', 'Drug Reaction Data 1'),
(1, 'ADR002', '呕吐', '消化系统', 'Drug Reaction Data 2'),
(2, 'ADR003', '皮疹', '皮肤', 'Drug Reaction Data 3'),
(2, 'ADR004', '瘙痒', '皮肤', 'Drug Reaction Data 4'),
(3, 'ADR005', '头晕', '神经系统', 'Drug Reaction Data 5'),
(3, 'ADR006', '头痛', '神经系统', 'Drug Reaction Data 6');

-- =============================================
-- 表结构说明：
-- id: 主键，自动增长
-- adr_id: 关联不良反应主表的ID
-- adr_type_id: 症状类型的唯一标识
-- adr_type_name: 症状名称
-- organ_name: 受损的器官名称
-- drug_recur: 药物反应相关数据
-- create_time: 创建时间
-- update_time: 最后更新时间
-- =============================================
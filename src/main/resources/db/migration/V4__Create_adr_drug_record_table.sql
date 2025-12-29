-- =============================================
-- Flyway 迁移脚本 V5
-- 创建 MC_ADR_DRUG 表
-- ADR用药记录表
-- 命名规则: V{版本号}__{描述}.sql
-- =============================================

-- 删除已存在的表（如果存在）
DROP TABLE IF EXISTS MC_ADR_DRUG;

-- 创建MC_ADR_DRUG表
CREATE TABLE MC_ADR_DRUG (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    adr_id BIGINT NOT NULL COMMENT '不良反应主表ID',
    medicine_id VARCHAR(100) NOT NULL COMMENT '药品编码',
    medicine_name VARCHAR(200) NOT NULL COMMENT '药品名称',
    active_ingredient VARCHAR(500) DEFAULT NULL COMMENT '活性成分',
    total_dosage DECIMAL(10,2) DEFAULT NULL COMMENT '总剂量',
    total_dosage_unit VARCHAR(20) DEFAULT NULL COMMENT '总剂量单位',
    begin_use DATETIME DEFAULT NULL COMMENT '开始使用时间',
    last_use DATETIME DEFAULT NULL COMMENT '最后使用时间',
    last_dosage DECIMAL(10,2) DEFAULT NULL COMMENT '最后剂量',
    last_dosage_unit VARCHAR(20) DEFAULT NULL COMMENT '最后剂量单位',
    last_pre_dosage DECIMAL(10,2) DEFAULT NULL COMMENT '最后预处理剂量',
    dechallenge VARCHAR(50) DEFAULT '未知' COMMENT '去激发反应',
    rechallenge VARCHAR(50) DEFAULT '未知' COMMENT '再激发反应',
    freq VARCHAR(100) DEFAULT NULL COMMENT '用药频率',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    
    PRIMARY KEY (id),
    INDEX idx_adr_id (adr_id),
    INDEX idx_medicine_id (medicine_id),
    INDEX idx_medicine_name (medicine_name),
    INDEX idx_active_ingredient (active_ingredient),
    INDEX idx_begin_use (begin_use),
    INDEX idx_last_use (last_use),
    INDEX idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='ADR用药记录表';

-- 插入测试数据
INSERT INTO MC_ADR_DRUG (
    adr_id, medicine_id, medicine_name, active_ingredient,
    total_dosage, total_dosage_unit, begin_use, last_use,
    last_dosage, last_dosage_unit, last_pre_dosage,
    dechallenge, rechallenge, freq
) VALUES
(1, 'DRUG001', '阿司匹林肠溶片', '阿司匹林', 100.00, 'mg', '2024-01-10 08:00:00', '2024-01-15 18:00:00', 50.00, 'mg', 25.00, '不良反应停止', '未尝试', '每日3次'),
(1, 'DRUG002', '布洛芬胶囊', '布洛芬', 1200.00, 'mg', '2024-01-12 09:00:00', '2024-01-16 21:00:00', 200.00, 'mg', 100.00, '不良反应停止', '未尝试', '每日2次'),
(2, 'DRUG003', '青霉素V钾片', '青霉素V钾', 2000.00, 'mg', '2024-02-05 07:30:00', '2024-02-12 07:30:00', 250.00, 'mg', 125.00, '不良反应停止', '未尝试', '每日4次'),
(3, 'DRUG001', '阿司匹林肠溶片', '阿司匹林', 75.00, 'mg', '2024-03-01 08:00:00', '2024-03-05 20:00:00', 25.00, 'mg', 12.50, '不良反应停止', '未尝试', '每日3次'),
(3, 'DRUG004', '头孢克肟胶囊', '头孢克肟', 800.00, 'mg', '2024-03-03 10:00:00', '2024-03-06 22:00:00', 100.00, 'mg', 50.00, '不良反应停止', '未尝试', '每日2次');

-- =============================================
-- 表结构说明：
-- id: 主键，自动增长
-- adr_id: 关联ADR主表的ID（与MC_ADR表的id字段类型一致，都是BIGINT）
-- medicine_id: 药品唯一编码
-- medicine_name: 药品名称
-- active_ingredient: 药品的活性成分
-- total_dosage/total_dosage_unit: 总剂量及单位
-- begin_use/last_use: 开始使用和最后使用时间
-- last_dosage/last_dosage_unit: 最后剂量及单位
-- last_pre_dosage: 最后预处理剂量
-- dechallenge: 去激发反应（停药后反应）
-- rechallenge: 再激发反应（再次用药反应）
-- freq: 用药频率
-- create_time: 创建时间
-- update_time: 最后更新时间
-- =============================================
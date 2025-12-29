-- =============================================
-- Flyway 迁移脚本 V6
-- 修复 MC_ADR_REACTION 表的 adr_id 字段类型
-- 从 INT 改为 BIGINT，与 MC_ADR 表的 id 字段类型保持一致
-- =============================================

-- 修改 MC_ADR_REACTION 表的 adr_id 字段类型
ALTER TABLE MC_ADR_REACTION 
MODIFY COLUMN adr_id BIGINT NOT NULL COMMENT '不良反应Id';

-- 验证修改是否成功
SELECT COLUMN_NAME, DATA_TYPE, CHARACTER_MAXIMUM_LENGTH 
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_NAME = 'MC_ADR_REACTION' AND COLUMN_NAME = 'adr_id';
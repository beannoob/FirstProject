-- =============================================
-- Flyway 迁移脚本 V5
-- 创建 mc_adr_drug_reaction_statistics 表
-- 药品-不良反应关联统计表
-- 命名规则: V{版本号}__{描述}.sql
-- =============================================

-- 创建药品-不良反应关联统计表
CREATE TABLE IF NOT EXISTS mc_adr_drug_reaction_statistics (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    medicine_name VARCHAR(255) NOT NULL COMMENT '药品名称',
    reaction_name VARCHAR(255) NOT NULL COMMENT '不良反应名称',
    total_count INT DEFAULT 0 COMMENT '出现次数',
    male_count INT DEFAULT 0 COMMENT '男性次数',
    female_count INT DEFAULT 0 COMMENT '女性次数',
    child_count INT DEFAULT 0 COMMENT '儿童出现次数（0-14岁）',
    youth_count INT DEFAULT 0 COMMENT '青年出现次数（15-34岁）',
    middle_count INT DEFAULT 0 COMMENT '中年出现次数（35-59岁）',
    elderly_count INT DEFAULT 0 COMMENT '老年出现次数（60岁以上）',
    last_update_time DATETIME NOT NULL COMMENT '最后更新时间',
    UNIQUE KEY uk_medicine_reaction (medicine_name, reaction_name) COMMENT '药品名称和不良反应名称的唯一组合'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='药品-不良反应关联统计表';

-- 创建索引以提高查询性能
CREATE INDEX idx_medicine_name ON mc_adr_drug_reaction_statistics(medicine_name);
CREATE INDEX idx_reaction_name ON mc_adr_drug_reaction_statistics(reaction_name);
CREATE INDEX idx_total_count ON mc_adr_drug_reaction_statistics(total_count DESC);
CREATE INDEX idx_last_update_time ON mc_adr_drug_reaction_statistics(last_update_time DESC);

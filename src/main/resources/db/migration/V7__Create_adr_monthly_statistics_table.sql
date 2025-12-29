-- =============================================
-- Flyway 迁移脚本 V7
-- 创建 mc_adr_monthly_statistics 表
-- ADR月度统计表
-- 命名规则: V{版本号}__{描述}.sql
-- =============================================

-- 创建ADR月度统计表
CREATE TABLE IF NOT EXISTS medicine.mc_adr_monthly_statistics (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    year INT NOT NULL COMMENT '年份',
    month INT NOT NULL COMMENT '月份',
    total_count INT DEFAULT 0 COMMENT '总记录数',
    cured_count INT DEFAULT 0 COMMENT '治愈数量',
    improved_count INT DEFAULT 0 COMMENT '好转数量',
    not_improved_count INT DEFAULT 0 COMMENT '未好转数量',
    sequelae_count INT DEFAULT 0 COMMENT '有后遗症数量',
    death_count INT DEFAULT 0 COMMENT '死亡数量',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    UNIQUE KEY uk_year_month (year, month) COMMENT '年份和月份的唯一组合'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='ADR月度统计表';

-- 创建索引以提高查询性能
CREATE INDEX idx_year ON medicine.mc_adr_monthly_statistics(year);
CREATE INDEX idx_month ON medicine.mc_adr_monthly_statistics(month);
CREATE INDEX idx_year_month ON medicine.mc_adr_monthly_statistics(year DESC, month DESC);
-- 创建药品-不良反应阳性判定结果表
CREATE TABLE IF NOT EXISTS mc_adr_drug_reaction_positive (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    drug_name VARCHAR(255) NOT NULL COMMENT '药品名称',
    reaction_name VARCHAR(255) NOT NULL COMMENT '不良反应名称',
    positive_score DECIMAL(10, 8) NOT NULL COMMENT '阳性得分 (0-1之间的概率值)',
    is_positive BOOLEAN NOT NULL COMMENT '阳性结果 (true/false)',
    algorithm_type VARCHAR(100) NOT NULL COMMENT '算法类型 (如: association_rule, machine_learning, statistical_significance等)',
    features TEXT COMMENT '特征值 (存储判定时使用的关键特征)',
    support DECIMAL(10, 8) COMMENT '支持度 (频繁项集的支持度)',
    confidence DECIMAL(10, 8) COMMENT '置信度 (关联规则的置信度)',
    lift DECIMAL(10, 8) COMMENT '提升度 (关联规则的提升度)',
    decision_time DATETIME NOT NULL COMMENT '判定时间',
    update_time DATETIME NOT NULL COMMENT '数据更新时间',
    
    -- 创建联合唯一索引
    UNIQUE KEY uk_drug_reaction (drug_name, reaction_name),
    
    -- 创建普通索引
    INDEX idx_is_positive (is_positive),
    INDEX idx_algorithm_type (algorithm_type),
    INDEX idx_positive_score (positive_score),
    INDEX idx_decision_time (decision_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='药品-不良反应阳性判定结果表';

-- 插入一些示例数据（可选）
INSERT INTO mc_adr_drug_reaction_positive (
    drug_name, reaction_name, positive_score, is_positive, 
    algorithm_type, features, support, confidence, lift, 
    decision_time, update_time
) VALUES
('阿司匹林', '头痛', 0.85, true, 'association_rule', '{
    "support": 0.15,
    "confidence": 0.75,
    "lift": 2.5,
    "total_count": 1500,
    "drug_total": 10000,
    "reaction_total": 4000
}', 0.15, 0.75, 2.5, NOW(), NOW()),
('青霉素', '过敏', 0.92, true, 'machine_learning', '{
    "support": 0.08,
    "confidence": 0.90,
    "lift": 4.2,
    "total_count": 800,
    "drug_total": 5000,
    "reaction_total": 1500
}', 0.08, 0.90, 4.2, NOW(), NOW()),
('布洛芬', '胃痛', 0.78, true, 'statistical_significance', '{
    "support": 0.12,
    "confidence": 0.70,
    "lift": 2.1,
    "total_count": 1200,
    "drug_total": 8000,
    "reaction_total": 4000
}', 0.12, 0.70, 2.1, NOW(), NOW()),
('维生素C', '恶心', 0.32, false, 'association_rule', '{
    "support": 0.02,
    "confidence": 0.15,
    "lift": 0.8,
    "total_count": 200,
    "drug_total": 15000,
    "reaction_total": 3000
}', 0.02, 0.15, 0.8, NOW(), NOW());
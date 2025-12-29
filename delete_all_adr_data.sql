-- 删除mc_adr和mc_adr_reaction表所有数据的SQL语句
-- 注意：mc_adr_reaction表有外键约束ON DELETE CASCADE，会自动删除关联数据

-- 方法1：使用级联删除（推荐）
-- 直接删除mc_adr表数据，mc_adr_reaction表关联数据会自动删除
DELETE FROM mc_adr;

-- 验证删除结果
SELECT COUNT(*) AS adr_count FROM mc_adr;
SELECT COUNT(*) AS adr_reaction_count FROM mc_adr_reaction;

-- 方法2：分别删除（备用方案）
-- 如果级联删除不生效，可以使用此方法
-- DELETE FROM mc_adr_reaction;
-- DELETE FROM mc_adr;
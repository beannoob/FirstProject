#!/bin/bash

# 批量数据插入性能测试和监控脚本
# 用于测试大批量数据插入的性能和监控数据库状态

set -e

# 颜色定义
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
CYAN='\033[0;36m'
NC='\033[0m'

# 测试配置
TEST_DATA_FILE="users_10k.csv"
DB_CONFIG_FILE="db_config.conf"
MONITOR_DURATION=300  # 监控时长（秒）
SAMPLE_INTERVAL=5     # 采样间隔（秒）

# 加载数据库配置
if [ -f "$DB_CONFIG_FILE" ]; then
    source "$DB_CONFIG_FILE"
else
    echo -e "${RED}错误: 数据库配置文件 $DB_CONFIG_FILE 不存在${NC}"
    exit 1
fi

# 输出配置信息
echo -e "${CYAN}=== 批量数据插入性能测试工具 ===${NC}"
echo "测试文件: $TEST_DATA_FILE"
echo "数据库: $DB_USER@$DB_HOST:$DB_PORT/$DB_NAME"
echo "监控时长: ${MONITOR_DURATION}秒"
echo "采样间隔: ${SAMPLE_INTERVAL}秒"
echo

# 记录日志函数
log() {
    echo -e "$1" | tee -a "performance_test.log"
}

# 测试数据库连接
test_connection() {
    log "${BLUE}测试数据库连接...${NC}"
    
    mysql -h"$DB_HOST" -P"$DB_PORT" -u"$DB_USER" -p"$DB_PASSWORD" "$DB_NAME" \
        -e "SELECT 1;" 2>/dev/null
    
    if [ $? -eq 0 ]; then
        log "${GREEN}✓ 数据库连接正常${NC}"
    else
        log "${RED}✗ 数据库连接失败${NC}"
        exit 1
    fi
}

# 清空测试表
clean_test_data() {
    log "${BLUE}清空测试数据...${NC}"
    
    mysql -h"$DB_HOST" -P"$DB_PORT" -u"$DB_USER" -p"$DB_PASSWORD" "$DB_NAME" \
        -e "DELETE FROM users WHERE name LIKE '%测试%' OR email LIKE '%test%';" 2>/dev/null
    
    log "${GREEN}✓ 测试数据已清空${NC}"
}

# 创建性能测试结果表
create_performance_table() {
    log "${BLUE}创建性能测试记录表...${NC}"
    
    mysql -h"$DB_HOST" -P"$DB_PORT" -u"$DB_USER" -p"$DB_PASSWORD" "$DB_NAME" -e "
        CREATE TABLE IF NOT EXISTS performance_test_log (
            id INT AUTO_INCREMENT PRIMARY KEY,
            test_name VARCHAR(100) NOT NULL,
            total_records INT NOT NULL,
            success_records INT NOT NULL,
            failed_records INT NOT NULL,
            duration_seconds DECIMAL(10,2) NOT NULL,
            records_per_second DECIMAL(10,2) NOT NULL,
            memory_usage_mb DECIMAL(10,2),
            cpu_usage_percent DECIMAL(5,2),
            test_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ) ENGINE=InnoDB;
    " 2>/dev/null
    
    log "${GREEN}✓ 性能测试表创建完成${NC}"
}

# 监控数据库性能
monitor_database() {
    log "${BLUE}启动数据库性能监控...${NC}"
    
    # 获取初始值
    INITIAL_QPS=$(mysql -h"$DB_HOST" -P"$DB_PORT" -u"$DB_USER" -p"$DB_PASSWORD" "$DB_NAME" \
        -sN -e "SHOW STATUS LIKE 'Queries';" 2>/dev/null | awk '{print $2}')
    
    INITIAL_CONNECTIONS=$(mysql -h"$DB_HOST" -P"$DB_PORT" -u"$DB_USER" -p"$DB_PASSWORD" "$DB_NAME" \
        -sN -e "SHOW STATUS LIKE 'Threads_connected';" 2>/dev/null | awk '{print $2}')
    
    echo "时间,查询总数,连接数,CPU使用率,内存使用(MB),磁盘I/O(KB/s)" > database_metrics.csv
    
    START_TIME=$(date +%s)
    CURRENT_TIME=$START_TIME
    
    while [ $((CURRENT_TIME - START_TIME)) -lt $MONITOR_DURATION ]; do
        TIMESTAMP=$(date '+%H:%M:%S')
        
        # 获取MySQL状态
        CURRENT_QPS=$(mysql -h"$DB_HOST" -P"$DB_PORT" -u"$DB_USER" -p"$DB_PASSWORD" "$DB_NAME" \
            -sN -e "SHOW STATUS LIKE 'Queries';" 2>/dev/null | awk '{print $2}')
        CURRENT_CONNECTIONS=$(mysql -h"$DB_HOST" -P"$DB_PORT" -u"$DB_USER" -p"$DB_PASSWORD" "$DB_NAME" \
            -sN -e "SHOW STATUS LIKE 'Threads_connected';" 2>/dev/null | awk '{print $2}')
        
        # 获取系统资源使用情况
        CPU_USAGE=$(top -bn1 | grep "Cpu(s)" | awk '{print $2}' | sed 's/%us,//')
        MEMORY_INFO=$(free -m | awk 'NR==2{printf "%.1f", $3}')
        
        # 获取磁盘I/O (简化版本)
        DISK_IO=$(iostat -d 1 1 2>/dev/null | tail -1 | awk '{print $4}' || echo "N/A")
        
        # 输出到CSV
        echo "$TIMESTAMP,$CURRENT_QPS,$CURRENT_CONNECTIONS,$CPU_USAGE,$MEMORY_INFO,$DISK_IO" >> database_metrics.csv
        
        # 显示实时监控
        log "${BLUE}[$TIMESTAMP] QPS: $CURRENT_QPS, 连接: $CURRENT_CONNECTIONS, CPU: $CPU_USAGE%, 内存: ${MEMORY_INFO}MB${NC}"
        
        sleep $SAMPLE_INTERVAL
        CURRENT_TIME=$(date +%s)
    done
    
    log "${GREEN}✓ 数据库性能监控完成${NC}"
}

# 执行性能测试
performance_test() {
    local test_name="$1"
    local batch_size="$2"
    local test_file="$3"
    
    log "${CYAN}开始执行性能测试: $test_name${NC}"
    log "批处理大小: $batch_size"
    log "测试文件: $test_file"
    
    if [ ! -f "$test_file" ]; then
        log "${RED}错误: 测试文件 $test_file 不存在${NC}"
        return 1
    fi
    
    # 获取文件记录数
    TOTAL_RECORDS=$(($(wc -l < "$test_file") - 1))
    
    START_TIME=$(date +%s.%N)
    
    # 执行批量插入
    # 这里简化处理，实际应该调用batch_insert.sh
    mysql -h"$DB_HOST" -P"$DB_PORT" -u"$DB_USER" -p"$DB_PASSWORD" "$DB_NAME" -e "
        LOAD DATA LOCAL INFILE '$test_file'
        INTO TABLE users
        FIELDS TERMINATED BY ',' 
        ENCLOSED BY '\"'
        LINES TERMINATED BY '\n'
        IGNORE 1 ROWS
        (name, email, phone, password, department, position, created_at);
    " 2>/dev/null
    
    if [ $? -ne 0 ]; then
        log "${RED}批量插入失败${NC}"
        return 1
    fi
    
    END_TIME=$(date +%s.%N)
    DURATION=$(echo "$END_TIME - $START_TIME" | bc -l)
    RECORDS_PER_SECOND=$(echo "scale=2; $TOTAL_RECORDS / $DURATION" | bc -l)
    
    log "${GREEN}✓ 测试完成${NC}"
    log "总记录数: $TOTAL_RECORDS"
    log "耗时: ${DURATION}秒"
    log "平均速度: $RECORDS_PER_SECOND 记录/秒"
    
    # 记录到性能测试表
    mysql -h"$DB_HOST" -P"$DB_PORT" -u"$DB_USER" -p"$DB_PASSWORD" "$DB_NAME" -e "
        INSERT INTO performance_test_log 
        (test_name, total_records, success_records, failed_records, duration_seconds, records_per_second)
        VALUES ('$test_name', $TOTAL_RECORDS, $TOTAL_RECORDS, 0, $DURATION, $RECORDS_PER_SECOND);
    " 2>/dev/null
    
    return 0
}

# 生成性能测试报告
generate_report() {
    log "${CYAN}=== 性能测试报告 ===${NC}"
    
    # 基础统计
    TOTAL_TESTS=$(mysql -h"$DB_HOST" -P"$DB_PORT" -u"$DB_USER" -p"$DB_PASSWORD" "$DB_NAME" \
        -sN -e "SELECT COUNT(*) FROM performance_test_log;" 2>/dev/null)
    
    log "总测试次数: $TOTAL_TESTS"
    
    # 性能统计
    log "${BLUE}性能统计:${NC}"
    mysql -h"$DB_HOST" -P"$DB_PORT" -u"$DB_USER" -p"$DB_PASSWORD" "$DB_NAME" -e "
        SELECT 
            test_name as '测试名称',
            total_records as '总记录数',
            duration_seconds as '耗时(秒)',
            records_per_second as '速度(记录/秒)',
            test_time as '测试时间'
        FROM performance_test_log 
        ORDER BY test_time DESC;
    " 2>/dev/null | column -t
    
    # 平均性能
    log "${BLUE}平均性能:${NC}"
    mysql -h"$DB_HOST" -P"$DB_PORT" -u"$DB_USER" -p"$DB_PASSWORD" "$DB_NAME" -e "
        SELECT 
            AVG(duration_seconds) as '平均耗时(秒)',
            AVG(records_per_second) as '平均速度(记录/秒)',
            MAX(records_per_second) as '最高速度(记录/秒)',
            MIN(records_per_second) as '最低速度(记录/秒)'
        FROM performance_test_log;
    " 2>/dev/null | column -t
    
    # 数据库状态
    log "${BLUE}数据库当前状态:${NC}"
    mysql -h"$DB_HOST" -P"$DB_PORT" -u"$DB_USER" -p"$DB_PASSWORD" "$DB_NAME" -e "
        SELECT 
            VARIABLE_NAME as '参数',
            VARIABLE_VALUE as '值'
        FROM performance_schema.global_status 
        WHERE VARIABLE_NAME IN ('Connections', 'Queries', 'Uptime', 'Threads_connected');
    " 2>/dev/null | column -t
    
    # 生成图表数据
    log "${BLUE}生成性能图表数据...${NC}"
    mysql -h"$DB_HOST" -P"$DB_PORT" -u"$DB_USER" -p"$DB_PASSWORD" "$DB_NAME" -e "
        SELECT test_time, records_per_second 
        FROM performance_test_log 
        ORDER BY test_time 
        INTO OUTFILE '/tmp/performance_chart.csv'
        FIELDS TERMINATED BY ',' LINES TERMINATED BY '\n';
    " 2>/dev/null
    
    if [ -f "/tmp/performance_chart.csv" ]; then
        cp /tmp/performance_chart.csv ./performance_chart.csv
        log "${GREEN}✓ 图表数据已保存到 performance_chart.csv${NC}"
    fi
}

# 清理资源
cleanup() {
    log "${BLUE}清理临时资源...${NC}"
    
    # 删除临时文件
    rm -f /tmp/performance_chart.csv 2>/dev/null
    
    log "${GREEN}✓ 清理完成${NC}"
}

# 主函数
main() {
    log "${CYAN}=== 企业级批量数据插入性能测试工具 ===${NC}"
    log "开始时间: $(date)"
    log "=========================================="
    
    # 初始化
    test_connection
    clean_test_data
    create_performance_table
    
    # 并行执行监控和测试
    log "${BLUE}启动并行监控和测试...${NC}"
    
    # 在后台启动监控
    monitor_database &
    MONITOR_PID=$!
    
    sleep 2  # 让监控先启动
    
    # 执行性能测试
    if [ -f "users_10k.csv" ]; then
        performance_test "10K批量测试" 1000 "users_10k.csv"
    fi
    
    if [ -f "users_100k.csv" ]; then
        performance_test "100K批量测试" 10000 "users_100k.csv"
    fi
    
    # 等待监控完成
    wait $MONITOR_PID
    
    # 生成报告
    generate_report
    
    # 清理
    cleanup
    
    log "${GREEN}=== 性能测试完成 ===${NC}"
    log "详细报告已保存到 performance_test.log"
    log "监控数据已保存到 database_metrics.csv"
    log "完成时间: $(date)"
}

# 错误处理
trap 'log "${RED}测试被中断${NC}"; cleanup; exit 1' INT TERM

# 执行主函数
main "$@"
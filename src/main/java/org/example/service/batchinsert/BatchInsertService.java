package org.example.service.batchinsert;

import java.util.List;

/**
 * 批量插入服务通用接口
 * 定义不同数据类型批量插入的通用方法
 *
 * @param <T> 数据实体类型
 */
public interface BatchInsertService<T> {

    /**
     * 批量插入数据
     * @param csvFilePath CSV文件路径
     * @return 插入结果统计
     */
    AbstractBatchInsertService.InsertResult batchInsert(String csvFilePath);


    /**
     * 处理数据批次
     * @param batch 数据批次
     */
    void processBatch(List<T> batch);

    /**
     * 从CSV行解析实体对象
     * @param line CSV行
     * @return 实体对象
     */
    T parseFromCsvLine(String line);
}
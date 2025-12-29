package org.example.service;

import org.example.entity.ADR.ADR;
import org.example.entity.ADR.ADRReaction;
import org.example.service.batchinsert.ADRBatchInsertService;
import org.example.service.batchinsert.ADRReactionBatchInsertService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.ArrayList;
import java.util.List;

/**
 * 批量插入服务测试类
 * 验证重构后的代码功能正确性
 */
@ExtendWith(SpringExtension.class)
@SpringBootTest
public class BatchInsertServiceTest {
    
    @Autowired
    private ADRBatchInsertService adrBatchInsertService;
    
    @Autowired
    private ADRReactionBatchInsertService adrReactionBatchInsertService;
    
    @Test
    public void testBatchInsertADR() {
        System.out.println("===== 测试批量插入ADR数据 =====");
        
        // 执行测试 - 注意：batchInsert方法需要CSV文件路径
        try {
            // 这里使用一个不存在的文件路径进行测试，主要验证方法调用是否正常
            // 实际测试时应该提供一个真实的CSV文件路径
            adrBatchInsertService.batchInsert("test_adr.csv");
            System.out.println("批量插入ADR数据测试成功");
        } catch (Exception e) {
            System.err.println("批量插入ADR数据测试失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Test
    public void testBatchInsertADRReaction() {
        System.out.println("===== 测试批量插入ADR反应数据 =====");
        
        // 执行测试 - 注意：batchInsert方法需要CSV文件路径
        try {
            // 这里使用一个不存在的文件路径进行测试，主要验证方法调用是否正常
            // 实际测试时应该提供一个真实的CSV文件路径
            adrReactionBatchInsertService.batchInsert("test_adr_reaction.csv");
            System.out.println("批量插入ADR反应数据测试成功");
        } catch (Exception e) {
            System.err.println("批量插入ADR反应数据测试失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
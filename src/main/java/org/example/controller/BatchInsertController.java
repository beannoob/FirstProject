package org.example.controller;

import org.example.service.batchinsert.AbstractBatchInsertService;
import org.example.service.batchinsert.ADRBatchInsertService;
import org.example.service.batchinsert.ADRDrugRecordBatchInsertService;
import org.example.service.batchinsert.ADRReactionBatchInsertService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 批量插入控制器
 * 提供批量插入ADR和ADR Reaction数据的HTTP接口
 */
@RestController
@RequestMapping("/api/batch-insert")
@CrossOrigin
public class BatchInsertController {
    
    private static final Logger logger = LoggerFactory.getLogger(BatchInsertController.class);

    @Autowired
    private ADRBatchInsertService adrBatchInsertService;
    
    @Autowired
    private ADRReactionBatchInsertService adrReactionBatchInsertService;
    
    @Autowired
    private ADRDrugRecordBatchInsertService adrDrugRecordBatchInsertService;

    /**
     * 批量插入ADR数据
     * 同时支持URL参数和JSON请求体
     * @param csvFilePath CSV文件路径 (URL参数)
     * @param requestBody 请求体参数 (JSON格式)
     * @return 插入结果
     */
    @PostMapping("/adr")
    public ResponseEntity<AbstractBatchInsertService.InsertResult> batchInsertADR(
            @RequestParam(value = "filePath", required = false) String csvFilePath,
            @RequestBody(required = false) Map<String, Object> requestBody) {
        try {
            // 优先使用URL参数，如果没有则尝试从请求体获取
            String finalFilePath = csvFilePath;
            if (finalFilePath == null || finalFilePath.isEmpty()) {
                if (requestBody != null && requestBody.containsKey("csvFilePath")) {
                    finalFilePath = (String) requestBody.get("csvFilePath");
                } else if (requestBody != null && requestBody.containsKey("filePath")) {
                    finalFilePath = (String) requestBody.get("filePath");
                }
            }
            
            logger.info("接收到ADR批量插入请求，文件路径: {}", finalFilePath);
            
            if (finalFilePath == null || finalFilePath.isEmpty()) {
                logger.error("文件路径为空或未提供");
                AbstractBatchInsertService.InsertResult errorResult = new AbstractBatchInsertService.InsertResult();
                errorResult.setErrorMessage("请提供有效的CSV文件路径");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(errorResult);
            }
            
            AbstractBatchInsertService.InsertResult result = adrBatchInsertService.batchInsert(finalFilePath);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            logger.error("ADR批量插入请求处理失败: {}", e.getMessage());
            AbstractBatchInsertService.InsertResult errorResult = new AbstractBatchInsertService.InsertResult();
            errorResult.setErrorMessage("处理请求时发生错误: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(errorResult);
        }
    }

    /**
     * 批量插入ADR Reaction数据
     * 同时支持URL参数和JSON请求体
     * @param csvFilePath CSV文件路径 (URL参数)
     * @param requestBody 请求体参数 (JSON格式)
     * @return 插入结果
     */
    @PostMapping("/adr-reaction")
    public ResponseEntity<AbstractBatchInsertService.InsertResult> batchInsertADRReaction(
            @RequestParam(value = "filePath", required = false) String csvFilePath,
            @RequestBody(required = false) Map<String, Object> requestBody) {
        try {
            // 优先使用URL参数，如果没有则尝试从请求体获取
            String finalFilePath = csvFilePath;
            if (finalFilePath == null || finalFilePath.isEmpty()) {
                if (requestBody != null && requestBody.containsKey("csvFilePath")) {
                    finalFilePath = (String) requestBody.get("csvFilePath");
                } else if (requestBody != null && requestBody.containsKey("filePath")) {
                    finalFilePath = (String) requestBody.get("filePath");
                }
            }
            
            logger.info("接收到ADR Reaction批量插入请求，文件路径: {}", finalFilePath);
            
            if (finalFilePath == null || finalFilePath.isEmpty()) {
                logger.error("文件路径为空或未提供");
                AbstractBatchInsertService.InsertResult errorResult = new AbstractBatchInsertService.InsertResult();
                errorResult.setErrorMessage("请提供有效的CSV文件路径");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(errorResult);
            }
            
            AbstractBatchInsertService.InsertResult result = adrReactionBatchInsertService.batchInsert(finalFilePath);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            logger.error("ADR Reaction批量插入请求处理失败: {}", e.getMessage());
            AbstractBatchInsertService.InsertResult errorResult = new AbstractBatchInsertService.InsertResult();
            errorResult.setErrorMessage("处理请求时发生错误: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(errorResult);
        }
    }

    /**
     * 批量插入ADR Drug Record数据
     * 同时支持URL参数和JSON请求体
     * @param csvFilePath CSV文件路径 (URL参数)
     * @param requestBody 请求体参数 (JSON格式)
     * @return 插入结果
     */
    @PostMapping("/adr-drug-record")
    public ResponseEntity<AbstractBatchInsertService.InsertResult> batchInsertADRDrugRecord(
            @RequestParam(value = "filePath", required = false) String csvFilePath,
            @RequestBody(required = false) Map<String, Object> requestBody) {
        try {
            // 优先使用URL参数，如果没有则尝试从请求体获取
            String finalFilePath = csvFilePath;
            if (finalFilePath == null || finalFilePath.isEmpty()) {
                if (requestBody != null && requestBody.containsKey("csvFilePath")) {
                    finalFilePath = (String) requestBody.get("csvFilePath");
                } else if (requestBody != null && requestBody.containsKey("filePath")) {
                    finalFilePath = (String) requestBody.get("filePath");
                }
            }
            
            logger.info("接收到ADR Drug Record批量插入请求，文件路径: {}", finalFilePath);
            
            if (finalFilePath == null || finalFilePath.isEmpty()) {
                logger.error("文件路径为空或未提供");
                AbstractBatchInsertService.InsertResult errorResult = new AbstractBatchInsertService.InsertResult();
                errorResult.setErrorMessage("请提供有效的CSV文件路径");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(errorResult);
            }
            
            AbstractBatchInsertService.InsertResult result = adrDrugRecordBatchInsertService.batchInsert(finalFilePath);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            logger.error("ADR Drug Record批量插入请求处理失败: {}", e.getMessage());
            AbstractBatchInsertService.InsertResult errorResult = new AbstractBatchInsertService.InsertResult();
            errorResult.setErrorMessage("处理请求时发生错误: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(errorResult);
        }
    }


}
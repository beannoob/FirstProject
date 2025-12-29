package org.example.controller;

import org.example.dto.PageRequest;
import org.example.dto.PageResult;
import org.example.entity.ADR.ADRReaction;
import org.example.response.Result;
import org.example.service.ADRReactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * ADR反应控制器
 * 提供不良反应症状相关的RESTful API接口
 */
@RestController
@RequestMapping("/api/adr-reactions")
@CrossOrigin
public class ADRReactionController {

    @Autowired
    private ADRReactionService adrReactionService;

    /**
     * 查询所有ADR反应
     */
    @GetMapping
    public ResponseEntity<List<ADRReaction>> findAll() {
        try {
            List<ADRReaction> reactions = adrReactionService.findAll();
            return ResponseEntity.ok(reactions);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * 根据ID查询ADR反应
     */
    @GetMapping("/{id}")
    public ResponseEntity<ADRReaction> findById(@PathVariable Long id) {
        try {
            if (id == null || id <= 0) {
                return ResponseEntity.badRequest().build();
            }
            ADRReaction reaction = adrReactionService.findById(id);
            if (reaction == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(reaction);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * 根据不良反应ID查询ADR反应列表
     */
    @GetMapping("/adr/{adrId}")
    public ResponseEntity<List<ADRReaction>> findByAdrId(@PathVariable long adrId) {
        try {
            if (adrId <= 0) {
                return ResponseEntity.badRequest().build();
            }
            List<ADRReaction> reactions = adrReactionService.findByAdrId(adrId);
            return ResponseEntity.ok(reactions);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * 根据症状ID查询ADR反应
     */
    @GetMapping("/type-id/{adrTypeId}")
    public ResponseEntity<ADRReaction> findByAdrTypeId(@PathVariable String adrTypeId) {
        try {
            if (adrTypeId == null || adrTypeId.trim().isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            ADRReaction reaction = adrReactionService.findByAdrTypeId(adrTypeId);
            if (reaction == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(reaction);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * 根据症状名称查询ADR反应列表
     */
    @GetMapping("/type-name/{adrTypeName}")
    public ResponseEntity<List<ADRReaction>> findByAdrTypeName(@PathVariable String adrTypeName) {
        try {
            if (adrTypeName == null || adrTypeName.trim().isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            List<ADRReaction> reactions = adrReactionService.findByAdrTypeName(adrTypeName);
            return ResponseEntity.ok(reactions);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * 根据器官名称查询ADR反应列表
     */
    @GetMapping("/organ/{organName}")
    public ResponseEntity<List<ADRReaction>> findByOrganName(@PathVariable String organName) {
        try {
            if (organName == null || organName.trim().isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            List<ADRReaction> reactions = adrReactionService.findByOrganName(organName);
            return ResponseEntity.ok(reactions);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * 插入ADR反应
     */
    @PostMapping
    public ResponseEntity<Integer> insert(@RequestBody ADRReaction adrReaction) {
        try {
            int result = adrReactionService.insert(adrReaction);
            if (result > 0) {
                return ResponseEntity.ok(result);
            } else {
                return ResponseEntity.badRequest().build();
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * 批量插入ADR反应
     */
    @PostMapping("/batch")
    public ResponseEntity<Integer> batchInsert(@RequestBody List<ADRReaction> adrReactions) {
        try {
            int result = adrReactionService.batchInsert(adrReactions);
            if (result > 0) {
                return ResponseEntity.ok(result);
            } else {
                return ResponseEntity.badRequest().build();
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * 更新ADR反应
     */
    @PutMapping("/{id}")
    public ResponseEntity<Integer> update(@PathVariable Long id, @RequestBody ADRReaction adrReaction) {
        try {
            if (id == null || id <= 0) {
                return ResponseEntity.badRequest().build();
            }
            if (adrReaction == null) {
                return ResponseEntity.badRequest().build();
            }
            adrReaction.setId(id);
            int result = adrReactionService.update(adrReaction);
            if (result > 0) {
                return ResponseEntity.ok(result);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * 根据ID删除ADR反应
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Integer> deleteById(@PathVariable Long id) {
        try {
            if (id == null || id <= 0) {
                return ResponseEntity.badRequest().build();
            }
            int result = adrReactionService.deleteById(id);
            if (result > 0) {
                return ResponseEntity.ok(result);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * 根据不良反应ID删除ADR反应
     */
    @DeleteMapping("/adr/{adrId}")
    public ResponseEntity<Integer> deleteByAdrId(@PathVariable Long adrId) {
        try {
            if (adrId == null || adrId <= 0) {
                return ResponseEntity.badRequest().build();
            }
            int result = adrReactionService.deleteByAdrId(adrId);
            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * 根据症状ID删除ADR反应
     */
    @DeleteMapping("/type-id/{adrTypeId}")
    public ResponseEntity<Integer> deleteByAdrTypeId(@PathVariable String adrTypeId) {
        try {
            if (adrTypeId == null || adrTypeId.trim().isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            int result = adrReactionService.deleteByAdrTypeId(adrTypeId);
            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * 统计指定不良反应的所有反应数量
     */
    @GetMapping("/count/{adrId}")
    public ResponseEntity<Integer> countByAdrId(@PathVariable Long adrId) {
        try {
            if (adrId == null || adrId <= 0) {
                return ResponseEntity.badRequest().build();
            }
            int count = adrReactionService.countByAdrId(adrId);
            return ResponseEntity.ok(count);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    /**
     * 清空所有ADR反应数据
     */
    @DeleteMapping("/truncate")
    public ResponseEntity<Integer> truncateTable() {
        try {
            int result = adrReactionService.truncateTable();
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
    
    /**
     * 分页查询ADR反应记录（支持关键词搜索、排序）
     * GET /api/adr-reactions/page?page=1&pageSize=10&keyword=xxx&sortField=xxx&sortOrder=xxx
     */
    @GetMapping("/page")
    public Result<PageResult<ADRReaction>> findPage(
            @RequestParam(required = false, defaultValue = "1") Integer page,
            @RequestParam(required = false, defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String sortField,
            @RequestParam(required = false, defaultValue = "DESC") String sortOrder) {
        try {
            PageRequest pageRequest = new PageRequest();
            pageRequest.setPage(page);
            pageRequest.setPageSize(pageSize);
            pageRequest.setKeyword(keyword);
            pageRequest.setSortField(sortField);
            pageRequest.setSortOrder(sortOrder);
            
            PageResult<ADRReaction> result = adrReactionService.findPage(pageRequest);
            return Result.success(result, "查询成功");
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }
}
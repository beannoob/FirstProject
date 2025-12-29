package org.example.service.impl;

import org.example.dto.PageRequest;
import org.example.dto.PageResult;
import org.example.entity.ADR.ADRReaction;
import org.example.mapper.ADRReactionMapper;
import org.example.service.ADRReactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

/**
 * ADR反应服务实现类
 * 实现不良反应症状相关的业务操作
 */
@Service
public class ADRReactionServiceImpl implements ADRReactionService {

    @Autowired
    private ADRReactionMapper adrReactionMapper;

    @Override
    public List<ADRReaction> findAll() {
        return adrReactionMapper.findAll();
    }

    @Override
    public ADRReaction findById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID必须大于0");
        }
        return adrReactionMapper.findById(id);
    }

    @Override
    public List<ADRReaction> findByAdrId(Long adrId) {
        if (adrId == null || adrId <= 0) {
            throw new IllegalArgumentException("ADR ID必须大于0");
        }
        return adrReactionMapper.findByAdrId(adrId);
    }

    @Override
    public ADRReaction findByAdrTypeId(String adrTypeId) {
        if (adrTypeId == null || adrTypeId.trim().isEmpty()) {
            throw new IllegalArgumentException("症状ID不能为空");
        }
        return adrReactionMapper.findByAdrTypeId(adrTypeId.trim());
    }

    @Override
    public List<ADRReaction> findByAdrTypeName(String adrTypeName) {
        if (adrTypeName == null || adrTypeName.trim().isEmpty()) {
            throw new IllegalArgumentException("症状名称不能为空");
        }
        return adrReactionMapper.findByAdrTypeName(adrTypeName.trim());
    }

    @Override
    public List<ADRReaction> findByOrganName(String organName) {
        if (organName == null || organName.trim().isEmpty()) {
            throw new IllegalArgumentException("器官名称不能为空");
        }
        return adrReactionMapper.findByOrganName(organName.trim());
    }

    @Override
    public int insert(ADRReaction adrReaction) {
        if (adrReaction == null) {
            throw new IllegalArgumentException("ADR反应对象不能为空");
        }
        
        // 参数校验
        if (adrReaction.getAdrId() <= 0) {
            throw new IllegalArgumentException("ADR ID必须大于0");
        }
        if (adrReaction.getAdrTypeId() == null || adrReaction.getAdrTypeId().trim().isEmpty()) {
            throw new IllegalArgumentException("症状ID不能为空");
        }
        if (adrReaction.getAdrTypeName() == null || adrReaction.getAdrTypeName().trim().isEmpty()) {
            throw new IllegalArgumentException("症状名称不能为空");
        }
        
        // 设置时间戳
        LocalDateTime now = LocalDateTime.now();
        adrReaction.setCreateTime(now);
        adrReaction.setUpdateTime(now);
        
        return adrReactionMapper.insert(adrReaction);
    }

    @Override
    public int batchInsert(List<ADRReaction> adrReactions) {
        if (adrReactions == null || adrReactions.isEmpty()) {
            throw new IllegalArgumentException("ADR反应列表不能为空");
        }
        
        // 批量校验参数
        for (int i = 0; i < adrReactions.size(); i++) {
            ADRReaction reaction = adrReactions.get(i);
            if (reaction == null) {
                throw new IllegalArgumentException("第" + (i + 1) + "个ADR反应对象不能为空");
            }
            if (reaction.getAdrId() <= 0) {
                throw new IllegalArgumentException("第" + (i + 1) + "个ADR反应的ADR ID必须大于0");
            }
            if (reaction.getAdrTypeId() == null || reaction.getAdrTypeId().trim().isEmpty()) {
                throw new IllegalArgumentException("第" + (i + 1) + "个ADR反应的症状ID不能为空");
            }
            if (reaction.getAdrTypeName() == null || reaction.getAdrTypeName().trim().isEmpty()) {
                throw new IllegalArgumentException("第" + (i + 1) + "个ADR反应的症状名称不能为空");
            }
            
            // 设置时间戳
            LocalDateTime now = LocalDateTime.now();
            reaction.setCreateTime(now);
            reaction.setUpdateTime(now);
        }
        
        return adrReactionMapper.batchInsert(adrReactions);
    }

    @Override
    public int update(ADRReaction adrReaction) {
        if (adrReaction == null) {
            throw new IllegalArgumentException("ADR反应对象不能为空");
        }
        if (adrReaction.getId() == null || adrReaction.getId() <= 0) {
            throw new IllegalArgumentException("ID必须大于0");
        }
        
        // 设置更新时间
        adrReaction.setUpdateTime(LocalDateTime.now());
        
        return adrReactionMapper.update(adrReaction);
    }

    @Override
    public int deleteById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID必须大于0");
        }
        return adrReactionMapper.deleteById(id);
    }

    @Override
    public int deleteByAdrId(Long adrId) {
        if (adrId == null || adrId <= 0) {
            throw new IllegalArgumentException("ADR ID必须大于0");
        }
        return adrReactionMapper.deleteByAdrId(adrId);
    }

    @Override
    public int deleteByAdrTypeId(String adrTypeId) {
        if (adrTypeId == null || adrTypeId.trim().isEmpty()) {
            throw new IllegalArgumentException("症状ID不能为空");
        }
        return adrReactionMapper.deleteByAdrTypeId(adrTypeId.trim());
    }

    @Override
    public int countByAdrId(Long adrId) {
        if (adrId == null || adrId <= 0) {
            throw new IllegalArgumentException("ADR ID必须大于0");
        }
        return adrReactionMapper.countByAdrId(adrId);
    }

    @Override
    public int truncateTable() {
        return adrReactionMapper.truncateTable();
    }
    
    @Override
    public PageResult<ADRReaction> findPage(PageRequest pageRequest) {
        List<ADRReaction> data = adrReactionMapper.findPage(
            pageRequest.getKeyword(),
            pageRequest.getSortField(),
            pageRequest.getSortOrder(),
            pageRequest.getOffset(),
            pageRequest.getLimit()
        );
        
        Long total = adrReactionMapper.countPage(pageRequest.getKeyword());
        
        return PageResult.of(data, total, pageRequest.getPage(), pageRequest.getPageSize());
    }
}
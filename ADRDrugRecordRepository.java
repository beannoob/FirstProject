package org.example.repository;

import org.example.entity.ADRDrugRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

/**
 * ADR用药记录数据访问层
 * 
 * @author Auto Generated
 * @version 1.0
 */
@Repository
public interface ADRDrugRecordRepository extends JpaRepository<ADRDrugRecord, Long> {

    /**
     * 根据不良反应记录ID查找用药记录
     */
    List<ADRDrugRecord> findByAdrIdOrderByLastUseDesc(Integer adrId);

    /**
     * 根据药品ID查找用药记录
     */
    List<ADRDrugRecord> findByMedicineIdOrderByLastUseDesc(String medicineId);

    /**
     * 根据药品名称查找用药记录
     */
    List<ADRDrugRecord> findByMedicineNameContainingOrderByLastUseDesc(String medicineName);

    /**
     * 根据主要成分查找用药记录
     */
    List<ADRDrugRecord> findByActiveIngredientContainingOrderByLastUseDesc(String activeIngredient);

    /**
     * 根据开始用药时间范围查找用药记录
     */
    List<ADRDrugRecord> findByBeginUseBetweenOrderByBeginUseDesc(Date startDate, Date endDate);

    /**
     * 根据最后用药时间范围查找用药记录
     */
    List<ADRDrugRecord> findByLastUseBetweenOrderByLastUseDesc(Date startDate, Date endDate);

    /**
     * 根据去激发反应类型查找用药记录
     */
    List<ADRDrugRecord> findByDechallengeOrderByLastUseDesc(String dechallenge);

    /**
     * 根据再激发反应类型查找用药记录
     */
    List<ADRDrugRecord> findByRechallengeOrderByLastUseDesc(String rechallenge);

    /**
     * 根据用药频率查找用药记录
     */
    List<ADRDrugRecord> findByFreqOrderByLastUseDesc(String freq);

    /**
     * 统计指定ADR记录中的用药记录数量
     */
    @Query("SELECT COUNT(r) FROM ADRDrugRecord r WHERE r.adrId = :adrId")
    Long countByAdrId(@Param("adrId") Integer adrId);

    /**
     * 统计指定药品的用药记录数量
     */
    @Query("SELECT COUNT(r) FROM ADRDrugRecord r WHERE r.medicineId = :medicineId")
    Long countByMedicineId(@Param("medicineId") String medicineId);

    /**
     * 查找指定ADR记录中用量最大的用药记录
     */
    @Query("SELECT r FROM ADRDrugRecord r WHERE r.adrId = :adrId AND r.totalDosage IS NOT NULL ORDER BY r.totalDosage DESC")
    List<ADRDrugRecord> findByAdrIdOrderByTotalDosageDesc(@Param("adrId") Integer adrId);

    /**
     * 查找指定时间范围内的用药记录
     */
    @Query("SELECT r FROM ADRDrugRecord r WHERE r.beginUse >= :startDate OR r.lastUse >= :startDate")
    List<ADRDrugRecord> findRecordsInTimeRange(@Param("startDate") Date startDate);

    /**
     * 根据不良反应ID和药品名称模糊查询
     */
    @Query("SELECT r FROM ADRDrugRecord r WHERE r.adrId = :adrId AND " +
           "(r.medicineName LIKE %:keyword% OR r.activeIngredient LIKE %:keyword%)")
    List<ADRDrugRecord> findByAdrIdAndKeyword(@Param("adrId") Integer adrId, @Param("keyword") String keyword);

    /**
     * 统计不同去激发反应的用药记录数量
     */
    @Query("SELECT r.dechallenge, COUNT(r) FROM ADRDrugRecord r GROUP BY r.dechallenge")
    List<Object[]> countByDechallenge();

    /**
     * 统计不同再激发反应的用药记录数量
     */
    @Query("SELECT r.rechallenge, COUNT(r) FROM ADRDrugRecord r GROUP BY r.rechallenge")
    List<Object[]> countByRechallenge();

    /**
     * 查找用药时间最长的用药记录
     */
    @Query("SELECT r FROM ADRDrugRecord r WHERE r.beginUse IS NOT NULL AND r.lastUse IS NOT NULL " +
           "ORDER BY (r.lastUse.time - r.beginUse.time) DESC")
    List<ADRDrugRecord> findByDurationDesc();

    /**
     * 批量删除指定ADR记录的所有用药记录
     */
    void deleteByAdrId(Integer adrId);

    /**
     * 批量删除指定药品的所有用药记录
     */
    void deleteByMedicineId(String medicineId);

    /**
     * 根据时间范围批量删除用药记录
     */
    void deleteByLastUseBefore(Date date);

    /**
     * 查找包含特定药品ID或名称的记录（用于containNames方法）
     */
    @Query("SELECT r FROM ADRDrugRecord r WHERE r.adrId = :adrId AND " +
           "(r.medicineId IN :drugIds OR r.medicineName IN :drugIds)")
    List<ADRDrugRecord> findByAdrIdAndDrugIds(@Param("adrId") Integer adrId, @Param("drugIds") List<String> drugIds);
}
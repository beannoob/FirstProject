package org.example.service.batchinsert;

import org.example.entity.ADR.ADR;

public class test  {
    public static void main(String[] args) {
        ADRBatchInsertService adrBatchInsertService = new ADRBatchInsertService();
       ADR adr= adrBatchInsertService.parseFromCsvLine("1,1000001,黄娜,1986-10-10,男,好转,\"49,17,35\",\"药物049,药物017,药物035\",8,呼吸系统,\"14,17\",\"反应014,反应017\",2024-01-30 19:13:19,新的,2024-01-30 19:13:19,2024-02-22 19:13:19");
System.out.println(adr.toString());
    }
}

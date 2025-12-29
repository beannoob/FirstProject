#!/usr/bin/env python3
# -*- coding: utf-8 -*-

import csv

def analyze_csv():
    csv_file = 'adr_entity_final_million.txt'
    
    print("=== 分析CSV文件字段映射 ===")
    
    # 读取前5行分析
    with open(csv_file, 'r', encoding='utf-8') as f:
        lines = []
        for i, line in enumerate(f):
            if i < 5:
                lines.append(line.strip())
            else:
                break
    
    print(f"总行数: {len(lines)}")
    
    # 分析标题行
    if lines:
        headers = lines[0].split(',')
        print(f"\n标题行 ({len(headers)} 列):")
        for i, header in enumerate(headers):
            print(f"  {i}: {header}")
    
    # 分析数据行
    for i, line in enumerate(lines[1:], 1):
        parts = line.split(',')
        print(f"\n数据行 {i} ({len(parts)} 列):")
        for j, part in enumerate(parts[:10]):  # 只显示前10列
            print(f"  {j}: {part}")
        if len(parts) > 10:
            print(f"  ... (还有 {len(parts) - 10} 列)")

if __name__ == "__main__":
    analyze_csv()
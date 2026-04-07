package com.spacesurvival.system;

import java.util.HashMap;
import java.util.Map;

/**
 * 资源库存管理系统
 */
public class Inventory {
    private Map<String, Integer> resources;
    private int maxCapacity;
    
    public Inventory() {
        this.resources = new HashMap<>();
        this.maxCapacity = 500;
        initDefaultResources();
    }
    
    /**
     * 初始化默认资源
     */
    private void initDefaultResources() {
        // 基础资源
        resources.put("oxygen", 100);
        resources.put("water", 80);
        resources.put("food", 60);
        resources.put("metal", 20);
        resources.put("crystal", 5);
        resources.put("fiber", 10);
        resources.put("stone", 15);
        
        // 高级资源（初始为 0）
        resources.put("fuel", 0);
        resources.put("circuit", 0);
        resources.put("battery", 0);
        resources.put("medicine", 5);
        resources.put("seed", 3);
        resources.put("rare_crystal", 0);
        resources.put("ancient_relic", 0);
    }
    
    /**
     * 添加资源
     */
    public boolean addResource(String type, int amount) {
        if (amount <= 0) return false;
        
        int current = getTotalResources();
        if (current + amount > maxCapacity) {
            return false;  // 容量不足
        }
        
        resources.put(type, resources.getOrDefault(type, 0) + amount);
        return true;
    }
    
    /**
     * 消耗资源
     */
    public boolean consumeResource(String type, int amount) {
        if (amount <= 0) return false;
        
        int current = resources.getOrDefault(type, 0);
        if (current < amount) {
            return false;  // 资源不足
        }
        
        resources.put(type, current - amount);
        return true;
    }
    
    /**
     * 检查是否有足够资源
     */
    public boolean hasResource(String type, int amount) {
        return resources.getOrDefault(type, 0) >= amount;
    }
    
    /**
     * 获取资源数量
     */
    public int getResource(String type) {
        return resources.getOrDefault(type, 0);
    }
    
    /**
     * 获取所有资源
     */
    public Map<String, Integer> getAllResources() {
        return new HashMap<>(resources);
    }
    
    /**
     * 获取总资源数
     */
    public int getTotalResources() {
        return resources.values().stream().mapToInt(Integer::intValue).sum();
    }
    
    /**
     * 获取剩余容量
     */
    public int getRemainingCapacity() {
        return maxCapacity - getTotalResources();
    }
    
    /**
     * 设置资源（用于存档加载）
     */
    public void setResources(Map<String, Integer> resources) {
        this.resources = new HashMap<>(resources);
    }
    
    /**
     * 获取容量上限
     */
    public int getMaxCapacity() {
        return maxCapacity;
    }
    
    /**
     * 升级容量
     */
    public void upgradeCapacity(int amount) {
        this.maxCapacity += amount;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("库存:\n");
        for (Map.Entry<String, Integer> entry : resources.entrySet()) {
            if (entry.getValue() > 0) {
                sb.append("  ").append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
            }
        }
        return sb.toString();
    }
}

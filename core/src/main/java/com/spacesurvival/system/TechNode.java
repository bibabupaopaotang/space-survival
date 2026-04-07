package com.spacesurvival.system;

import java.util.List;

/**
 * 科技节点
 */
public class TechNode {
    private String id;
    private String name;
    private int tier;  // 1-4
    private String description;
    private String prerequisite;  // 前置科技 ID
    private List<String> unlocks;  // 解锁的内容（配方/能力）
    private boolean researched;
    
    public TechNode(String id, String name, int tier, String description, 
                    String prerequisite, List<String> unlocks) {
        this.id = id;
        this.name = name;
        this.tier = tier;
        this.description = description;
        this.prerequisite = prerequisite;
        this.unlocks = unlocks;
        this.researched = false;
    }
    
    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public int getTier() { return tier; }
    public String getDescription() { return description; }
    public String getPrerequisite() { return prerequisite; }
    public List<String> getUnlocks() { return unlocks; }
    public boolean isResearched() { return researched; }
    
    public void setResearched(boolean researched) { this.researched = researched; }
    
    @Override
    public String toString() {
        return name + " (T" + tier + ") - " + description;
    }
}

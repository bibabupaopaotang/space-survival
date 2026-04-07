package com.spacesurvival.world;

/**
 * 地点类型
 */
public enum LocationType {
    SAFE("安全区"),
    ICE("冰原"),
    MINE("矿区"),
    JUNGLE("丛林"),
    CAVE("洞穴");
    
    private final String chineseName;
    
    LocationType(String chineseName) {
        this.chineseName = chineseName;
    }
    
    public String getChineseName() {
        return chineseName;
    }
}

package com.spacesurvival.player;

/**
 * 角色类型
 */
public enum RoleType {
    ENGINEER("工程师"),
    SCIENTIST("科学家"),
    PILOT("飞行员"),
    DOCTOR("医生"),
    FARMER("农夫");
    
    private final String chineseName;
    
    RoleType(String chineseName) {
        this.chineseName = chineseName;
    }
    
    public String getChineseName() {
        return chineseName;
    }
}

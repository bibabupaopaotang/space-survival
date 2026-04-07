package com.spacesurvival.card;

/**
 * 卡牌稀有度
 */
public enum Rarity {
    COMMON("普通", 0),       // 白色
    UNCOMMON("稀有", 1),     // 绿色
    RARE("史诗", 2),         // 蓝色
    LEGENDARY("传说", 3);    // 橙色
    
    private final String chineseName;
    private final int level;
    
    Rarity(String chineseName, int level) {
        this.chineseName = chineseName;
        this.level = level;
    }
    
    public String getChineseName() {
        return chineseName;
    }
    
    public int getLevel() {
        return level;
    }
}

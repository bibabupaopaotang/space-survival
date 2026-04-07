package com.spacesurvival.card;

/**
 * 卡牌类型枚举
 */
public enum CardType {
    RESOURCE("资源"),      // 氧气、水、食物等
    ACTION("行动"),        // 探索、建造、研究等
    EQUIPMENT("装备"),     // 工具、武器、防护服
    EVENT("事件"),        // 随机事件
    CHARACTER("角色");    // 角色卡
    
    private final String chineseName;
    
    CardType(String chineseName) {
        this.chineseName = chineseName;
    }
    
    public String getChineseName() {
        return chineseName;
    }
}

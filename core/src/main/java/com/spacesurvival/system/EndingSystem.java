package com.spacesurvival.system;

import java.util.ArrayList;
import java.util.List;

/**
 * 结局系统 - 6 种不同结局
 */
public class EndingSystem {
    private List<Ending> unlockedEndings;
    private Ending currentEnding;
    
    public enum EndingType {
        RESCUE("救援结局", "等待救援队到达", 3),
        ESCAPE("逃离结局", "修复飞船离开星球", 4),
        COLONY("殖民结局", "建立永久殖民地", 4),
        EXPLORATION("探索结局", "解锁所有古代秘密", 5),
        UTOPIA("乌托邦结局", "完美生存 100 天", 5),
        DEATH("毁灭结局", "全员死亡", 1);
        
        private final String chineseName;
        private final String description;
        private final int difficulty;
        
        EndingType(String chineseName, String description, int difficulty) {
            this.chineseName = chineseName;
            this.description = description;
            this.difficulty = difficulty;
        }
        
        public String getChineseName() { return chineseName; }
        public String getDescription() { return description; }
        public int getDifficulty() { return difficulty; }
    }
    
    public EndingSystem() {
        this.unlockedEndings = new ArrayList<>();
        this.currentEnding = null;
    }
    
    /**
     * 检查是否达成结局
     */
    public Ending checkEnding(GameState state, Inventory inventory, TechTree techTree) {
        // 毁灭结局（随时可能触发）
        if (state.getCrew().stream().noneMatch(member -> member.isAlive())) {
            return triggerEnding(EndingType.DEATH);
        }
        
        // 救援结局
        if (checkRescueEnding(state, techTree)) {
            return triggerEnding(EndingType.RESCUE);
        }
        
        // 逃离结局
        if (checkEscapeEnding(state, techTree, inventory)) {
            return triggerEnding(EndingType.ESCAPE);
        }
        
        // 殖民结局
        if (checkColonyEnding(state, inventory)) {
            return triggerEnding(EndingType.COLONY);
        }
        
        // 探索结局
        if (checkExplorationEnding(state, techTree)) {
            return triggerEnding(EndingType.EXPLORATION);
        }
        
        // 乌托邦结局
        if (checkUtopiaEnding(state)) {
            return triggerEnding(EndingType.UTOPIA);
        }
        
        return null;
    }
    
    /**
     * 救援结局条件
     */
    private boolean checkRescueEnding(GameState state, TechTree techTree) {
        // 需要解锁通讯阵列科技 + 存活 60 天
        return techTree.isUnlocked("communication_array") && 
               state.getCurrentDay() >= 60;
    }
    
    /**
     * 逃离结局条件
     */
    private boolean checkEscapeEnding(GameState state, TechTree techTree, Inventory inventory) {
        // 需要解锁曲速引擎 + 收集足够反物质
        return techTree.isUnlocked("warp_drive") &&
               inventory.getResource("antimatter") >= 10;
    }
    
    /**
     * 殖民结局条件
     */
    private boolean checkColonyEnding(GameState state, Inventory inventory) {
        // 存活 100 天 + 建立完整基地
        return state.getCurrentDay() >= 100 &&
               inventory.getResource("building_habitat") >= 5 &&
               inventory.getResource("building_farm") >= 3 &&
               inventory.getResource("building_power") >= 3;
    }
    
    /**
     * 探索结局条件
     */
    private boolean checkExplorationEnding(GameState state, TechTree techTree) {
        // 解锁所有 Tier 4 科技
        int tier4Count = 0;
        int tier4Unlocked = 0;
        
        for (TechNode tech : techTree.getTechsByTier(4)) {
            tier4Count++;
            if (techTree.isUnlocked(tech.getId())) {
                tier4Unlocked++;
            }
        }
        
        return tier4Unlocked == tier4Count;
    }
    
    /**
     * 乌托邦结局条件
     */
    private boolean checkUtopiaEnding(GameState state) {
        // 存活 100 天且无人死亡
        return state.getCurrentDay() >= 100 &&
               state.getCrew().stream().allMatch(member -> member.isAlive());
    }
    
    /**
     * 触发结局
     */
    private Ending triggerEnding(EndingType type) {
        if (currentEnding != null && currentEnding.getEndingType() == type) {
            return currentEnding;  // 已经触发过
        }
        
        currentEnding = new Ending(type);
        unlockedEndings.add(currentEnding);
        return currentEnding;
    }
    
    /**
     * 获取已解锁结局列表
     */
    public List<Ending> getUnlockedEndings() {
        return new ArrayList<>(unlockedEndings);
    }
    
    /**
     * 获取结局解锁数量
     */
    public int getUnlockedCount() {
        return unlockedEndings.size();
    }
    
    /**
     * 获取总结局数量
     */
    public int getTotalCount() {
        return EndingType.values().length;
    }
    
    /**
     * 获取当前结局
     */
    public Ending getCurrentEnding() {
        return currentEnding;
    }
    
    /**
     * 是否已解锁某结局
     */
    public boolean hasEnding(EndingType type) {
        for (Ending ending : unlockedEndings) {
            if (ending.getEndingType() == type) {
                return true;
            }
        }
        return false;
    }
}

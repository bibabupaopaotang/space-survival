package com.spacesurvival.card;

/**
 * 行动卡牌 - 探索、建造、研究等
 */
public class ActionCard extends Card {
    private String actionType;  // explore, gather, build, research, repair, medical
    private int electricityCost;  // 电力消耗
    private int baseEffect;  // 基础效果值
    
    public ActionCard(String id, String name, String description, 
                      String actionType, int actionPointCost, int electricityCost, Rarity rarity) {
        super(id, name, description, CardType.ACTION, rarity, actionPointCost);
        this.actionType = actionType;
        this.electricityCost = electricityCost;
        this.baseEffect = 5;
    }
    
    @Override
    public boolean canUse(GameState state) {
        // 检查电力是否足够
        if (state.getElectricity() < electricityCost) {
            return false;
        }
        return true;
    }
    
    @Override
    public ActionResult use(GameState state) {
        // 消耗电力
        state.setElectricity(state.getElectricity() - electricityCost);
        
        String result = "执行了 " + name;
        
        // 根据行动类型执行不同效果
        switch (actionType) {
            case "explore":
                result += "，探索了新区域";
                break;
            case "gather":
                result += "，获得了资源";
                break;
            case "build":
                result += "，建造了设施";
                break;
            case "research":
                result += "，解锁了科技";
                break;
            case "repair":
                result += "，修复了设备";
                break;
            case "medical":
                result += "，治疗了伤员";
                break;
        }
        
        return ActionResult.success(result);
    }
    
    public String getActionType() {
        return actionType;
    }
    
    public int getElectricityCost() {
        return electricityCost;
    }
    
    public int getBaseEffect() {
        return baseEffect;
    }
}

package com.spacesurvival.card;

/**
 * 资源卡牌 - 氧气、水、食物等
 */
public class ResourceCard extends Card {
    private String resourceType;  // oxygen, water, food, metal, etc.
    private int amount;
    
    public ResourceCard(String id, String name, String description, 
                        String resourceType, int amount, Rarity rarity) {
        super(id, name, description, CardType.RESOURCE, rarity, 0);
        this.resourceType = resourceType;
        this.amount = amount;
    }
    
    @Override
    public boolean canUse(GameState state) {
        return true;  // 资源卡随时可用
    }
    
    @Override
    public ActionResult use(GameState state) {
        // 资源卡直接添加到库存
        return ActionResult.success("获得 " + amount + " 个 " + resourceType);
    }
    
    public String getResourceType() {
        return resourceType;
    }
    
    public int getAmount() {
        return amount;
    }
}

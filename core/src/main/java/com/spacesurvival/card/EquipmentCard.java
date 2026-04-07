package com.spacesurvival.card;

/**
 * 装备卡牌 - 工具、武器、防护服
 */
public class EquipmentCard extends Card {
    private String equipmentType;  // tool, weapon, armor
    private int durability;  // 耐久度
    private int bonus;  // 加成值
    
    public EquipmentCard(String id, String name, String description, 
                         String equipmentType, int bonus, Rarity rarity) {
        super(id, name, description, CardType.EQUIPMENT, rarity, 0);
        this.equipmentType = equipmentType;
        this.bonus = bonus;
        this.durability = 100;
    }
    
    @Override
    public boolean canUse(GameState state) {
        return durability > 0;
    }
    
    @Override
    public ActionResult use(GameState state) {
        if (durability <= 0) {
            return ActionResult.fail("装备已损坏");
        }
        
        return ActionResult.success("装备了 " + name + " (加成：" + bonus + ")");
    }
    
    /**
     * 使用装备（消耗耐久）
     */
    public void useDurability(int amount) {
        this.durability -= amount;
        if (this.durability < 0) {
            this.durability = 0;
        }
    }
    
    public String getEquipmentType() {
        return equipmentType;
    }
    
    public int getDurability() {
        return durability;
    }
    
    public int getBonus() {
        return bonus;
    }
}

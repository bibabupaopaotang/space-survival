package com.spacesurvival.card;

import com.badlogic.gdx.graphics.Texture;

/**
 * 卡牌基类 - 所有卡牌的父类
 */
public abstract class Card {
    protected String id;
    protected String name;
    protected String description;
    protected CardType type;
    protected Rarity rarity;
    protected Texture icon;
    protected int cost;  // 行动点消耗
    
    public Card(String id, String name, String description, CardType type, Rarity rarity, int cost) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.type = type;
        this.rarity = rarity;
        this.cost = cost;
    }
    
    /**
     * 检查是否可以使用这张卡
     */
    public abstract boolean canUse(GameState state);
    
    /**
     * 使用卡牌的效果
     */
    public abstract ActionResult use(GameState state);
    
    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public CardType getType() { return type; }
    public Rarity getRarity() { return rarity; }
    public int getCost() { return cost; }
    public Texture getIcon() { return icon; }
    
    public void setIcon(Texture icon) { this.icon = icon; }
    
    @Override
    public String toString() {
        return name + " (" + type + ", " + rarity + ")";
    }
}

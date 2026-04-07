package com.spacesurvival.world;

/**
 * 资源点
 */
public class ResourceNode {
    private String id;
    private String name;
    private int amount;
    
    public ResourceNode(String id, String name, int amount) {
        this.id = id;
        this.name = name;
        this.amount = amount;
    }
    
    public String getId() { return id; }
    public String getName() { return name; }
    public int getAmount() { return amount; }
    public void setAmount(int amount) { this.amount = amount; }
}

package com.spacesurvival.system;

import java.util.Map;

/**
 * 制作配方
 */
public class Recipe {
    private String id;
    private String name;
    private int craftTime;  // 制作时间（回合）
    private Map<String, Integer> ingredients;
    private Map<String, Integer> products;
    
    public Recipe(String id, String name, int craftTime,
                  Map<String, Integer> ingredients,
                  Map<String, Integer> products) {
        this.id = id;
        this.name = name;
        this.craftTime = craftTime;
        this.ingredients = ingredients;
        this.products = products;
    }
    
    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public int getCraftTime() { return craftTime; }
    public Map<String, Integer> getIngredients() { return ingredients; }
    public Map<String, Integer> getProducts() { return products; }
    
    @Override
    public String toString() {
        return name + " (" + craftTime + "回合)";
    }
}

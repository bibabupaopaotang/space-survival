package com.spacesurvival.system;

import java.util.Map;

/**
 * 制作结果
 */
public class CraftingResult {
    private boolean success;
    private String message;
    private Map<String, Integer> products;
    
    public CraftingResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }
    
    public CraftingResult(boolean success, String message, Map<String, Integer> products) {
        this.success = success;
        this.message = message;
        this.products = products;
    }
    
    public static CraftingResult success(String message) {
        return new CraftingResult(true, message);
    }
    
    public static CraftingResult success(String message, Map<String, Integer> products) {
        return new CraftingResult(true, message, products);
    }
    
    public static CraftingResult fail(String message) {
        return new CraftingResult(false, message);
    }
    
    // Getters
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public Map<String, Integer> getProducts() { return products; }
}

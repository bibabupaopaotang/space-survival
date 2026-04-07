package com.spacesurvival.card;

/**
 * 行动结果
 */
public class ActionResult {
    private boolean success;
    private String message;
    private int resourceGained;
    private int healthChanged;
    private int stressChanged;
    
    public ActionResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }
    
    public static ActionResult success(String message) {
        return new ActionResult(true, message);
    }
    
    public static ActionResult fail(String message) {
        return new ActionResult(false, message);
    }
    
    // Getters and Setters
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public int getResourceGained() { return resourceGained; }
    public void setResourceGained(int resourceGained) { this.resourceGained = resourceGained; }
    public int getHealthChanged() { return healthChanged; }
    public void setHealthChanged(int healthChanged) { this.healthChanged = healthChanged; }
    public int getStressChanged() { return stressChanged; }
    public void setStressChanged(int stressChanged) { this.stressChanged = stressChanged; }
}

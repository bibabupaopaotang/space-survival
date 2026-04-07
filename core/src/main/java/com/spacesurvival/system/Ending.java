package com.spacesurvival.system;

/**
 * 结局信息
 */
public class Ending {
    private EndingSystem.EndingType endingType;
    private int dayReached;
    private String description;
    
    public Ending(EndingSystem.EndingType endingType) {
        this.endingType = endingType;
        this.dayReached = 0;
        this.description = endingType.getDescription();
    }
    
    public Ending(EndingSystem.EndingType endingType, int dayReached) {
        this.endingType = endingType;
        this.dayReached = dayReached;
        this.description = endingType.getDescription();
    }
    
    // Getters
    public EndingSystem.EndingType getEndingType() { return endingType; }
    public int getDayReached() { return dayReached; }
    public String getDescription() { return description; }
    
    public void setDayReached(int dayReached) { this.dayReached = dayReached; }
    
    @Override
    public String toString() {
        return endingType.getChineseName() + " - " + description + " (Day " + dayReached + ")";
    }
}

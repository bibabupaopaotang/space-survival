package com.spacesurvival.world;

import java.util.ArrayList;
import java.util.List;

/**
 * 地点/区域
 */
public class Location {
    private String id;
    private String name;
    private String description;
    private LocationType type;
    private int dangerLevel;  // 0-5
    private List<ResourceNode> resourceNodes;
    private boolean explored;
    
    public Location(String id, String name, String description, 
                    LocationType type, int dangerLevel) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.type = type;
        this.dangerLevel = dangerLevel;
        this.resourceNodes = new ArrayList<>();
        this.explored = false;
        
        initResourceNodes();
    }
    
    /**
     * 初始化资源点
     */
    private void initResourceNodes() {
        switch (type) {
            case SAFE:
                resourceNodes.add(new ResourceNode("metal_scrap", "金属残骸", 10));
                break;
            case ICE:
                resourceNodes.add(new ResourceNode("water_ice", "水冰", 20));
                resourceNodes.add(new ResourceNode("oxygen", "氧气矿", 15));
                break;
            case MINE:
                resourceNodes.add(new ResourceNode("metal", "金属矿", 25));
                resourceNodes.add(new ResourceNode("crystal", "晶体", 15));
                break;
            case JUNGLE:
                resourceNodes.add(new ResourceNode("food", "食物", 20));
                resourceNodes.add(new ResourceNode("herb", "药材", 10));
                break;
            case CAVE:
                resourceNodes.add(new ResourceNode("rare_crystal", "稀有晶体", 10));
                resourceNodes.add(new ResourceNode("ancient_relic", "古代遗物", 5));
                break;
        }
    }
    
    /**
     * 采集资源
     */
    public List<ResourceNode> gatherResources(int skillLevel) {
        List<ResourceNode> gathered = new ArrayList<>();
        for (ResourceNode node : resourceNodes) {
            if (node.getAmount() > 0) {
                int gatherAmount = Math.min(node.getAmount(), skillLevel + 2);
                node.setAmount(node.getAmount() - gatherAmount);
                if (gatherAmount > 0) {
                    gathered.add(new ResourceNode(node.getId(), node.getName(), gatherAmount));
                }
            }
        }
        return gathered;
    }
    
    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public LocationType getType() { return type; }
    public int getDangerLevel() { return dangerLevel; }
    public List<ResourceNode> getResourceNodes() { return resourceNodes; }
    public boolean isExplored() { return explored; }
    
    public void setExplored(boolean explored) { this.explored = explored; }
}

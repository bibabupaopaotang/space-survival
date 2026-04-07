package com.spacesurvival.world;

import java.util.ArrayList;
import java.util.List;

/**
 * 游戏地图
 */
public class GameMap {
    private List<Location> locations;
    private Location currentLocation;
    
    public GameMap() {
        this.locations = new ArrayList<>();
        initDefaultLocations();
    }
    
    /**
     * 初始化默认地点
     */
    private void initDefaultLocations() {
        // 坠毁点 - 起始位置
        Location crashSite = new Location(
            "crash_site",
            "坠毁点",
            "你们的飞船坠毁在这里，周围散落着残骸",
            LocationType.SAFE,
            0  // 危险等级
        );
        
        // 冰原
        Location iceField = new Location(
            "ice_field",
            "冰原",
            "广阔的冰原，可以采集水和氧气",
            LocationType.ICE,
            1
        );
        
        // 矿区
        Location miningArea = new Location(
            "mining_area",
            "矿区",
            "富含金属和晶体的矿区，但有辐射",
            LocationType.MINE,
            2
        );
        
        // 丛林
        Location jungle = new Location(
            "jungle",
            "外星丛林",
            "茂密的植物，有食物和药材，但有危险生物",
            LocationType.JUNGLE,
            2
        );
        
        // 洞穴
        Location cave = new Location(
            "cave",
            "神秘洞穴",
            "深邃的洞穴，可能有稀有资源",
            LocationType.CAVE,
            3
        );
        
        locations.add(crashSite);
        locations.add(iceField);
        locations.add(miningArea);
        locations.add(jungle);
        locations.add(cave);
        
        // 设置起始位置
        this.currentLocation = crashSite;
    }
    
    /**
     * 移动到指定地点
     */
    public boolean moveTo(String locationId) {
        for (Location loc : locations) {
            if (loc.getId().equals(locationId)) {
                currentLocation = loc;
                return true;
            }
        }
        return false;
    }
    
    /**
     * 获取所有可用地点
     */
    public List<Location> getLocations() {
        return locations;
    }
    
    public Location getCurrentLocation() {
        return currentLocation;
    }
    
    public void setCurrentLocation(Location currentLocation) {
        this.currentLocation = currentLocation;
    }
}

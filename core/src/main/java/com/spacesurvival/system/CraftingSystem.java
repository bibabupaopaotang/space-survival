package com.spacesurvival.system;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 制作系统 - 管理所有制作配方
 */
public class CraftingSystem {
    private List<Recipe> recipes;
    private Map<String, Boolean> unlockedRecipes;
    
    public CraftingSystem() {
        this.recipes = new ArrayList<>();
        this.unlockedRecipes = new HashMap<>();
        initRecipes();
    }
    
    /**
     * 初始化所有配方
     */
    private void initRecipes() {
        // === 基础资源制作 ===
        
        // 氧气制作
        addRecipe("oxygen_maker", "氧气生成", 1,
            Map.of("water", 10),
            Map.of("oxygen", 30));
        
        // 净水
        addRecipe("water_purify", "净水", 1,
            Map.of("water", 5),  // 脏水
            Map.of("water", 5)); // 净水（替换）
        
        // 能量棒制作
        addRecipe("energy_bar", "能量棒", 1,
            Map.of("food", 10, "fiber", 5),
            Map.of("energy_bar", 3));
        
        // === 工具制作 ===
        
        // 基础工具
        addRecipe("basic_tool", "基础工具组", 2,
            Map.of("metal", 10, "fiber", 5),
            Map.of("tool_basic", 1));
        
        // 激光钻头
        addRecipe("laser_drill", "激光钻头", 3,
            Map.of("metal", 20, "crystal", 10, "battery", 5),
            Map.of("tool_drill", 1));
        
        // 扫描仪
        addRecipe("scanner", "扫描仪", 2,
            Map.of("metal", 15, "crystal", 8, "circuit", 3),
            Map.of("tool_scanner", 1));
        
        // === 建筑制作 ===
        
        // 帐篷
        addRecipe("tent", "临时帐篷", 1,
            Map.of("fiber", 20, "metal", 5),
            Map.of("building_tent", 1));
        
        // 住所模块
        addRecipe("habitat", "住所模块", 3,
            Map.of("metal", 30, "stone", 20, "fiber", 10),
            Map.of("building_habitat", 1));
        
        // 电力模块
        addRecipe("power_module", "电力模块", 3,
            Map.of("metal", 25, "crystal", 15, "circuit", 5),
            Map.of("building_power", 1));
        
        // 太阳能板
        addRecipe("solar_panel", "太阳能板", 4,
            Map.of("metal", 20, "crystal", 20, "circuit", 10),
            Map.of("building_solar", 1));
        
        // 氧气生成器
        addRecipe("oxygen_generator", "氧气生成器", 3,
            Map.of("metal", 25, "crystal", 15, "circuit", 8),
            Map.of("building_oxygen", 1));
        
        // 水循环系统
        addRecipe("water_recycler", "水循环系统", 3,
            Map.of("metal", 20, "circuit", 10, "fiber", 15),
            Map.of("building_water", 1));
        
        // 水培农场
        addRecipe("hydroponic_farm", "水培农场", 4,
            Map.of("metal", 15, "fiber", 25, "seed", 5),
            Map.of("building_farm", 1));
        
        // 工作台
        addRecipe("workbench", "工作台", 2,
            Map.of("metal", 20, "stone", 15),
            Map.of("building_workbench", 1));
        
        // 研究台
        addRecipe("research_lab", "研究台", 4,
            Map.of("metal", 30, "crystal", 25, "circuit", 15),
            Map.of("building_lab", 1));
        
        // 医疗站
        addRecipe("medical_station", "医疗站", 3,
            Map.of("metal", 20, "circuit", 10, "medicine", 10),
            Map.of("building_medical", 1));
        
        // 仓库模块
        addRecipe("storage_module", "仓库模块", 2,
            Map.of("metal", 25, "stone", 20),
            Map.of("building_storage", 1));
        
        // === 武器制作 ===
        
        // 手枪
        addRecipe("pistol", "手枪", 2,
            Map.of("metal", 15, "fiber", 5),
            Map.of("weapon_pistol", 1));
        
        // 激光枪
        addRecipe("laser_gun", "激光枪", 3,
            Map.of("metal", 20, "crystal", 15, "battery", 10),
            Map.of("weapon_laser", 1));
        
        // 等离子步枪
        addRecipe("plasma_rifle", "等离子步枪", 4,
            Map.of("metal", 30, "crystal", 25, "battery", 15, "circuit", 10),
            Map.of("weapon_plasma", 1));
        
        // === 防护服制作 ===
        
        // 基础宇航服
        addRecipe("spacesuit", "基础宇航服", 3,
            Map.of("fiber", 20, "metal", 15),
            Map.of("armor_spacesuit", 1));
        
        // 防辐射服
        addRecipe("radiation_suit", "防辐射服", 4,
            Map.of("fiber", 25, "metal", 20, "crystal", 10),
            Map.of("armor_radiation", 1));
        
        // 动力装甲
        addRecipe("power_armor", "动力装甲", 5,
            Map.of("metal", 50, "crystal", 30, "circuit", 20, "battery", 20),
            Map.of("armor_power", 1));
        
        // === 药品制作 ===
        
        // 急救包
        addRecipe("medkit", "急救包", 1,
            Map.of("fiber", 10, "herb", 5),
            Map.of("medicine", 3));
        
        // 疫苗
        addRecipe("vaccine", "疫苗", 2,
            Map.of("medicine", 5, "circuit", 3),
            Map.of("vaccine", 1));
        
        // === 高级资源 ===
        
        // 电池
        addRecipe("battery", "电池", 2,
            Map.of("metal", 10, "crystal", 8),
            Map.of("battery", 3));
        
        // 电路板
        addRecipe("circuit", "电路板", 2,
            Map.of("metal", 8, "crystal", 10),
            Map.of("circuit", 3));
        
        // 燃料
        addRecipe("fuel", "燃料", 2,
            Map.of("food", 20),
            Map.of("fuel", 5));
    }
    
    /**
     * 添加配方
     */
    public void addRecipe(String id, String name, int time,
                          Map<String, Integer> ingredients,
                          Map<String, Integer> products) {
        Recipe recipe = new Recipe(id, name, time, ingredients, products);
        recipes.add(recipe);
        unlockedRecipes.put(id, false);
    }
    
    /**
     * 解锁配方
     */
    public void unlockRecipe(String recipeId) {
        if (unlockedRecipes.containsKey(recipeId)) {
            unlockedRecipes.put(recipeId, true);
        }
    }
    
    /**
     * 检查配方是否已解锁
     */
    public boolean isRecipeUnlocked(String recipeId) {
        return unlockedRecipes.getOrDefault(recipeId, false);
    }
    
    /**
     * 获取所有已解锁配方
     */
    public List<Recipe> getUnlockedRecipes() {
        List<Recipe> unlocked = new ArrayList<>();
        for (Recipe recipe : recipes) {
            if (isRecipeUnlocked(recipe.getId())) {
                unlocked.add(recipe);
            }
        }
        return unlocked;
    }
    
    /**
     * 获取所有配方
     */
    public List<Recipe> getAllRecipes() {
        return new ArrayList<>(recipes);
    }
    
    /**
     * 根据 ID 获取配方
     */
    public Recipe getRecipe(String recipeId) {
        for (Recipe recipe : recipes) {
            if (recipe.getId().equals(recipeId)) {
                return recipe;
            }
        }
        return null;
    }
    
    /**
     * 检查是否可以制作
     */
    public boolean canCraft(String recipeId, Inventory inventory) {
        Recipe recipe = getRecipe(recipeId);
        if (recipe == null || !isRecipeUnlocked(recipeId)) {
            return false;
        }
        
        for (Map.Entry<String, Integer> entry : recipe.getIngredients().entrySet()) {
            if (!inventory.hasResource(entry.getKey(), entry.getValue())) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * 执行制作
     */
    public CraftingResult craft(String recipeId, Inventory inventory) {
        Recipe recipe = getRecipe(recipeId);
        if (recipe == null) {
            return CraftingResult.fail("配方不存在");
        }
        
        if (!isRecipeUnlocked(recipeId)) {
            return CraftingResult.fail("配方未解锁");
        }
        
        // 检查材料
        for (Map.Entry<String, Integer> entry : recipe.getIngredients().entrySet()) {
            if (!inventory.hasResource(entry.getKey(), entry.getValue())) {
                return CraftingResult.fail("材料不足：" + entry.getKey());
            }
        }
        
        // 消耗材料
        for (Map.Entry<String, Integer> entry : recipe.getIngredients().entrySet()) {
            inventory.consumeResource(entry.getKey(), entry.getValue());
        }
        
        // 添加产物
        for (Map.Entry<String, Integer> entry : recipe.getProducts().entrySet()) {
            inventory.addResource(entry.getKey(), entry.getValue());
        }
        
        return CraftingResult.success("制作了 " + recipe.getName(), recipe.getProducts());
    }
    
    /**
     * 基础解锁配方（游戏开始时）
     */
    public void unlockBasicRecipes() {
        unlockRecipe("oxygen_maker");
        unlockRecipe("energy_bar");
        unlockRecipe("basic_tool");
        unlockRecipe("tent");
        unlockRecipe("medkit");
    }
}

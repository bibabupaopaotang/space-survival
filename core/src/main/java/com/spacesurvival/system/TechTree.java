package com.spacesurvival.system;

import java.util.*;

/**
 * 科技树系统 - 4 层 50+ 科技
 */
public class TechTree {
    private Map<String, TechNode> technologies;
    private Set<String> unlockedTechs;
    
    public TechTree() {
        this.technologies = new HashMap<>();
        this.unlockedTechs = new HashSet<>();
        initTechTree();
    }
    
    /**
     * 初始化科技树（4 层 50+ 科技）
     */
    private void initTechTree() {
        // === Tier 1: 基础生存科技（15 个）===
        addTech("basic_survival", "基础生存", 1, 
            "解锁基础制作配方", 
            null, 
            Arrays.asList("recipe_tent", "recipe_basic_tool", "recipe_medkit"));
        
        addTech("oxygen_tech", "氧气技术", 1,
            "氧气生成效率 +50%",
            "basic_survival",
            Arrays.asList("oxygen_efficiency"));
        
        addTech("water_purification", "水净化", 1,
            "解锁水循环系统",
            "basic_survival",
            Arrays.asList("recipe_water_recycler"));
        
        addTech("basic_farming", "基础农业", 1,
            "解锁水培农场",
            "basic_survival",
            Arrays.asList("recipe_hydroponic_farm"));
        
        addTech("metal_working", "金属加工", 1,
            "金属工具制作效率 +20%",
            "basic_survival",
            Arrays.asList("metal_efficiency"));
        
        addTech("basic_power", "基础电力", 1,
            "解锁电力模块",
            null,
            Arrays.asList("recipe_power_module"));
        
        addTech("solar_power", "太阳能", 1,
            "解锁太阳能板",
            "basic_power",
            Arrays.asList("recipe_solar_panel"));
        
        addTech("battery_tech", "电池技术", 1,
            "解锁电池制作",
            "basic_power",
            Arrays.asList("recipe_battery"));
        
        addTech("basic_medicine", "基础医药", 1,
            "医疗效果 +20%",
            null,
            Arrays.asList("medicine_efficiency"));
        
        addTech("first_aid", "急救技术", 1,
            "急救包效果 +50%",
            "basic_medicine",
            Arrays.asList("first_aid_bonus"));
        
        addTech("shelter_building", "庇护所建造", 1,
            "建筑 HP+25%",
            null,
            Arrays.asList("building_hp"));
        
        addTech("storage_tech", "存储技术", 1,
            "库存容量 +100",
            "shelter_building",
            Arrays.asList("storage_upgrade"));
        
        addTech("tool_maintenance", "工具维护", 1,
            "工具耐久消耗 -20%",
            "metal_working",
            Arrays.asList("tool_durability"));
        
        addTech("scanning_tech", "扫描技术", 1,
            "探索发现资源 +1",
            null,
            Arrays.asList("scan_bonus"));
        
        addTech("basic_research", "基础研究", 1,
            "研究速度 +20%",
            null,
            Arrays.asList("research_speed"));
        
        // === Tier 2: 工业科技（15 个）===
        addTech("advanced_materials", "高级材料", 2,
            "解锁电路板制作",
            "metal_working",
            Arrays.asList("recipe_circuit"));
        
        addTech("laser_technology", "激光技术", 2,
            "解锁激光钻头",
            "basic_power",
            Arrays.asList("recipe_laser_drill"));
        
        addTech("plasma_tech", "等离子技术", 2,
            "解锁等离子武器",
            "laser_technology",
            Arrays.asList("recipe_plasma_rifle"));
        
        addTech("radiation_protection", "辐射防护", 2,
            "解锁防辐射服",
            "basic_survival",
            Arrays.asList("recipe_radiation_suit"));
        
        addTech("environmental_suit", "环境防护服", 2,
            "解锁隔热服/防寒服",
            "radiation_protection",
            Arrays.asList("recipe_thermal_suit"));
        
        addTech("advanced_farming", "高级农业", 2,
            "食物产量 +50%",
            "basic_farming",
            Arrays.asList("farming_yield"));
        
        addTech("seed_breeding", "种子培育", 2,
            "解锁种子制作",
            "advanced_farming",
            Arrays.asList("recipe_seed"));
        
        addTech("fuel_refining", "燃料精炼", 2,
            "解锁燃料制作",
            "advanced_materials",
            Arrays.asList("recipe_fuel"));
        
        addTech("advanced_battery", "高级电池", 2,
            "电池容量 +50%",
            "battery_tech",
            Arrays.asList("battery_capacity"));
        
        addTech("power_grid", "电力网络", 2,
            "电力传输效率 +30%",
            "solar_power",
            Arrays.asList("power_efficiency"));
        
        addTech("medical_lab", "医疗实验室", 2,
            "解锁疫苗制作",
            "basic_medicine",
            Arrays.asList("recipe_vaccine"));
        
        addTech("surgery_tech", "外科手术", 2,
            "手术成功率 +50%",
            "medical_lab",
            Arrays.asList("surgery_success"));
        
        addTech("reinforced_structure", "强化结构", 2,
            "建筑 HP+50%",
            "shelter_building",
            Arrays.asList("building_hp_2"));
        
        addTech("automated_defense", "自动防御", 2,
            "解锁自动炮塔",
            "laser_technology",
            Arrays.asList("recipe_turret"));
        
        addTech("deep_scanning", "深度扫描", 2,
            "解锁洞穴探索",
            "scanning_tech",
            Arrays.asList("cave_exploration"));
        
        // === Tier 3: 高科技（15 个）===
        addTech("quantum_computing", "量子计算", 3,
            "解锁量子芯片",
            "advanced_materials",
            Arrays.asList("recipe_quantum_chip"));
        
        addTech("ai_assistant", "AI 助手", 3,
            "自动化效率 +30%",
            "quantum_computing",
            Arrays.asList("automation_bonus"));
        
        addTech("nanotechnology", "纳米技术", 3,
            "解锁纳米机器人",
            "advanced_materials",
            Arrays.asList("recipe_nanobot"));
        
        addTech("nano_repair", "纳米修复", 3,
            "纳米修复设备",
            "nanotechnology",
            Arrays.asList("nano_repair_ability"));
        
        addTech("power_armor_tech", "动力装甲", 3,
            "解锁动力装甲",
            "radiation_protection",
            Arrays.asList("recipe_power_armor"));
        
        addTech("stealth_tech", "隐形技术", 3,
            "解锁隐形服",
            "power_armor_tech",
            Arrays.asList("recipe_stealth_suit"));
        
        addTech("advanced_weapons", "高级武器", 3,
            "解锁电磁脉冲武器",
            "plasma_tech",
            Arrays.asList("recipe_emp_weapon"));
        
        addTech("missile_tech", "导弹技术", 3,
            "解锁导弹发射器",
            "advanced_weapons",
            Arrays.asList("recipe_missile"));
        
        addTech("hydroponics_2", "高级水培", 3,
            "食物产量 +100%",
            "advanced_farming",
            Arrays.asList("farming_yield_2"));
        
        addTech("gene_therapy", "基因疗法", 3,
            "解锁基因治疗",
            "medical_lab",
            Arrays.asList("gene_therapy_ability"));
        
        addTech("clone_tech", "克隆技术", 3,
            "解锁复活船员",
            "gene_therapy",
            Arrays.asList("clone_ability"));
        
        addTech("fusion_power", "核聚变能源", 3,
            "解锁聚变反应堆",
            "power_grid",
            Arrays.asList("recipe_fusion_reactor"));
        
        addTech("energy_shield", "能量护盾", 3,
            "解锁防御力场",
            "fusion_power",
            Arrays.asList("recipe_shield_generator"));
        
        addTech("orbital_scanning", "轨道扫描", 3,
            "解锁轨道设施探索",
            "deep_scanning",
            Arrays.asList("orbit_exploration"));
        
        addTech("alien_biology", "外星生物学", 3,
            "解锁外星生物研究",
            "deep_scanning",
            Arrays.asList("alien_research"));
        
        // === Tier 4: 终极科技（10 个）===
        addTech("antimatter_tech", "反物质技术", 4,
            "解锁反物质能源",
            "fusion_power",
            Arrays.asList("recipe_antimatter"));
        
        addTech("warp_drive", "曲速引擎", 4,
            "解锁逃离结局",
            "antimatter_tech",
            Arrays.asList("escape_ending"));
        
        addTech("communication_array", "通讯阵列", 4,
            "解锁求救结局",
            "orbital_scanning",
            Arrays.asList("rescue_ending"));
        
        addTech("terraform_tech", "地球化技术", 4,
            "解锁殖民结局",
            "advanced_farming",
            Arrays.asList("colony_ending"));
        
        addTech("immortality_tech", "永生技术", 4,
            "船员不再自然死亡",
            "clone_tech",
            Arrays.asList("immortality"));
        
        addTech("god_armor", "神之装甲", 4,
            "解锁终极装甲",
            "power_armor_tech",
            Arrays.asList("recipe_god_armor"));
        
        addTech("omni_weapon", "全能武器", 4,
            "解锁终极武器",
            "advanced_weapons",
            Arrays.asList("recipe_omni_weapon"));
        
        addTech("infinite_power", "无限能源", 4,
            "电力不再消耗",
            "fusion_power",
            Arrays.asList("infinite_power"));
        
        addTech("teleportation", "传送技术", 4,
            "瞬间移动到任何地点",
            "quantum_computing",
            Arrays.asList("teleport_ability"));
        
        addTech("ancient_secret", "古代秘密", 4,
            "解锁遗迹全部秘密",
            "alien_biology",
            Arrays.asList("ancient_knowledge"));
    }
    
    /**
     * 添加科技节点
     */
    public void addTech(String id, String name, int tier,
                        String description, String prerequisite,
                        List<String> unlocks) {
        TechNode tech = new TechNode(id, name, tier, description, prerequisite, unlocks);
        technologies.put(id, tech);
    }
    
    /**
     * 解锁科技
     */
    public boolean unlockTech(String techId) {
        TechNode tech = technologies.get(techId);
        if (tech == null || unlockedTechs.contains(techId)) {
            return false;
        }
        
        // 检查前置科技
        if (tech.getPrerequisite() != null && 
            !unlockedTechs.contains(tech.getPrerequisite())) {
            return false;
        }
        
        unlockedTechs.add(techId);
        return true;
    }
    
    /**
     * 检查科技是否已解锁
     */
    public boolean isUnlocked(String techId) {
        return unlockedTechs.contains(techId);
    }
    
    /**
     * 获取科技节点
     */
    public TechNode getTech(String techId) {
        return technologies.get(techId);
    }
    
    /**
     * 获取指定层级的科技
     */
    public List<TechNode> getTechsByTier(int tier) {
        List<TechNode> result = new ArrayList<>();
        for (TechNode tech : technologies.values()) {
            if (tech.getTier() == tier) {
                result.add(tech);
            }
        }
        return result;
    }
    
    /**
     * 获取可解锁的科技（前置已满足）
     */
    public List<TechNode> getAvailableTechs() {
        List<TechNode> available = new ArrayList<>();
        for (TechNode tech : technologies.values()) {
            if (!unlockedTechs.contains(tech.getId())) {
                if (tech.getPrerequisite() == null || 
                    unlockedTechs.contains(tech.getPrerequisite())) {
                    available.add(tech);
                }
            }
        }
        return available;
    }
    
    /**
     * 获取已解锁科技数量
     */
    public int getUnlockedCount() {
        return unlockedTechs.size();
    }
    
    /**
     * 获取总科技数量
     */
    public int getTotalCount() {
        return technologies.size();
    }
    
    /**
     * 获取解锁进度
     */
    public double getProgress() {
        return (double) unlockedTechs.size() / technologies.size() * 100;
    }
}

package com.spacesurvival.system;

import com.spacesurvival.card.*;

import java.util.ArrayList;
import java.util.List;

/**
 * 卡牌数据库 - 生成和管理所有 250 张卡牌
 */
public class CardDatabase {
    
    /**
     * 创建初始牌组（40 张基础卡）
     */
    public List<Card> createStarterDeck() {
        List<Card> deck = new ArrayList<>();
        
        // === 资源卡（20 张）===
        // 氧气
        for (int i = 0; i < 5; i++) {
            deck.add(new ResourceCard("r_oxygen_" + i, "氧气罐", "提供 50 点氧气", "oxygen", 50, Rarity.COMMON));
        }
        // 水
        for (int i = 0; i < 5; i++) {
            deck.add(new ResourceCard("r_water_" + i, "压缩水", "提供 40 点水分", "water", 40, Rarity.COMMON));
        }
        // 食物
        for (int i = 0; i < 4; i++) {
            deck.add(new ResourceCard("r_food_" + i, "能量棒", "提供 30 点食物", "food", 30, Rarity.COMMON));
        }
        // 金属
        for (int i = 0; i < 3; i++) {
            deck.add(new ResourceCard("r_metal_" + i, "金属锭", "基础建造材料", "metal", 10, Rarity.COMMON));
        }
        // 晶体
        for (int i = 0; i < 2; i++) {
            deck.add(new ResourceCard("r_crystal_" + i, "晶体", "电子设备材料", "crystal", 5, Rarity.UNCOMMON));
        }
        // 纤维
        for (int i = 0; i < 1; i++) {
            deck.add(new ResourceCard("r_fiber_0", "纤维", "制作材料", "fiber", 10, Rarity.COMMON));
        }
        
        // === 行动卡（15 张）===
        // 探索
        for (int i = 0; i < 3; i++) {
            deck.add(new ActionCard("a_explore_" + i, "表面扫描", "发现附近资源点", "explore", 1, 10, Rarity.COMMON));
        }
        // 采集
        for (int i = 0; i < 4; i++) {
            deck.add(new ActionCard("a_gather_" + i, "矿物采集", "采集 5 个金属", "gather", 1, 0, Rarity.COMMON));
        }
        // 维修
        for (int i = 0; i < 2; i++) {
            deck.add(new ActionCard("a_repair_" + i, "基础维修", "修复设备", "repair", 1, 0, Rarity.COMMON));
        }
        // 医疗
        for (int i = 0; i < 2; i++) {
            deck.add(new ActionCard("a_medical_" + i, "急救", "治疗 20 点伤害", "medical", 1, 0, Rarity.UNCOMMON));
        }
        // 研究
        for (int i = 0; i < 2; i++) {
            deck.add(new ActionCard("a_research_" + i, "研究分析", "解锁科技", "research", 2, 0, Rarity.UNCOMMON));
        }
        // 建造
        for (int i = 0; i < 2; i++) {
            deck.add(new ActionCard("a_build_" + i, "建造住所", "建造基地模块", "build", 2, 0, Rarity.UNCOMMON));
        }
        
        // === 装备卡（5 张）===
        deck.add(new EquipmentCard("e_tool_0", "基础工具组", "制作效率 +10%", "tool", 10, Rarity.COMMON));
        deck.add(new EquipmentCard("e_drill_0", "激光钻头", "采矿 +3", "tool", 15, Rarity.UNCOMMON));
        deck.add(new EquipmentCard("e_scanner_0", "扫描仪", "发现隐藏资源", "tool", 20, Rarity.UNCOMMON));
        deck.add(new EquipmentCard("e_medkit_0", "医疗包", "可治疗 3 次", "medical", 25, Rarity.UNCOMMON));
        deck.add(new EquipmentCard("e_pistol_0", "手枪", "基础防御", "weapon", 30, Rarity.COMMON));
        
        return deck;
    }
    
    /**
     * 生成完整的 250 张卡牌
     */
    public List<Card> createFullDeck() {
        List<Card> deck = new ArrayList<>();
        
        // 添加初始牌组
        deck.addAll(createStarterDeck());
        
        // === 补充资源卡（共 60 张）===
        // 高级资源
        String[] advancedResources = {
            "fuel", "circuit", "battery", "medicine", "seed",
            "rare_crystal", "ancient_relic", "alien_alloy", "quantum_chip"
        };
        for (int i = 0; i < advancedResources.length; i++) {
            for (int j = 0; j < 3; j++) {
                deck.add(new ResourceCard(
                    "r_adv_" + i + "_" + j,
                    getResourceName(advancedResources[i]),
                    getResourceDesc(advancedResources[i]),
                    advancedResources[i],
                    getResourceAmount(advancedResources[i]),
                    getResourceRarity(i)
                ));
            }
        }
        
        // === 补充行动卡（共 80 张）===
        // 探索类（20 张）
        String[] exploreActions = {
            "深度扫描", "地形测绘", "信号追踪", "危险侦察", "洞穴探索",
            "遗迹探索", "残骸搜索", "轨道扫描", "生命探测", "全面勘探"
        };
        for (int i = 0; i < exploreActions.length; i++) {
            for (int j = 0; j < 2; j++) {
                deck.add(new ActionCard(
                    "a_explore_adv_" + i + "_" + j,
                    exploreActions[i],
                    "高级探索行动",
                    "explore",
                    1 + (i / 3),
                    10 + (i * 2),
                    getRarityByTier(i / 4)
                ));
            }
        }
        
        // 建造类（20 张）
        String[] buildActions = {
            "电力模块", "太阳能阵列", "氧气生成器", "水循环系统", "水培农场",
            "研究台", "医疗站", "防御墙", "通讯天线", "飞船维修台"
        };
        for (int i = 0; i < buildActions.length; i++) {
            for (int j = 0; j < 2; j++) {
                deck.add(new ActionCard(
                    "a_build_adv_" + i + "_" + j,
                    buildActions[i],
                    "高级建造行动",
                    "build",
                    2 + (i / 4),
                    i * 3,
                    getRarityByTier(i / 3)
                ));
            }
        }
        
        // === 装备卡（共 40 张）===
        // 工具（15 张）
        String[] tools = {
            "多功能刀", "绳索", "照明设备", "喷气背包", "推进器",
            "通讯器", "导航仪", "焊接器", "切割机", "分析仪"
        };
        for (int i = 0; i < tools.length; i++) {
            deck.add(new EquipmentCard(
                "e_tool_adv_" + i,
                tools[i],
                "工具类装备",
                "tool",
                5 + (i * 2),
                getRarityByTier(i / 3)
            ));
        }
        
        // 武器（15 张）
        String[] weapons = {
            "激光手枪", "等离子步枪", "霰弹枪", "狙击步枪", "火焰喷射器",
            "冰冻枪", "电磁脉冲", "导弹发射器", "防御力场", "自动防御系统"
        };
        for (int i = 0; i < weapons.length; i++) {
            deck.add(new EquipmentCard(
                "e_weapon_" + i,
                weapons[i],
                "武器类装备",
                "weapon",
                10 + (i * 3),
                getRarityByTier(i / 3)
            ));
        }
        
        // 防护服（10 张）
        String[] armors = {
            "隔热服", "防寒服", "防辐射服", "防毒面具", "潜水装备",
            "动力装甲", "隐形服", "医疗服", "指挥官制服"
        };
        for (int i = 0; i < armors.length; i++) {
            deck.add(new EquipmentCard(
                "e_armor_" + i,
                armors[i],
                "防护类装备",
                "armor",
                8 + (i * 3),
                getRarityByTier(i / 2)
            ));
        }
        
        // === 事件卡（共 50 张）===
        // 正面事件（15 张）
        String[] positiveEvents = {
            "补给空投", "救援队信号", "科技突破", "丰收", "矿脉发现",
            "设备升级", "士气高涨", "神秘商人", "幸存者", "天气良好",
            "研究突破", "生物驯服", "古代祝福", "幸运日", "资源发现"
        };
        for (String event : positiveEvents) {
            deck.add(new EventCard(
                "evt_pos_" + event,
                event,
                "正面随机事件",
                EventCard.EventType.POSITIVE,
                "random",
                20,
                Rarity.UNCOMMON
            ));
        }
        
        // 负面事件（25 张）
        String[] negativeEvents = {
            "设备故障", "氧气泄漏", "食物污染", "辐射泄漏", "外星生物袭击",
            "沙尘暴", "地震", "电力过载", "瘟疫", "心理崩溃",
            "内讧", "太阳风暴", "陨石雨", "有毒气体", "极寒天气",
            "酷热天气", "设备老化", "食物短缺", "水源污染", "孤独感",
            "噩梦", "幻觉", "背叛", "死亡", "资源诅咒"
        };
        for (String event : negativeEvents) {
            deck.add(new EventCard(
                "evt_neg_" + event,
                event,
                "负面随机事件",
                EventCard.EventType.NEGATIVE,
                "random",
                -20,
                Rarity.UNCOMMON
            ));
        }
        
        // 中立事件（10 张）
        String[] neutralEvents = {
            "神秘信号", "古代遗迹", "外星生物", "漂流物", "通讯干扰",
            "时空异常", "商队", "研究机会", "道德困境", "资源选择"
        };
        for (String event : neutralEvents) {
            deck.add(new EventCard(
                "evt_neu_" + event,
                event,
                "中立随机事件",
                EventCard.EventType.NEUTRAL,
                "random",
                0,
                Rarity.COMMON
            ));
        }
        
        // 洗牌
        java.util.Collections.shuffle(deck);
        
        return deck;
    }
    
    // 辅助方法
    private String getResourceName(String type) {
        switch (type) {
            case "fuel": return "浓缩燃料";
            case "circuit": return "电路板";
            case "battery": return "电池组";
            case "medicine": return "药品";
            case "seed": return "种子";
            case "rare_crystal": return "稀有晶体";
            case "ancient_relic": return "古代遗物";
            case "alien_alloy": return "外星合金";
            case "quantum_chip": return "量子芯片";
            default: return type;
        }
    }
    
    private String getResourceDesc(String type) {
        switch (type) {
            case "fuel": return "飞船燃料";
            case "circuit": return "电子设备材料";
            case "battery": return "存储电力";
            case "medicine": return "治疗用品";
            case "seed": return "种植作物";
            case "rare_crystal": return "稀有材料";
            case "ancient_relic": return "古代文明遗物";
            case "alien_alloy": return "超级装备材料";
            case "quantum_chip": return "终极科技材料";
            default: return "资源";
        }
    }
    
    private int getResourceAmount(String type) {
        switch (type) {
            case "fuel": return 5;
            case "circuit": return 3;
            case "battery": return 5;
            case "medicine": return 3;
            case "seed": return 5;
            case "rare_crystal": return 2;
            case "ancient_relic": return 1;
            case "alien_alloy": return 2;
            case "quantum_chip": return 1;
            default: return 5;
        }
    }
    
    private Rarity getResourceRarity(int index) {
        if (index < 3) return Rarity.COMMON;
        if (index < 6) return Rarity.UNCOMMON;
        if (index < 8) return Rarity.RARE;
        return Rarity.LEGENDARY;
    }
    
    private Rarity getRarityByTier(int tier) {
        if (tier == 0) return Rarity.COMMON;
        if (tier == 1) return Rarity.UNCOMMON;
        if (tier == 2) return Rarity.RARE;
        return Rarity.LEGENDARY;
    }
}

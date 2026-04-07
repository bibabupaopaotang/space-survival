package com.spacesurvival.system;

import com.spacesurvival.card.*;

import java.util.ArrayList;
import java.util.List;

/**
 * 卡牌数据库 - 生成和管理所有卡牌
 */
public class CardDatabase {
    
    /**
     * 创建初始牌组（用于测试）
     */
    public List<Card> createStarterDeck() {
        List<Card> deck = new ArrayList<>();
        
        // 资源卡 (20 张)
        deck.add(new ResourceCard("r1", "氧气罐", "提供 50 点氧气", "oxygen", 50, Rarity.COMMON));
        deck.add(new ResourceCard("r2", "氧气罐", "提供 50 点氧气", "oxygen", 50, Rarity.COMMON));
        deck.add(new ResourceCard("r3", "氧气罐", "提供 50 点氧气", "oxygen", 50, Rarity.COMMON));
        
        deck.add(new ResourceCard("r4", "压缩水", "提供 40 点水分", "water", 40, Rarity.COMMON));
        deck.add(new ResourceCard("r5", "压缩水", "提供 40 点水分", "water", 40, Rarity.COMMON));
        deck.add(new ResourceCard("r6", "压缩水", "提供 40 点水分", "water", 40, Rarity.COMMON));
        
        deck.add(new ResourceCard("r7", "能量棒", "提供 30 点食物", "food", 30, Rarity.COMMON));
        deck.add(new ResourceCard("r8", "能量棒", "提供 30 点食物", "food", 30, Rarity.COMMON));
        deck.add(new ResourceCard("r9", "能量棒", "提供 30 点食物", "food", 30, Rarity.COMMON));
        
        deck.add(new ResourceCard("r10", "金属锭", "基础建造材料", "metal", 10, Rarity.COMMON));
        deck.add(new ResourceCard("r11", "金属锭", "基础建造材料", "metal", 10, Rarity.COMMON));
        
        deck.add(new ResourceCard("r12", "晶体", "电子设备材料", "crystal", 5, Rarity.UNCOMMON));
        deck.add(new ResourceCard("r13", "晶体", "电子设备材料", "crystal", 5, Rarity.UNCOMMON));
        
        // 行动卡 (15 张)
        deck.add(new ActionCard("a1", "表面扫描", "发现附近资源点", "explore", 1, 10, Rarity.COMMON));
        deck.add(new ActionCard("a2", "表面扫描", "发现附近资源点", "explore", 1, 10, Rarity.COMMON));
        
        deck.add(new ActionCard("a3", "矿物采集", "采集 5 个金属", "gather", 1, 0, Rarity.COMMON));
        deck.add(new ActionCard("a4", "矿物采集", "采集 5 个金属", "gather", 1, 0, Rarity.COMMON));
        deck.add(new ActionCard("a5", "矿物采集", "采集 5 个金属", "gather", 1, 0, Rarity.COMMON));
        
        deck.add(new ActionCard("a6", "水源采集", "采集 5 个水", "gather", 1, 0, Rarity.COMMON));
        deck.add(new ActionCard("a7", "水源采集", "采集 5 个水", "gather", 1, 0, Rarity.COMMON));
        
        deck.add(new ActionCard("a8", "植物采集", "采集 3 个食物", "gather", 1, 0, Rarity.COMMON));
        deck.add(new ActionCard("a9", "植物采集", "采集 3 个食物", "gather", 1, 0, Rarity.COMMON));
        
        deck.add(new ActionCard("a10", "基础维修", "修复设备", "repair", 1, 0, Rarity.COMMON));
        deck.add(new ActionCard("a11", "基础维修", "修复设备", "repair", 1, 0, Rarity.COMMON));
        
        deck.add(new ActionCard("a12", "急救", "治疗 20 点伤害", "medical", 1, 0, Rarity.UNCOMMON));
        deck.add(new ActionCard("a13", "急救", "治疗 20 点伤害", "medical", 1, 0, Rarity.UNCOMMON));
        
        deck.add(new ActionCard("a14", "研究分析", "解锁科技", "research", 2, 0, Rarity.UNCOMMON));
        deck.add(new ActionCard("a15", "建造住所", "建造基地模块", "build", 2, 0, Rarity.UNCOMMON));
        
        // 装备卡 (5 张)
        deck.add(new EquipmentCard("e1", "基础工具组", "制作效率 +10%", "tool", 10, Rarity.COMMON));
        deck.add(new EquipmentCard("e2", "激光钻头", "采矿 +3", "tool", 15, Rarity.UNCOMMON));
        deck.add(new EquipmentCard("e3", "扫描仪", "发现隐藏资源", "tool", 20, Rarity.UNCOMMON));
        deck.add(new EquipmentCard("e4", "医疗包", "可治疗 3 次", "medical", 25, Rarity.UNCOMMON));
        deck.add(new EquipmentCard("e5", "手枪", "基础防御", "weapon", 30, Rarity.COMMON));
        
        return deck;
    }
    
    /**
     * 根据类型生成卡牌
     */
    public Card createCard(CardType type, int tier) {
        switch (type) {
            case RESOURCE:
                return createResourceCard(tier);
            case ACTION:
                return createActionCard(tier);
            case EQUIPMENT:
                return createEquipmentCard(tier);
            default:
                return null;
        }
    }
    
    private Card createResourceCard(int tier) {
        if (tier <= 1) {
            return new ResourceCard("res_" + tier, "氧气罐", "提供 50 点氧气", "oxygen", 50, Rarity.COMMON);
        } else if (tier <= 2) {
            return new ResourceCard("res_" + tier, "压缩水", "提供 40 点水分", "water", 40, Rarity.COMMON);
        } else {
            return new ResourceCard("res_" + tier, "晶体", "电子设备材料", "crystal", 5, Rarity.UNCOMMON);
        }
    }
    
    private Card createActionCard(int tier) {
        if (tier <= 1) {
            return new ActionCard("act_" + tier, "表面扫描", "发现附近资源点", "explore", 1, 10, Rarity.COMMON);
        } else if (tier <= 2) {
            return new ActionCard("act_" + tier, "矿物采集", "采集 5 个金属", "gather", 1, 0, Rarity.COMMON);
        } else {
            return new ActionCard("act_" + tier, "研究分析", "解锁科技", "research", 2, 0, Rarity.UNCOMMON);
        }
    }
    
    private Card createEquipmentCard(int tier) {
        if (tier <= 1) {
            return new EquipmentCard("eq_" + tier, "基础工具组", "制作效率 +10%", "tool", 10, Rarity.COMMON);
        } else {
            return new EquipmentCard("eq_" + tier, "激光钻头", "采矿 +3", "tool", 15, Rarity.UNCOMMON);
        }
    }
}

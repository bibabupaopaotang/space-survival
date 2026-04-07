package com.spacesurvival.card;

import java.util.Random;

/**
 * 事件卡牌 - 随机事件
 */
public class EventCard extends Card {
    private EventType eventType;
    private int effectValue;
    private String targetResource;
    
    public enum EventType {
        POSITIVE("正面事件"),
        NEGATIVE("负面事件"),
        NEUTRAL("中立事件");
        
        private final String chineseName;
        EventType(String chineseName) {
            this.chineseName = chineseName;
        }
        public String getChineseName() { return chineseName; }
    }
    
    public EventCard(String id, String name, String description, 
                     EventType eventType, String targetResource, int effectValue, Rarity rarity) {
        super(id, name, description, CardType.EVENT, rarity, 0);
        this.eventType = eventType;
        this.targetResource = targetResource;
        this.effectValue = effectValue;
    }
    
    @Override
    public boolean canUse(GameState state) {
        return true;  // 事件卡自动触发
    }
    
    @Override
    public ActionResult use(GameState state) {
        switch (eventType) {
            case POSITIVE:
                return handlePositive(state);
            case NEGATIVE:
                return handleNegative(state);
            case NEUTRAL:
                return handleNeutral(state);
            default:
                return ActionResult.fail("未知事件类型");
        }
    }
    
    private ActionResult handlePositive(GameState state) {
        return ActionResult.success("✨ " + name + "！" + description);
    }
    
    private ActionResult handleNegative(GameState state) {
        return ActionResult.fail("⚠️ " + name + "！" + description);
    }
    
    private ActionResult handleNeutral(GameState state) {
        return ActionResult.success("📋 " + name + "：" + description);
    }
    
    public EventType getEventType() {
        return eventType;
    }
    
    /**
     * 生成随机事件卡
     */
    public static EventCard generateRandomEvent(Random random) {
        int roll = random.nextInt(100);
        
        if (roll < 40) {
            // 正面事件
            return generatePositiveEvent(random);
        } else if (roll < 80) {
            // 负面事件
            return generateNegativeEvent(random);
        } else {
            // 中立事件
            return generateNeutralEvent(random);
        }
    }
    
    private static EventCard generatePositiveEvent(Random random) {
        String[] events = {
            "补给空投", "科技突破", "丰收", "矿脉发现", "士气高涨",
            "神秘商人", "天气良好", "研究突破", "幸运日"
        };
        String event = events[random.nextInt(events.length)];
        return new EventCard("evt_pos_" + random.nextInt(), event, "获得额外资源", 
                            EventType.POSITIVE, "random", 20, Rarity.UNCOMMON);
    }
    
    private static EventCard generateNegativeEvent(Random random) {
        String[] events = {
            "设备故障", "氧气泄漏", "辐射泄漏", "外星生物袭击", "沙尘暴",
            "电力过载", "太阳风暴", "有毒气体", "极寒天气", "酷热天气"
        };
        String event = events[random.nextInt(events.length)];
        return new EventCard("evt_neg_" + random.nextInt(), event, "需要紧急处理", 
                            EventType.NEGATIVE, "random", -20, Rarity.UNCOMMON);
    }
    
    private static EventCard generateNeutralEvent(Random random) {
        String[] events = {
            "神秘信号", "古代遗迹", "外星生物", "漂流物", "通讯干扰",
            "时空异常", "商队", "研究机会", "道德困境"
        };
        String event = events[random.nextInt(events.length)];
        return new EventCard("evt_neu_" + random.nextInt(), event, "需要做出选择", 
                            EventType.NEUTRAL, "random", 0, Rarity.COMMON);
    }
}

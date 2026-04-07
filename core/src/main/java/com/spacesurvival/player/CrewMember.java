package com.spacesurvival.player;

/**
 * 船员角色类
 */
public class CrewMember {
    private String id;
    private String name;
    private RoleType role;
    
    // 需求值 (0-100)
    private int hunger;      // 饥饿
    private int thirst;      // 口渴
    private int oxygen;      // 氧气
    private int fatigue;     // 疲劳
    
    // 状态
    private int health;      // 健康 (0-100)
    private int stress;      // 压力 (0-100)
    private int maxHealth;
    
    // 技能等级
    private int explorationLevel;  // 探索
    private int craftingLevel;     // 制作
    private int researchLevel;     // 研究
    private int combatLevel;       // 战斗
    private int medicalLevel;      // 医疗
    
    private boolean isAlive;
    private int actionPoints;      // 每回合行动点
    
    public CrewMember(String id, String name, RoleType role) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.hunger = 80;
        this.thirst = 80;
        this.oxygen = 100;
        this.fatigue = 0;
        this.health = 100;
        this.stress = 0;
        this.maxHealth = 100;
        this.isAlive = true;
        this.actionPoints = 2;
        
        // 根据角色设置初始技能
        initRoleSkills();
    }
    
    /**
     * 根据角色类型初始化技能
     */
    private void initRoleSkills() {
        switch (role) {
            case ENGINEER:
                craftingLevel = 3;
                explorationLevel = 1;
                break;
            case SCIENTIST:
                researchLevel = 3;
                explorationLevel = 2;
                break;
            case PILOT:
                explorationLevel = 3;
                combatLevel = 2;
                break;
            case DOCTOR:
                medicalLevel = 3;
                researchLevel = 1;
                break;
            case FARMER:
                craftingLevel = 2;
                explorationLevel = 1;
                break;
        }
    }
    
    /**
     * 更新需求（每回合调用）
     */
    public void updateNeeds() {
        if (!isAlive) return;
        
        // 基础消耗
        hunger -= 5;
        thirst -= 8;
        oxygen -= 10;
        fatigue += 3;
        stress += 2;
        
        // 根据角色调整
        if (role == RoleType.FARMER) {
            hunger -= 1;  // 农夫饿得慢
            thirst -= 2;
        }
        if (role == RoleType.PILOT) {
            oxygen -= 2;  // 飞行员氧气消耗快
        }
        
        // 检查需求过低的影响
        if (hunger <= 0) {
            hunger = 0;
            health -= 1;
        }
        if (thirst <= 0) {
            thirst = 0;
            health -= 2;
        }
        if (oxygen <= 0) {
            oxygen = 0;
            health -= 5;
        }
        
        // 检查死亡
        if (health <= 0) {
            health = 0;
            isAlive = false;
        }
        
        // 限制最大值
        hunger = Math.min(hunger, 100);
        thirst = Math.min(thirst, 100);
        oxygen = Math.min(oxygen, 100);
        fatigue = Math.min(fatigue, 100);
        stress = Math.min(stress, 100);
    }
    
    /**
     * 执行行动
     */
    public ActionResult performAction(Card card, GameState state) {
        if (!isAlive) {
            return ActionResult.fail(name + " 已死亡，无法行动");
        }
        if (actionPoints < card.getCost()) {
            return ActionResult.fail("行动点不足");
        }
        
        actionPoints -= card.getCost();
        return card.use(state);
    }
    
    /**
     * 恢复行动点
     */
    public void resetActionPoints() {
        this.actionPoints = 2;
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public RoleType getRole() { return role; }
    public int getHunger() { return hunger; }
    public int getThirst() { return thirst; }
    public int getOxygen() { return oxygen; }
    public int getFatigue() { return fatigue; }
    public int getHealth() { return health; }
    public int getStress() { return stress; }
    public int getMaxHealth() { return maxHealth; }
    public boolean isAlive() { return isAlive; }
    public int getActionPoints() { return actionPoints; }
    public void setActionPoints(int actionPoints) { this.actionPoints = actionPoints; }
    
    public void setHunger(int hunger) { this.hunger = hunger; }
    public void setThirst(int thirst) { this.thirst = thirst; }
    public void setOxygen(int oxygen) { this.oxygen = oxygen; }
    public void setHealth(int health) { this.health = health; }
    public void setStress(int stress) { this.stress = stress; }
    
    /**
     * 获取角色中文名称
     */
    public String getRoleName() {
        return role.getChineseName();
    }
}

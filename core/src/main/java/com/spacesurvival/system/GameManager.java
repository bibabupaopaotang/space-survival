package com.spacesurvival.system;

import com.spacesurvival.card.*;
import com.spacesurvival.player.CrewMember;
import com.spacesurvival.player.RoleType;
import com.spacesurvival.world.GameMap;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * 游戏管理器 - 核心游戏逻辑（完整版）
 */
public class GameManager {
    private GameState gameState;
    private CardDatabase cardDatabase;
    private Inventory inventory;
    private CraftingSystem craftingSystem;
    private TechTree techTree;
    private EndingSystem endingSystem;
    private Random random;
    
    private boolean hasCraftedThisTurn;
    private boolean hasExploredThisTurn;
    private boolean hasResearchedThisTurn;
    
    public GameManager() {
        this.gameState = new GameState();
        this.cardDatabase = new CardDatabase();
        this.inventory = new Inventory();
        this.craftingSystem = new CraftingSystem();
        this.techTree = new TechTree();
        this.endingSystem = new EndingSystem();
        this.random = new Random();
        this.hasCraftedThisTurn = false;
        this.hasExploredThisTurn = false;
        this.hasResearchedThisTurn = false;
        initGame();
    }
    
    /**
     * 初始化游戏
     */
    private void initGame() {
        // 创建初始船员（3 人小队）
        List<CrewMember> crew = new ArrayList<>();
        crew.add(new CrewMember("c1", "艾伦", RoleType.ENGINEER));
        crew.add(new CrewMember("c2", "贝拉", RoleType.SCIENTIST));
        crew.add(new CrewMember("c3", "查理", RoleType.PILOT));
        gameState.setCrew(crew);
        
        // 创建地图
        gameState.setGameMap(new GameMap());
        
        // 创建牌堆并填充卡牌
        Deck deck = new Deck();
        deck.addCards(cardDatabase.createStarterDeck());
        deck.shuffle();
        gameState.setDrawDeck(deck);
        
        // 解锁基础配方
        craftingSystem.unlockBasicRecipes();
        
        // 解锁基础科技
        techTree.unlockTech("basic_survival");
        techTree.unlockTech("basic_power");
        
        // 开始第一天
        startTurn();
    }
    
    /**
     * 开始新回合
     */
    public void startTurn() {
        // 重置所有船员的行动点
        for (CrewMember member : gameState.getCrew()) {
            member.resetActionPoints();
        }
        
        // 重置每回合标志
        hasCraftedThisTurn = false;
        hasExploredThisTurn = false;
        
        // 抽卡到公共池（8 张行动卡 + 2 张事件卡）
        gameState.startTurn();
        
        // 添加随机事件卡
        addRandomEventCards(2);
    }
    
    /**
     * 添加随机事件卡
     */
    private void addRandomEventCards(int count) {
        List<Card> availableCards = gameState.getAvailableCards();
        for (int i = 0; i < count; i++) {
            EventCard event = EventCard.generateRandomEvent(random);
            availableCards.add(event);
        }
    }
    
    /**
     * 结束回合
     */
    public void endTurn() {
        // 重置研究标志
        hasResearchedThisTurn = false;
        
        // 结算逻辑
        gameState.endTurn();
        
        // 库存消耗
        inventory.consumeResource("electricity", 15);
        if (inventory.getResource("electricity") <= 0) {
            inventory.addResource("electricity", 0);
            // 电力耗尽惩罚：所有船员压力 +10
            for (CrewMember member : gameState.getCrew()) {
                if (member.isAlive()) {
                    member.setStress(Math.min(100, member.getStress() + 10));
                }
            }
        }
        
        // 检查结局
        Ending ending = endingSystem.checkEnding(gameState, inventory, techTree);
        if (ending != null) {
            gameState.setGameOver(true);
            gameState.setGameOverReason(ending.getDescription() + " (Day " + gameState.getCurrentDay() + ")");
        }
        
        // 检查游戏结束
        if (!gameState.isGameOver()) {
            startTurn();
        }
    }
    
    /**
     * 为船员分配卡牌行动
     */
    public ActionResult assignCardToCrew(Card card, CrewMember member) {
        if (card == null || member == null) {
            return ActionResult.fail("无效的卡牌或船员");
        }
        
        if (!member.isAlive()) {
            return ActionResult.fail(member.getName() + " 已死亡，无法行动");
        }
        
        if (member.getActionPoints() < card.getCost()) {
            return ActionResult.fail("行动点不足（需要" + card.getCost() + "，剩余" + member.getActionPoints() + "）");
        }
        
        // 执行卡牌效果
        ActionResult result = member.performAction(card, gameState);
        
        if (result.isSuccess()) {
            // 根据卡牌类型处理额外逻辑
            if (card instanceof ResourceCard) {
                ResourceCard resCard = (ResourceCard) card;
                inventory.addResource(resCard.getResourceType(), resCard.getAmount());
                result = ActionResult.success("获得 " + resCard.getAmount() + " " + resCard.getResourceType());
            }
            
            // 从可用卡牌中移除
            gameState.getAvailableCards().remove(card);
            gameState.getUsedCards().add(card);
        }
        
        return result;
    }
    
    /**
     * 执行制作
     */
    public CraftingResult craft(String recipeId) {
        if (hasCraftedThisTurn) {
            return CraftingResult.fail("本回合已经制作过了");
        }
        
        CraftingResult result = craftingSystem.craft(recipeId, inventory);
        if (result.isSuccess()) {
            hasCraftedThisTurn = true;
        }
        return result;
    }
    
    /**
     * 探索指定地点
     */
    public ActionResult exploreLocation(String locationId) {
        if (hasExploredThisTurn) {
            return ActionResult.fail("本回合已经探索过了");
        }
        
        if (!gameState.getGameMap().moveTo(locationId)) {
            return ActionResult.fail("无效的地点");
        }
        
        hasExploredThisTurn = true;
        
        // 探索奖励
        int metalGained = random.nextInt(5) + 3;
        int foodGained = random.nextInt(3) + 1;
        
        inventory.addResource("metal", metalGained);
        inventory.addResource("food", foodGained);
        
        return ActionResult.success("探索成功！获得 " + metalGained + " 金属，" + foodGained + " 食物");
    }
    
    /**
     * 研究科技
     */
    public ActionResult researchTech(String techId) {
        if (hasResearchedThisTurn) {
            return ActionResult.fail("本回合已经研究过了");
        }
        
        TechNode tech = techTree.getTech(techId);
        if (tech == null) {
            return ActionResult.fail("科技不存在");
        }
        
        boolean success = techTree.unlockTech(techId);
        if (success) {
            hasResearchedThisTurn = true;
            return ActionResult.success("解锁科技：" + tech.getName());
        } else {
            return ActionResult.fail("前置科技未满足或已解锁");
        }
    }
    
    /**
     * 采集资源
     */
    public ActionResult gatherResource(CrewMember member, String resourceType) {
        if (!member.isAlive()) {
            return ActionResult.fail("船员已死亡");
        }
        
        if (member.getActionPoints() < 1) {
            return ActionResult.fail("行动点不足");
        }
        
        member.setActionPoints(member.getActionPoints() - 1);
        
        // 根据角色技能计算采集量
        int baseAmount = 3;
        int bonus = 0;
        
        switch (member.getRole()) {
            case ENGINEER:
                if (resourceType.equals("metal")) bonus = 3;
                break;
            case SCIENTIST:
                if (resourceType.equals("crystal")) bonus = 3;
                break;
            case PILOT:
                bonus = 1;  // 全资源 +1
                break;
            case FARMER:
                if (resourceType.equals("food") || resourceType.equals("water")) bonus = 2;
                break;
        }
        
        int totalAmount = baseAmount + bonus;
        inventory.addResource(resourceType, totalAmount);
        
        return ActionResult.success("采集了 " + totalAmount + " " + resourceType);
    }
    
    /**
     * 保存游戏
     */
    public boolean saveGame(String saveName) {
        return SaveSystem.saveGame(gameState, saveName);
    }
    
    /**
     * 加载游戏
     */
    public boolean loadGame(String saveName) {
        GameState loaded = SaveSystem.loadGame(saveName);
        if (loaded != null) {
            this.gameState = loaded;
            return true;
        }
        return false;
    }
    
    // Getters
    public GameState getGameState() { return gameState; }
    public List<CrewMember> getCrew() { return gameState.getCrew(); }
    public List<Card> getAvailableCards() { return gameState.getAvailableCards(); }
    public Inventory getInventory() { return inventory; }
    public CraftingSystem getCraftingSystem() { return craftingSystem; }
    public TechTree getTechTree() { return techTree; }
    public EndingSystem getEndingSystem() { return endingSystem; }
    public GameMap getGameMap() { return gameState.getGameMap(); }
    public boolean isGameOver() { return gameState.isGameOver(); }
    public String getGameOverReason() { return gameState.getGameOverReason(); }
    public int getCurrentDay() { return gameState.getCurrentDay(); }
    public boolean hasCraftedThisTurn() { return hasCraftedThisTurn; }
    public boolean hasExploredThisTurn() { return hasExploredThisTurn; }
    public boolean hasResearchedThisTurn() { return hasResearchedThisTurn; }
}

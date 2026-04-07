package com.spacesurvival.card;

import com.spacesurvival.player.CrewMember;
import com.spacesurvival.world.GameMap;

import java.util.ArrayList;
import java.util.List;

/**
 * 游戏全局状态
 */
public class GameState {
    private int currentDay;
    private List<CrewMember> crew;
    private GameMap gameMap;
    private Deck drawDeck;
    private List<Card> availableCards;  // 当前可用的公共卡牌池
    private List<Card> usedCards;       // 本回合已使用的卡牌
    private int electricity;            // 电力
    private int maxElectricity;         // 电力上限
    private boolean gameOver;
    private String gameOverReason;
    
    public GameState() {
        this.currentDay = 1;
        this.crew = new ArrayList<>();
        this.availableCards = new ArrayList<>();
        this.usedCards = new ArrayList<>();
        this.electricity = 100;
        this.maxElectricity = 100;
        this.gameOver = false;
    }
    
    /**
     * 开始新回合
     */
    public void startTurn() {
        // 从牌堆抽卡到公共池
        availableCards.clear();
        for (int i = 0; i < 10; i++) {
            Card card = drawDeck.draw();
            if (card != null) {
                availableCards.add(card);
            }
        }
        usedCards.clear();
    }
    
    /**
     * 结束回合
     */
    public void endTurn() {
        // 结算逻辑
        currentDay++;
        
        // 消耗电力
        electricity -= 15;
        if (electricity <= 0) {
            electricity = 0;
            // 电力耗尽惩罚
        }
        
        // 更新所有角色需求
        for (CrewMember member : crew) {
            member.updateNeeds();
        }
        
        // 检查游戏结束条件
        checkGameOver();
    }
    
    /**
     * 检查游戏结束
     */
    private void checkGameOver() {
        long aliveCount = crew.stream().filter(CrewMember::isAlive).count();
        if (aliveCount == 0) {
            gameOver = true;
            gameOverReason = "所有船员已死亡";
        }
    }
    
    /**
     * 使用卡牌
     */
    public ActionResult playCard(Card card, CrewMember member) {
        if (!card.canUse(this)) {
            return ActionResult.fail("无法使用这张卡");
        }
        
        ActionResult result = card.use(this);
        if (result.isSuccess()) {
            availableCards.remove(card);
            usedCards.add(card);
        }
        
        return result;
    }
    
    // Getters and Setters
    public int getCurrentDay() { return currentDay; }
    public List<CrewMember> getCrew() { return crew; }
    public void setCrew(List<CrewMember> crew) { this.crew = crew; }
    public GameMap getGameMap() { return gameMap; }
    public void setGameMap(GameMap gameMap) { this.gameMap = gameMap; }
    public Deck getDrawDeck() { return drawDeck; }
    public void setDrawDeck(Deck drawDeck) { this.drawDeck = drawDeck; }
    public List<Card> getAvailableCards() { return availableCards; }
    public List<Card> getUsedCards() { return usedCards; }
    public int getElectricity() { return electricity; }
    public void setElectricity(int electricity) { this.electricity = electricity; }
    public int getMaxElectricity() { return maxElectricity; }
    public void setMaxElectricity(int maxElectricity) { this.maxElectricity = maxElectricity; }
    public boolean isGameOver() { return gameOver; }
    public String getGameOverReason() { return gameOverReason; }
}

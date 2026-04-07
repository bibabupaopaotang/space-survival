package com.spacesurvival.system;

import com.spacesurvival.card.*;
import com.spacesurvival.player.CrewMember;
import com.spacesurvival.player.RoleType;
import com.spacesurvival.world.GameMap;

import java.util.ArrayList;
import java.util.List;

/**
 * 游戏管理器 - 核心游戏逻辑
 */
public class GameManager {
    private GameState gameState;
    private CardDatabase cardDatabase;
    
    public GameManager() {
        this.gameState = new GameState();
        this.cardDatabase = new CardDatabase();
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
        
        // 抽卡到公共池
        gameState.startTurn();
    }
    
    /**
     * 结束回合
     */
    public void endTurn() {
        gameState.endTurn();
        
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
        
        return member.performAction(card, gameState);
    }
    
    /**
     * 移动到指定地点
     */
    public boolean moveToLocation(String locationId) {
        return gameState.getGameMap().moveTo(locationId);
    }
    
    /**
     * 获取游戏状态
     */
    public GameState getGameState() {
        return gameState;
    }
    
    /**
     * 获取当前船员列表
     */
    public List<CrewMember> getCrew() {
        return gameState.getCrew();
    }
    
    /**
     * 获取当前可用卡牌
     */
    public List<Card> getAvailableCards() {
        return gameState.getAvailableCards();
    }
    
    /**
     * 检查游戏是否结束
     */
    public boolean isGameOver() {
        return gameState.isGameOver();
    }
    
    /**
     * 获取游戏结束原因
     */
    public String getGameOverReason() {
        return gameState.getGameOverReason();
    }
    
    /**
     * 获取当前天数
     */
    public int getCurrentDay() {
        return gameState.getCurrentDay();
    }
}

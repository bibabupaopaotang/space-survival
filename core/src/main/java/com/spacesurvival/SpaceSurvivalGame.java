package com.spacesurvival;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.spacesurvival.card.Card;
import com.spacesurvival.player.CrewMember;
import com.spacesurvival.system.GameManager;

import java.util.List;

/**
 * 游戏主类 - LibGDX 入口
 */
public class SpaceSurvivalGame extends ApplicationAdapter {
    private SpriteBatch batch;
    private BitmapFont font;
    private Stage stage;
    private Skin skin;
    
    private GameManager gameManager;
    
    // UI 元素
    private Label dayLabel;
    private Label electricityLabel;
    private Label statusLabel;
    private Table crewTable;
    private Table cardTable;
    private TextButton endTurnButton;
    
    @Override
    public void create() {
        batch = new SpriteBatch();
        font = new BitmapFont();
        font.getData().setScale(1.5f);
        
        // 创建舞台（UI 系统）
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);
        
        // 创建简易 Skin（实际项目应该加载皮肤文件）
        skin = createSimpleSkin();
        
        // 初始化游戏管理器
        gameManager = new GameManager();
        
        // 创建 UI
        createUI();
        
        Gdx.app.log("SpaceSurvival", "游戏初始化完成！");
    }
    
    /**
     * 创建简易皮肤
     */
    private Skin createSimpleSkin() {
        Skin skin = new Skin();
        
        // 创建简易按钮样式
        Texture buttonUp = new Texture(1, 1, com.badlogic.gdx.graphics.Pixmap.Format.RGBA8888);
        com.badlogic.gdx.graphics.Pixmap pixmap = new com.badlogic.gdx.graphics.Pixmap(1, 1, com.badlogic.gdx.graphics.Pixmap.Format.RGBA8888);
        pixmap.setColor(0.2f, 0.5f, 0.8f, 1);
        pixmap.fillRectangle(0, 0, 1, 1);
        buttonUp.draw(pixmap, 0, 0);
        pixmap.dispose();
        
        com.badlogic.gdx.graphics.g2d.TextureRegion buttonUpRegion = new com.badlogic.gdx.graphics.g2d.TextureRegion(buttonUp);
        com.badlogic.gdx.scenes.scene2d.ui.Button.ButtonStyle buttonStyle = new com.badlogic.gdx.scenes.scene2d.ui.Button.ButtonStyle();
        buttonStyle.up = buttonUpRegion;
        skin.add("default", buttonStyle);
        
        return skin;
    }
    
    /**
     * 创建 UI 界面
     */
    private void createUI() {
        // 顶部信息栏
        Table topTable = new Table();
        topTable.setFillParent(true);
        topTable.pad(10);
        
        dayLabel = new Label("Day: " + gameManager.getCurrentDay(), new Label.LabelStyle(font, com.badlogic.gdx.graphics.Color.WHITE));
        electricityLabel = new Label("电力：100/100", new Label.LabelStyle(font, com.badlogic.gdx.graphics.Color.YELLOW));
        statusLabel = new Label("游戏进行中", new Label.LabelStyle(font, com.badlogic.gdx.graphics.Color.GREEN));
        
        topTable.add(dayLabel).padRight(20);
        topTable.add(electricityLabel).padRight(20);
        topTable.add(statusLabel).expandX().right();
        
        // 船员信息栏（左侧）
        crewTable = new Table();
        crewTable.setBounds(10, 100, 300, 400);
        
        updateCrewTable();
        
        // 卡牌区域（中间）
        cardTable = new Table();
        cardTable.setBounds(320, 100, 600, 400);
        
        updateCardTable();
        
        // 结束回合按钮（右下）
        endTurnButton = new TextButton("结束回合", skin);
        endTurnButton.setBounds(1100, 50, 150, 50);
        endTurnButton.addListener(event -> {
            gameManager.endTurn();
            updateUI();
            return true;
        });
        
        // 添加到舞台
        stage.addActor(topTable);
        stage.addActor(crewTable);
        stage.addActor(cardTable);
        stage.addActor(endTurnButton);
    }
    
    /**
     * 更新船员信息面板
     */
    private void updateCrewTable() {
        crewTable.clear();
        crewTable.add("船员状态").colspan(2).padBottom(10).row();
        
        List<CrewMember> crew = gameManager.getCrew();
        for (CrewMember member : crew) {
            String status = String.format("%s (%s) HP:%d 饥饿:%d 口渴:%d 氧气:%d",
                member.getName(),
                member.getRoleName(),
                member.getHealth(),
                member.getHunger(),
                member.getThirst(),
                member.getOxygen());
            
            com.badlogic.gdx.graphics.Color color = member.isAlive() ? 
                com.badlogic.gdx.graphics.Color.WHITE : com.badlogic.gdx.graphics.Color.RED;
            
            Label label = new Label(status, new Label.LabelStyle(font, color));
            crewTable.add(label).padBottom(5).row();
        }
    }
    
    /**
     * 更新卡牌显示
     */
    private void updateCardTable() {
        cardTable.clear();
        cardTable.add("可用卡牌 (点击分配给船员)").colspan(5).padBottom(10).row();
        
        List<Card> cards = gameManager.getAvailableCards();
        int col = 0;
        for (Card card : cards) {
            TextButton cardButton = new TextButton(card.getName() + "\n" + card.getDescription(), skin);
            cardButton.pad(10);
            
            // 简化：点击卡牌随机分配给一个存活的船员
            cardButton.addListener(event -> {
                List<CrewMember> crew = gameManager.getCrew();
                for (CrewMember member : crew) {
                    if (member.isAlive()) {
                        com.spacesurvival.card.ActionResult result = gameManager.assignCardToCrew(card, member);
                        statusLabel.setText(result.getMessage());
                        statusLabel.setColor(result.isSuccess() ? com.badlogic.gdx.graphics.Color.GREEN : com.badlogic.gdx.graphics.Color.RED);
                        updateCardTable();
                        updateCrewTable();
                        break;
                    }
                }
                return true;
            });
            
            cardTable.add(cardButton).size(100, 120).pad(5);
            col++;
            if (col >= 5) {
                cardTable.row();
                col = 0;
            }
        }
    }
    
    /**
     * 更新所有 UI
     */
    private void updateUI() {
        dayLabel.setText("Day: " + gameManager.getCurrentDay());
        
        int electricity = gameManager.getGameState().getElectricity();
        int maxElectricity = gameManager.getGameState().getMaxElectricity();
        electricityLabel.setText("电力：" + electricity + "/" + maxElectricity);
        
        if (gameManager.isGameOver()) {
            statusLabel.setText("游戏结束：" + gameManager.getGameOverReason());
            statusLabel.setColor(com.badlogic.gdx.graphics.Color.RED);
        }
        
        updateCrewTable();
        updateCardTable();
    }
    
    @Override
    public void render() {
        // 清屏（深蓝色背景）
        Gdx.gl.glClearColor(0.1f, 0.1f, 0.2f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        
        // 更新和绘制 UI
        stage.act(Math.min(Gdx.graphics.getDeltaTime(), 1 / 30f));
        stage.draw();
        
        // 检查游戏结束
        if (gameManager.isGameOver()) {
            batch.begin();
            font.draw(batch, "游戏结束：" + gameManager.getGameOverReason(), 400, 360);
            font.draw(batch, "点击结束回合重新开始", 450, 320);
            batch.end();
        }
    }
    
    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }
    
    @Override
    public void dispose() {
        batch.dispose();
        font.dispose();
        stage.dispose();
        skin.dispose();
    }
}

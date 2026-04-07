package com.spacesurvival;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.spacesurvival.card.Card;
import com.spacesurvival.player.CrewMember;
import com.spacesurvival.system.CraftingResult;
import com.spacesurvival.system.GameManager;
import com.spacesurvival.system.Inventory;
import com.spacesurvival.system.Recipe;

import java.util.List;
import java.util.Map;

/**
 * 游戏主类 - 完整 UI 版
 */
public class SpaceSurvivalGame extends ApplicationAdapter {
    private SpriteBatch batch;
    private BitmapFont font;
    private BitmapFont smallFont;
    private Stage stage;
    private Skin skin;
    
    private GameManager gameManager;
    
    // UI 组件
    private Label dayLabel;
    private Label electricityLabel;
    private Label statusLabel;
    private Label techProgressLabel;
    private Label endingProgressLabel;
    private Table crewTable;
    private Table cardTable;
    private Table inventoryTable;
    private Table craftTable;
    private Table techTable;
    private TextButton endTurnButton;
    private TextButton craftButton;
    private TextButton exploreButton;
    private TextButton techButton;
    private TextButton saveButton;
    private TextButton loadButton;
    
    private boolean showCraftPanel = false;
    private boolean showTechPanel = false;
    
    @Override
    public void create() {
        batch = new SpriteBatch();
        
        // 字体
        font = new BitmapFont();
        font.getData().setScale(1.2f);
        font.setColor(Color.WHITE);
        
        smallFont = new BitmapFont();
        smallFont.getData().setScale(0.8f);
        smallFont.setColor(Color.LIGHT_GRAY);
        
        // 舞台
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);
        
        // 简易 Skin
        skin = createSimpleSkin();
        
        // 游戏管理器
        gameManager = new GameManager();
        
        // 创建 UI
        createUI();
        
        Gdx.app.log("SpaceSurvival", "游戏初始化完成！v0.2.0");
        Gdx.app.log("SpaceSurvival", "卡牌数量：" + gameManager.getAvailableCards().size());
        Gdx.app.log("SpaceSurvival", "配方数量：" + gameManager.getCraftingSystem().getAllRecipes().size());
    }
    
    /**
     * 创建简易皮肤
     */
    private Skin createSimpleSkin() {
        Skin skin = new Skin();
        
        // 按钮样式
        Texture buttonUp = new Texture(1, 1, com.badlogic.gdx.graphics.Pixmap.Format.RGBA8888);
        com.badlogic.gdx.graphics.Pixmap pixmap = new com.badlogic.gdx.graphics.Pixmap(1, 1, com.badlogic.gdx.graphics.Pixmap.Format.RGBA8888);
        pixmap.setColor(0.2f, 0.5f, 0.8f, 1);
        pixmap.fillRectangle(0, 0, 1, 1);
        buttonUp.draw(pixmap, 0, 0);
        pixmap.dispose();
        
        com.badlogic.gdx.graphics.g2d.TextureRegion buttonUpRegion = new com.badlogic.gdx.graphics.g2d.TextureRegion(buttonUp);
        Button.ButtonStyle buttonStyle = new Button.ButtonStyle();
        buttonStyle.up = buttonUpRegion;
        skin.add("default", buttonStyle);
        
        // 文本框样式
        TextField.TextFieldStyle textFieldStyle = new TextField.TextFieldStyle();
        textFieldStyle.font = smallFont;
        textFieldStyle.fontColor = Color.WHITE;
        skin.add("default", textFieldStyle);
        
        return skin;
    }
    
    /**
     * 创建 UI 界面
     */
    private void createUI() {
        float w = Gdx.graphics.getWidth();
        float h = Gdx.graphics.getHeight();
        
        // === 顶部信息栏 ===
        Table topTable = new Table();
        topTable.setFillParent(true);
        topTable.pad(10);
        
        dayLabel = new Label("Day: " + gameManager.getCurrentDay(), new Label.LabelStyle(font, Color.WHITE));
        electricityLabel = new Label("电力：100/100", new Label.LabelStyle(font, Color.YELLOW));
        techProgressLabel = new Label("科技：0/55", new Label.LabelStyle(smallFont, Color.CYAN));
        endingProgressLabel = new Label("结局：0/6", new Label.LabelStyle(smallFont, Color.ORANGE));
        statusLabel = new Label("游戏进行中", new Label.LabelStyle(font, Color.GREEN));
        
        topTable.add(dayLabel).padRight(15);
        topTable.add(electricityLabel).padRight(15);
        topTable.add(techProgressLabel).padRight(15);
        topTable.add(endingProgressLabel).padRight(15);
        topTable.add(statusLabel).expandX().right();
        
        // === 左侧船员面板 ===
        crewTable = new Table();
        crewTable.setBounds(10, h - 250, 280, 200);
        crewTable.setBackground(new com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle(font, Color.WHITE));
        updateCrewTable();
        
        // === 右侧库存面板 ===
        inventoryTable = new Table();
        inventoryTable.setBounds(w - 220, h - 250, 200, 200);
        updateInventoryTable();
        
        // === 中间卡牌区域 ===
        cardTable = new Table();
        cardTable.setBounds(300, h - 300, w - 560, 250);
        updateCardTable();
        
        // === 底部按钮 ===
        float buttonY = 20;
        float buttonHeight = 40;
        float buttonWidth = 90;
        float buttonSpacing = 100;
        float startX = w / 2 - (buttonSpacing * 5) / 2;
        
        endTurnButton = new TextButton("结束回合\n[空格]", skin);
        endTurnButton.setBounds(startX, buttonY, buttonWidth, buttonHeight);
        endTurnButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                gameManager.endTurn();
                updateUI();
            }
        });
        
        craftButton = new TextButton("制作\n[C]", skin);
        craftButton.setBounds(startX + buttonSpacing, buttonY, buttonWidth, buttonHeight);
        craftButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                toggleCraftPanel();
            }
        });
        
        techButton = new TextButton("科技\n[T]", skin);
        techButton.setBounds(startX + buttonSpacing * 2, buttonY, buttonWidth, buttonHeight);
        techButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                toggleTechPanel();
            }
        });
        
        exploreButton = new TextButton("探索\n[E]", skin);
        exploreButton.setBounds(startX + buttonSpacing * 3, buttonY, buttonWidth, buttonHeight);
        exploreButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                doExplore();
            }
        });
        
        saveButton = new TextButton("保存\n[S]", skin);
        saveButton.setBounds(startX + buttonSpacing * 4, buttonY, buttonWidth, buttonHeight);
        saveButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                boolean success = gameManager.saveGame("save1");
                statusLabel.setText(success ? "✓ 已保存" : "✗ 保存失败");
                statusLabel.setColor(success ? Color.GREEN : Color.RED);
            }
        });
        
        loadButton = new TextButton("加载\n[L]", skin);
        loadButton.setBounds(startX + buttonSpacing * 5, buttonY, buttonWidth, buttonHeight);
        loadButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                boolean success = gameManager.loadGame("save1");
                statusLabel.setText(success ? "✓ 已加载" : "✗ 加载失败");
                statusLabel.setColor(success ? Color.GREEN : Color.RED);
                if (success) updateUI();
            }
        });
        
        // === 制作面板（默认隐藏）===
        craftTable = new Table();
        craftTable.setBounds(300, 80, w - 600, 200);
        craftTable.setVisible(false);
        updateCraftTable();
        
        // === 科技面板（默认隐藏）===
        techTable = new Table();
        techTable.setBounds(300, 80, w - 600, 200);
        techTable.setVisible(false);
        updateTechTable();
        
        // 添加到舞台
        stage.addActor(topTable);
        stage.addActor(crewTable);
        stage.addActor(inventoryTable);
        stage.addActor(cardTable);
        stage.addActor(endTurnButton);
        stage.addActor(craftButton);
        stage.addActor(techButton);
        stage.addActor(exploreButton);
        stage.addActor(saveButton);
        stage.addActor(loadButton);
        stage.addActor(craftTable);
        stage.addActor(techTable);
    }
    
    /**
     * 更新船员面板
     */
    private void updateCrewTable() {
        crewTable.clear();
        crewTable.add("船员状态").colspan(2).padBottom(10).row();
        
        List<CrewMember> crew = gameManager.getCrew();
        for (CrewMember member : crew) {
            String status = String.format("%s(%s) HP:%d 饥:%d 渴:%d 氧:%d 行:%d",
                member.getName().substring(0, 1),
                member.getRoleName().substring(0, 1),
                member.getHealth(),
                member.getHunger(),
                member.getThirst(),
                member.getOxygen(),
                member.getActionPoints());
            
            Color color = member.isAlive() ? Color.WHITE : Color.RED;
            Label label = new Label(status, new Label.LabelStyle(smallFont, color));
            crewTable.add(label).padBottom(3).row();
        }
    }
    
    /**
     * 更新库存面板
     */
    private void updateInventoryTable() {
        inventoryTable.clear();
        inventoryTable.add("库存").colspan(2).padBottom(10).row();
        
        Inventory inv = gameManager.getInventory();
        Map<String, Integer> resources = inv.getAllResources();
        
        int count = 0;
        for (Map.Entry<String, Integer> entry : resources.entrySet()) {
            if (entry.getValue() > 0 && count < 8) {
                String text = entry.getKey().substring(0, 3) + ":" + entry.getValue();
                Label label = new Label(text, new Label.LabelStyle(smallFont, Color.LIGHT_GRAY));
                inventoryTable.add(label).padRight(10);
                count++;
                if (count % 2 == 0) inventoryTable.row();
            }
        }
        
        // 总容量
        String capacity = "容量：" + inv.getTotalResources() + "/" + inv.getMaxCapacity();
        Label capLabel = new Label(capacity, new Label.LabelStyle(smallFont, Color.YELLOW));
        inventoryTable.add(capLabel).colspan(2).padTop(10).row();
    }
    
    /**
     * 更新卡牌显示
     */
    private void updateCardTable() {
        cardTable.clear();
        cardTable.add("可用卡牌 (点击分配)").colspan(5).padBottom(10).row();
        
        List<Card> cards = gameManager.getAvailableCards();
        int col = 0;
        for (Card card : cards) {
            TextButton cardButton = new TextButton(card.getName(), skin);
            cardButton.pad(5);
            cardButton.setWidth(90);
            cardButton.setHeight(60);
            
            // 根据类型设置颜色
            Color btnColor = getCardColor(card.getType());
            cardButton.getLabel().setColor(btnColor);
            
            final Card finalCard = card;
            cardButton.addListener(new ChangeListener() {
                @Override
                public void changed(ChangeEvent event, Actor actor) {
                    assignCardToRandomCrew(finalCard);
                }
            });
            
            cardTable.add(cardButton).pad(3);
            col++;
            if (col >= 5) {
                cardTable.row();
                col = 0;
            }
        }
    }
    
    /**
     * 更新制作面板
     */
    private void updateCraftTable() {
        craftTable.clear();
        craftTable.add("制作配方").colspan(3).padBottom(10).row();
        
        List<Recipe> recipes = gameManager.getCraftingSystem().getAllRecipes();
        int count = 0;
        for (Recipe recipe : recipes) {
            if (count < 6) {  // 只显示前 6 个
                TextButton craftBtn = new TextButton(recipe.getName(), skin);
                craftBtn.setWidth(120);
                craftBtn.setHeight(40);
                
                final String recipeId = recipe.getId();
                craftBtn.addListener(new ChangeListener() {
                    @Override
                    public void changed(ChangeEvent event, Actor actor) {
                        CraftingResult result = gameManager.craft(recipeId);
                        statusLabel.setText(result.getMessage());
                        statusLabel.setColor(result.isSuccess() ? Color.GREEN : Color.RED);
                        updateInventoryTable();
                        if (result.isSuccess()) {
                            craftTable.setVisible(false);
                            showCraftPanel = false;
                        }
                    }
                });
                
                craftTable.add(craftBtn).pad(5);
                count++;
                if (count % 3 == 0) craftTable.row();
            }
        }
    }
    
    /**
     * 获取卡牌类型颜色
     */
    private Color getCardColor(com.spacesurvival.card.CardType type) {
        switch (type) {
            case RESOURCE: return Color.CYAN;
            case ACTION: return Color.GREEN;
            case EQUIPMENT: return Color.ORANGE;
            case EVENT: return Color.PURPLE;
            default: return Color.WHITE;
        }
    }
    
    /**
     * 分配卡牌给随机船员
     */
    private void assignCardToRandomCrew(Card card) {
        List<CrewMember> crew = gameManager.getCrew();
        for (CrewMember member : crew) {
            if (member.isAlive()) {
                com.spacesurvival.card.ActionResult result = gameManager.assignCardToCrew(card, member);
                statusLabel.setText(result.getMessage());
                statusLabel.setColor(result.isSuccess() ? Color.GREEN : Color.RED);
                updateCardTable();
                updateCrewTable();
                updateInventoryTable();
                break;
            }
        }
    }
    
    /**
     * 更新科技面板
     */
    private void updateTechTable() {
        techTable.clear();
        techTable.add("科技树 (点击研究)").colspan(4).padBottom(10).row();
        
        // 显示可研究的科技
        int count = 0;
        for (com.spacesurvival.system.TechNode tech : gameManager.getTechTree().getAvailableTechs()) {
            if (count < 8) {  // 只显示前 8 个
                TextButton techBtn = new TextButton(tech.getName() + "\n(T" + tech.getTier() + ")", skin);
                techBtn.setWidth(130);
                techBtn.setHeight(50);
                
                final String techId = tech.getId();
                techBtn.addListener(new ChangeListener() {
                    @Override
                    public void changed(ChangeEvent event, Actor actor) {
                        com.spacesurvival.card.ActionResult result = gameManager.researchTech(techId);
                        statusLabel.setText(result.getMessage());
                        statusLabel.setColor(result.isSuccess() ? Color.GREEN : Color.RED);
                        if (result.isSuccess()) {
                            techTable.setVisible(false);
                            showTechPanel = false;
                        }
                        updateTechTable();
                        updateUI();
                    }
                });
                
                techTable.add(techBtn).pad(5);
                count++;
                if (count % 4 == 0) techTable.row();
            }
        }
        
        if (count == 0) {
            techTable.add("暂无可研究科技").colspan(4).pad(20).row();
        }
    }
    
    /**
     * 切换制作面板
     */
    private void toggleCraftPanel() {
        showCraftPanel = !showCraftPanel;
        craftTable.setVisible(showCraftPanel);
        techTable.setVisible(false);
        showTechPanel = false;
        statusLabel.setText(showCraftPanel ? "制作模式" : "");
    }
    
    /**
     * 切换科技面板
     */
    private void toggleTechPanel() {
        showTechPanel = !showTechPanel;
        techTable.setVisible(showTechPanel);
        craftTable.setVisible(false);
        showCraftPanel = false;
        statusLabel.setText(showTechPanel ? "研究模式" : "");
    }
    
    /**
     * 执行探索
     */
    private void doExplore() {
        com.spacesurvival.card.ActionResult result = gameManager.exploreLocation(gameManager.getGameMap().getCurrentLocation().getId());
        statusLabel.setText(result.getMessage());
        statusLabel.setColor(result.isSuccess() ? Color.GREEN : Color.RED);
        updateInventoryTable();
    }
    
    /**
     * 更新所有 UI
     */
    private void updateUI() {
        dayLabel.setText("Day: " + gameManager.getCurrentDay());
        
        int electricity = gameManager.getInventory().getResource("electricity");
        electricityLabel.setText("电力：" + electricity + "/100");
        electricityLabel.setColor(electricity > 50 ? Color.YELLOW : Color.RED);
        
        // 更新科技进度
        int techUnlocked = gameManager.getTechTree().getUnlockedCount();
        int techTotal = gameManager.getTechTree().getTotalCount();
        techProgressLabel.setText("科技：" + techUnlocked + "/" + techTotal);
        
        // 更新结局进度
        int endingsUnlocked = gameManager.getEndingSystem().getUnlockedCount();
        int endingsTotal = gameManager.getEndingSystem().getTotalCount();
        endingProgressLabel.setText("结局：" + endingsUnlocked + "/" + endingsTotal);
        
        if (gameManager.isGameOver()) {
            statusLabel.setText("游戏结束：" + gameManager.getGameOverReason());
            statusLabel.setColor(Color.RED);
        }
        
        updateCrewTable();
        updateCardTable();
        updateInventoryTable();
        updateCraftTable();
        updateTechTable();
    }
    
    @Override
    public void render() {
        // 清屏（深蓝色背景）
        Gdx.gl.glClearColor(0.05f, 0.05f, 0.15f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        
        // 更新和绘制 UI
        stage.act(Math.min(Gdx.graphics.getDeltaTime(), 1 / 30f));
        stage.draw();
        
        // 游戏结束覆盖层
        if (gameManager.isGameOver()) {
            batch.begin();
            font.setColor(Color.RED);
            font.draw(batch, "游戏结束：" + gameManager.getGameOverReason(), 
                Gdx.graphics.getWidth() / 2 - 200, Gdx.graphics.getHeight() / 2);
            font.setColor(Color.WHITE);
            font.draw(batch, "点击\"加载\"继续游戏", 
                Gdx.graphics.getWidth() / 2 - 150, Gdx.graphics.getHeight() / 2 - 40);
            batch.end();
        }
        
        // 键盘输入处理
        handleKeyboardInput();
    }
    
    /**
     * 键盘输入处理
     */
    private void handleKeyboardInput() {
        if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.SPACE)) {
            gameManager.endTurn();
            updateUI();
        }
        if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.S)) {
            gameManager.saveGame("save1");
        }
        if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.L)) {
            gameManager.loadGame("save1");
            updateUI();
        }
        if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.C)) {
            toggleCraftPanel();
        }
        if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.T)) {
            toggleTechPanel();
        }
        if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.E)) {
            doExplore();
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
        smallFont.dispose();
        stage.dispose();
        skin.dispose();
    }
}

package com.spacesurvival.system;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonWriter;
import com.spacesurvival.card.GameState;
import com.spacesurvival.player.CrewMember;

import java.util.HashMap;
import java.util.Map;

/**
 * 存档管理系统
 */
public class SaveSystem {
    private static final String SAVE_FOLDER = "saves/";
    private static final String SAVE_EXTENSION = ".json";
    
    /**
     * 保存游戏
     */
    public static boolean saveGame(GameState state, String saveName) {
        try {
            Json json = new Json();
            json.setOutputType(JsonWriter.OutputType.json);
            
            Map<String, Object> saveData = new HashMap<>();
            
            // 游戏基本信息
            saveData.put("version", "0.2.0");
            saveData.put("day", state.getCurrentDay());
            saveData.put("electricity", state.getElectricity());
            saveData.put("maxElectricity", state.getMaxElectricity());
            saveData.put("gameOver", state.isGameOver());
            
            // 船员数据
            saveData.put("crew", serializeCrew(state.getCrew()));
            
            // 库存数据
            if (state.getGameMap() != null) {
                // 这里可以添加库存序列化
            }
            
            String jsonString = json.toJson(saveData);
            
            // 写入文件
            FileHandle file = getSaveFile(saveName);
            file.writeString(jsonString, false);
            
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * 加载游戏
     */
    public static GameState loadGame(String saveName) {
        try {
            FileHandle file = getSaveFile(saveName);
            if (!file.exists()) {
                return null;
            }
            
            String jsonString = file.readString();
            Json json = new Json();
            Map<String, Object> saveData = json.fromJson(Map.class, jsonString);
            
            // 创建新的 GameState
            GameState state = new GameState();
            
            // 恢复数据
            state.setElectricity((int) saveData.get("electricity"));
            state.setMaxElectricity((int) saveData.get("maxElectricity"));
            
            // 恢复船员
            // 这里需要反序列化船员数据
            
            return state;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * 序列化船员数据
     */
    private static Map<String, Object> serializeCrew(java.util.List<CrewMember> crew) {
        Map<String, Object> data = new HashMap<>();
        for (int i = 0; i < crew.size(); i++) {
            CrewMember member = crew.get(i);
            Map<String, Object> memberData = new HashMap<>();
            memberData.put("id", member.getId());
            memberData.put("name", member.getName());
            memberData.put("role", member.getRole().name());
            memberData.put("health", member.getHealth());
            memberData.put("hunger", member.getHunger());
            memberData.put("thirst", member.getThirst());
            memberData.put("oxygen", member.getOxygen());
            memberData.put("stress", member.getStress());
            memberData.put("alive", member.isAlive());
            data.put("member_" + i, memberData);
        }
        return data;
    }
    
    /**
     * 获取存档文件
     */
    private static FileHandle getSaveFile(String saveName) {
        // 确保目录存在
        FileHandle folder = new FileHandle(SAVE_FOLDER);
        if (!folder.exists()) {
            folder.mkdirs();
        }
        return new FileHandle(SAVE_FOLDER + saveName + SAVE_EXTENSION);
    }
    
    /**
     * 删除存档
     */
    public static boolean deleteSave(String saveName) {
        try {
            FileHandle file = getSaveFile(saveName);
            if (file.exists()) {
                return file.delete();
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * 检查是否有存档
     */
    public static boolean hasSave(String saveName) {
        return getSaveFile(saveName).exists();
    }
    
    /**
     * 获取所有存档名
     */
    public static String[] getAllSaves() {
        FileHandle folder = new FileHandle(SAVE_FOLDER);
        if (!folder.exists()) {
            return new String[0];
        }
        
        FileHandle[] files = folder.list(file -> file.name().endsWith(SAVE_EXTENSION));
        String[] names = new String[files.length];
        for (int i = 0; i < files.length; i++) {
            names[i] = files[i].nameWithoutExtension();
        }
        return names;
    }
}

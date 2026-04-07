package com.spacesurvival;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.spacesurvival.SpaceSurvivalGame;

/**
 * 桌面端启动器
 */
public class DesktopLauncher {
    public static void main(String[] argv) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setForegroundFPS(60);
        config.setTitle("Space Survival - 太空生存");
        config.setWindowedMode(1280, 720);
        config.setWindowIcon("assets/img/icon.png");
        
        new Lwjgl3Application(new SpaceSurvivalGame(), config);
    }
}

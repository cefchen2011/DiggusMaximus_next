package net.kyrptonaught.diggusmaximus.client;

import me.shedaniel.autoconfig.AutoConfigClient;
import net.kyrptonaught.diggusmaximus.config.ModConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

public class ConfigClientHelper {
    public static Screen getConfigScreen(Screen parent) {
        return AutoConfigClient.getConfigScreen(ModConfig.class, parent).get();
    }

    public static void showConfigScreen(Minecraft mc) {
        // Minecraft 26.2 移除了 mc.screen 字段；该方法未被调用，parent 传 null
        var screen = getConfigScreen(null);
        mc.setScreenAndShow(screen);
    }
}

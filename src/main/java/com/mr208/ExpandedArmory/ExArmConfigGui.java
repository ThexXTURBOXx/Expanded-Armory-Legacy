package com.mr208.ExpandedArmory;

import cpw.mods.fml.client.IModGuiFactory;
import cpw.mods.fml.client.config.GuiConfig;
import java.util.Set;
import java.util.stream.Collectors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.common.config.ConfigElement;
import net.minecraftforge.common.config.Configuration;

public class ExArmConfigGui extends GuiConfig {

    @SuppressWarnings("deprecation") // Do not use synced settings!
    public ExArmConfigGui(GuiScreen parentScreen) {
        this(ExpandedArmory.instance.modConfig.config, parentScreen);
    }

    public ExArmConfigGui(Configuration config, GuiScreen parentScreen) {
        super(parentScreen,
                config.getCategoryNames().stream().sorted()
                        .map(c -> new ConfigElement<>(config.getCategory(c)))
                        .collect(Collectors.toList()),
                ExArmRef.MOD_ID, false, false,
                ExArmRef.MOD_NAME + " configuration");
    }

    public static class GuiFactory implements IModGuiFactory {

        @Override
        public void initialize(Minecraft minecraft) {
        }

        @Override
        public Class<? extends GuiScreen> mainConfigGuiClass() {
            return ExArmConfigGui.class;
        }

        @Override
        public Set<RuntimeOptionCategoryElement> runtimeGuiCategories() {
            return null;
        }

        @Override
        public RuntimeOptionGuiHandler getHandlerFor(RuntimeOptionCategoryElement runtimeOptionCategoryElement) {
            return null;
        }

    }

}

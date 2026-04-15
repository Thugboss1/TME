// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.cfg.gui;

import com.zeitheron.hammercore.cfg.HammerCoreConfigs;
import net.minecraft.client.gui.GuiScreen;
import java.util.Set;
import com.zeitheron.hammercore.HammerCore;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.client.IModGuiFactory;

public class GuiConfigFactory implements IModGuiFactory
{
    public void initialize(final Minecraft minecraftInstance) {
        HammerCore.LOG.info("Created Hammer Core Gui Config Factory!");
    }
    
    public Set<IModGuiFactory.RuntimeOptionCategoryElement> runtimeGuiCategories() {
        return null;
    }
    
    public boolean hasConfigGui() {
        return true;
    }
    
    public GuiScreen createConfigGui(final GuiScreen parentScreen) {
        return (GuiScreen)new HCConfigGui(parentScreen, HammerCoreConfigs.cfg, "hammercore");
    }
}

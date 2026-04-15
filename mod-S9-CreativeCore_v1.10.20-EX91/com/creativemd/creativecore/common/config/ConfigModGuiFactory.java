// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.config;

import java.util.Collections;
import java.util.Set;
import com.creativemd.creativecore.common.gui.container.SubGui;
import com.creativemd.creativecore.common.gui.mc.GuiScreenSub;
import com.creativemd.creativecore.common.config.gui.SubGuiConfig;
import com.creativemd.creativecore.CreativeCore;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.relauncher.Side;
import com.creativemd.creativecore.common.config.holder.CreativeConfigRegistry;
import com.creativemd.creativecore.common.config.holder.ICreativeConfigHolder;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.client.IModGuiFactory;

public abstract class ConfigModGuiFactory implements IModGuiFactory
{
    public abstract String modid();
    
    public void initialize(final Minecraft minecraftInstance) {
    }
    
    public ICreativeConfigHolder getHolder() {
        final ICreativeConfigHolder holder = (ICreativeConfigHolder)CreativeConfigRegistry.ROOT.get(this.modid());
        if (holder != null && !holder.isEmpty(Side.CLIENT)) {
            return holder;
        }
        return null;
    }
    
    public boolean hasConfigGui() {
        return this.getHolder() != null;
    }
    
    public GuiScreen createConfigGui(final GuiScreen parentScreen) {
        final ICreativeConfigHolder holder = this.getHolder();
        if (holder != null) {
            CreativeCore.configHandler.load(this.modid(), Side.CLIENT);
            if (Minecraft.func_71410_x().field_71439_g == null) {
                CreativeCore.configHandler.loadClientFields();
            }
            return new GuiScreenSub(parentScreen, new SubGuiConfig(holder, Side.CLIENT));
        }
        return null;
    }
    
    public Set<IModGuiFactory.RuntimeOptionCategoryElement> runtimeGuiCategories() {
        return Collections.EMPTY_SET;
    }
}

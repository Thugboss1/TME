// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.config;

import javax.annotation.Nullable;
import java.util.Set;
import com.brandon3055.brandonscore.registry.ModConfigParser;
import com.brandon3055.brandonscore.utils.DataUtils;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.client.IModGuiFactory;

public abstract class AbstractModGuiFactory implements IModGuiFactory
{
    public abstract String getModID();
    
    public void initialize(final Minecraft minecraftInstance) {
    }
    
    public boolean hasConfigGui() {
        return true;
    }
    
    public GuiScreen createConfigGui(final GuiScreen parentScreen) {
        final ModContainer container = DataUtils.firstMatch(Loader.instance().getActiveModList(), mod -> mod.getModId().equals(this.getModID()));
        if (container != null && ModConfigParser.hasConfig(this.getModID())) {
            return (GuiScreen)new BCModConfigGui(parentScreen, container);
        }
        return null;
    }
    
    @Nullable
    public Set<IModGuiFactory.RuntimeOptionCategoryElement> runtimeGuiCategories() {
        return null;
    }
}

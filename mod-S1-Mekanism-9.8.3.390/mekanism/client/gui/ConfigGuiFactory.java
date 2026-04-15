// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import net.minecraft.client.gui.GuiScreen;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.client.IModGuiFactory;

@SideOnly(Side.CLIENT)
public class ConfigGuiFactory implements IModGuiFactory
{
    public void initialize(final Minecraft instance) {
    }
    
    public Set<IModGuiFactory.RuntimeOptionCategoryElement> runtimeGuiCategories() {
        return null;
    }
    
    public boolean hasConfigGui() {
        return true;
    }
    
    public GuiScreen createConfigGui(final GuiScreen parentScreen) {
        return (GuiScreen)new GuiMekanismConfig(parentScreen);
    }
}

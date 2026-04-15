// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui;

import java.util.Set;
import net.ilexiconn.llibrary.client.gui.config.LLibraryConfigGUI;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.client.IModGuiFactory;

@SideOnly(Side.CLIENT)
public class LLibraryGUIFactory implements IModGuiFactory
{
    public void initialize(final Minecraft mc) {
    }
    
    public boolean hasConfigGui() {
        return true;
    }
    
    public GuiScreen createConfigGui(final GuiScreen parentScreen) {
        return new LLibraryConfigGUI(parentScreen);
    }
    
    public Set<IModGuiFactory.RuntimeOptionCategoryElement> runtimeGuiCategories() {
        return null;
    }
}

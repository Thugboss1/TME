// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos.client;

import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.IModGuiFactory;

public class GuiFactoryCos implements IModGuiFactory
{
    public GuiScreen createConfigGui(final GuiScreen arg0) {
        return (GuiScreen)new GuiConfigCos(arg0);
    }
    
    public boolean hasConfigGui() {
        return true;
    }
    
    public void initialize(final Minecraft arg0) {
    }
    
    public Set<IModGuiFactory.RuntimeOptionCategoryElement> runtimeGuiCategories() {
        return null;
    }
}

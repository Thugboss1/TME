// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.client.gui;

import net.minecraft.client.gui.GuiScreen;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.client.IModGuiFactory;

public class GuiPackagedAutoConfigFactory implements IModGuiFactory
{
    public void initialize(final Minecraft minecraft) {
    }
    
    public Set<IModGuiFactory.RuntimeOptionCategoryElement> runtimeGuiCategories() {
        return null;
    }
    
    public boolean hasConfigGui() {
        return true;
    }
    
    public GuiScreen createConfigGui(final GuiScreen parent) {
        return (GuiScreen)new GuiPackagedAutoConfig(parent);
    }
}

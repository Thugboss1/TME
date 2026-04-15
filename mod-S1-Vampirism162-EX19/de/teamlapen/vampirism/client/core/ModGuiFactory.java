// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.core;

import java.util.Set;
import net.minecraft.client.Minecraft;
import de.teamlapen.vampirism.client.gui.ModConfigGui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.client.IModGuiFactory;

@SideOnly(Side.CLIENT)
public class ModGuiFactory implements IModGuiFactory
{
    public GuiScreen createConfigGui(final GuiScreen parentScreen) {
        return (GuiScreen)new ModConfigGui(parentScreen);
    }
    
    public boolean hasConfigGui() {
        return true;
    }
    
    public void initialize(final Minecraft minecraftInstance) {
    }
    
    public Set<IModGuiFactory.RuntimeOptionCategoryElement> runtimeGuiCategories() {
        return null;
    }
}

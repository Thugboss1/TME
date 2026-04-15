// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.hud;

import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.config.IConfigElement;
import net.minecraftforge.fml.client.config.GuiConfig;
import net.minecraftforge.fml.client.config.GuiConfigEntries;

public class ConfigEntryEditHUD extends GuiConfigEntries.CategoryEntry
{
    public ConfigEntryEditHUD(final GuiConfig owningScreen, final GuiConfigEntries owningEntryList, final IConfigElement element) {
        super(owningScreen, owningEntryList, element);
        this.childScreen = new GuiEditHUD((GuiScreen)owningScreen);
    }
    
    public boolean isDefault() {
        return true;
    }
    
    public void setToDefault() {
        ElementRegistry.resetPos();
    }
    
    public boolean isChanged() {
        return ((GuiEditHUD)this.childScreen).changes;
    }
    
    public void undoChanges() {
    }
    
    public boolean saveConfigElement() {
        return false;
    }
}

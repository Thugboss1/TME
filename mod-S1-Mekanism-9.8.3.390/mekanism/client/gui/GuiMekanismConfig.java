// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import net.minecraftforge.common.config.ConfigElement;
import mekanism.common.Mekanism;
import net.minecraftforge.fml.client.config.GuiConfigEntries;
import net.minecraftforge.fml.client.config.DummyConfigElement;
import mekanism.common.util.LangUtils;
import java.util.ArrayList;
import net.minecraftforge.fml.client.config.IConfigElement;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.client.config.GuiConfig;

@SideOnly(Side.CLIENT)
public class GuiMekanismConfig extends GuiConfig
{
    public GuiMekanismConfig(final GuiScreen parent) {
        super(parent, (List)getConfigElements(), "mekanism", false, false, "Mekanism");
    }
    
    private static List<IConfigElement> getConfigElements() {
        final List<IConfigElement> list = new ArrayList<IConfigElement>();
        list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement(LangUtils.localize("mekanism.configgui.ctgy.general"), "mekanism.configgui.ctgy.general", (Class)GeneralEntry.class));
        list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement(LangUtils.localize("mekanism.configgui.ctgy.machines"), "mekanism.configgui.ctgy.machines", (Class)MachinesEntry.class));
        list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement(LangUtils.localize("mekanism.configgui.ctgy.tier"), "mekanism.configgui.ctgy.tier", (Class)TierEntry.class));
        list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement(LangUtils.localize("mekanism.configgui.ctgy.usage"), "mekanism.configgui.ctgy.usage", (Class)UsageEntry.class));
        list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement(LangUtils.localize("mekanism.configgui.ctgy.storage"), "mekanism.configgui.ctgy.storage", (Class)StorageEntry.class));
        list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement(LangUtils.localize("mekanism.configgui.ctgy.client"), "mekanism.configgui.ctgy.client", (Class)ClientEntry.class));
        return list;
    }
    
    public static class GeneralEntry extends GuiConfigEntries.CategoryEntry
    {
        public GeneralEntry(final GuiConfig owningScreen, final GuiConfigEntries owningEntryList, final IConfigElement prop) {
            super(owningScreen, owningEntryList, prop);
        }
        
        protected GuiScreen buildChildScreen() {
            return (GuiScreen)new GuiConfig((GuiScreen)this.owningScreen, new ConfigElement(Mekanism.configuration.getCategory("general")).getChildElements(), this.owningScreen.modID, "general", false, false, GuiConfig.getAbridgedConfigPath(Mekanism.configuration.toString()));
        }
    }
    
    public static class MachinesEntry extends GuiConfigEntries.CategoryEntry
    {
        public MachinesEntry(final GuiConfig owningScreen, final GuiConfigEntries owningEntryList, final IConfigElement prop) {
            super(owningScreen, owningEntryList, prop);
        }
        
        protected GuiScreen buildChildScreen() {
            return (GuiScreen)new GuiConfig((GuiScreen)this.owningScreen, new ConfigElement(Mekanism.configuration.getCategory("machines")).getChildElements(), this.owningScreen.modID, "general", false, false, GuiConfig.getAbridgedConfigPath(Mekanism.configuration.toString()));
        }
    }
    
    public static class TierEntry extends GuiConfigEntries.CategoryEntry
    {
        public TierEntry(final GuiConfig owningScreen, final GuiConfigEntries owningEntryList, final IConfigElement prop) {
            super(owningScreen, owningEntryList, prop);
        }
        
        protected GuiScreen buildChildScreen() {
            return (GuiScreen)new GuiConfig((GuiScreen)this.owningScreen, new ConfigElement(Mekanism.configuration.getCategory("tier")).getChildElements(), this.owningScreen.modID, "general", false, false, GuiConfig.getAbridgedConfigPath(Mekanism.configuration.toString()));
        }
    }
    
    public static class UsageEntry extends GuiConfigEntries.CategoryEntry
    {
        public UsageEntry(final GuiConfig owningScreen, final GuiConfigEntries owningEntryList, final IConfigElement prop) {
            super(owningScreen, owningEntryList, prop);
        }
        
        protected GuiScreen buildChildScreen() {
            return (GuiScreen)new GuiConfig((GuiScreen)this.owningScreen, new ConfigElement(Mekanism.configuration.getCategory("usage")).getChildElements(), this.owningScreen.modID, "general", false, false, GuiConfig.getAbridgedConfigPath(Mekanism.configuration.toString()));
        }
    }
    
    public static class StorageEntry extends GuiConfigEntries.CategoryEntry
    {
        public StorageEntry(final GuiConfig owningScreen, final GuiConfigEntries owningEntryList, final IConfigElement prop) {
            super(owningScreen, owningEntryList, prop);
        }
        
        protected GuiScreen buildChildScreen() {
            return (GuiScreen)new GuiConfig((GuiScreen)this.owningScreen, new ConfigElement(Mekanism.configuration.getCategory("storage")).getChildElements(), this.owningScreen.modID, "general", false, false, GuiConfig.getAbridgedConfigPath(Mekanism.configuration.toString()));
        }
    }
    
    public static class ClientEntry extends GuiConfigEntries.CategoryEntry
    {
        public ClientEntry(final GuiConfig owningScreen, final GuiConfigEntries owningEntryList, final IConfigElement prop) {
            super(owningScreen, owningEntryList, prop);
        }
        
        protected GuiScreen buildChildScreen() {
            return (GuiScreen)new GuiConfig((GuiScreen)this.owningScreen, new ConfigElement(Mekanism.configuration.getCategory("client")).getChildElements(), this.owningScreen.modID, "client", false, false, GuiConfig.getAbridgedConfigPath(Mekanism.configuration.toString()));
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.gui;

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
public class GuiGeneratorsConfig extends GuiConfig
{
    public GuiGeneratorsConfig(final GuiScreen parent) {
        super(parent, (List)getConfigElements(), "mekanismgenerators", false, false, "MekanismGenerators");
    }
    
    private static List<IConfigElement> getConfigElements() {
        final List<IConfigElement> list = new ArrayList<IConfigElement>();
        list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement(LangUtils.localize("mekanism.configgui.ctgy.generators.general"), "mekanism.configgui.ctgy.generators.general", (Class)GeneralEntry.class));
        list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement(LangUtils.localize("mekanism.configgui.ctgy.generators.generators"), "mekanism.configgui.ctgy.generators.generators", (Class)GeneratorsEntry.class));
        list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement(LangUtils.localize("mekanism.configgui.ctgy.generators.generation"), "mekanism.configgui.ctgy.generators.generation", (Class)GenerationEntry.class));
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
    
    public static class GeneratorsEntry extends GuiConfigEntries.CategoryEntry
    {
        public GeneratorsEntry(final GuiConfig owningScreen, final GuiConfigEntries owningEntryList, final IConfigElement prop) {
            super(owningScreen, owningEntryList, prop);
        }
        
        protected GuiScreen buildChildScreen() {
            return (GuiScreen)new GuiConfig((GuiScreen)this.owningScreen, new ConfigElement(Mekanism.configuration.getCategory("generators")).getChildElements(), this.owningScreen.modID, "general", false, false, GuiConfig.getAbridgedConfigPath(Mekanism.configuration.toString()));
        }
    }
    
    public static class GenerationEntry extends GuiConfigEntries.CategoryEntry
    {
        public GenerationEntry(final GuiConfig owningScreen, final GuiConfigEntries owningEntryList, final IConfigElement prop) {
            super(owningScreen, owningEntryList, prop);
        }
        
        protected GuiScreen buildChildScreen() {
            return (GuiScreen)new GuiConfig((GuiScreen)this.owningScreen, new ConfigElement(Mekanism.configuration.getCategory("generation")).getChildElements(), this.owningScreen.modID, "general", false, false, GuiConfig.getAbridgedConfigPath(Mekanism.configuration.toString()));
        }
    }
}

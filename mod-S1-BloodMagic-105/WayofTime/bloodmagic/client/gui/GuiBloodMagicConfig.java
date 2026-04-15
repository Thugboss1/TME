// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.gui;

import java.util.Set;
import net.minecraftforge.fml.client.IModGuiFactory;
import WayofTime.bloodmagic.client.hud.ConfigEntryEditHUD;
import java.util.Collections;
import net.minecraftforge.fml.client.config.DummyConfigElement;
import net.minecraft.client.Minecraft;
import WayofTime.bloodmagic.BloodMagic;
import java.util.Collection;
import net.minecraftforge.common.config.ConfigElement;
import WayofTime.bloodmagic.ConfigHandler;
import com.google.common.collect.Lists;
import net.minecraftforge.fml.client.config.IConfigElement;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.config.GuiConfig;

public class GuiBloodMagicConfig extends GuiConfig
{
    public GuiBloodMagicConfig(final GuiScreen parentScreen) {
        super(parentScreen, (List)getElements(), "bloodmagic", false, false, "Blood Magic: Alchemical Wizardry");
    }
    
    public static List<IConfigElement> getElements() {
        final List<IConfigElement> elements = Lists.newArrayList();
        elements.addAll(ConfigElement.from((Class)ConfigHandler.class).getChildElements());
        elements.add((IConfigElement)new ConfigElement(BloodMagic.RITUAL_MANAGER.getConfig().getCategory("rituals")));
        if (Minecraft.func_71410_x().field_71441_e != null) {
            elements.add((IConfigElement)new DummyElementEditHUD("Blood Magic: Alchemical Wizardry", "config.bloodmagic.edit_hud"));
        }
        return elements;
    }
    
    public static class DummyElementEditHUD extends DummyConfigElement.DummyCategoryElement
    {
        public DummyElementEditHUD(final String name, final String langKey) {
            super(name, langKey, (List)Collections.emptyList(), (Class)ConfigEntryEditHUD.class);
        }
    }
    
    public static class Factory implements IModGuiFactory
    {
        public void initialize(final Minecraft minecraftInstance) {
        }
        
        public boolean hasConfigGui() {
            return true;
        }
        
        public GuiScreen createConfigGui(final GuiScreen parentScreen) {
            return (GuiScreen)new GuiBloodMagicConfig(parentScreen);
        }
        
        public Set<IModGuiFactory.RuntimeOptionCategoryElement> runtimeGuiCategories() {
            return null;
        }
    }
}

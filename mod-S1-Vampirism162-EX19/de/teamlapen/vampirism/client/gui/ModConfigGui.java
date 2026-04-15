// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.gui;

import java.util.Iterator;
import de.teamlapen.lib.lib.config.BalanceValues;
import de.teamlapen.vampirism.config.Balance;
import net.minecraftforge.fml.client.config.GuiConfigEntries;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.config.DummyConfigElement;
import java.util.Collection;
import net.minecraftforge.common.config.ConfigElement;
import de.teamlapen.vampirism.config.Configs;
import java.util.ArrayList;
import net.minecraftforge.fml.client.config.IConfigElement;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.client.config.GuiConfig;

@SideOnly(Side.CLIENT)
public class ModConfigGui extends GuiConfig
{
    private static List<IConfigElement> getConfigElements() {
        final List<IConfigElement> list = new ArrayList<IConfigElement>();
        list.addAll(new ConfigElement(Configs.getMainConfig().getCategory("general")).getChildElements());
        list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement("worldgen", "category.vampirism.worldgen", new ConfigElement(Configs.getMainConfig().getCategory("world_gen")).getChildElements()));
        list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement("village", "category.vampirism.village", new ConfigElement(Configs.getMainConfig().getCategory("village_settings")).getChildElements()));
        list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement("gui", "category.vampirism.gui", new ConfigElement(Configs.getMainConfig().getCategory("gui")).getChildElements()));
        list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement("balance", "category.vampirism.balance", (Class)BalanceEntry.class));
        list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement("disable", "category.vampirism.disable", new ConfigElement(Configs.getMainConfig().getCategory("disabled")).getChildElements()));
        return list;
    }
    
    public ModConfigGui(final GuiScreen parentScreen) {
        super(parentScreen, (List)getConfigElements(), "vampirism", true, true, "Vampirism", "Main Configuration");
    }
    
    public static class BalanceEntry extends GuiConfigEntries.CategoryEntry
    {
        private static List<IConfigElement> getConfigElements() {
            final List<IConfigElement> list = new ArrayList<IConfigElement>();
            final Collection<BalanceValues> categories = Balance.getCategories().values();
            for (final BalanceValues values : categories) {
                list.add((IConfigElement)createDummyElement(values));
            }
            return list;
        }
        
        private static DummyConfigElement.DummyCategoryElement createDummyElement(final BalanceValues balance) {
            return new DummyConfigElement.DummyCategoryElement("balance_" + balance.getName(), "category.vampirism.balance_" + balance.getName(), new ConfigElement(balance.getConfigCategory()).getChildElements());
        }
        
        public BalanceEntry(final GuiConfig owningScreen, final GuiConfigEntries owningEntryList, final IConfigElement prop) {
            super(owningScreen, owningEntryList, prop);
        }
        
        protected GuiScreen buildChildScreen() {
            return (GuiScreen)new GuiConfig((GuiScreen)this.owningScreen, (List)getConfigElements(), this.owningScreen.modID, "balance", true, true, this.owningScreen.title, ((this.owningScreen.titleLine2 == null) ? "" : this.owningScreen.titleLine2) + " > " + this.name);
        }
    }
}

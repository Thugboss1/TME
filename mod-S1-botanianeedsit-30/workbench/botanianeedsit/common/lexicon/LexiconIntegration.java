// 
// Decompiled by Procyon v0.6.0
// 

package workbench.botanianeedsit.common.lexicon;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import workbench.botanianeedsit.ModObjects;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.api.lexicon.LexiconPage;
import vazkii.botania.api.BotaniaAPI;
import workbench.botanianeedsit.Config;
import vazkii.botania.api.lexicon.LexiconEntry;

public class LexiconIntegration
{
    public static LexiconEntry capacitorEntry;
    public static LexiconEntry manaChargerEntry;
    
    public static void init() {
        if (Config.allowCapacitors) {
            LexiconIntegration.capacitorEntry = new LexiconEntry("lexicon.manacapacitorsEntry.name", BotaniaAPI.categoryMana);
            LexiconIntegration.capacitorEntry.setLexiconPages(new LexiconPage[] { BotaniaAPI.internalHandler.textPage("lexicon.manacapacitorsEntry.page0"), BotaniaAPI.internalHandler.craftingRecipePage("lexicon.manacapacitorsEntry.page1", new ResourceLocation("botanianeedsit", "mana_capacitor_manasteel")), BotaniaAPI.internalHandler.craftingRecipePage("lexicon.manacapacitorsEntry.page2", new ResourceLocation("botanianeedsit", "mana_capacitor_elementium")), BotaniaAPI.internalHandler.craftingRecipePage("lexicon.manacapacitorsEntry.page3", new ResourceLocation("botanianeedsit", "mana_capacitor_terrasteel")) }).setIcon(new ItemStack((Item)ModObjects.MANA_CAPACITOR_MANASTEEL));
            BotaniaAPI.addEntry(LexiconIntegration.capacitorEntry, BotaniaAPI.categoryMana);
        }
        LexiconIntegration.manaChargerEntry = new LexiconEntry("lexicon.manaChargerEntry.name", BotaniaAPI.categoryMana);
        LexiconIntegration.manaChargerEntry.setLexiconPages(new LexiconPage[] { BotaniaAPI.internalHandler.textPage("lexicon.manaChargerEntry.page0"), BotaniaAPI.internalHandler.craftingRecipePage("lexicon.manaChargerEntry.page1", new ResourceLocation("botanianeedsit", "mana_charger")) }).setIcon(new ItemStack(ModObjects.MANA_CHARGER_BLOCK));
        BotaniaAPI.addEntry(LexiconIntegration.manaChargerEntry, BotaniaAPI.categoryMana);
    }
}

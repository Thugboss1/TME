// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.guideapi.book;

import java.util.Iterator;
import WayofTime.bloodmagic.core.registry.AltarRecipeRegistry;
import net.minecraft.item.crafting.IRecipe;
import java.util.List;
import amerifrance.guideapi.page.PageText;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import WayofTime.bloodmagic.compat.guideapi.entry.EntryText;
import WayofTime.bloodmagic.compat.guideapi.page.PageAltarRecipe;
import WayofTime.bloodmagic.ritual.EnumRuneType;
import java.util.Collection;
import amerifrance.guideapi.api.util.PageHelper;
import WayofTime.bloodmagic.util.helper.TextHelper;
import WayofTime.bloodmagic.compat.guideapi.BookUtils;
import WayofTime.bloodmagic.util.helper.RecipeHelper;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import amerifrance.guideapi.api.IPage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import net.minecraft.util.ResourceLocation;
import java.util.Map;

public class CategoryRitual
{
    static String keyBase;
    
    public static Map<ResourceLocation, EntryAbstract> buildCategory() {
        final Map<ResourceLocation, EntryAbstract> entries = new LinkedHashMap<ResourceLocation, EntryAbstract>();
        addRitualPagesToEntries("intro", entries);
        addRitualPagesToEntries("basics", entries);
        final List<IPage> ritualStonePages = new ArrayList<IPage>();
        final IRecipe ritualStoneRecipe = RecipeHelper.getRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.RITUAL_STONE));
        if (ritualStoneRecipe != null) {
            ritualStonePages.add((IPage)BookUtils.getPageForRecipe(ritualStoneRecipe));
        }
        ritualStonePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(CategoryRitual.keyBase + "ritualStone.info.1", new Object[0]), 370));
        for (int i = 1; i < 5; ++i) {
            final EnumRuneType type = EnumRuneType.values()[i];
            final AltarRecipeRegistry.AltarRecipe scribeRecipe = RecipeHelper.getAltarRecipeForOutput(type.getStack());
            if (scribeRecipe != null) {
                ritualStonePages.add((IPage)new PageAltarRecipe(scribeRecipe));
            }
        }
        ritualStonePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(CategoryRitual.keyBase + "ritualStone.info.2", new Object[0]), 370));
        entries.put(new ResourceLocation(CategoryRitual.keyBase + "ritualStone"), (EntryAbstract)new EntryText(ritualStonePages, TextHelper.localize(CategoryRitual.keyBase + "ritualStone", new Object[0]), true));
        final List<IPage> masterRitualStonePages = new ArrayList<IPage>();
        final IRecipe masterRitualStoneRecipe = RecipeHelper.getRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.RITUAL_CONTROLLER, 1, 0));
        if (masterRitualStoneRecipe != null) {
            masterRitualStonePages.add((IPage)BookUtils.getPageForRecipe(masterRitualStoneRecipe));
        }
        masterRitualStonePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(CategoryRitual.keyBase + "masterRitualStone.info", new Object[0]), 370));
        entries.put(new ResourceLocation(CategoryRitual.keyBase + "masterRitualStone"), (EntryAbstract)new EntryText(masterRitualStonePages, TextHelper.localize(CategoryRitual.keyBase + "masterRitualStone", new Object[0]), true));
        final List<IPage> activationCrystalPages = new ArrayList<IPage>();
        activationCrystalPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(CategoryRitual.keyBase + "activationCrystal.info.1", new Object[0]), 370));
        final AltarRecipeRegistry.AltarRecipe crystalRecipe = RecipeHelper.getAltarRecipeForOutput(new ItemStack(RegistrarBloodMagicItems.ACTIVATION_CRYSTAL));
        if (crystalRecipe != null) {
            activationCrystalPages.add((IPage)new PageAltarRecipe(crystalRecipe));
        }
        activationCrystalPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(CategoryRitual.keyBase + "activationCrystal.info.2", new Object[0]), 370));
        entries.put(new ResourceLocation(CategoryRitual.keyBase + "activationCrystal"), (EntryAbstract)new EntryText(activationCrystalPages, TextHelper.localize(CategoryRitual.keyBase + "activationCrystal", new Object[0]), true));
        final List<IPage> divinerPages = new ArrayList<IPage>();
        divinerPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(CategoryRitual.keyBase + "diviner.info.1", new Object[0]), 370));
        final IRecipe divinerRecipe = RecipeHelper.getRecipeForOutput(new ItemStack(RegistrarBloodMagicItems.RITUAL_DIVINER));
        if (divinerRecipe != null) {
            divinerPages.add((IPage)BookUtils.getPageForRecipe(divinerRecipe));
        }
        divinerPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(CategoryRitual.keyBase + "diviner.info.2", new Object[0]), 370));
        entries.put(new ResourceLocation(CategoryRitual.keyBase + "diviner"), (EntryAbstract)new EntryText(divinerPages, TextHelper.localize(CategoryRitual.keyBase + "diviner", new Object[0]), true));
        addRitualPagesToEntries("fullSpring", entries);
        addRitualPagesToEntries("lava", entries);
        addRitualPagesToEntries("greenGrove", entries);
        addRitualPagesToEntries("magnetism", entries);
        addRitualPagesToEntries("crusher", entries);
        addRitualPagesToEntries("highJump", entries);
        addRitualPagesToEntries("speed", entries);
        addRitualPagesToEntries("wellOfSuffering", entries);
        addRitualPagesToEntries("featheredKnife", entries);
        addRitualPagesToEntries("regen", entries);
        addRitualPagesToEntries("harvest", entries);
        addRitualPagesToEntries("interdiction", entries);
        addRitualPagesToEntries("containment", entries);
        addRitualPagesToEntries("suppression", entries);
        addRitualPagesToEntries("expulsion", entries);
        addRitualPagesToEntries("zephyr", entries);
        addRitualPagesToEntries("laying", entries);
        addRitualPagesToEntries("timberman", entries);
        addRitualPagesToEntries("meteor", entries);
        addRitualPagesToEntries("downgrade", entries);
        addRitualPagesToEntries("crystalSplit", entries);
        addRitualPagesToEntries("portal", entries);
        addRitualPagesToEntries("altarBuilder", entries);
        addRitualPagesToEntries("pump", entries);
        addRitualPagesToEntries("cobble", entries);
        addRitualPagesToEntries("ellipsoid", entries);
        addRitualPagesToEntries("crystalHarvest", entries);
        addRitualPagesToEntries("forsakenSoul", entries);
        addRitualPagesToEntries("animalGrowth", entries);
        addRitualPagesToEntries("livingEvolution", entries);
        addRitualPagesToEntries("upgradeRemove", entries);
        addRitualPagesToEntries("fullStomach", entries);
        addRitualPagesToEntries("eternalSoul", entries);
        addRitualPagesToEntries("condor", entries);
        addRitualPagesToEntries("featheredEarth", entries);
        addRitualPagesToEntries("grounding", entries);
        addRitualPagesToEntries("veilOfEvil", entries);
        addRitualPagesToEntries("wardOfSacrosanctity", entries);
        for (final Map.Entry<ResourceLocation, EntryAbstract> entry : entries.entrySet()) {
            for (final IPage page : entry.getValue().pageList) {
                if (page instanceof PageText) {
                    ((PageText)page).setUnicodeFlag(true);
                }
            }
        }
        return entries;
    }
    
    public static void addRitualPagesToEntries(final String name, final Map<ResourceLocation, EntryAbstract> entries) {
        final List<IPage> pages = new ArrayList<IPage>();
        pages.addAll(PageHelper.pagesForLongText(TextHelper.localize(CategoryRitual.keyBase + name + ".info", new Object[0]), 370));
        entries.put(new ResourceLocation(CategoryRitual.keyBase + name), (EntryAbstract)new EntryText(pages, TextHelper.localize(CategoryRitual.keyBase + name, new Object[0]), true));
    }
    
    static {
        CategoryRitual.keyBase = "guide.bloodmagic.entry.ritual.";
    }
}

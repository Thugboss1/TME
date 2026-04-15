// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.guideapi.book;

import java.util.Iterator;
import WayofTime.bloodmagic.recipe.TartaricForgeRecipe;
import net.minecraft.item.crafting.IRecipe;
import java.util.List;
import amerifrance.guideapi.page.PageText;
import WayofTime.bloodmagic.compat.guideapi.page.PageTartaricForgeRecipe;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import WayofTime.bloodmagic.compat.guideapi.BookUtils;
import WayofTime.bloodmagic.util.helper.RecipeHelper;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import WayofTime.bloodmagic.compat.guideapi.entry.EntryText;
import java.util.Collection;
import amerifrance.guideapi.api.util.PageHelper;
import WayofTime.bloodmagic.util.helper.TextHelper;
import amerifrance.guideapi.api.IPage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import net.minecraft.util.ResourceLocation;
import java.util.Map;

public class CategoryDemon
{
    public static Map<ResourceLocation, EntryAbstract> buildCategory() {
        final Map<ResourceLocation, EntryAbstract> entries = new LinkedHashMap<ResourceLocation, EntryAbstract>();
        final String keyBase = "guide.bloodmagic.entry.demon.";
        final List<IPage> introPages = new ArrayList<IPage>();
        introPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "intro.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "intro"), (EntryAbstract)new EntryText(introPages, TextHelper.localize(keyBase + "intro", new Object[0]), true));
        final List<IPage> snarePages = new ArrayList<IPage>();
        snarePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "snare.info.1", new Object[0]), 370));
        final IRecipe snareRecipe = RecipeHelper.getRecipeForOutput(new ItemStack(RegistrarBloodMagicItems.SOUL_SNARE));
        if (snareRecipe != null) {
            snarePages.add((IPage)BookUtils.getPageForRecipe(snareRecipe));
        }
        snarePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "snare.info.2", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "snare"), (EntryAbstract)new EntryText(snarePages, TextHelper.localize(keyBase + "snare", new Object[0]), true));
        final List<IPage> forgePages = new ArrayList<IPage>();
        forgePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "forge.info.1", new Object[0]), 370));
        final IRecipe forgeRecipe = RecipeHelper.getRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.SOUL_FORGE));
        if (forgeRecipe != null) {
            forgePages.add((IPage)BookUtils.getPageForRecipe(forgeRecipe));
        }
        forgePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "forge.info.2", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "forge"), (EntryAbstract)new EntryText(forgePages, TextHelper.localize(keyBase + "forge", new Object[0]), true));
        final List<IPage> pettyPages = new ArrayList<IPage>();
        pettyPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "petty.info.1", new Object[0]), 370));
        final TartaricForgeRecipe pettyRecipe = RecipeHelper.getForgeRecipeForOutput(new ItemStack(RegistrarBloodMagicItems.SOUL_GEM));
        if (pettyRecipe != null) {
            pettyPages.add((IPage)new PageTartaricForgeRecipe(pettyRecipe));
        }
        pettyPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "petty.info.2", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "petty"), (EntryAbstract)new EntryText(pettyPages, TextHelper.localize(keyBase + "petty", new Object[0]), true));
        final List<IPage> swordPages = new ArrayList<IPage>();
        swordPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "sword.info.1", new Object[0]), 370));
        final TartaricForgeRecipe swordRecipe = RecipeHelper.getForgeRecipeForOutput(new ItemStack(RegistrarBloodMagicItems.SENTIENT_SWORD));
        if (swordRecipe != null) {
            swordPages.add((IPage)new PageTartaricForgeRecipe(swordRecipe));
        }
        swordPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "sword.info.2", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "sword"), (EntryAbstract)new EntryText(swordPages, TextHelper.localize(keyBase + "sword", new Object[0]), true));
        final List<IPage> lesserPages = new ArrayList<IPage>();
        lesserPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "lesser.info.1", new Object[0]), 370));
        final TartaricForgeRecipe lesserRecipe = RecipeHelper.getForgeRecipeForOutput(new ItemStack(RegistrarBloodMagicItems.SOUL_GEM, 1, 1));
        if (lesserRecipe != null) {
            lesserPages.add((IPage)new PageTartaricForgeRecipe(lesserRecipe));
        }
        lesserPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "lesser.info.2", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "lesser"), (EntryAbstract)new EntryText(lesserPages, TextHelper.localize(keyBase + "lesser", new Object[0]), true));
        final List<IPage> reactionsPages = new ArrayList<IPage>();
        reactionsPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "reactions.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "reactions"), (EntryAbstract)new EntryText(reactionsPages, TextHelper.localize(keyBase + "reactions", new Object[0]), true));
        final List<IPage> sentientGemPages = new ArrayList<IPage>();
        sentientGemPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "sentientGem.info.1", new Object[0]), 370));
        sentientGemPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "sentientGem.info.2", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "sentientGem"), (EntryAbstract)new EntryText(sentientGemPages, TextHelper.localize(keyBase + "sentientGem", new Object[0]), true));
        final List<IPage> routingPages = new ArrayList<IPage>();
        final TartaricForgeRecipe nodeRecipe = RecipeHelper.getForgeRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.ITEM_ROUTING_NODE));
        if (nodeRecipe != null) {
            routingPages.add((IPage)new PageTartaricForgeRecipe(nodeRecipe));
        }
        final TartaricForgeRecipe inputNodeRecipe = RecipeHelper.getForgeRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.INPUT_ROUTING_NODE));
        if (inputNodeRecipe != null) {
            routingPages.add((IPage)new PageTartaricForgeRecipe(inputNodeRecipe));
        }
        final TartaricForgeRecipe outputNodeRecipe = RecipeHelper.getForgeRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.OUTPUT_ROUTING_NODE));
        if (outputNodeRecipe != null) {
            routingPages.add((IPage)new PageTartaricForgeRecipe(outputNodeRecipe));
        }
        final TartaricForgeRecipe masterNodeRecipe = RecipeHelper.getForgeRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.MASTER_ROUTING_NODE));
        if (masterNodeRecipe != null) {
            routingPages.add((IPage)new PageTartaricForgeRecipe(masterNodeRecipe));
        }
        final TartaricForgeRecipe nodeRouterRecipe = RecipeHelper.getForgeRecipeForOutput(new ItemStack(RegistrarBloodMagicItems.NODE_ROUTER));
        if (nodeRouterRecipe != null) {
            routingPages.add((IPage)new PageTartaricForgeRecipe(nodeRouterRecipe));
        }
        routingPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "routing.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "routing"), (EntryAbstract)new EntryText(routingPages, TextHelper.localize(keyBase + "routing", new Object[0]), true));
        final List<IPage> auraPages = new ArrayList<IPage>();
        auraPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "aura.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "aura"), (EntryAbstract)new EntryText(auraPages, TextHelper.localize(keyBase + "aura", new Object[0]), true));
        final List<IPage> typesPages = new ArrayList<IPage>();
        typesPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "types.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "types"), (EntryAbstract)new EntryText(typesPages, TextHelper.localize(keyBase + "types", new Object[0]), true));
        final List<IPage> cruciblePages = new ArrayList<IPage>();
        final TartaricForgeRecipe crucibleRecipe = RecipeHelper.getForgeRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.DEMON_CRUCIBLE));
        if (crucibleRecipe != null) {
            cruciblePages.add((IPage)new PageTartaricForgeRecipe(crucibleRecipe));
        }
        cruciblePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "crucible.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "crucible"), (EntryAbstract)new EntryText(cruciblePages, TextHelper.localize(keyBase + "crucible", new Object[0]), true));
        final List<IPage> crystallizerPages = new ArrayList<IPage>();
        final TartaricForgeRecipe crystallizerRecipe = RecipeHelper.getForgeRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.DEMON_CRYSTALLIZER));
        if (crystallizerRecipe != null) {
            crystallizerPages.add((IPage)new PageTartaricForgeRecipe(crystallizerRecipe));
        }
        crystallizerPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "crystallizer.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "crystallizer"), (EntryAbstract)new EntryText(crystallizerPages, TextHelper.localize(keyBase + "crystallizer", new Object[0]), true));
        final List<IPage> clusterPages = new ArrayList<IPage>();
        final TartaricForgeRecipe clusterRecipe = RecipeHelper.getForgeRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.DEMON_CRYSTAL));
        if (clusterRecipe != null) {
            clusterPages.add((IPage)new PageTartaricForgeRecipe(clusterRecipe));
        }
        clusterPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "cluster.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "cluster"), (EntryAbstract)new EntryText(clusterPages, TextHelper.localize(keyBase + "cluster", new Object[0]), true));
        final List<IPage> pylonPages = new ArrayList<IPage>();
        final TartaricForgeRecipe pylonRecipe = RecipeHelper.getForgeRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.DEMON_PYLON));
        if (pylonRecipe != null) {
            pylonPages.add((IPage)new PageTartaricForgeRecipe(pylonRecipe));
        }
        pylonPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "pylon.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "pylon"), (EntryAbstract)new EntryText(pylonPages, TextHelper.localize(keyBase + "pylon", new Object[0]), true));
        final List<IPage> gaugePages = new ArrayList<IPage>();
        final TartaricForgeRecipe gaugeRecipe = RecipeHelper.getForgeRecipeForOutput(new ItemStack(RegistrarBloodMagicItems.DEMON_WILL_GAUGE));
        if (gaugeRecipe != null) {
            gaugePages.add((IPage)new PageTartaricForgeRecipe(gaugeRecipe));
        }
        gaugePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "gauge.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "gauge"), (EntryAbstract)new EntryText(gaugePages, TextHelper.localize(keyBase + "gauge", new Object[0]), true));
        for (final Map.Entry<ResourceLocation, EntryAbstract> entry : entries.entrySet()) {
            for (final IPage page : entry.getValue().pageList) {
                if (page instanceof PageText) {
                    ((PageText)page).setUnicodeFlag(true);
                }
            }
        }
        return entries;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.guideapi.book;

import java.util.Iterator;
import WayofTime.bloodmagic.compat.guideapi.page.PageAlchemyArray;
import WayofTime.bloodmagic.recipe.TartaricForgeRecipe;
import WayofTime.bloodmagic.core.registry.AltarRecipeRegistry;
import net.minecraft.item.crafting.IRecipe;
import java.util.List;
import amerifrance.guideapi.page.PageText;
import WayofTime.bloodmagic.item.types.ComponentTypes;
import WayofTime.bloodmagic.core.registry.OrbRegistry;
import WayofTime.bloodmagic.core.RegistrarBloodMagic;
import WayofTime.bloodmagic.compat.guideapi.page.PageTartaricForgeRecipe;
import WayofTime.bloodmagic.compat.guideapi.page.PageAltarRecipe;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import WayofTime.bloodmagic.compat.guideapi.BookUtils;
import WayofTime.bloodmagic.util.helper.RecipeHelper;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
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

public class CategoryArchitect
{
    public static Map<ResourceLocation, EntryAbstract> buildCategory() {
        final Map<ResourceLocation, EntryAbstract> entries = new LinkedHashMap<ResourceLocation, EntryAbstract>();
        final String keyBase = "guide.bloodmagic.entry.architect.";
        final List<IPage> introPages = new ArrayList<IPage>();
        introPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "intro.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "intro"), (EntryAbstract)new EntryText(introPages, TextHelper.localize(keyBase + "intro", new Object[0]), true));
        final List<IPage> altarPages = new ArrayList<IPage>();
        final IRecipe altarRecipe = RecipeHelper.getRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.ALTAR));
        if (altarRecipe != null) {
            altarPages.add((IPage)BookUtils.getPageForRecipe(altarRecipe));
        }
        altarPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "bloodaltar.info.1", new Object[0]), 370));
        final IRecipe daggerRecipe = RecipeHelper.getRecipeForOutput(new ItemStack(RegistrarBloodMagicItems.SACRIFICIAL_DAGGER));
        if (daggerRecipe != null) {
            altarPages.add((IPage)BookUtils.getPageForRecipe(daggerRecipe));
        }
        altarPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "bloodaltar.info.2", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "bloodaltar"), (EntryAbstract)new EntryText(altarPages, TextHelper.localize(keyBase + "bloodaltar", new Object[0]), true));
        final List<IPage> daggerPages = new ArrayList<IPage>();
        final AltarRecipeRegistry.AltarRecipe daggerOfSacrificeRecipe = RecipeHelper.getAltarRecipeForOutput(new ItemStack(RegistrarBloodMagicItems.DAGGER_OF_SACRIFICE));
        if (daggerOfSacrificeRecipe != null) {
            daggerPages.add((IPage)new PageAltarRecipe(daggerOfSacrificeRecipe));
        }
        daggerPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "dagger.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "dagger"), (EntryAbstract)new EntryText(daggerPages, TextHelper.localize(keyBase + "dagger", new Object[0]), true));
        final List<IPage> ashPages = new ArrayList<IPage>();
        final TartaricForgeRecipe ashRecipe = RecipeHelper.getForgeRecipeForOutput(new ItemStack(RegistrarBloodMagicItems.ARCANE_ASHES));
        if (ashRecipe != null) {
            ashPages.add((IPage)new PageTartaricForgeRecipe(ashRecipe));
        }
        ashPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "ash.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "ash"), (EntryAbstract)new EntryText(ashPages, TextHelper.localize(keyBase + "ash", new Object[0]), true));
        final List<IPage> divinationPages = new ArrayList<IPage>();
        final PageAlchemyArray divinationRecipePage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.SIGIL_DIVINATION));
        if (divinationRecipePage != null) {
            divinationPages.add((IPage)divinationRecipePage);
        }
        divinationPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "divination.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "divination"), (EntryAbstract)new EntryText(divinationPages, TextHelper.localize(keyBase + "divination", new Object[0]), true));
        final List<IPage> soulnetworkPages = new ArrayList<IPage>();
        soulnetworkPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "soulnetwork.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "soulnetwork"), (EntryAbstract)new EntryText(soulnetworkPages, TextHelper.localize(keyBase + "soulnetwork", new Object[0]), true));
        final List<IPage> weakorbPages = new ArrayList<IPage>();
        weakorbPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "weakorb.info.1", new Object[0]), 370));
        final AltarRecipeRegistry.AltarRecipe weakorbRecipe = RecipeHelper.getAltarRecipeForOutput(OrbRegistry.getOrbStack(RegistrarBloodMagic.ORB_WEAK));
        if (weakorbRecipe != null) {
            weakorbPages.add((IPage)new PageAltarRecipe(weakorbRecipe));
        }
        weakorbPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "weakorb.info.2", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "weakorb"), (EntryAbstract)new EntryText(weakorbPages, TextHelper.localize(keyBase + "weakorb", new Object[0]), true));
        final List<IPage> incensePages = new ArrayList<IPage>();
        final IRecipe incenseRecipe = RecipeHelper.getRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.INCENSE_ALTAR));
        if (incenseRecipe != null) {
            incensePages.add((IPage)BookUtils.getPageForRecipe(incenseRecipe));
        }
        incensePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "incense.info.1", new Object[0]), 370));
        final IRecipe woodPathRecipe = RecipeHelper.getRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.PATH, 1, 0));
        if (woodPathRecipe != null) {
            incensePages.add((IPage)BookUtils.getPageForRecipe(woodPathRecipe));
        }
        incensePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "incense.info.2", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "incense"), (EntryAbstract)new EntryText(incensePages, TextHelper.localize(keyBase + "incense", new Object[0]), true));
        final List<IPage> runePages = new ArrayList<IPage>();
        final IRecipe runeRecipe = RecipeHelper.getRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.BLOOD_RUNE, 1, 0));
        if (runeRecipe != null) {
            runePages.add((IPage)BookUtils.getPageForRecipe(runeRecipe));
        }
        runePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "bloodrune.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "bloodrune"), (EntryAbstract)new EntryText(runePages, TextHelper.localize(keyBase + "bloodrune", new Object[0]), true));
        final List<IPage> inspectPages = new ArrayList<IPage>();
        final AltarRecipeRegistry.AltarRecipe inspectRecipe = RecipeHelper.getAltarRecipeForOutput(new ItemStack(RegistrarBloodMagicItems.SANGUINE_BOOK));
        if (inspectRecipe != null) {
            inspectPages.add((IPage)new PageAltarRecipe(inspectRecipe));
        }
        inspectPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "inspectoris.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "inspectoris"), (EntryAbstract)new EntryText(inspectPages, TextHelper.localize(keyBase + "inspectoris", new Object[0]), true));
        final List<IPage> speedRunePages = new ArrayList<IPage>();
        final IRecipe speedRecipe = RecipeHelper.getRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.BLOOD_RUNE, 1, 1));
        if (speedRecipe != null) {
            speedRunePages.add((IPage)BookUtils.getPageForRecipe(speedRecipe));
        }
        speedRunePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "runeSpeed.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "runeSpeed"), (EntryAbstract)new EntryText(speedRunePages, TextHelper.localize(keyBase + "runeSpeed", new Object[0]), true));
        final List<IPage> waterPages = new ArrayList<IPage>();
        final TartaricForgeRecipe waterRecipe = RecipeHelper.getForgeRecipeForOutput(ComponentTypes.REAGENT_WATER.getStack());
        if (waterRecipe != null) {
            waterPages.add((IPage)new PageTartaricForgeRecipe(waterRecipe));
        }
        final PageAlchemyArray waterRecipePage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.SIGIL_WATER));
        if (waterRecipePage != null) {
            waterPages.add((IPage)waterRecipePage);
        }
        waterPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "water.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "water"), (EntryAbstract)new EntryText(waterPages, TextHelper.localize(keyBase + "water", new Object[0]), true));
        final List<IPage> lavaPages = new ArrayList<IPage>();
        final TartaricForgeRecipe lavaRecipe = RecipeHelper.getForgeRecipeForOutput(ComponentTypes.REAGENT_LAVA.getStack());
        if (lavaRecipe != null) {
            lavaPages.add((IPage)new PageTartaricForgeRecipe(lavaRecipe));
        }
        final PageAlchemyArray lavaRecipePage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.SIGIL_LAVA));
        if (lavaRecipePage != null) {
            lavaPages.add((IPage)lavaRecipePage);
        }
        lavaPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "lava.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "lava"), (EntryAbstract)new EntryText(lavaPages, TextHelper.localize(keyBase + "lava", new Object[0]), true));
        final List<IPage> lavaCrystalPages = new ArrayList<IPage>();
        final IRecipe lavaCrystalRecipe = RecipeHelper.getRecipeForOutput(new ItemStack(RegistrarBloodMagicItems.LAVA_CRYSTAL));
        if (lavaCrystalRecipe != null) {
            lavaCrystalPages.add((IPage)BookUtils.getPageForRecipe(lavaCrystalRecipe));
        }
        lavaCrystalPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "lavaCrystal.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "lavaCrystal"), (EntryAbstract)new EntryText(lavaCrystalPages, TextHelper.localize(keyBase + "lavaCrystal", new Object[0]), true));
        final List<IPage> apprenticeorbPages = new ArrayList<IPage>();
        final AltarRecipeRegistry.AltarRecipe apprenticeorbRecipe = RecipeHelper.getAltarRecipeForOutput(OrbRegistry.getOrbStack(RegistrarBloodMagic.ORB_APPRENTICE));
        if (apprenticeorbRecipe != null) {
            apprenticeorbPages.add((IPage)new PageAltarRecipe(apprenticeorbRecipe));
        }
        apprenticeorbPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "apprenticeorb.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "apprenticeorb"), (EntryAbstract)new EntryText(apprenticeorbPages, TextHelper.localize(keyBase + "apprenticeorb", new Object[0]), true));
        final List<IPage> runeSacrificePages = new ArrayList<IPage>();
        final IRecipe runeSacrificeRecipe = RecipeHelper.getRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.BLOOD_RUNE, 1, 3));
        if (runeSacrificeRecipe != null) {
            runeSacrificePages.add((IPage)BookUtils.getPageForRecipe(runeSacrificeRecipe));
        }
        runeSacrificePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "runeSacrifice.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "runeSacrifice"), (EntryAbstract)new EntryText(runeSacrificePages, TextHelper.localize(keyBase + "runeSacrifice", new Object[0]), true));
        final List<IPage> runeSelfSacrificePages = new ArrayList<IPage>();
        final IRecipe runeSelfSacrificeRecipe = RecipeHelper.getRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.BLOOD_RUNE, 1, 4));
        if (runeSelfSacrificeRecipe != null) {
            runeSelfSacrificePages.add((IPage)BookUtils.getPageForRecipe(runeSelfSacrificeRecipe));
        }
        runeSelfSacrificePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "runeSelfSacrifice.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "runeSelfSacrifice"), (EntryAbstract)new EntryText(runeSelfSacrificePages, TextHelper.localize(keyBase + "runeSelfSacrifice", new Object[0]), true));
        final List<IPage> holdingPages = new ArrayList<IPage>();
        final TartaricForgeRecipe holdingRecipe = RecipeHelper.getForgeRecipeForOutput(ComponentTypes.REAGENT_HOLDING.getStack());
        if (holdingRecipe != null) {
            holdingPages.add((IPage)new PageTartaricForgeRecipe(holdingRecipe));
        }
        final PageAlchemyArray holdingRecipePage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.SIGIL_HOLDING));
        if (holdingRecipePage != null) {
            holdingPages.add((IPage)holdingRecipePage);
        }
        holdingPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "holding.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "holding"), (EntryAbstract)new EntryText(holdingPages, TextHelper.localize(keyBase + "holding", new Object[0]), true));
        final List<IPage> airPages = new ArrayList<IPage>();
        final TartaricForgeRecipe airRecipe = RecipeHelper.getForgeRecipeForOutput(ComponentTypes.REAGENT_AIR.getStack());
        if (airRecipe != null) {
            airPages.add((IPage)new PageTartaricForgeRecipe(airRecipe));
        }
        final PageAlchemyArray airRecipePage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.SIGIL_AIR));
        if (airRecipePage != null) {
            airPages.add((IPage)airRecipePage);
        }
        airPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "air.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "air"), (EntryAbstract)new EntryText(airPages, TextHelper.localize(keyBase + "air", new Object[0]), true));
        final List<IPage> voidPages = new ArrayList<IPage>();
        final TartaricForgeRecipe voidRecipe = RecipeHelper.getForgeRecipeForOutput(ComponentTypes.REAGENT_VOID.getStack());
        if (voidRecipe != null) {
            voidPages.add((IPage)new PageTartaricForgeRecipe(voidRecipe));
        }
        final PageAlchemyArray voidRecipePage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.SIGIL_VOID));
        if (voidRecipePage != null) {
            voidPages.add((IPage)voidRecipePage);
        }
        voidPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "void.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "void"), (EntryAbstract)new EntryText(voidPages, TextHelper.localize(keyBase + "void", new Object[0]), true));
        final List<IPage> greenGrovePages = new ArrayList<IPage>();
        final TartaricForgeRecipe greenGroveRecipe = RecipeHelper.getForgeRecipeForOutput(ComponentTypes.REAGENT_GROWTH.getStack());
        if (greenGroveRecipe != null) {
            greenGrovePages.add((IPage)new PageTartaricForgeRecipe(greenGroveRecipe));
        }
        final PageAlchemyArray greenGroveRecipePage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.SIGIL_GREEN_GROVE));
        if (greenGroveRecipePage != null) {
            greenGrovePages.add((IPage)greenGroveRecipePage);
        }
        greenGrovePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "greenGrove.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "greenGrove"), (EntryAbstract)new EntryText(greenGrovePages, TextHelper.localize(keyBase + "greenGrove", new Object[0]), true));
        final List<IPage> fastMinerPages = new ArrayList<IPage>();
        final TartaricForgeRecipe fastMinerRecipe = RecipeHelper.getForgeRecipeForOutput(ComponentTypes.REAGENT_FAST_MINER.getStack());
        if (fastMinerRecipe != null) {
            fastMinerPages.add((IPage)new PageTartaricForgeRecipe(fastMinerRecipe));
        }
        final PageAlchemyArray fastMinerRecipePage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.SIGIL_FAST_MINER));
        if (fastMinerRecipePage != null) {
            fastMinerPages.add((IPage)fastMinerRecipePage);
        }
        fastMinerPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "fastMiner.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "fastMiner"), (EntryAbstract)new EntryText(fastMinerPages, TextHelper.localize(keyBase + "fastMiner", new Object[0]), true));
        final List<IPage> seerPages = new ArrayList<IPage>();
        final TartaricForgeRecipe seerRecipe = RecipeHelper.getForgeRecipeForOutput(ComponentTypes.REAGENT_SIGHT.getStack());
        if (seerRecipe != null) {
            seerPages.add((IPage)new PageTartaricForgeRecipe(seerRecipe));
        }
        final PageAlchemyArray seerRecipePage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.SIGIL_SEER));
        if (seerRecipePage != null) {
            seerPages.add((IPage)seerRecipePage);
        }
        seerPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "seer.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "seer"), (EntryAbstract)new EntryText(seerPages, TextHelper.localize(keyBase + "seer", new Object[0]), true));
        final List<IPage> magicianOrbPages = new ArrayList<IPage>();
        final AltarRecipeRegistry.AltarRecipe magicianOrbRecipe = RecipeHelper.getAltarRecipeForOutput(OrbRegistry.getOrbStack(RegistrarBloodMagic.ORB_MAGICIAN));
        if (magicianOrbRecipe != null) {
            magicianOrbPages.add((IPage)new PageAltarRecipe(magicianOrbRecipe));
        }
        final List<IPage> tier3Pages = new ArrayList<IPage>();
        tier3Pages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "tier3.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "tier3"), (EntryAbstract)new EntryText(tier3Pages, TextHelper.localize(keyBase + "tier3", new Object[0]), true));
        magicianOrbPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "magicianOrb.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "magicianOrb"), (EntryAbstract)new EntryText(magicianOrbPages, TextHelper.localize(keyBase + "magicianOrb", new Object[0]), true));
        final List<IPage> capacityPages = new ArrayList<IPage>();
        final IRecipe capacityRecipe = RecipeHelper.getRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.BLOOD_RUNE, 1, 6));
        if (capacityRecipe != null) {
            capacityPages.add((IPage)BookUtils.getPageForRecipe(capacityRecipe));
        }
        capacityPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "capacity.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "capacity"), (EntryAbstract)new EntryText(capacityPages, TextHelper.localize(keyBase + "capacity", new Object[0]), true));
        final List<IPage> displacementPages = new ArrayList<IPage>();
        final IRecipe displacementRecipe = RecipeHelper.getRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.BLOOD_RUNE, 1, 5));
        if (displacementRecipe != null) {
            displacementPages.add((IPage)BookUtils.getPageForRecipe(displacementRecipe));
        }
        displacementPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "displacement.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "displacement"), (EntryAbstract)new EntryText(displacementPages, TextHelper.localize(keyBase + "displacement", new Object[0]), true));
        final List<IPage> affinityPages = new ArrayList<IPage>();
        final TartaricForgeRecipe affinityRecipe = RecipeHelper.getForgeRecipeForOutput(ComponentTypes.REAGENT_AFFINITY.getStack());
        if (affinityRecipe != null) {
            affinityPages.add((IPage)new PageTartaricForgeRecipe(affinityRecipe));
        }
        final PageAlchemyArray affinityRecipePage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.SIGIL_ELEMENTAL_AFFINITY));
        if (affinityRecipePage != null) {
            affinityPages.add((IPage)affinityRecipePage);
        }
        affinityPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "affinity.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "affinity"), (EntryAbstract)new EntryText(affinityPages, TextHelper.localize(keyBase + "affinity", new Object[0]), true));
        final List<IPage> lampPages = new ArrayList<IPage>();
        final TartaricForgeRecipe lampRecipe = RecipeHelper.getForgeRecipeForOutput(ComponentTypes.REAGENT_BLOOD_LIGHT.getStack());
        if (lampRecipe != null) {
            lampPages.add((IPage)new PageTartaricForgeRecipe(lampRecipe));
        }
        final PageAlchemyArray lampRecipePage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.SIGIL_BLOOD_LIGHT));
        if (lampRecipePage != null) {
            lampPages.add((IPage)lampRecipePage);
        }
        lampPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "lamp.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "lamp"), (EntryAbstract)new EntryText(lampPages, TextHelper.localize(keyBase + "lamp", new Object[0]), true));
        final List<IPage> magnetismPages = new ArrayList<IPage>();
        final TartaricForgeRecipe magnetismRecipe = RecipeHelper.getForgeRecipeForOutput(ComponentTypes.REAGENT_MAGNETISM.getStack());
        if (magnetismRecipe != null) {
            magnetismPages.add((IPage)new PageTartaricForgeRecipe(magnetismRecipe));
        }
        final PageAlchemyArray magnetismRecipePage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.SIGIL_MAGNETISM));
        if (magnetismRecipePage != null) {
            magnetismPages.add((IPage)magnetismRecipePage);
        }
        magnetismPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "magnetism.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "magnetism"), (EntryAbstract)new EntryText(magnetismPages, TextHelper.localize(keyBase + "magnetism", new Object[0]), true));
        final List<IPage> peritiaPages = new ArrayList<IPage>();
        final IRecipe peritiaRecipe = RecipeHelper.getRecipeForOutput(new ItemStack(RegistrarBloodMagicItems.EXPERIENCE_TOME));
        if (peritiaRecipe != null) {
            peritiaPages.add((IPage)BookUtils.getPageForRecipe(peritiaRecipe));
        }
        peritiaPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "peritia.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "peritia"), (EntryAbstract)new EntryText(peritiaPages, TextHelper.localize(keyBase + "peritia", new Object[0]), true));
        final List<IPage> livingArmourPages = new ArrayList<IPage>();
        final TartaricForgeRecipe bindingRecipe = RecipeHelper.getForgeRecipeForOutput(ComponentTypes.REAGENT_BINDING.getStack());
        if (bindingRecipe != null) {
            livingArmourPages.add((IPage)new PageTartaricForgeRecipe(bindingRecipe));
        }
        PageAlchemyArray bindingRecipePage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.LIVING_ARMOUR_CHEST));
        if (bindingRecipePage != null) {
            livingArmourPages.add((IPage)bindingRecipePage);
        }
        bindingRecipePage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.LIVING_ARMOUR_HELMET));
        if (bindingRecipePage != null) {
            livingArmourPages.add((IPage)bindingRecipePage);
        }
        bindingRecipePage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.LIVING_ARMOUR_LEGGINGS));
        if (bindingRecipePage != null) {
            livingArmourPages.add((IPage)bindingRecipePage);
        }
        bindingRecipePage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.LIVING_ARMOUR_BOOTS));
        if (bindingRecipePage != null) {
            livingArmourPages.add((IPage)bindingRecipePage);
        }
        livingArmourPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "livingArmour.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "livingArmour"), (EntryAbstract)new EntryText(livingArmourPages, TextHelper.localize(keyBase + "livingArmour", new Object[0]), true));
        final List<IPage> upgradePages = new ArrayList<IPage>();
        upgradePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "upgradeTome.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "upgradeTome"), (EntryAbstract)new EntryText(upgradePages, TextHelper.localize(keyBase + "upgradeTome", new Object[0]), true));
        final List<IPage> downgradePages = new ArrayList<IPage>();
        downgradePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "downgrade.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "downgrade"), (EntryAbstract)new EntryText(downgradePages, TextHelper.localize(keyBase + "downgrade", new Object[0]), true));
        final List<IPage> boundBladePages = new ArrayList<IPage>();
        final PageAlchemyArray boundBladePage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.BOUND_SWORD));
        if (boundBladePage != null) {
            boundBladePages.add((IPage)boundBladePage);
        }
        boundBladePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "boundBlade.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "boundBlade"), (EntryAbstract)new EntryText(boundBladePages, TextHelper.localize(keyBase + "boundBlade", new Object[0]), true));
        final List<IPage> boundToolPages = new ArrayList<IPage>();
        PageAlchemyArray boundToolPage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.BOUND_PICKAXE));
        if (boundToolPage != null) {
            boundToolPages.add((IPage)boundToolPage);
        }
        boundToolPage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.BOUND_AXE));
        if (boundToolPage != null) {
            boundToolPages.add((IPage)boundToolPage);
        }
        boundToolPage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.BOUND_SHOVEL));
        if (boundToolPage != null) {
            boundToolPages.add((IPage)boundToolPage);
        }
        boundToolPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "boundTool.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "boundTool"), (EntryAbstract)new EntryText(boundToolPages, TextHelper.localize(keyBase + "boundTool", new Object[0]), true));
        final List<IPage> weakShardPages = new ArrayList<IPage>();
        weakShardPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "weakShard.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "weakShard"), (EntryAbstract)new EntryText(weakShardPages, TextHelper.localize(keyBase + "weakShard", new Object[0]), true));
        final List<IPage> teleposerPages = new ArrayList<IPage>();
        final AltarRecipeRegistry.AltarRecipe teleposerFocusRecipe = RecipeHelper.getAltarRecipeForOutput(new ItemStack(RegistrarBloodMagicItems.TELEPOSITION_FOCUS));
        if (teleposerFocusRecipe != null) {
            teleposerPages.add((IPage)new PageAltarRecipe(teleposerFocusRecipe));
        }
        final IRecipe teleposerRecipe = RecipeHelper.getRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.TELEPOSER));
        if (teleposerRecipe != null) {
            teleposerPages.add((IPage)BookUtils.getPageForRecipe(teleposerRecipe));
        }
        teleposerPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "teleposer.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "teleposer"), (EntryAbstract)new EntryText(teleposerPages, TextHelper.localize(keyBase + "teleposer", new Object[0]), true));
        final List<IPage> masterOrbPages = new ArrayList<IPage>();
        final AltarRecipeRegistry.AltarRecipe masterOrbRecipe = RecipeHelper.getAltarRecipeForOutput(OrbRegistry.getOrbStack(RegistrarBloodMagic.ORB_MASTER));
        if (magicianOrbRecipe != null) {
            masterOrbPages.add((IPage)new PageAltarRecipe(masterOrbRecipe));
        }
        masterOrbPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "masterOrb.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "masterOrb"), (EntryAbstract)new EntryText(masterOrbPages, TextHelper.localize(keyBase + "masterOrb", new Object[0]), true));
        final List<IPage> orbRunePages = new ArrayList<IPage>();
        final IRecipe orbRuneRecipe = RecipeHelper.getRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.BLOOD_RUNE, 1, 8));
        if (orbRuneRecipe != null) {
            orbRunePages.add((IPage)BookUtils.getPageForRecipe(orbRuneRecipe));
        }
        orbRunePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "runeOrb.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "runeOrb"), (EntryAbstract)new EntryText(orbRunePages, TextHelper.localize(keyBase + "runeOrb", new Object[0]), true));
        final List<IPage> augmentedCapacityPages = new ArrayList<IPage>();
        final IRecipe augmentedCapacityRecipe = RecipeHelper.getRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.BLOOD_RUNE, 1, 7));
        if (orbRuneRecipe != null) {
            augmentedCapacityPages.add((IPage)BookUtils.getPageForRecipe(augmentedCapacityRecipe));
        }
        augmentedCapacityPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "augmentedCapacity.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "augmentedCapacity"), (EntryAbstract)new EntryText(augmentedCapacityPages, TextHelper.localize(keyBase + "augmentedCapacity", new Object[0]), true));
        final List<IPage> chargingPages = new ArrayList<IPage>();
        final IRecipe chargingRecipe = RecipeHelper.getRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.BLOOD_RUNE, 1, 10));
        if (orbRuneRecipe != null) {
            chargingPages.add((IPage)BookUtils.getPageForRecipe(chargingRecipe));
        }
        chargingPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "charging.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "charging"), (EntryAbstract)new EntryText(chargingPages, TextHelper.localize(keyBase + "charging", new Object[0]), true));
        final List<IPage> accelerationPages = new ArrayList<IPage>();
        final IRecipe accelerationRecipe = RecipeHelper.getRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.BLOOD_RUNE, 1, 9));
        if (orbRuneRecipe != null) {
            accelerationPages.add((IPage)BookUtils.getPageForRecipe(accelerationRecipe));
        }
        accelerationPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "acceleration.info", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "acceleration"), (EntryAbstract)new EntryText(accelerationPages, TextHelper.localize(keyBase + "acceleration", new Object[0]), true));
        final List<IPage> suppressionPages = new ArrayList<IPage>();
        final TartaricForgeRecipe suppressionRecipe = RecipeHelper.getForgeRecipeForOutput(ComponentTypes.REAGENT_SUPPRESSION.getStack());
        if (suppressionRecipe != null) {
            suppressionPages.add((IPage)new PageTartaricForgeRecipe(suppressionRecipe));
        }
        final PageAlchemyArray suppressionRecipePage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.SIGIL_SUPPRESSION));
        if (suppressionRecipePage != null) {
            suppressionPages.add((IPage)suppressionRecipePage);
        }
        suppressionPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "suppression.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "suppression"), (EntryAbstract)new EntryText(suppressionPages, TextHelper.localize(keyBase + "suppression", new Object[0]), true));
        final List<IPage> hastePages = new ArrayList<IPage>();
        final TartaricForgeRecipe hasteRecipe = RecipeHelper.getForgeRecipeForOutput(ComponentTypes.REAGENT_HASTE.getStack());
        if (hasteRecipe != null) {
            hastePages.add((IPage)new PageTartaricForgeRecipe(hasteRecipe));
        }
        final PageAlchemyArray hasteRecipePage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.SIGIL_HASTE));
        if (hasteRecipePage != null) {
            hastePages.add((IPage)hasteRecipePage);
        }
        hastePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "haste.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "haste"), (EntryAbstract)new EntryText(hastePages, TextHelper.localize(keyBase + "haste", new Object[0]), true));
        final List<IPage> severancePages = new ArrayList<IPage>();
        final TartaricForgeRecipe severanceRecipe = RecipeHelper.getForgeRecipeForOutput(ComponentTypes.REAGENT_SEVERANCE.getStack());
        if (severanceRecipe != null) {
            severancePages.add((IPage)new PageTartaricForgeRecipe(severanceRecipe));
        }
        final PageAlchemyArray severanceRecipePage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.SIGIL_ENDER_SEVERANCE));
        if (severanceRecipePage != null) {
            severancePages.add((IPage)severanceRecipePage);
        }
        severancePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "severance.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "severance"), (EntryAbstract)new EntryText(severancePages, TextHelper.localize(keyBase + "severance", new Object[0]), true));
        final List<IPage> telepositionPages = new ArrayList<IPage>();
        final TartaricForgeRecipe telepositionRecipe = RecipeHelper.getForgeRecipeForOutput(ComponentTypes.REAGENT_TELEPOSITION.getStack());
        if (telepositionRecipe != null) {
            telepositionPages.add((IPage)new PageTartaricForgeRecipe(telepositionRecipe));
        }
        final PageAlchemyArray telepositionRecipePage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.SIGIL_TELEPOSITION));
        if (telepositionRecipePage != null) {
            telepositionPages.add((IPage)telepositionRecipePage);
        }
        telepositionPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "teleposition.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "teleposition"), (EntryAbstract)new EntryText(telepositionPages, TextHelper.localize(keyBase + "teleposition", new Object[0]), true));
        final List<IPage> compressionPages = new ArrayList<IPage>();
        final TartaricForgeRecipe compressionRecipe = RecipeHelper.getForgeRecipeForOutput(ComponentTypes.REAGENT_COMPRESSION.getStack());
        if (compressionRecipe != null) {
            compressionPages.add((IPage)new PageTartaricForgeRecipe(compressionRecipe));
        }
        final PageAlchemyArray compressionRecipePage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.SIGIL_COMPRESSION));
        if (compressionRecipePage != null) {
            compressionPages.add((IPage)compressionRecipePage);
        }
        compressionPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "compression.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "compression"), (EntryAbstract)new EntryText(compressionPages, TextHelper.localize(keyBase + "compression", new Object[0]), true));
        final List<IPage> bridgePages = new ArrayList<IPage>();
        final TartaricForgeRecipe bridgeRecipe = RecipeHelper.getForgeRecipeForOutput(ComponentTypes.REAGENT_BRIDGE.getStack());
        if (bridgeRecipe != null) {
            bridgePages.add((IPage)new PageTartaricForgeRecipe(bridgeRecipe));
        }
        final PageAlchemyArray bridgeRecipePage = BookUtils.getAlchemyPage(new ItemStack(RegistrarBloodMagicItems.SIGIL_PHANTOM_BRIDGE));
        if (bridgeRecipePage != null) {
            bridgePages.add((IPage)bridgeRecipePage);
        }
        bridgePages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "bridge.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "bridge"), (EntryAbstract)new EntryText(bridgePages, TextHelper.localize(keyBase + "bridge", new Object[0]), true));
        final List<IPage> mimicPages = new ArrayList<IPage>();
        final IRecipe mimicRecipe = RecipeHelper.getRecipeForOutput(new ItemStack(RegistrarBloodMagicBlocks.MIMIC, 1, 1));
        if (mimicRecipe != null) {
            mimicPages.add((IPage)BookUtils.getPageForRecipe(mimicRecipe));
        }
        mimicPages.addAll(PageHelper.pagesForLongText(TextHelper.localize(keyBase + "mimic.info.1", new Object[0]), 370));
        entries.put(new ResourceLocation(keyBase + "mimic"), (EntryAbstract)new EntryText(mimicPages, TextHelper.localize(keyBase + "mimic", new Object[0]), true));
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

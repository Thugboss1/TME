// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.integration.thaumcraft;

import net.minecraft.item.Item;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.google.common.base.Preconditions;
import thaumicenergistics.util.ForgeUtil;
import net.minecraft.item.crafting.IRecipe;
import thaumcraft.api.crafting.InfusionRecipe;
import java.util.List;
import thaumcraft.api.crafting.ShapelessArcaneRecipe;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraft.init.Blocks;
import thaumcraft.api.crafting.IArcaneRecipe;
import net.minecraft.item.crafting.Ingredient;
import thaumcraft.api.items.ItemsTC;
import thaumcraft.api.crafting.ShapedArcaneRecipe;
import thaumicenergistics.api.ThEApi;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import java.util.Arrays;
import net.minecraftforge.common.crafting.CraftingHelper;
import thaumcraft.api.research.theorycraft.ITheorycraftAid;
import thaumicenergistics.integration.thaumcraft.research.AidMEController;
import appeng.api.AEApi;
import thaumcraft.api.research.theorycraft.TheorycraftManager;
import thaumicenergistics.integration.thaumcraft.research.CardTinkerAE;
import thaumcraft.api.research.IScanThing;
import thaumcraft.api.research.ScanningManager;
import thaumicenergistics.integration.thaumcraft.research.ScanMod;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.research.ResearchCategories;
import net.minecraft.util.ResourceLocation;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import thaumicenergistics.init.ModGlobals;
import thaumicenergistics.util.ThELog;
import thaumicenergistics.integration.IThEIntegration;

public class ThEThaumcraft implements IThEIntegration
{
    @Override
    public void preInit() {
    }
    
    @Override
    public void init() {
        ThELog.info("Registering Research Category", new Object[0]);
        ResearchCategories.registerCategory(ModGlobals.RESEARCH_CATEGORY, "f_AECORE", new AspectList().add(Aspect.MECHANISM, 15).add(Aspect.CRAFT, 15).add(Aspect.ENERGY, 20).add(Aspect.EXCHANGE, 20).add(Aspect.MAGIC, 15).add(Aspect.METAL, 5), new ResourceLocation("thaumicenergistics", "textures/research/tab_icon.png"), ResearchCategories.getResearchCategory("BASICS").background, ResearchCategories.getResearchCategory("BASICS").background2);
        ThELog.info("Registering Research", new Object[0]);
        ThaumcraftApi.registerResearchLocation(new ResourceLocation("thaumicenergistics", "research/" + ModGlobals.RESEARCH_CATEGORY));
        ScanningManager.addScannableThing((IScanThing)new ScanMod("f_AECORE", "appliedenergistics2"));
        TheorycraftManager.registerCard((Class)CardTinkerAE.class);
        if (AEApi.instance().definitions().blocks().controller().maybeBlock().isPresent()) {
            TheorycraftManager.registerAid((ITheorycraftAid)new AidMEController());
        }
        this.registerArcaneRecipes();
        this.registerInfusionRecipes();
    }
    
    @Override
    public void postInit() {
    }
    
    @Override
    public String getModID() {
        return "thaumcraft";
    }
    
    @Override
    public boolean isRequired() {
        return true;
    }
    
    private void registerArcaneRecipes() {
        final ResourceLocation recipeGroup = new ResourceLocation("");
        final List<ItemStack> certusQuartz = new ArrayList<ItemStack>(Arrays.asList(CraftingHelper.getIngredient((Object)"crystalCertusQuartz").func_193365_a()));
        certusQuartz.add(AEApi.instance().definitions().materials().certusQuartzCrystalCharged().maybeStack(1).orElse(ItemStack.field_190927_a));
        certusQuartz.add(AEApi.instance().definitions().materials().purifiedCertusQuartzCrystal().maybeStack(1).orElse(ItemStack.field_190927_a));
        final List<ItemStack> netherQuartz = new ArrayList<ItemStack>(Arrays.asList(CraftingHelper.getIngredient((Object)"gemQuartz").func_193365_a()));
        netherQuartz.add(AEApi.instance().definitions().materials().purifiedNetherQuartzCrystal().maybeStack(1).orElse(ItemStack.field_190927_a));
        ThEApi.instance().items().coalescenceCore().maybeStack(2).ifPresent(stack -> {
            final ResourceLocation resourceLocation = new ResourceLocation("thaumicenergistics", "coalescence_core");
            new ShapedArcaneRecipe(recipeGroup, "DIGISENTIA", 10, new AspectList(), stack, new Object[] { "SSS", "QFL", "SSS", 'S', new ItemStack(ItemsTC.nuggets, 1, 5), 'Q', Ingredient.func_193369_a((ItemStack[])certusQuartz.toArray(new ItemStack[0])), 'F', AEApi.instance().definitions().materials().fluixDust().maybeStack(1).orElse(ItemStack.field_190927_a), 'L', AEApi.instance().definitions().materials().logicProcessor().maybeStack(1).orElse(ItemStack.field_190927_a) });
            final ShapedArcaneRecipe shapedArcaneRecipe;
            ThaumcraftApi.addArcaneCraftingRecipe(resourceLocation, (IArcaneRecipe)shapedArcaneRecipe);
            return;
        });
        ThEApi.instance().items().diffusionCore().maybeStack(2).ifPresent(stack -> {
            final ResourceLocation resourceLocation2 = new ResourceLocation("thaumicenergistics", "diffusion_core");
            new ShapedArcaneRecipe(recipeGroup, "DIGISENTIA", 10, new AspectList(), stack, new Object[] { "SSS", "QFL", "SSS", 'S', new ItemStack(ItemsTC.nuggets, 1, 5), 'Q', Ingredient.func_193369_a((ItemStack[])netherQuartz.toArray(new ItemStack[0])), 'F', AEApi.instance().definitions().materials().fluixDust().maybeStack(1).orElse(ItemStack.field_190927_a), 'L', AEApi.instance().definitions().materials().logicProcessor().maybeStack(1).orElse(ItemStack.field_190927_a) });
            final ShapedArcaneRecipe shapedArcaneRecipe2;
            ThaumcraftApi.addArcaneCraftingRecipe(resourceLocation2, (IArcaneRecipe)shapedArcaneRecipe2);
            return;
        });
        ThEApi.instance().items().essentiaComponent1k().maybeStack(1).ifPresent(stack -> {
            final ResourceLocation resourceLocation3 = new ResourceLocation("thaumicenergistics", "essentia_component_1k");
            new ShapedArcaneRecipe(recipeGroup, "ESSENTIASTORAGE1k", 10, new AspectList(), stack, new Object[] { "SQS", "QPQ", "SQS", 'S', ItemsTC.salisMundus, 'Q', Ingredient.func_193369_a((ItemStack[])certusQuartz.toArray(new ItemStack[0])), 'P', AEApi.instance().definitions().materials().logicProcessor().maybeStack(1).orElse(ItemStack.field_190927_a) });
            final ShapedArcaneRecipe shapedArcaneRecipe3;
            ThaumcraftApi.addArcaneCraftingRecipe(resourceLocation3, (IArcaneRecipe)shapedArcaneRecipe3);
            this.addFakeCrafting(new ResourceLocation("thaumicenergistics", "cells/essentia_cell_1k"));
            return;
        });
        ThEApi.instance().items().essentiaComponent4k().maybeStack(1).ifPresent(stack -> {
            final ResourceLocation resourceLocation4 = new ResourceLocation("thaumicenergistics", "essentia_component_4k");
            new ShapedArcaneRecipe(recipeGroup, "ESSENTIASTORAGE4k", 10, new AspectList(), stack, new Object[] { "SPS", "CGC", "SCS", 'S', ItemsTC.salisMundus, 'C', ThEApi.instance().items().essentiaComponent1k().maybeStack(1).orElse(ItemStack.field_190927_a), 'P', AEApi.instance().definitions().materials().calcProcessor().maybeStack(1).orElse(ItemStack.field_190927_a), 'G', AEApi.instance().definitions().blocks().quartzGlass().maybeBlock().orElse(Blocks.field_150359_w) });
            final ShapedArcaneRecipe shapedArcaneRecipe4;
            ThaumcraftApi.addArcaneCraftingRecipe(resourceLocation4, (IArcaneRecipe)shapedArcaneRecipe4);
            this.addFakeCrafting(new ResourceLocation("thaumicenergistics", "cells/essentia_cell_4k"));
            return;
        });
        ThEApi.instance().items().essentiaComponent16k().maybeStack(1).ifPresent(stack -> {
            final ResourceLocation resourceLocation5 = new ResourceLocation("thaumicenergistics", "essentia_component_16k");
            new ShapedArcaneRecipe(recipeGroup, "ESSENTIASTORAGE16k", 10, new AspectList(), stack, new Object[] { "SPS", "CGC", "SCS", 'S', ItemsTC.salisMundus, 'C', ThEApi.instance().items().essentiaComponent4k().maybeStack(1).orElse(ItemStack.field_190927_a), 'P', AEApi.instance().definitions().materials().engProcessor().maybeStack(1).orElse(ItemStack.field_190927_a), 'G', AEApi.instance().definitions().blocks().quartzGlass().maybeBlock().orElse(Blocks.field_150359_w) });
            final ShapedArcaneRecipe shapedArcaneRecipe5;
            ThaumcraftApi.addArcaneCraftingRecipe(resourceLocation5, (IArcaneRecipe)shapedArcaneRecipe5);
            return;
        });
        ThEApi.instance().items().essentiaComponent64k().maybeStack(1).ifPresent(stack -> {
            final ResourceLocation resourceLocation6 = new ResourceLocation("thaumicenergistics", "essentia_component_64k");
            new ShapedArcaneRecipe(recipeGroup, "ESSENTIASTORAGE64k", 10, new AspectList(), stack, new Object[] { "SPS", "CGC", "SCS", 'S', ItemsTC.salisMundus, 'C', ThEApi.instance().items().essentiaComponent16k().maybeStack(1).orElse(ItemStack.field_190927_a), 'P', AEApi.instance().definitions().materials().engProcessor().maybeStack(1).orElse(ItemStack.field_190927_a), 'G', AEApi.instance().definitions().blocks().quartzGlass().maybeBlock().orElse(Blocks.field_150359_w) });
            final ShapedArcaneRecipe shapedArcaneRecipe6;
            ThaumcraftApi.addArcaneCraftingRecipe(resourceLocation6, (IArcaneRecipe)shapedArcaneRecipe6);
            this.addFakeCrafting(new ResourceLocation("thaumicenergistics", "cells/essentia_cell_64k"));
            return;
        });
        ThEApi.instance().items().essentiaExportBus().maybeStack(1).ifPresent(stack -> {
            final ResourceLocation resourceLocation7 = new ResourceLocation("thaumicenergistics", "essentia_export_bus");
            new ShapedArcaneRecipe(recipeGroup, "ESSENTIABUSES", 20, new AspectList(), stack, new Object[] { "ICI", "STS", 'S', ItemsTC.salisMundus, 'C', ThEApi.instance().items().coalescenceCore().maybeStack(1).orElse(ItemStack.field_190927_a), 'I', "ingotIron", 'T', BlocksTC.tube });
            final ShapedArcaneRecipe shapedArcaneRecipe7;
            ThaumcraftApi.addArcaneCraftingRecipe(resourceLocation7, (IArcaneRecipe)shapedArcaneRecipe7);
            return;
        });
        ThEApi.instance().items().essentiaImportBus().maybeStack(1).ifPresent(stack -> {
            final ResourceLocation resourceLocation8 = new ResourceLocation("thaumicenergistics", "essentia_import_bus");
            new ShapedArcaneRecipe(recipeGroup, "ESSENTIABUSES", 20, new AspectList(), stack, new Object[] { "SCS", "ITI", 'S', ItemsTC.salisMundus, 'C', ThEApi.instance().items().diffusionCore().maybeStack(1).orElse(ItemStack.field_190927_a), 'I', "ingotIron", 'T', BlocksTC.tube });
            final ShapedArcaneRecipe shapedArcaneRecipe8;
            ThaumcraftApi.addArcaneCraftingRecipe(resourceLocation8, (IArcaneRecipe)shapedArcaneRecipe8);
            return;
        });
        ThEApi.instance().items().essentiaStorageBus().maybeItem().ifPresent(item -> {
            final ResourceLocation resourceLocation9 = new ResourceLocation("thaumicenergistics", "essentia_storage_bus");
            new ShapelessArcaneRecipe(recipeGroup, "ESSENTIABUSES", 20, new AspectList(), item, new Object[] { Ingredient.func_193369_a(new ItemStack[] { AEApi.instance().definitions().blocks().iface().maybeStack(1).orElse(ItemStack.field_190927_a), AEApi.instance().definitions().parts().iface().maybeStack(1).orElse(ItemStack.field_190927_a) }), Blocks.field_150331_J, Blocks.field_150320_F, ItemsTC.salisMundus });
            final ShapelessArcaneRecipe shapelessArcaneRecipe;
            ThaumcraftApi.addArcaneCraftingRecipe(resourceLocation9, (IArcaneRecipe)shapelessArcaneRecipe);
            return;
        });
        ThEApi.instance().items().essentiaTerminal().maybeItem().ifPresent(essentia -> {
            final ResourceLocation resourceLocation10 = new ResourceLocation("thaumicenergistics", "essentia_terminal");
            new ShapelessArcaneRecipe(recipeGroup, "ESSENTIATERMINAL", 25, new AspectList(), essentia, new Object[] { ItemsTC.salisMundus, ThEApi.instance().items().diffusionCore().maybeStack(1).orElse(ItemStack.field_190927_a), ThEApi.instance().items().coalescenceCore().maybeStack(1).orElse(ItemStack.field_190927_a), AEApi.instance().definitions().materials().logicProcessor().maybeStack(1).orElse(ItemStack.field_190927_a), "itemIlluminatedPanel" });
            final ShapelessArcaneRecipe shapelessArcaneRecipe2;
            ThaumcraftApi.addArcaneCraftingRecipe(resourceLocation10, (IArcaneRecipe)shapelessArcaneRecipe2);
            return;
        });
        ThEApi.instance().items().arcaneTerminal().maybeItem().ifPresent(arcane -> {
            final ResourceLocation resourceLocation11 = new ResourceLocation("thaumicenergistics", "arcane_terminal");
            new ShapelessArcaneRecipe(recipeGroup, "ARCANETERMINAL", 50, new AspectList(), arcane, new Object[] { AEApi.instance().definitions().parts().terminal().maybeStack(1).orElse(ItemStack.field_190927_a), BlocksTC.arcaneWorkbench, AEApi.instance().definitions().materials().calcProcessor().maybeStack(1).orElse(ItemStack.field_190927_a) });
            final ShapelessArcaneRecipe shapelessArcaneRecipe3;
            ThaumcraftApi.addArcaneCraftingRecipe(resourceLocation11, (IArcaneRecipe)shapelessArcaneRecipe3);
            return;
        });
        ThEApi.instance().items().upgradeArcane().maybeItem().ifPresent(upgrade -> {
            final ResourceLocation resourceLocation12 = new ResourceLocation("thaumicenergistics", "upgrade_arcane");
            new ShapelessArcaneRecipe(recipeGroup, "WORKBENCHCHARGER", 25, new AspectList(), upgrade, new Object[] { AEApi.instance().definitions().materials().advCard().maybeStack(1).orElse(ItemStack.field_190927_a), BlocksTC.arcaneWorkbenchCharger });
            final ShapelessArcaneRecipe shapelessArcaneRecipe4;
            ThaumcraftApi.addArcaneCraftingRecipe(resourceLocation12, (IArcaneRecipe)shapelessArcaneRecipe4);
        });
    }
    
    private void registerInfusionRecipes() {
        ThEApi.instance().blocks().infusionProvider().maybeStack(1).ifPresent(stack -> {
            final ResourceLocation resourceLocation = new ResourceLocation("thaumicenergistics", "infusion_provider");
            new InfusionRecipe("INFUSIONPROVIDER", (Object)stack, 2, new AspectList().add(Aspect.MECHANISM, 25).add(Aspect.MAGIC, 25).add(Aspect.EXCHANGE, 20), AEApi.instance().definitions().blocks().iface().maybeBlock().orElseThrow(() -> new NullPointerException("Missing interface block for recipe")), new Object[] { ThEApi.instance().items().coalescenceCore().maybeStack(1).orElse(ItemStack.field_190927_a), ItemsTC.salisMundus, ThEApi.instance().items().coalescenceCore().maybeStack(1).orElse(ItemStack.field_190927_a), ItemsTC.salisMundus });
            final InfusionRecipe infusionRecipe;
            ThaumcraftApi.addInfusionCraftingRecipe(resourceLocation, infusionRecipe);
        });
    }
    
    private void addFakeCrafting(final ResourceLocation resourceLocation) {
        final IForgeRegistryEntry entry = ForgeUtil.getRegistryEntry(IRecipe.class, resourceLocation);
        Preconditions.checkNotNull((Object)entry);
        ThaumcraftApi.addFakeCraftingRecipe(entry.getRegistryName(), (Object)entry);
    }
}

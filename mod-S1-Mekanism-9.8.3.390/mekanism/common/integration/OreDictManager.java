// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration;

import java.util.Arrays;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.inventory.InventoryCrafting;
import mekanism.common.world.DummyWorld;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.common.Optional;
import net.minecraft.nbt.NBTTagCompound;
import ic2.api.recipe.Recipes;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import mekanism.api.infuse.InfuseType;
import java.util.Iterator;
import net.minecraft.item.crafting.FurnaceRecipes;
import mekanism.common.Mekanism;
import java.util.function.Consumer;
import mekanism.api.gas.GasRegistry;
import mekanism.common.Resource;
import mekanism.api.infuse.InfuseObject;
import mekanism.api.infuse.InfuseRegistry;
import net.minecraft.block.BlockPlanks;
import net.minecraft.init.Blocks;
import mekanism.api.gas.GasStack;
import mekanism.common.MekanismFluids;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import mekanism.common.config.MekanismConfig;
import mekanism.common.MekanismItems;
import net.minecraft.init.Items;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.util.StackUtils;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.event.RegistryEvent;
import java.util.List;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "mekanism")
public final class OreDictManager
{
    private static final List<String> minorCompatIngot;
    private static final List<String> minorCompatGem;
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public static void init(final RegistryEvent.Register<IRecipe> event) {
        addLogRecipes();
        for (ItemStack plank : OreDictionary.getOres("plankWood", false)) {
            plank = StackUtils.size(plank, 1);
            if (!RecipeHandler.Recipe.PRECISION_SAWMILL.containsRecipe(plank)) {
                RecipeHandler.addPrecisionSawmillRecipe(plank, new ItemStack(Items.field_151055_y, 6), new ItemStack(MekanismItems.Sawdust), MekanismConfig.current().general.sawdustChancePlank.val());
            }
            RecipeHandler.addPRCRecipe(plank, new FluidStack(FluidRegistry.WATER, 20), new GasStack(MekanismFluids.Oxygen, 20), ItemStack.field_190927_a, new GasStack(MekanismFluids.Hydrogen, 20), 0.0, 30);
        }
        for (ItemStack slab : OreDictionary.getOres("slabWood", false)) {
            slab = StackUtils.size(slab, 1);
            if (!RecipeHandler.Recipe.PRECISION_SAWMILL.containsRecipe(slab)) {
                RecipeHandler.addPrecisionSawmillRecipe(slab, new ItemStack(Items.field_151055_y, 3), new ItemStack(MekanismItems.Sawdust), MekanismConfig.current().general.sawdustChancePlank.val() / 2.0);
            }
            RecipeHandler.addPRCRecipe(slab, new FluidStack(FluidRegistry.WATER, 10), new GasStack(MekanismFluids.Oxygen, 10), ItemStack.field_190927_a, new GasStack(MekanismFluids.Hydrogen, 10), 0.0, 15);
        }
        for (ItemStack stick : OreDictionary.getOres("stickWood", false)) {
            stick = StackUtils.size(stick, 1);
            if (!RecipeHandler.Recipe.PRECISION_SAWMILL.containsRecipe(stick)) {
                RecipeHandler.addPrecisionSawmillRecipe(stick, new ItemStack(MekanismItems.Sawdust));
            }
            RecipeHandler.addPRCRecipe(stick, new FluidStack(FluidRegistry.WATER, 4), new GasStack(MekanismFluids.Oxygen, 4), ItemStack.field_190927_a, new GasStack(MekanismFluids.Hydrogen, 4), 0.0, 6);
        }
        for (final ItemStack ore : OreDictionary.getOres("oreNetherSteel", false)) {
            RecipeHandler.addEnrichmentChamberRecipe(StackUtils.size(ore, 1), new ItemStack(MekanismItems.OtherDust, 4, 1));
        }
        List<ItemStack> oreDict = (List<ItemStack>)OreDictionary.getOres("itemRubber", false);
        if (oreDict.size() > 0) {
            final ItemStack itemRubber = StackUtils.size(oreDict.get(0), 1);
            for (final ItemStack rubber : OreDictionary.getOres("woodRubber", false)) {
                RecipeHandler.addPrecisionSawmillRecipe(StackUtils.size(rubber, 1), new ItemStack(Blocks.field_150344_f, BlockPlanks.EnumType.JUNGLE.func_176839_a(), 4), itemRubber, 1.0);
            }
        }
        for (ItemStack sulfur : OreDictionary.getOres("dustSulfur", false)) {
            sulfur = StackUtils.size(sulfur, 1);
            RecipeHandler.addChemicalOxidizerRecipe(sulfur, new GasStack(MekanismFluids.SulfurDioxide, 100));
            RecipeHandler.addEnrichmentChamberRecipe(sulfur, new ItemStack(Items.field_151016_H));
        }
        for (final ItemStack salt : OreDictionary.getOres("dustSalt", false)) {
            RecipeHandler.addChemicalOxidizerRecipe(StackUtils.size(salt, 1), new GasStack(MekanismFluids.Brine, 15));
        }
        for (ItemStack dust : OreDictionary.getOres("dustRefinedObsidian", false)) {
            dust = StackUtils.size(dust, 1);
            RecipeHandler.addOsmiumCompressorRecipe(dust, new ItemStack(MekanismItems.Ingot, 1, 0));
            RecipeHandler.addEnrichmentChamberRecipe(dust, new ItemStack(MekanismItems.CompressedObsidian));
            InfuseRegistry.registerInfuseObject(dust, new InfuseObject(InfuseRegistry.get("OBSIDIAN"), 10));
        }
        for (final Resource resource : Resource.values()) {
            for (final ItemStack clump : OreDictionary.getOres("clump" + resource.getName(), false)) {
                RecipeHandler.addCrusherRecipe(StackUtils.size(clump, 1), new ItemStack(MekanismItems.DirtyDust, 1, resource.ordinal()));
            }
            for (final ItemStack shard : OreDictionary.getOres("shard" + resource.getName(), false)) {
                RecipeHandler.addPurificationChamberRecipe(StackUtils.size(shard, 1), new ItemStack(MekanismItems.Clump, 1, resource.ordinal()));
            }
            for (final ItemStack crystal : OreDictionary.getOres("crystal" + resource.getName(), false)) {
                RecipeHandler.addChemicalInjectionChamberRecipe(StackUtils.size(crystal, 1), MekanismFluids.HydrogenChloride, new ItemStack(MekanismItems.Shard, 1, resource.ordinal()));
            }
            for (final ItemStack dust2 : OreDictionary.getOres("dustDirty" + resource.getName(), false)) {
                RecipeHandler.addEnrichmentChamberRecipe(StackUtils.size(dust2, 1), new ItemStack(MekanismItems.Dust, 1, resource.ordinal()));
            }
            for (final ItemStack ore2 : OreDictionary.getOres("ore" + resource.getName(), false)) {
                RecipeHandler.addEnrichmentChamberRecipe(StackUtils.size(ore2, 1), new ItemStack(MekanismItems.Dust, 2, resource.ordinal()));
                RecipeHandler.addPurificationChamberRecipe(StackUtils.size(ore2, 1), new ItemStack(MekanismItems.Clump, 3, resource.ordinal()));
                RecipeHandler.addChemicalInjectionChamberRecipe(StackUtils.size(ore2, 1), MekanismFluids.HydrogenChloride, new ItemStack(MekanismItems.Shard, 4, resource.ordinal()));
                RecipeHandler.addChemicalDissolutionChamberRecipe(StackUtils.size(ore2, 1), new GasStack(GasRegistry.getGas(resource.getName()), 1000));
            }
            for (final ItemStack ingot : OreDictionary.getOres("ingot" + resource.getName(), false)) {
                RecipeHandler.addCrusherRecipe(StackUtils.size(ingot, 1), new ItemStack(MekanismItems.Dust, 1, resource.ordinal()));
            }
            oreDict = (List<ItemStack>)OreDictionary.getOres("ore" + resource.getName(), false);
            if (oreDict.size() > 0) {
                final ItemStack ore3 = StackUtils.size(oreDict.get(0), 1);
                for (final ItemStack dust3 : OreDictionary.getOres("dust" + resource.getName(), false)) {
                    RecipeHandler.addCombinerRecipe(StackUtils.size(dust3, 8), new ItemStack(Blocks.field_150347_e), ore3);
                }
            }
        }
        OreDictManager.minorCompatIngot.forEach(OreDictManager::addStandardOredictMetal);
        OreDictManager.minorCompatGem.forEach(OreDictManager::addStandardOredictGem);
        oreDict = (List<ItemStack>)OreDictionary.getOres("dustYellorium", false);
        if (oreDict.size() > 0) {
            final ItemStack dustYellorium = StackUtils.size(oreDict.get(0), 2);
            for (final ItemStack ore4 : OreDictionary.getOres("oreYellorite", false)) {
                RecipeHandler.addEnrichmentChamberRecipe(StackUtils.size(ore4, 1), dustYellorium);
            }
        }
        oreDict = (List<ItemStack>)OreDictionary.getOres("dustNetherQuartz", false);
        if (oreDict.size() > 0) {
            final ItemStack dustNeterQuartz = StackUtils.size(oreDict.get(0), 1);
            for (final ItemStack gem : OreDictionary.getOres("gemQuartz", false)) {
                RecipeHandler.addCrusherRecipe(StackUtils.size(gem, 1), dustNeterQuartz);
            }
        }
        oreDict = (List<ItemStack>)OreDictionary.getOres("oreQuartz", false);
        if (oreDict.size() > 0) {
            final ItemStack oreQuartz = StackUtils.size(oreDict.get(0), 1);
            oreDict = (List<ItemStack>)OreDictionary.getOres("dustQuartz", false);
            if (oreDict.size() > 0) {
                for (final ItemStack dust4 : oreDict) {
                    RecipeHandler.addCombinerRecipe(StackUtils.size(dust4, 8), new ItemStack(Blocks.field_150347_e), oreQuartz);
                }
            }
            else {
                for (final ItemStack gem : OreDictionary.getOres("gemQuartz", false)) {
                    RecipeHandler.addCombinerRecipe(StackUtils.size(gem, 8), new ItemStack(Blocks.field_150347_e), oreQuartz);
                }
            }
        }
        oreDict = (List<ItemStack>)OreDictionary.getOres("gemQuartz", false);
        if (oreDict.size() > 0) {
            ItemStack gemQuartz = StackUtils.size(oreDict.get(0), 1);
            for (final ItemStack dust4 : OreDictionary.getOres("dustNetherQuartz", false)) {
                RecipeHandler.addEnrichmentChamberRecipe(StackUtils.size(dust4, 1), gemQuartz);
            }
            gemQuartz = StackUtils.size(gemQuartz, 6);
            for (final ItemStack ore4 : OreDictionary.getOres("oreQuartz", false)) {
                RecipeHandler.addEnrichmentChamberRecipe(StackUtils.size(ore4, 1), gemQuartz);
            }
        }
        oreDict = (List<ItemStack>)OreDictionary.getOres("dustLapis", false);
        if (oreDict.size() > 0) {
            final ItemStack dustLapis = StackUtils.size(oreDict.get(0), 1);
            for (final ItemStack gem : OreDictionary.getOres("gemLapis", false)) {
                RecipeHandler.addCrusherRecipe(StackUtils.size(gem, 1), dustLapis);
            }
        }
        oreDict = (List<ItemStack>)OreDictionary.getOres("oreLapis", false);
        if (oreDict.size() > 0) {
            final ItemStack oreLapis = StackUtils.size(oreDict.get(0), 1);
            oreDict = (List<ItemStack>)OreDictionary.getOres("dustLapis", false);
            if (oreDict.size() > 0) {
                for (final ItemStack dust4 : oreDict) {
                    RecipeHandler.addCombinerRecipe(StackUtils.size(dust4, 16), new ItemStack(Blocks.field_150347_e), oreLapis);
                }
            }
            else {
                for (final ItemStack gem : OreDictionary.getOres("gemLapis", false)) {
                    RecipeHandler.addCombinerRecipe(StackUtils.size(gem, 16), new ItemStack(Blocks.field_150347_e), oreLapis);
                }
            }
        }
        oreDict = (List<ItemStack>)OreDictionary.getOres("gemLapis", false);
        if (oreDict.size() > 0) {
            ItemStack gemLapis = StackUtils.size(oreDict.get(0), 1);
            for (final ItemStack dust4 : OreDictionary.getOres("dustLapis", false)) {
                RecipeHandler.addEnrichmentChamberRecipe(StackUtils.size(dust4, 1), gemLapis);
            }
            gemLapis = StackUtils.size(gemLapis, 12);
            for (final ItemStack ore4 : OreDictionary.getOres("oreLapis", false)) {
                RecipeHandler.addEnrichmentChamberRecipe(StackUtils.size(ore4, 1), gemLapis);
            }
        }
        oreDict = (List<ItemStack>)OreDictionary.getOres("oreRedstone", false);
        if (oreDict.size() > 0) {
            final ItemStack oreRedstone = StackUtils.size(oreDict.get(0), 1);
            for (final ItemStack dust4 : OreDictionary.getOres("dustRedstone", false)) {
                RecipeHandler.addCombinerRecipe(StackUtils.size(dust4, 16), new ItemStack(Blocks.field_150347_e), oreRedstone);
            }
        }
        oreDict = (List<ItemStack>)OreDictionary.getOres("dustRedstone", false);
        if (oreDict.size() > 0) {
            final ItemStack dustRedstone = StackUtils.size(oreDict.get(0), 12);
            for (final ItemStack ore4 : OreDictionary.getOres("oreRedstone", false)) {
                RecipeHandler.addEnrichmentChamberRecipe(StackUtils.size(ore4, 1), dustRedstone);
            }
        }
        for (final ItemStack ore : OreDictionary.getOres("oreCoal", false)) {
            RecipeHandler.addEnrichmentChamberRecipe(StackUtils.size(ore, 1), new ItemStack(Items.field_151044_h, 2));
        }
        oreDict = (List<ItemStack>)OreDictionary.getOres("oreAmethyst", false);
        if (oreDict.size() > 0) {
            final ItemStack oreAmethyst = StackUtils.size(oreDict.get(0), 1);
            oreDict = (List<ItemStack>)OreDictionary.getOres("dustAmethyst", false);
            if (oreDict.size() > 0) {
                for (final ItemStack dust4 : oreDict) {
                    RecipeHandler.addCombinerRecipe(StackUtils.size(dust4, 3), new ItemStack(Blocks.field_150377_bs), oreAmethyst);
                }
            }
            else {
                for (final ItemStack gem : OreDictionary.getOres("gemAmethyst", false)) {
                    RecipeHandler.addCombinerRecipe(StackUtils.size(gem, 3), new ItemStack(Blocks.field_150377_bs), oreAmethyst);
                }
            }
        }
        oreDict = (List<ItemStack>)OreDictionary.getOres("gemAmethyst", false);
        if (oreDict.size() > 0) {
            final ItemStack gemAmethyst = StackUtils.size(oreDict.get(0), 2);
            for (final ItemStack ore4 : OreDictionary.getOres("oreAmethyst", false)) {
                RecipeHandler.addEnrichmentChamberRecipe(StackUtils.size(ore4, 1), gemAmethyst);
            }
        }
        oreDict = (List<ItemStack>)OreDictionary.getOres("oreApatite", false);
        if (oreDict.size() > 0) {
            final ItemStack oreApatite = StackUtils.size(oreDict.get(0), 1);
            oreDict = (List<ItemStack>)OreDictionary.getOres("dustApatite", false);
            if (oreDict.size() > 0) {
                for (final ItemStack dust4 : oreDict) {
                    RecipeHandler.addCombinerRecipe(StackUtils.size(dust4, 6), new ItemStack(Blocks.field_150347_e), oreApatite);
                }
            }
            else {
                for (final ItemStack gem : OreDictionary.getOres("gemApatite", false)) {
                    RecipeHandler.addCombinerRecipe(StackUtils.size(gem, 6), new ItemStack(Blocks.field_150347_e), oreApatite);
                }
            }
        }
        oreDict = (List<ItemStack>)OreDictionary.getOres("gemApatite", false);
        if (oreDict.size() > 0) {
            final ItemStack gemApatite = StackUtils.size(oreDict.get(0), 4);
            for (final ItemStack ore4 : OreDictionary.getOres("oreApatite", false)) {
                RecipeHandler.addEnrichmentChamberRecipe(StackUtils.size(ore4, 1), gemApatite);
            }
        }
        final InfuseType tinInfuseType = InfuseRegistry.get("TIN");
        for (final ItemStack ingot2 : OreDictionary.getOres("ingotCopper", false)) {
            RecipeHandler.addMetallurgicInfuserRecipe(tinInfuseType, 10, StackUtils.size(ingot2, 3), new ItemStack(MekanismItems.Ingot, 4, 2));
        }
        for (final ItemStack ingot2 : OreDictionary.getOres("ingotRefinedObsidian", false)) {
            RecipeHandler.addCrusherRecipe(StackUtils.size(ingot2, 1), new ItemStack(MekanismItems.OtherDust, 1, 5));
        }
        final InfuseType redstoneInfuseType = InfuseRegistry.get("REDSTONE");
        for (final ItemStack ingot3 : OreDictionary.getOres("ingotOsmium", false)) {
            RecipeHandler.addMetallurgicInfuserRecipe(redstoneInfuseType, 10, StackUtils.size(ingot3, 1), new ItemStack(MekanismItems.ControlCircuit, 1, 0));
        }
        for (final ItemStack ingot3 : OreDictionary.getOres("ingotRedstone", false)) {
            RecipeHandler.addCrusherRecipe(StackUtils.size(ingot3, 1), new ItemStack(Items.field_151137_ax));
        }
        for (final ItemStack ingot3 : OreDictionary.getOres("ingotRefinedGlowstone", false)) {
            RecipeHandler.addCrusherRecipe(StackUtils.size(ingot3, 1), new ItemStack(Items.field_151114_aO));
        }
        oreDict = (List<ItemStack>)OreDictionary.getOres("dustBronze", false);
        if (oreDict.size() > 0) {
            final ItemStack dustBronze = StackUtils.size(oreDict.get(0), 1);
            RecipeHandler.addCrusherRecipe(new ItemStack(MekanismItems.Ingot, 1, 2), dustBronze);
        }
        if (Mekanism.hooks.IC2Loaded) {
            addIC2BronzeRecipe();
        }
        oreDict = (List<ItemStack>)OreDictionary.getOres("ingotSilver", false);
        if (oreDict.size() > 0) {
            final ItemStack ingotSilver = StackUtils.size(oreDict.get(0), 1);
            FurnaceRecipes.func_77602_a().func_151394_a(new ItemStack(MekanismItems.Dust, 1, Resource.SILVER.ordinal()), ingotSilver, 0.0f);
        }
        oreDict = (List<ItemStack>)OreDictionary.getOres("ingotLead", false);
        if (oreDict.size() > 0) {
            final ItemStack ingotLead = StackUtils.size(oreDict.get(0), 1);
            FurnaceRecipes.func_77602_a().func_151394_a(new ItemStack(MekanismItems.Dust, 1, Resource.LEAD.ordinal()), ingotLead, 0.0f);
        }
        oreDict = (List<ItemStack>)OreDictionary.getOres("dustCoal", false);
        if (oreDict.size() > 0) {
            final ItemStack dustCoal = StackUtils.size(oreDict.get(0), 1);
            RecipeHandler.addCrusherRecipe(new ItemStack(Items.field_151044_h), dustCoal);
            for (ItemStack dust5 : oreDict) {
                dust5 = StackUtils.size(dust5, 1);
                RecipeHandler.addEnrichmentChamberRecipe(dust5, new ItemStack(Items.field_151044_h));
                RecipeHandler.addPRCRecipe(dust5, new FluidStack(FluidRegistry.WATER, 100), new GasStack(MekanismFluids.Oxygen, 100), new ItemStack(MekanismItems.OtherDust, 1, 3), new GasStack(MekanismFluids.Hydrogen, 100), 0.0, 100);
            }
        }
        oreDict = (List<ItemStack>)OreDictionary.getOres("dustCharcoal", false);
        if (oreDict.size() > 0) {
            final ItemStack dustCharcoal = StackUtils.size(oreDict.get(0), 1);
            RecipeHandler.addCrusherRecipe(new ItemStack(Items.field_151044_h, 1, 1), dustCharcoal);
            for (ItemStack dust5 : oreDict) {
                dust5 = StackUtils.size(dust5, 1);
                RecipeHandler.addEnrichmentChamberRecipe(dust5, new ItemStack(Items.field_151044_h, 1, 1));
                RecipeHandler.addPRCRecipe(dust5, new FluidStack(FluidRegistry.WATER, 100), new GasStack(MekanismFluids.Oxygen, 100), new ItemStack(MekanismItems.OtherDust, 1, 3), new GasStack(MekanismFluids.Hydrogen, 100), 0.0, 100);
            }
        }
        oreDict = (List<ItemStack>)OreDictionary.getOres("dustSaltpeter", false);
        if (oreDict.size() > 0) {
            final ItemStack dustSaltpeter = StackUtils.size(oreDict.get(0), 1);
            RecipeHandler.addCrusherRecipe(new ItemStack(Items.field_151016_H), dustSaltpeter);
            for (final ItemStack dust5 : oreDict) {
                RecipeHandler.addEnrichmentChamberRecipe(StackUtils.size(dust5, 1), new ItemStack(Items.field_151016_H));
            }
        }
        oreDict = (List<ItemStack>)OreDictionary.getOres("itemSilicon", false);
        if (oreDict.size() > 0) {
            final ItemStack itemSilicon = StackUtils.size(oreDict.get(0), 1);
            for (final ItemStack sand : OreDictionary.getOres("sand", false)) {
                RecipeHandler.addCrusherRecipe(StackUtils.size(sand, 1), itemSilicon);
            }
        }
        for (final ItemStack ingot3 : OreDictionary.getOres("ingotSteel", false)) {
            RecipeHandler.addCrusherRecipe(StackUtils.size(ingot3, 1), new ItemStack(MekanismItems.OtherDust, 1, 1));
        }
        for (final ItemStack dust6 : OreDictionary.getOres("dustLithium", false)) {
            RecipeHandler.addChemicalOxidizerRecipe(StackUtils.size(dust6, 1), new GasStack(MekanismFluids.Lithium, 100));
        }
        final InfuseType diamondInfuseType = InfuseRegistry.get("DIAMOND");
        for (final ItemStack dust5 : OreDictionary.getOres("dustObsidian", false)) {
            RecipeHandler.addCombinerRecipe(StackUtils.size(dust5, 4), new ItemStack(Blocks.field_150347_e), new ItemStack(Blocks.field_150343_Z));
            RecipeHandler.addMetallurgicInfuserRecipe(diamondInfuseType, 10, StackUtils.size(dust5, 1), new ItemStack(MekanismItems.OtherDust, 1, 5));
        }
        for (final ItemStack dust5 : OreDictionary.getOres("dustDiamond", false)) {
            InfuseRegistry.registerInfuseObject(StackUtils.size(dust5, 1), new InfuseObject(diamondInfuseType, 10));
        }
        for (final ItemStack dust5 : OreDictionary.getOres("dustTin", false)) {
            InfuseRegistry.registerInfuseObject(StackUtils.size(dust5, 1), new InfuseObject(tinInfuseType, 10));
        }
        for (final ItemStack sapling : OreDictionary.getOres("treeSapling", false)) {
            if (sapling.func_77952_i() == 0 || sapling.func_77952_i() == 32767) {
                RecipeHandler.addCrusherRecipe(new ItemStack(sapling.func_77973_b(), 1, 32767), new ItemStack(MekanismItems.BioFuel, 2));
            }
        }
        for (final ItemStack coal : OreDictionary.getOres("blockCoal", false)) {
            RecipeHandler.addPRCRecipe(StackUtils.size(coal, 1), new FluidStack(FluidRegistry.WATER, 1000), new GasStack(MekanismFluids.Oxygen, 1000), new ItemStack(MekanismItems.OtherDust, 9, 3), new GasStack(MekanismFluids.Hydrogen, 1000), 0.0, 900);
        }
        for (final ItemStack coal : OreDictionary.getOres("blockCharcoal", false)) {
            RecipeHandler.addPRCRecipe(StackUtils.size(coal, 1), new FluidStack(FluidRegistry.WATER, 1000), new GasStack(MekanismFluids.Oxygen, 1000), new ItemStack(MekanismItems.OtherDust, 9, 3), new GasStack(MekanismFluids.Hydrogen, 1000), 0.0, 900);
        }
        for (final ItemStack sawdust : OreDictionary.getOres("dustWood", false)) {
            RecipeHandler.addEnrichmentChamberRecipe(StackUtils.size(sawdust, 8), new ItemStack(Items.field_151044_h, 1, 1));
            RecipeHandler.addPRCRecipe(StackUtils.size(sawdust, 1), new FluidStack(FluidRegistry.WATER, 20), new GasStack(MekanismFluids.Oxygen, 20), ItemStack.field_190927_a, new GasStack(MekanismFluids.Hydrogen, 20), 0.0, 30);
        }
    }
    
    @Optional.Method(modid = "ic2")
    private static void addIC2BronzeRecipe() {
        Recipes.macerator.addRecipe(Recipes.inputFactory.forOreDict("ingotBronze"), (NBTTagCompound)null, false, new ItemStack[] { StackUtils.size((ItemStack)OreDictionary.getOres("dustBronze", false).get(0), 1) });
    }
    
    private static void addLogRecipes() {
        final Container tempContainer = new Container() {
            public boolean func_75145_c(@Nonnull final EntityPlayer player) {
                return false;
            }
        };
        DummyWorld dummyWorld = null;
        try {
            dummyWorld = new DummyWorld();
        }
        catch (final Exception ex) {}
        final InventoryCrafting tempCrafting = new InventoryCrafting(tempContainer, 3, 3);
        for (int i = 1; i < 9; ++i) {
            tempCrafting.func_70299_a(i, ItemStack.field_190927_a);
        }
        for (final ItemStack logEntry : OreDictionary.getOres("logWood", false)) {
            if (logEntry.func_77952_i() == 32767) {
                for (int j = 0; j < 16; ++j) {
                    addSawmillLog(tempCrafting, new ItemStack(logEntry.func_77973_b(), 1, j), dummyWorld);
                }
            }
            else {
                addSawmillLog(tempCrafting, StackUtils.size(logEntry, 1), dummyWorld);
            }
            RecipeHandler.addPRCRecipe(StackUtils.size(logEntry, 1), new FluidStack(FluidRegistry.WATER, 100), new GasStack(MekanismFluids.Oxygen, 100), ItemStack.field_190927_a, new GasStack(MekanismFluids.Hydrogen, 100), 0.0, 150);
        }
    }
    
    private static void addSawmillLog(final InventoryCrafting tempCrafting, final ItemStack log, final DummyWorld world) {
        tempCrafting.func_70299_a(0, log);
        final IRecipe matchingRecipe = CraftingManager.func_192413_b(tempCrafting, (World)world);
        final ItemStack resultEntry = (matchingRecipe != null) ? matchingRecipe.func_77571_b() : ItemStack.field_190927_a;
        if (!resultEntry.func_190926_b()) {
            RecipeHandler.addPrecisionSawmillRecipe(log, StackUtils.size(resultEntry, 6), new ItemStack(MekanismItems.Sawdust), MekanismConfig.current().general.sawdustChanceLog.val());
        }
    }
    
    public static void addStandardOredictMetal(final String suffix) {
        final NonNullList<ItemStack> dusts = (NonNullList<ItemStack>)OreDictionary.getOres("dust" + suffix, false);
        final NonNullList<ItemStack> ores = (NonNullList<ItemStack>)OreDictionary.getOres("ore" + suffix, false);
        if (dusts.size() > 0) {
            for (final ItemStack ore : ores) {
                RecipeHandler.addEnrichmentChamberRecipe(StackUtils.size(ore, 1), StackUtils.size((ItemStack)dusts.get(0), 2));
            }
            for (final ItemStack ingot : OreDictionary.getOres("ingot" + suffix, false)) {
                RecipeHandler.addCrusherRecipe(StackUtils.size(ingot, 1), StackUtils.size((ItemStack)dusts.get(0), 1));
            }
        }
        if (ores.size() > 0) {
            for (final ItemStack dust : dusts) {
                RecipeHandler.addCombinerRecipe(StackUtils.size(dust, 8), new ItemStack(Blocks.field_150347_e), StackUtils.size((ItemStack)ores.get(0), 1));
            }
        }
    }
    
    public static void addStandardOredictGem(final String suffix) {
        final NonNullList<ItemStack> gems = (NonNullList<ItemStack>)OreDictionary.getOres("gem" + suffix, false);
        final NonNullList<ItemStack> dusts = (NonNullList<ItemStack>)OreDictionary.getOres("dust" + suffix, false);
        final NonNullList<ItemStack> ores = (NonNullList<ItemStack>)OreDictionary.getOres("ore" + suffix, false);
        if (gems.size() > 0) {
            for (final ItemStack ore : ores) {
                RecipeHandler.addEnrichmentChamberRecipe(StackUtils.size(ore, 1), StackUtils.size((ItemStack)gems.get(0), 2));
            }
        }
        if (dusts.size() > 0) {
            for (final ItemStack gem : gems) {
                RecipeHandler.addEnrichmentChamberRecipe(StackUtils.size((ItemStack)dusts.get(0), 1), StackUtils.size(gem, 1));
                RecipeHandler.addCrusherRecipe(StackUtils.size(gem, 1), StackUtils.size((ItemStack)dusts.get(0), 1));
            }
        }
        if (ores.size() > 0) {
            final ItemStack ore2 = StackUtils.size((ItemStack)ores.get(0), 1);
            final ItemStack base = new ItemStack(Blocks.field_150347_e);
            if (dusts.size() > 0) {
                for (final ItemStack dust : dusts) {
                    RecipeHandler.addCombinerRecipe(StackUtils.size(dust, 3), base, ore2);
                }
            }
            else {
                for (final ItemStack gem2 : gems) {
                    RecipeHandler.addCombinerRecipe(StackUtils.size(gem2, 3), base, ore2);
                }
            }
        }
    }
    
    static {
        minorCompatIngot = Arrays.asList("Aluminum", "Draconium", "Iridium", "Mithril", "Nickel", "Platinum", "Uranium");
        minorCompatGem = Arrays.asList("Amber", "Diamond", "Emerald", "Malachite", "Peridot", "Ruby", "Sapphire", "Tanzanite", "Topaz");
    }
}

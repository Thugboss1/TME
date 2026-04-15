// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.recipe;

import appeng.api.definitions.IDefinitions;
import appeng.api.features.IInscriberRegistry;
import io.github.phantamanta44.threng.recipe.component.ItemEnergyInput;
import io.github.phantamanta44.libnine.util.tuple.IPair;
import io.github.phantamanta44.libnine.recipe.input.ItemStackInput;
import io.github.phantamanta44.libnine.recipe.output.ItemStackOutput;
import io.github.phantamanta44.threng.recipe.component.TriItemInput;
import io.github.phantamanta44.libnine.util.tuple.ITriple;
import io.github.phantamanta44.libnine.recipe.IRecipeList;
import java.util.Arrays;
import io.github.phantamanta44.libnine.util.helper.ItemUtils;
import io.github.phantamanta44.libnine.recipe.IRcp;
import io.github.phantamanta44.libnine.util.IDisplayableMatcher;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import io.github.phantamanta44.libnine.util.helper.OreDictUtils;
import java.util.stream.Stream;
import net.minecraft.item.crafting.FurnaceRecipes;
import io.github.phantamanta44.threng.item.ItemMaterial;
import java.util.Collection;
import java.util.Collections;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import appeng.api.features.InscriberProcessType;
import appeng.api.AEApi;
import io.github.phantamanta44.libnine.InitMe;
import io.github.phantamanta44.libnine.recipe.IRecipeManager;
import io.github.phantamanta44.libnine.LibNine;

public class ThrEngRecipes
{
    @InitMe
    public static void registerRecipeTypes() {
        final IRecipeManager recipeManager = LibNine.PROXY.getRecipeManager();
        recipeManager.addType((Class)AggRecipe.class);
        recipeManager.addType((Class)PurifyRecipe.class);
        recipeManager.addType((Class)EtchRecipe.class);
        recipeManager.addType((Class)EnergizeRecipe.class);
    }
    
    public static void addRecipes() {
        final IRecipeManager recipeManager = LibNine.PROXY.getRecipeManager();
        final IRecipeList<ITriple<ItemStack, ItemStack, ItemStack>, TriItemInput, ItemStackOutput, AggRecipe> aggRecipes = (IRecipeList<ITriple<ItemStack, ItemStack, ItemStack>, TriItemInput, ItemStackOutput, AggRecipe>)recipeManager.getRecipeList((Class)AggRecipe.class);
        final IRecipeList<ItemStack, ItemStackInput, ItemStackOutput, PurifyRecipe> purifyRecipes = (IRecipeList<ItemStack, ItemStackInput, ItemStackOutput, PurifyRecipe>)recipeManager.getRecipeList((Class)PurifyRecipe.class);
        final IRecipeList<ITriple<ItemStack, ItemStack, ItemStack>, TriItemInput, ItemStackOutput, EtchRecipe> etchRecipes = (IRecipeList<ITriple<ItemStack, ItemStack, ItemStack>, TriItemInput, ItemStackOutput, EtchRecipe>)recipeManager.getRecipeList((Class)EtchRecipe.class);
        final IRecipeList<IPair<ItemStack, Integer>, ItemEnergyInput, ItemStackOutput, EnergizeRecipe> energizeRecipes = (IRecipeList<IPair<ItemStack, Integer>, ItemEnergyInput, ItemStackOutput, EnergizeRecipe>)recipeManager.getRecipeList((Class)EnergizeRecipe.class);
        final IInscriberRegistry inscriber = AEApi.instance().registries().inscriber();
        final IDefinitions defs = AEApi.instance().definitions();
        defs.materials().skyDust().maybeStack(1).ifPresent(sd -> inscriber.addRecipe(inscriber.builder().withProcessType(InscriberProcessType.PRESS).withInputs((Collection)Collections.singleton(new ItemStack(Items.field_151042_j))).withTopOptional(ItemMaterial.Type.STEEL_PROCESS_DUST.newStack(1)).withBottomOptional(sd).withOutput(ItemMaterial.Type.STEEL_PROCESS_INGOT.newStack(1)).build()));
        FurnaceRecipes.func_77602_a().func_151394_a(ItemMaterial.Type.STEEL_PROCESS_INGOT.newStack(1), ItemMaterial.Type.FLUIX_STEEL.newStack(1), 0.0f);
        aggRecipes.add((IRcp)new AggRecipe((Collection<IDisplayableMatcher<ItemStack>>)Stream.of(new String[] { "dustCoal", "dustFluix", "ingotIron" }).map((Function<? super String, ?>)OreDictUtils::matchesOredict).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), ItemMaterial.Type.FLUIX_STEEL.newStack(1)));
        aggRecipes.add((IRcp)new AggRecipe((Collection<IDisplayableMatcher<ItemStack>>)Stream.of(new String[] { "dustCoal", "dustFluix", "itemSilicon" }).map((Function<? super String, ?>)OreDictUtils::matchesOredict).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), ItemMaterial.Type.STEEL_PROCESS_DUST.newStack(1)));
        defs.materials().fluixCrystal().maybeStack(2).ifPresent(fc -> defs.materials().certusQuartzCrystalCharged().maybeStack(1).ifPresent(ccq -> {
            new AggRecipe((Collection<IDisplayableMatcher<ItemStack>>)Arrays.asList(OreDictUtils.matchesOredict("gemQuartz"), OreDictUtils.matchesOredict("dustRedstone"), ItemUtils.matchesWithWildcard(ccq)), fc);
            final AggRecipe aggRecipe;
            aggRecipes.add((IRcp)aggRecipe);
        }));
        defs.materials().skyDust().maybeStack(1).ifPresent(sd -> {
            new AggRecipe((Collection<IDisplayableMatcher<ItemStack>>)Arrays.asList(OreDictUtils.matchesOredict("gemDiamond"), ItemUtils.matchesWithWildcard(sd), OreDictUtils.matchesOredict("dustEnderPearl")), ItemMaterial.Type.SPACE_GEM.newStack(1));
            final AggRecipe aggRecipe2;
            aggRecipes.add((IRcp)aggRecipe2);
            return;
        });
        defs.materials().skyDust().maybeStack(1).ifPresent(sd -> defs.materials().matterBall().maybeStack(1).ifPresent(mb -> {
            new AggRecipe((Collection<IDisplayableMatcher<ItemStack>>)Arrays.asList(ItemUtils.matchesWithWildcard(sd), ItemUtils.matchesWithWildcard(mb), ItemUtils.matchesWithWildcard(ItemMaterial.Type.STEEL_PROCESS_DUST.newStack(1))), ItemMaterial.Type.SPEC_CORE.newStack(1));
            final AggRecipe aggRecipe3;
            aggRecipes.add((IRcp)aggRecipe3);
        }));
        defs.materials().purifiedCertusQuartzCrystal().maybeStack(2).ifPresent(pcq -> defs.materials().certusQuartzCrystal().maybeStack(1).ifPresent(cq -> purifyRecipes.add((IRcp)new PurifyRecipe((IDisplayableMatcher<ItemStack>)ItemUtils.matchesWithWildcard(cq), pcq))));
        defs.materials().purifiedNetherQuartzCrystal().maybeStack(2).ifPresent(pnq -> {
            new PurifyRecipe((IDisplayableMatcher<ItemStack>)ItemUtils.matchesWithWildcard(new ItemStack(Items.field_151128_bU)), pnq);
            final PurifyRecipe purifyRecipe;
            purifyRecipes.add((IRcp)purifyRecipe);
            return;
        });
        defs.materials().purifiedFluixCrystal().maybeStack(2).ifPresent(pfq -> defs.materials().fluixCrystal().maybeStack(1).ifPresent(fq -> purifyRecipes.add((IRcp)new PurifyRecipe((IDisplayableMatcher<ItemStack>)ItemUtils.matchesWithWildcard(fq), pfq))));
        defs.materials().logicProcessor().maybeStack(1).ifPresent(lp -> etchRecipes.add((IRcp)new EtchRecipe((IDisplayableMatcher<ItemStack>)OreDictUtils.matchesOredict("ingotGold"), lp)));
        defs.materials().calcProcessor().maybeStack(1).ifPresent(cp -> etchRecipes.add((IRcp)new EtchRecipe((IDisplayableMatcher<ItemStack>)OreDictUtils.matchesOredict("crystalPureCertusQuartz"), cp)));
        defs.materials().engProcessor().maybeStack(1).ifPresent(ep -> etchRecipes.add((IRcp)new EtchRecipe((IDisplayableMatcher<ItemStack>)OreDictUtils.matchesOredict("gemDiamond"), ep)));
        etchRecipes.add((IRcp)new EtchRecipe((IDisplayableMatcher<ItemStack>)ItemUtils.matchesWithWildcard(ItemMaterial.Type.SPACE_GEM.newStack(1)), ItemMaterial.Type.PARALLEL_PROCESSOR.newStack(1)));
        etchRecipes.add((IRcp)new EtchRecipe((IDisplayableMatcher<ItemStack>)ItemUtils.matchesWithWildcard(ItemMaterial.Type.SPEC_CORE_64.newStack(1)), ItemMaterial.Type.SPEC_PROCESSOR.newStack(1)));
        defs.materials().certusQuartzCrystalCharged().maybeStack(1).ifPresent(ccq -> energizeRecipes.add((IRcp)new EnergizeRecipe((IDisplayableMatcher<ItemStack>)OreDictUtils.matchesOredict("crystalCertusQuartz"), 12000, ccq)));
        defs.materials().skyDust().maybeStack(1).ifPresent(sd -> defs.blocks().skyStoneBlock().maybeStack(1).ifPresent(ss -> purifyRecipes.add((IRcp)new PurifyRecipe((IDisplayableMatcher<ItemStack>)ItemUtils.matchesWithWildcard(ss), sd))));
        defs.materials().enderDust().maybeStack(1).ifPresent(ed -> purifyRecipes.add((IRcp)new PurifyRecipe((IDisplayableMatcher<ItemStack>)OreDictUtils.matchesOredict("enderpearl"), ed)));
        defs.materials().flour().maybeStack(1).ifPresent(f -> purifyRecipes.add((IRcp)new PurifyRecipe((IDisplayableMatcher<ItemStack>)OreDictUtils.matchesOredict("cropWheat"), f)));
    }
}

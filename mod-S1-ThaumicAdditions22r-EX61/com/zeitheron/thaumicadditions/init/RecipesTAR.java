// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.init;

import java.util.HashMap;
import com.zeitheron.hammercore.utils.ArrayHelper;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.ArrayList;
import com.zeitheron.thaumicadditions.api.blueprint.BlueprintBuilder;
import com.zeitheron.thaumicadditions.items.seed.ItemVisSeeds;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import thaumcraft.api.crafting.CrucibleRecipe;
import thaumcraft.api.crafting.IThaumcraftRecipe;
import thaumcraft.api.crafting.IArcaneRecipe;
import thaumcraft.api.crafting.ShapedArcaneRecipe;
import com.zeitheron.thaumicadditions.recipes.ingr.NBTRespectfulIngredient;
import java.util.Iterator;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.crafting.InfusionRecipe;
import com.zeitheron.thaumicadditions.items.ItemSealSymbol;
import com.zeitheron.thaumicadditions.tiles.TileAuraCharger;
import com.zeitheron.thaumicadditions.api.AspectUtil;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.item.crafting.Ingredient;
import com.zeitheron.thaumicadditions.recipes.RecipeDisenchant;
import com.zeitheron.thaumicadditions.recipes.RecipeRemovePhantomInk;
import com.zeitheron.thaumicadditions.recipes.RecipeApplyPhantomInk;
import com.zeitheron.thaumicadditions.recipes.RecipePaintSeal;
import com.zeitheron.thaumicadditions.recipes.RecipeClearSalt;
import com.zeitheron.thaumicadditions.recipes.RecipeApplySalt;
import com.zeitheron.thaumicadditions.recipes.RecipeMixSalts;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.block.Block;
import com.zeitheron.thaumicadditions.config.ConfigsTAR;
import net.minecraft.item.ItemStack;
import thaumcraft.api.items.ItemsTC;
import net.minecraft.init.Items;
import com.zeitheron.thaumicadditions.api.RecipesFluxConcentrator;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraft.init.Blocks;
import com.zeitheron.hammercore.utils.OnetimeCaller;
import net.minecraft.item.Item;
import java.util.Map;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.hammercore.utils.recipes.helper.RegisterRecipes;
import com.zeitheron.hammercore.utils.recipes.helper.RecipeRegistry;

@RegisterRecipes(modid = "thaumadditions")
public class RecipesTAR extends RecipeRegistry
{
    public static final ResourceLocation crystalBlockRecipeIDFake;
    public static final List<ResourceLocation> crystalBlockRecipes;
    public static final ResourceLocation visSeedsRecipeIDFake;
    public static final List<ResourceLocation> visSeedsRecipes;
    public static final ResourceLocation sealSymbolRecipeIDFake;
    public static final List<ResourceLocation> sealSymbolRecipes;
    public static final Map<Item, List<ResourceLocation>> FAKE_RECIPE_MAP;
    public static OnetimeCaller init;
    public static OnetimeCaller postInit;
    private static RecipesTAR instance;
    static ResourceLocation defaultGroup;
    
    public RecipesTAR() {
        RecipesTAR.instance = this;
        RecipesTAR.init = new OnetimeCaller(this::init);
        RecipesTAR.postInit = new OnetimeCaller(this::postInit);
    }
    
    private void init() {
        this.infusing();
        this.arcaneCrafting();
        this.crucible();
        this.multiblock();
        RecipesFluxConcentrator.handle(Blocks.field_150338_P.func_176223_P(), RecipesFluxConcentrator.output(BlocksTC.vishroom.func_176223_P()));
        RecipesFluxConcentrator.handle(Blocks.field_150337_Q.func_176223_P(), RecipesFluxConcentrator.output(BlocksTC.vishroom.func_176223_P()));
    }
    
    private void postInit() {
        this.postAspects();
    }
    
    public void crafting() {
        this.shaped(Items.field_151128_bU, new Object[] { "sss", "sss", "sss", 's', new ItemStack(ItemsTC.nuggets, 1, 9) });
        this.shapeless((Item)ItemsTAR.ADAMINITE_INGOT, new Object[] { ItemsTAR.ADAMINITE_NUGGET, ItemsTAR.ADAMINITE_NUGGET, ItemsTAR.ADAMINITE_NUGGET, ItemsTAR.ADAMINITE_NUGGET, ItemsTAR.ADAMINITE_NUGGET, ItemsTAR.ADAMINITE_NUGGET, ItemsTAR.ADAMINITE_NUGGET, ItemsTAR.ADAMINITE_NUGGET });
        this.shapeless((Item)ItemsTAR.MITHRILLIUM_INGOT, new Object[] { ItemsTAR.MITHRILLIUM_NUGGET, ItemsTAR.MITHRILLIUM_NUGGET, ItemsTAR.MITHRILLIUM_NUGGET, ItemsTAR.MITHRILLIUM_NUGGET, ItemsTAR.MITHRILLIUM_NUGGET, ItemsTAR.MITHRILLIUM_NUGGET, ItemsTAR.MITHRILLIUM_NUGGET, ItemsTAR.MITHRILLIUM_NUGGET, ItemsTAR.MITHRILLIUM_NUGGET });
        this.shapeless(new ItemStack((Item)ItemsTAR.ADAMINITE_NUGGET, 8), new Object[] { ItemsTAR.ADAMINITE_INGOT });
        this.shapeless(new ItemStack((Item)ItemsTAR.MITHRILLIUM_NUGGET, 9), new Object[] { ItemsTAR.MITHRILLIUM_INGOT });
        if (ConfigsTAR.rewritable) {
            this.shapeless(new ItemStack((Item)ItemsTAR.KNOWLEDGE_TOME), new Object[] { new ItemStack((Item)ItemsTAR.KNOWLEDGE_TOME) });
        }
        this.shaped(new ItemStack((Item)ItemsTAR.MITHRILLIUM_PLATE, 3), new Object[] { "ppp", 'p', ItemsTAR.MITHRILLIUM_INGOT });
        this.shaped(new ItemStack((Item)ItemsTAR.ADAMINITE_PLATE, 3), new Object[] { "ppp", 'p', ItemsTAR.ADAMINITE_INGOT });
        this.shaped(new ItemStack((Item)ItemsTAR.MITHMINITE_PLATE, 3), new Object[] { "ppp", 'p', ItemsTAR.MITHMINITE_INGOT });
        this.shaped(new ItemStack((Block)BlocksTAR.THAUMIC_LECTERN), new Object[] { "mtm", "www", " w ", 'w', new ItemStack((Block)BlocksTC.slabGreatwood), 'm', "ingotThaumium", 't', new ItemStack(ItemsTC.thaumonomicon) });
        this.shaped(new ItemStack((Block)BlocksTAR.ESSENTIA_SINK), new Object[] { "lvl", "igt", "isi", 'l', new ItemStack(ItemsTC.jarBrace), 'v', new ItemStack(BlocksTC.tubeValve), 'i', "plateIron", 'g', new ItemStack(BlocksTC.tableWood), 't', new ItemStack(BlocksTC.tube), 's', new ItemStack((Block)BlocksTC.slabGreatwood) });
        this.recipe((IRecipe)new RecipeMixSalts().setRegistryName(new ResourceLocation(this.getMod(), "essence_salt.mix")));
        this.recipe((IRecipe)new RecipeApplySalt().setRegistryName(new ResourceLocation(this.getMod(), "essence_salt.apply")));
        this.recipe((IRecipe)new RecipeClearSalt().setRegistryName(new ResourceLocation(this.getMod(), "essence_salt.remove")));
        this.recipe((IRecipe)new RecipePaintSeal());
        this.recipe((IRecipe)new RecipeApplyPhantomInk().setRegistryName(new ResourceLocation(this.getMod(), "phantom_ink.apply")));
        this.recipe((IRecipe)new RecipeRemovePhantomInk().setRegistryName(new ResourceLocation(this.getMod(), "phantom_ink.remove")));
        this.recipe((IRecipe)new RecipeDisenchant().setRegistryName(new ResourceLocation(this.getMod(), "disenchant")));
    }
    
    private void infusing() {
        final Ingredient primordialPearl = Ingredient.func_193367_a(ItemsTC.primordialPearl);
        addInfusionRecipe("mithrillium_ingot", new ItemStack((Item)ItemsTAR.MITHRILLIUM_INGOT), "TAR_MITHRILLIUM", 5, new ItemStack(ItemsTC.ingots, 1, 1), new AspectList().add(Aspect.CRYSTAL, 30).add(Aspect.ENERGY, 15).add(Aspect.ELDRITCH, 10).add(Aspect.METAL, 30).add(Aspect.MAGIC, 10), new ItemStack(ItemsTC.amber), new ItemStack(ItemsTC.alumentum), new ItemStack(ItemsTC.quicksilver), new ItemStack(ItemsTC.fabric), new ItemStack(ItemsTC.salisMundus), new ItemStack(ItemsTC.amber), new ItemStack(ItemsTC.alumentum), new ItemStack(ItemsTC.quicksilver), new ItemStack(ItemsTC.fabric), new ItemStack(ItemsTC.salisMundus));
        addInfusionRecipe("adaminite_ingot", new ItemStack((Item)ItemsTAR.ADAMINITE_INGOT), "TAR_ADAMINITE", 10, new ItemStack((Item)ItemsTAR.MITHRILLIUM_INGOT), new AspectList().add(Aspect.LIFE, 100).add(Aspect.ALCHEMY, 30).add(Aspect.EXCHANGE, 40).add(Aspect.METAL, 40).add(Aspect.SOUL, 120).add(Aspect.MAGIC, 100).add(KnowledgeTAR.DRACO, 20).add(KnowledgeTAR.INFERNUM, 100).add(KnowledgeTAR.VISUM, 20), new ItemStack(Items.field_151156_bN), new ItemStack(ItemsTC.fabric), primordialPearl, new ItemStack(Items.field_151156_bN));
        addInfusionRecipe("mithminite_ingot", new ItemStack((Item)ItemsTAR.MITHMINITE_INGOT), "TAR_MITHMINITE", 8, new ItemStack((Item)ItemsTAR.ADAMINITE_INGOT), new AspectList().add(KnowledgeTAR.CAELES, 10).add(Aspect.METAL, 60).add(Aspect.LIFE, 90).add(Aspect.MAGIC, 120), new ItemStack((Item)ItemsTAR.MITHRILLIUM_INGOT), new ItemStack(ItemsTC.quicksilver), new ItemStack((Item)ItemsTAR.MITHRILLIUM_INGOT), new ItemStack(ItemsTC.quicksilver));
        addInfusionRecipe("mithminite_jar", new ItemStack((Block)BlocksTAR.MITHMINITE_JAR), "TAR_MITHMINITE_JAR", 7, new ItemStack((Block)BlocksTAR.ADAMINITE_JAR), new AspectList().add(KnowledgeTAR.CAELES, 16).add(Aspect.ALCHEMY, 32).add(Aspect.EXCHANGE, 10).add(Aspect.WATER, 40).add(Aspect.VOID, 30), new ItemStack((Item)ItemsTAR.MITHMINITE_INGOT), new ItemStack(ItemsTC.amber), new ItemStack(ItemsTC.alumentum), new ItemStack(BlocksTC.jarVoid));
        addInfusionRecipe("aspect_combiner", new ItemStack((Block)BlocksTAR.ASPECT_COMBINER), "TAR_ASPECT_COMBINER", 6, new ItemStack(BlocksTC.centrifuge), new AspectList().add(Aspect.EXCHANGE, 16).add(Aspect.ENTROPY, 30).add(Aspect.ALCHEMY, 20).add(Aspect.MECHANISM, 15), new ItemStack((Item)ItemsTAR.MITHRILLIUM_NUGGET), new ItemStack((Item)ItemsTAR.MITHRILLIUM_NUGGET), new ItemStack((Item)ItemsTAR.MITHRILLIUM_NUGGET), new ItemStack(ItemsTC.mechanismComplex), AspectUtil.crystalEssence(Aspect.EXCHANGE), new ItemStack(ItemsTC.filter), new ItemStack(ItemsTC.plate, 1, 0), new ItemStack(ItemsTC.alumentum));
        addInfusionRecipe("aura_charger", new ItemStack((Block)BlocksTAR.AURA_CHARGER), "TAR_AURA_CHARGER", 8, new ItemStack((Block)BlocksTAR.ASPECT_COMBINER), new AspectList().add(TileAuraCharger.AURA, 20).add(Aspect.MAGIC, 20).add(Aspect.ENERGY, 40), AspectUtil.crystalEssence(TileAuraCharger.AURA), new ItemStack((Item)ItemsTAR.ADAMINITE_NUGGET), new ItemStack((Item)ItemsTAR.ADAMINITE_NUGGET), new ItemStack(ItemsTC.mechanismComplex), new ItemStack((Item)ItemsTAR.ADAMINITE_NUGGET), new ItemStack((Item)ItemsTAR.ADAMINITE_NUGGET));
        addInfusionRecipe("crystal_crusher", new ItemStack((Block)BlocksTAR.CRYSTAL_CRUSHER), "TAR_CRYSTAL_CRUSHER", 3, new ItemStack(ItemsTC.mechanismComplex), new AspectList().add(Aspect.CRAFT, 20).add(KnowledgeTAR.EXITIUM, 20).add(Aspect.TOOL, 20), AspectUtil.crystalEssence(Aspect.AIR), AspectUtil.crystalEssence(Aspect.EARTH), AspectUtil.crystalEssence(Aspect.FIRE), AspectUtil.crystalEssence(Aspect.WATER), AspectUtil.crystalEssence(Aspect.ORDER), AspectUtil.crystalEssence(Aspect.ENTROPY), new ItemStack(ItemsTC.plate, 1, 2), new ItemStack(ItemsTC.plate, 1, 2), new ItemStack(ItemsTC.plate, 1, 2), new ItemStack((Block)BlocksTC.slabArcaneStone), new ItemStack((Block)BlocksTC.slabArcaneStone), new ItemStack((Block)BlocksTC.slabArcaneStone), new ItemStack((Item)ItemsTAR.SALT_ESSENCE), new ItemStack((Item)ItemsTAR.SALT_ESSENCE));
        addInfusionRecipe("crystal_bore", new ItemStack((Block)BlocksTAR.CRYSTAL_BORE), "TAR_CRYSTAL_BORE", 5, new ItemStack(ItemsTC.morphicResonator), new AspectList().add(KnowledgeTAR.EXITIUM, 20).add(Aspect.EARTH, 10).add(Aspect.ENTROPY, 30), new ItemStack(BlocksTC.stoneArcane), new ItemStack(ItemsTC.plate), new ItemStack(BlocksTC.stoneArcane), new ItemStack(ItemsTC.plate), new ItemStack(BlocksTC.stoneArcane), new ItemStack(ItemsTC.mechanismComplex));
        addInfusionRecipe("enchanted_golden_apple", new ItemStack(Items.field_151153_ao, 1, 1), "TAR_ENCHANTED_GOLDEN_APPLE", 6, new ItemStack(Items.field_151153_ao, 1, 0), new AspectList().add(Aspect.DESIRE, 10).add(Aspect.LIFE, 5).add(KnowledgeTAR.VISUM, 20), new ItemStack(Blocks.field_150340_R), AspectUtil.crystalEssence(Aspect.DESIRE), new ItemStack(Blocks.field_150340_R), AspectUtil.crystalEssence(Aspect.DESIRE), new ItemStack(Blocks.field_150340_R), AspectUtil.crystalEssence(Aspect.DESIRE), new ItemStack(Blocks.field_150340_R), AspectUtil.crystalEssence(Aspect.DESIRE));
        addInfusionRecipe("puriflower", new ItemStack((Block)BlocksTAR.PURIFLOWER), "TAR_PURIFLOWER", 2, new ItemStack((Block)BlocksTAR.DAWN_TOTEM), new AspectList().add(Aspect.AURA, 10).add(KnowledgeTAR.IMPERIUM, 15).add(Aspect.ORDER, 30).add(Aspect.PLANT, 60), BlocksTC.shimmerleaf, BlocksTC.vishroom, AspectUtil.crystalEssence(Aspect.PLANT), BlocksTC.vishroom);
        addInfusionRecipe("growth_chamber", new ItemStack((Block)BlocksTAR.GROWTH_CHAMBER), "TAR_GROWTH_CHAMBER", 3, BlocksTAR.CRYSTAL_BLOCK, new AspectList().add(Aspect.ORDER, 20).add(Aspect.MECHANISM, 15).add(KnowledgeTAR.IMPERIUM, 10), ItemsTC.amber, new ItemStack(ItemsTC.plate, 1, 2), ItemsTC.morphicResonator, new ItemStack(ItemsTC.plate, 1, 2), ItemsTC.visResonator, new ItemStack(ItemsTC.plate, 1, 2), ItemsTC.mechanismComplex, new ItemStack(ItemsTC.plate, 1, 2));
        addInfusionRecipe("flux_concentrator", new ItemStack((Block)BlocksTAR.FLUX_CONCENTRATOR), "TAR_FLUX_CONCENTRATOR", 2, new ItemStack(ItemsTC.mechanismComplex), new AspectList().add(Aspect.FLUX, 100).add(Aspect.EXCHANGE, 50), new ItemStack(ItemsTC.filter), new ItemStack(ItemsTC.quicksilver), new ItemStack(BlocksTC.bellows), new ItemStack(ItemsTC.quicksilver));
        addInfusionRecipe("arcane_cake", new ItemStack((Block)BlocksTAR.CAKE), "TAR_CAKE", 5, new ItemStack(Items.field_151105_aU), new AspectList().add(Aspect.LIFE, 20).add(Aspect.DESIRE, 30).add(Aspect.MAGIC, 15).add(KnowledgeTAR.VENTUS, 10), new ItemStack(ItemsTC.primordialPearl), new ItemStack(ItemsTC.quicksilver), new ItemStack(ItemsTC.salisMundus), AspectUtil.crystalEssence(KnowledgeTAR.IMPERIUM));
        addInfusionRecipe("chester", new ItemStack((Item)ItemsTAR.CHESTER), "TAR_CHESTER", 2, new ItemStack(BlocksTC.hungryChest), new AspectList().add(KnowledgeTAR.IMPERIUM, 80).add(Aspect.LIFE, 40).add(Aspect.VOID, 20).add(Aspect.MECHANISM, 10), new ItemStack(BlocksTC.plankGreatwood), "ingotThaumium", new ItemStack(BlocksTC.plankGreatwood), new ItemStack(ItemsTC.brain), new ItemStack(BlocksTC.plankGreatwood), new ItemStack(ItemsTC.morphicResonator), new ItemStack(BlocksTC.plankGreatwood), "ingotThaumium");
        addInfusionRecipe("mithrillium_resonator", new ItemStack((Item)ItemsTAR.MITHRILLIUM_RESONATOR), "TAR_MITHRILLIUM", 5, new ItemStack(ItemsTC.morphicResonator), AspectUtil.primals(10).add(KnowledgeTAR.IMPERIUM, 10), new ItemStack((Item)ItemsTAR.MITHRILLIUM_PLATE), new ItemStack(ItemsTC.mechanismComplex), new ItemStack((Item)ItemsTAR.MITHRILLIUM_PLATE), new ItemStack(ItemsTC.mechanismComplex));
        addInfusionRecipe("void_thaumometer", new ItemStack((Item)ItemsTAR.VOID_THAUMOMETER), "TAR_VOID_THAUMOMETER", 4, new ItemStack(ItemsTC.thaumometer), AspectUtil.primals(10).add(Aspect.ELDRITCH, 40).add(Aspect.MIND, 20), new ItemStack(ItemsTC.ingots, 1, 1), new ItemStack(ItemsTC.ingots, 1, 1), new ItemStack(ItemsTC.ingots, 1, 1), new ItemStack(ItemsTC.ingots, 1, 1));
        addInfusionRecipe("wormhole_mirror", new ItemStack((Item)ItemsTAR.WORMHOLE_MIRROR), "TAR_WORMHOLE_MIRROR", 6, new ItemStack(ItemsTC.handMirror), new AspectList().add(Aspect.ELDRITCH, 50).add(KnowledgeTAR.IMPERIUM, 100).add(KnowledgeTAR.VISUM, 80), new ItemStack((Item)ItemsTAR.VOID_THAUMOMETER), new ItemStack(ItemsTC.plate, 1, 3), new ItemStack(ItemsTC.plate, 1, 3));
        addInfusionRecipe("void_elemental_hoe", new ItemStack((Item)ItemsTAR.VOID_ELEMENTAL_HOE), "TAR_VOID_ELEMENTAL_HOE", 6, new ItemStack(ItemsTC.elementalHoe), new AspectList().add(Aspect.ELDRITCH, 40).add(Aspect.PLANT, 80).add(Aspect.LIFE, 50), primordialPearl, new ItemStack(ItemsTC.plate, 1, 3), new ItemStack(ItemsTC.plate, 1, 3));
        addInfusionRecipe("void_crop", new ItemStack((Item)ItemsTAR.VOID_SEED), "TAR_VOID_CROP", 5, new ItemStack(Items.field_151014_N), AspectUtil.primals(20).add(Aspect.DARKNESS, 100).add(KnowledgeTAR.CAELES, 10), primordialPearl, new ItemStack(ItemsTC.voidSeed), new ItemStack(ItemsTC.salisMundus), new ItemStack(ItemsTC.voidSeed), new ItemStack(BlocksTC.metalBlockVoid), new ItemStack(ItemsTC.voidSeed));
        addInfusionRecipe("shadow_enchanter", new ItemStack((Block)BlocksTAR.SHADOW_ENCHANTER), "TAR_SHADOW_ENCHANTER", 10, new ItemStack(Blocks.field_150381_bn), AspectUtil.primals(120).add(Aspect.MIND, 500), new ItemStack((Item)ItemsTAR.MITHRILLIUM_PLATE), "ingotThaumium", new ItemStack((Item)ItemsTAR.MITHRILLIUM_RESONATOR), new ItemStack(ItemsTC.mechanismComplex), new ItemStack((Item)ItemsTAR.MITHRILLIUM_PLATE), "ingotThaumium", new ItemStack((Item)ItemsTAR.MITHRILLIUM_RESONATOR), new ItemStack(ItemsTC.mechanismComplex), new ItemStack((Item)ItemsTAR.DISENCHANT_FABRIC));
        addInfusionRecipe("mithminite_hood", new ItemStack((Item)ItemsTAR.MITHMINITE_HOOD), "TAR_MITHMINITE_HOOD", 10, new ItemStack((Item)ItemsTAR.ADAMINITE_HOOD), new AspectList().add(Aspect.PROTECT, 200).add(KnowledgeTAR.VISUM, 250).add(Aspect.FLUX, 150).add(Aspect.LIGHT, 200).add(Aspect.WATER, 250).add(Aspect.MIND, 250).add(KnowledgeTAR.CAELES, 75), new ItemStack((Item)ItemsTAR.MITHMINITE_FABRIC), new ItemStack((Item)ItemsTAR.MITHMINITE_FABRIC), new ItemStack((Item)ItemsTAR.MITHMINITE_FABRIC), new ItemStack((Item)ItemsTAR.MITHMINITE_FABRIC), new ItemStack((Item)ItemsTAR.MITHMINITE_FABRIC), new ItemStack(BlocksTC.jarBrain), new ItemStack((Item)ItemsTAR.MITHRILLIUM_RESONATOR), new ItemStack(Blocks.field_180398_cJ), new ItemStack((Item)ItemsTAR.FRAGNANT_PENDANT), new ItemStack((Item)ItemsTAR.SEAL_GLOBE), new ItemStack(BlocksTC.lampArcane), new ItemStack(ItemsTC.sanityChecker));
        addInfusionRecipe("mithminite_robe", new ItemStack((Item)ItemsTAR.MITHMINITE_ROBE), "TAR_MITHMINITE_ROBE", 10, new ItemStack((Item)ItemsTAR.ADAMINITE_ROBE), new AspectList().add(Aspect.PROTECT, 200).add(Aspect.LIFE, 250).add(Aspect.FLUX, 150).add(KnowledgeTAR.VENTUS, 200).add(Aspect.FIRE, 250).add(KnowledgeTAR.CAELES, 75), new ItemStack((Item)ItemsTAR.MITHMINITE_FABRIC), new ItemStack((Item)ItemsTAR.MITHMINITE_FABRIC), new ItemStack((Item)ItemsTAR.MITHMINITE_FABRIC), new ItemStack((Item)ItemsTAR.MITHMINITE_FABRIC), new ItemStack((Item)ItemsTAR.MITHMINITE_FABRIC), new ItemStack((Item)ItemsTAR.MITHMINITE_FABRIC), new ItemStack((Item)ItemsTAR.MITHMINITE_FABRIC), new ItemStack((Item)ItemsTAR.MITHMINITE_FABRIC), new ItemStack((Item)ItemsTAR.MITHRILLIUM_RESONATOR), new ItemStack((Item)ItemsTAR.LEVITATION_DEVICE), new ItemStack(Items.field_151153_ao, 1, 1), new ItemStack(ItemsTC.modules, 1, 1));
        addInfusionRecipe("mithminite_belt", new ItemStack((Item)ItemsTAR.MITHMINITE_BELT), "TAR_MITHMINITE_BELT", 10, new ItemStack((Item)ItemsTAR.ADAMINITE_BELT), new AspectList().add(Aspect.PROTECT, 200).add(KnowledgeTAR.FLUCTUS, 250).add(Aspect.FLUX, 150).add(KnowledgeTAR.VENTUS, 200).add(KnowledgeTAR.CAELES, 75), new ItemStack((Item)ItemsTAR.MITHMINITE_FABRIC), new ItemStack((Item)ItemsTAR.MITHMINITE_FABRIC), new ItemStack((Item)ItemsTAR.MITHMINITE_FABRIC), new ItemStack((Item)ItemsTAR.MITHMINITE_FABRIC), new ItemStack((Item)ItemsTAR.MITHRILLIUM_RESONATOR), new ItemStack((Item)ItemsTAR.LEVITATION_DEVICE));
        addInfusionRecipe("mithminite_boots", new ItemStack((Item)ItemsTAR.MITHMINITE_BOOTS), "TAR_MITHMINITE_BOOTS", 10, new ItemStack((Item)ItemsTAR.ADAMINITE_BOOTS), new AspectList().add(Aspect.PROTECT, 200).add(Aspect.AIR, 250).add(Aspect.FLUX, 150).add(KnowledgeTAR.FLUCTUS, 200).add(KnowledgeTAR.CAELES, 75), new ItemStack((Item)ItemsTAR.MITHMINITE_FABRIC), new ItemStack((Item)ItemsTAR.MITHMINITE_FABRIC), new ItemStack((Item)ItemsTAR.MITHMINITE_FABRIC), new ItemStack((Item)ItemsTAR.MITHMINITE_FABRIC), new ItemStack((Item)ItemsTAR.MITHMINITE_FABRIC), new ItemStack((Item)ItemsTAR.MITHRILLIUM_RESONATOR), new ItemStack(ItemsTC.travellerBoots));
        addInfusionRecipe("shadow_beam_staff", new ItemStack((Item)ItemsTAR.SHADOW_BEAM_STAFF), "TAR_SHADOW_BEAM_STAFF", 10, new ItemStack(ItemsTC.visResonator), AspectUtil.primals(50).add(Aspect.ELDRITCH, 500).add(KnowledgeTAR.DRACO, 50), new ItemStack((Item)ItemsTAR.MITHRILLIUM_PLATE), "plateIron", new ItemStack((Item)ItemsTAR.MITHRILLIUM_PLATE), "plateIron", new ItemStack((Item)ItemsTAR.MITHRILLIUM_PLATE), "plateIron");
        addInfusionRecipe("void_anvil", new ItemStack((Block)BlocksTAR.VOID_ANVIL), "TAR_VOID_ANVIL", 7, new ItemStack(Blocks.field_150467_bQ), new AspectList().add(Aspect.ELDRITCH, 200).add(KnowledgeTAR.CAELES, 10), new ItemStack(ItemsTC.plate, 1, 3), new ItemStack(ItemsTC.plate, 1, 3), new ItemStack(BlocksTC.metalBlockVoid), new ItemStack(ItemsTC.plate, 1, 3), new ItemStack(ItemsTC.plate, 1, 3), new ItemStack(BlocksTC.metalBlockVoid), new ItemStack(ItemsTC.plate, 1, 3), new ItemStack(ItemsTC.plate, 1, 3), new ItemStack(BlocksTC.metalBlockVoid), new ItemStack(ItemsTC.plate, 1, 3), new ItemStack(ItemsTC.plate, 1, 3), new ItemStack(BlocksTC.metalBlockVoid));
        addInfusionRecipe("crystal_bag", new ItemStack((Item)ItemsTAR.CRYSTAL_BAG), "TAR_CRYSTAL_BAG", 6, new ItemStack(ItemsTC.focusPouch), AspectUtil.primals(10).add(Aspect.VOID, 50), new ItemStack(BlocksTC.crystalAir), new ItemStack(BlocksTC.crystalEarth), new ItemStack(BlocksTC.crystalEntropy), new ItemStack(BlocksTC.crystalFire), new ItemStack(BlocksTC.crystalOrder), new ItemStack(BlocksTC.crystalTaint), new ItemStack(BlocksTC.crystalWater));
        for (final Aspect a : Aspect.aspects.values()) {
            final InfusionRecipe rec = new InfusionRecipe("TAR_SEAL_SYMBOLS", (Object)ItemSealSymbol.createItem(a, 1), 1, new AspectList().add(a, 10), (Object)AspectUtil.crystalEssence(a), new Object[] { "nuggetGold", "nuggetGold", "nuggetGold", "nuggetGold" });
            final ResourceLocation loc = new ResourceLocation("thaumadditions", a.getTag() + "_seal_symbol");
            RecipesTAR.sealSymbolRecipes.add(loc);
            ThaumcraftApi.addInfusionCraftingRecipe(loc, rec);
        }
        ThaumcraftApi.addFakeCraftingRecipe(RecipesTAR.sealSymbolRecipeIDFake, (Object)RecipesTAR.sealSymbolRecipes);
    }
    
    private void arcaneCrafting() {
        addShapedArcaneRecipe("mithrillium_smelter", "TAR_MITHRILLIUM_SMELTER", 1000, new AspectList().add(Aspect.FIRE, 6).add(Aspect.WATER, 2), new ItemStack((Block)BlocksTAR.MITHRILLIUM_SMELTER), "bsb", "mcm", "mmm", 'b', new ItemStack(ItemsTC.plate, 1, 0), 's', BlocksTC.smelterVoid, 'm', ItemsTAR.MITHRILLIUM_PLATE, 'c', BlocksTC.metalAlchemicalAdvanced);
        addShapedArcaneRecipe("adaminite_smelter", "TAR_ADAMINITE_SMELTER", 1200, new AspectList().add(Aspect.FIRE, 12).add(Aspect.WATER, 6), new ItemStack((Block)BlocksTAR.ADAMINITE_SMELTER), "bsb", "mcm", "mmm", 'b', new ItemStack(ItemsTC.plate, 1, 0), 's', BlocksTAR.MITHRILLIUM_SMELTER, 'm', ItemsTAR.ADAMINITE_PLATE, 'c', BlocksTC.metalAlchemicalAdvanced);
        addShapedArcaneRecipe("mithminite_smelter", "TAR_MITHMINITE_SMELTER", 1500, new AspectList().add(Aspect.FIRE, 24).add(Aspect.WATER, 12), new ItemStack((Block)BlocksTAR.MITHMINITE_SMELTER), "bsb", "mcm", "mmm", 'b', new ItemStack(ItemsTC.plate, 1, 0), 's', BlocksTAR.ADAMINITE_SMELTER, 'm', ItemsTAR.MITHMINITE_PLATE, 'c', BlocksTC.metalAlchemicalAdvanced);
        addShapedArcaneRecipe("brass_jar", "TAR_BRASS_JAR", 7, new AspectList(), new ItemStack((Block)BlocksTAR.BRASS_JAR), "gpg", "gjg", "ggg", 'g', "paneGlass", 'p', new ItemStack(ItemsTC.plate, 1, 0), 'j', BlocksTC.jarNormal);
        addShapedArcaneRecipe("thaumium_jar", "TAR_THAUMIUM_JAR", 15, new AspectList().add(Aspect.WATER, 2), new ItemStack((Block)BlocksTAR.THAUMIUM_JAR), "gpg", "gjg", "ggg", 'g', "paneGlass", 'p', new ItemStack(ItemsTC.plate, 1, 2), 'j', BlocksTAR.BRASS_JAR);
        addShapedArcaneRecipe("eldritch_jar", "TAR_ELDRITCH_JAR", 150, new AspectList().add(Aspect.WATER, 6), new ItemStack((Block)BlocksTAR.ELDRITCH_JAR), "gpg", "gjg", "ggg", 'g', "paneGlass", 'p', new ItemStack(ItemsTC.plate, 1, 3), 'j', BlocksTAR.THAUMIUM_JAR);
        addShapedArcaneRecipe("mithrillium_jar", "TAR_MITHRILLIUM_JAR", 750, new AspectList().add(Aspect.WATER, 12), new ItemStack((Block)BlocksTAR.MITHRILLIUM_JAR), "gpg", "gjg", "ggg", 'g', "paneGlass", 'p', new ItemStack((Item)ItemsTAR.MITHRILLIUM_PLATE), 'j', BlocksTAR.ELDRITCH_JAR);
        addShapedArcaneRecipe("adaminite_jar", "TAR_ADAMINITE_JAR@2", 1000, new AspectList().add(Aspect.WATER, 24), new ItemStack((Block)BlocksTAR.ADAMINITE_JAR), "gpg", "gjg", "ggg", 'g', "paneGlass", 'p', new ItemStack((Item)ItemsTAR.ADAMINITE_PLATE), 'j', BlocksTAR.MITHRILLIUM_JAR);
        addShapedArcaneRecipe("seal", "TAR_SEAL", 50, AspectUtil.primals(1), new ItemStack((Block)BlocksTAR.SEAL, 2), " g ", "gwg", " g ", 'g', "nuggetGold", 'w', new ItemStack(Blocks.field_150325_L, 1, 32767));
        addShapedArcaneRecipe("twilight_totem", "TAR_TOTEMS@2", 50, new AspectList().add(Aspect.ENTROPY, 1).add(Aspect.AIR, 1), new ItemStack((Block)BlocksTAR.TWILIGHT_TOTEM), "sws", "wcw", "sws", 's', BlocksTC.taintLog, 'w', ItemsTC.fabric, 'c', new NBTRespectfulIngredient(new ItemStack[] { AspectUtil.crystalEssence(Aspect.FLUX) }));
        addShapedArcaneRecipe("dawn_totem", "TAR_TOTEMS", 50, new AspectList().add(Aspect.ORDER, 1).add(Aspect.AIR, 1), new ItemStack((Block)BlocksTAR.DAWN_TOTEM), "sws", "wcw", "sws", 's', BlocksTC.plankSilverwood, 'w', new NBTRespectfulIngredient(new ItemStack[] { AspectUtil.crystalEssence(Aspect.AURA) }), 'c', BlocksTC.shimmerleaf);
        addShapedArcaneRecipe("seal_globe", "TAR_SEAL_GLOBE", 100, AspectUtil.primals(1), new ItemStack((Item)ItemsTAR.SEAL_GLOBE), "ggg", "grg", "lcl", 'g', "blockGlass", 'r', ItemsTC.visResonator, 'l', "ingotGold", 'c', new NBTRespectfulIngredient(new ItemStack[] { AspectUtil.crystalEssence(KnowledgeTAR.IMPERIUM) }));
        addShapedArcaneRecipe("fragnant_pendant", "TAR_FRAGNANT_PENDANT", 50, AspectUtil.primals(1), new ItemStack((Item)ItemsTAR.FRAGNANT_PENDANT), " f ", "saf", "mp ", 'f', new ItemStack(ItemsTC.filter), 's', new ItemStack(ItemsTC.salisMundus), 'a', new ItemStack(ItemsTC.baubles, 1, 4), 'm', new ItemStack(ItemsTC.amber), 'p', new ItemStack((Item)ItemsTAR.ODOUR_POWDER));
        addShapedArcaneRecipe("bone_eye", "TAR_CHESTER", 100, new AspectList().add(Aspect.ORDER, 1).add(Aspect.AIR, 1), new ItemStack((Item)ItemsTAR.BONE_EYE), " b ", " eb", "t  ", 'b', Items.field_151128_bU, 'e', Items.field_151070_bp, 't', "ingotThaumium");
        addShapedArcaneRecipe("vis_scribing_tools", "TAR_VIS_SCRIBING_TOOLS", 200, AspectUtil.primals(1), new ItemStack((Item)ItemsTAR.VIS_SCRIBING_TOOLS), " v ", "vtg", " ga", 'v', AspectUtil.crystalEssence(Aspect.MAGIC), 't', new ItemStack(ItemsTC.scribingTools), 'g', "blockGlass", 'a', AspectUtil.phial(Aspect.AURA));
        addShapedArcaneRecipe("adaminite_fabric", "TAR_ADAMINITE_FABRIC", 200, AspectUtil.primals(4), new ItemStack((Item)ItemsTAR.ADAMINITE_FABRIC, 2), "fff", "faf", "fff", 'f', new ItemStack(ItemsTC.fabric), 'a', new ItemStack((Item)ItemsTAR.ADAMINITE_INGOT));
        addShapedArcaneRecipe("mithminite_fabric", "TAR_MITHMINITE_FABRIC", 400, AspectUtil.primals(8), new ItemStack((Item)ItemsTAR.MITHMINITE_FABRIC, 2), " a ", "ama", " a ", 'm', new ItemStack((Item)ItemsTAR.MITHMINITE_INGOT), 'a', new ItemStack((Item)ItemsTAR.ADAMINITE_FABRIC));
        addShapedArcaneRecipe("levitation_device", "TAR_THAUMADDS", 20, new AspectList().add(Aspect.AIR, 5).add(Aspect.ORDER, 2), new ItemStack((Item)ItemsTAR.LEVITATION_DEVICE), "ini", "cmc", "iai", 'i', "plateIron", 'n', "nitor", 'c', new ItemStack(ItemsTC.mechanismComplex), 'm', new ItemStack(BlocksTC.levitator), 'a', new ItemStack(ItemsTC.alumentum));
        addShapedArcaneRecipe("adaminite_hood", "TAR_ADAMINITE_FABRIC", 200, AspectUtil.primals(4), new ItemStack((Item)ItemsTAR.ADAMINITE_HOOD), "fff", "fmf", 'f', new ItemStack((Item)ItemsTAR.ADAMINITE_FABRIC), 'm', new ItemStack((Item)ItemsTAR.MITHRILLIUM_RESONATOR));
        addShapedArcaneRecipe("adaminite_robe", "TAR_ADAMINITE_FABRIC", 200, AspectUtil.primals(4), new ItemStack((Item)ItemsTAR.ADAMINITE_ROBE), "f f", "fmf", "fff", 'f', new ItemStack((Item)ItemsTAR.ADAMINITE_FABRIC), 'm', new ItemStack((Item)ItemsTAR.MITHRILLIUM_RESONATOR));
        addShapedArcaneRecipe("adaminite_belt", "TAR_ADAMINITE_FABRIC", 200, AspectUtil.primals(4), new ItemStack((Item)ItemsTAR.ADAMINITE_BELT), " f ", "fmf", 'f', new ItemStack((Item)ItemsTAR.ADAMINITE_FABRIC), 'm', new ItemStack((Item)ItemsTAR.MITHRILLIUM_RESONATOR));
        addShapedArcaneRecipe("adaminite_boots", "TAR_ADAMINITE_FABRIC", 200, AspectUtil.primals(4), new ItemStack((Item)ItemsTAR.ADAMINITE_BOOTS), "f f", "fmf", 'f', new ItemStack((Item)ItemsTAR.ADAMINITE_FABRIC), 'm', new ItemStack((Item)ItemsTAR.MITHRILLIUM_RESONATOR));
        addShapedArcaneRecipe("essentia_pistol", "TAR_ESSENTIA_PISTOL", 100, new AspectList().add(Aspect.AIR, 1), new ItemStack((Item)ItemsTAR.ESSENTIA_PISTOL), "stt", "gbd", "g  ", 's', new ItemStack(ItemsTC.mechanismSimple), 't', "ingotThaumium", 'g', new ItemStack(BlocksTC.plankGreatwood), 'b', new ItemStack(Blocks.field_150430_aB), 'd', new ItemStack((Block)BlocksTAR.AURA_DISPERSER));
        addShapedArcaneRecipe("disenchant_fabric", "TAR_DISENCHANT_FABRIC", 150, new AspectList().add(Aspect.EARTH, 1), new ItemStack((Item)ItemsTAR.DISENCHANT_FABRIC), " f ", "fsf", " f ", 'f', new ItemStack(ItemsTC.fabric), 's', new ItemStack(ItemsTC.salisMundus));
        for (final Aspect a : Aspect.aspects.values()) {
            final IArcaneRecipe rec = (IArcaneRecipe)new ShapedArcaneRecipe(RecipesTAR.defaultGroup, "TAR_CRYSTAL_BLOCK", 10, new AspectList(), AspectUtil.crystalBlock(a), new Object[] { "ccc", "ccc", "ccc", 'c', new NBTRespectfulIngredient(new ItemStack[] { AspectUtil.crystalEssence(a) }) });
            final ResourceLocation loc = new ResourceLocation("thaumadditions", a.getTag() + "_crystal_block");
            RecipesTAR.crystalBlockRecipes.add(loc);
            ThaumcraftApi.addArcaneCraftingRecipe(loc, rec);
        }
        ThaumcraftApi.addFakeCraftingRecipe(RecipesTAR.crystalBlockRecipeIDFake, (Object)RecipesTAR.crystalBlockRecipes);
    }
    
    private void postAspects() {
        final IThaumcraftRecipe hedge_gunpowder = ThaumcraftApi.getCraftingRecipes().get(new ResourceLocation("thaumcraft:hedge_gunpowder"));
        if (hedge_gunpowder instanceof CrucibleRecipe) {
            final CrucibleRecipe rec = (CrucibleRecipe)hedge_gunpowder;
            final AspectList catal = rec.getAspects();
            if (catal.getAmount(KnowledgeTAR.EXITIUM) <= 0) {
                catal.add(KnowledgeTAR.EXITIUM, 10);
            }
        }
    }
    
    private void crucible() {
        addCrucibleRecipe("crystal_water", "TAR_CRYSTAL_WATER", FluidUtil.getFilledBucket(new FluidStack((Fluid)FluidsTAR.CRYSTAL_WATER, 1000)), new ItemStack(Items.field_151131_as), new AspectList().add(Aspect.CRYSTAL, 10).add(Aspect.DESIRE, 4).add(Aspect.EXCHANGE, 6));
        addCrucibleRecipe("odour_powder", "TAR_FRAGNANT_PENDANT", new ItemStack((Item)ItemsTAR.ODOUR_POWDER, 4), new ItemStack(ItemsTC.bathSalts), new AspectList().add(Aspect.ORDER, 10).add(KnowledgeTAR.EXITIUM, 5).add(KnowledgeTAR.VENTUS, 5));
        addCrucibleRecipe("phantom_ink_phial", "TAR_THAUMADDS", new ItemStack((Item)ItemsTAR.PHANTOM_INK_PHIAL), new ItemStack(ItemsTC.phial), new AspectList().add(KnowledgeTAR.VISUM, 10).add(Aspect.ELDRITCH, 20));
        for (final Aspect a : Aspect.aspects.values()) {
            final CrucibleRecipe cr = new CrucibleRecipe("TAR_VIS_SEEDS", ItemVisSeeds.create(a, 1), (Object)new ItemStack(Items.field_151014_N), new AspectList().add(Aspect.PLANT, 10).add(a, 20));
            final ResourceLocation loc = new ResourceLocation("thaumadditions", a.getTag() + "_vis_seed");
            RecipesTAR.visSeedsRecipes.add(loc);
            ThaumcraftApi.addCrucibleRecipe(loc, cr);
        }
        ThaumcraftApi.addFakeCraftingRecipe(RecipesTAR.visSeedsRecipeIDFake, (Object)RecipesTAR.visSeedsRecipes);
    }
    
    private void multiblock() {
        final BlueprintBuilder b = new BlueprintBuilder(3, 3, 3).center(1, 0, 1);
        for (int x = -1; x < 2; ++x) {
            for (int z = -1; z < 2; ++z) {
                b.part(x, 0, z, BlocksTAR.CRYSTAL_WATER, null);
            }
        }
        b.part(0, 0, 0, new ItemStack(Blocks.field_150348_b), null);
        b.part(0, 1, 0, new ItemStack(BlocksTC.crystalOrder), null);
        ThaumcraftApi.addMultiblockRecipeToCatalog(new ResourceLocation("thaumadditions", "mb.crystal_acceleration"), b.build("TAR_CRYSTAL_WATER", new ItemStack(ItemsTC.crystalEssence)));
    }
    
    private static void addCrucibleRecipe(final String path, final String research, final ItemStack output, final Object catalyst, final AspectList aspects) {
        ThaumcraftApi.addCrucibleRecipe(new ResourceLocation("thaumadditions", path), new CrucibleRecipe(research, output, catalyst, aspects));
    }
    
    private static void addInfusionRecipe(final String path, final Object output, final String research, final int instability, final Object catalyst, final AspectList aspects, final Object... inputs) {
        ThaumcraftApi.addInfusionCraftingRecipe(new ResourceLocation("thaumadditions", path), new InfusionRecipe(research, output, instability, aspects, catalyst, inputs));
    }
    
    private static void addShapedArcaneRecipe(final String path, final String res, final int vis, final AspectList crystals, final ItemStack result, final Object... recipe) {
        ThaumcraftApi.addArcaneCraftingRecipe(new ResourceLocation("thaumadditions", path), (IArcaneRecipe)new ShapedArcaneRecipe(RecipesTAR.defaultGroup, res, vis, crystals, result, recipe));
    }
    
    private static void addShapedArcaneRecipe(final String path, final String res, final int vis, final AspectList crystals, final Item result, final Object... recipe) {
        ThaumcraftApi.addArcaneCraftingRecipe(new ResourceLocation("thaumadditions", path), (IArcaneRecipe)new ShapedArcaneRecipe(RecipesTAR.defaultGroup, res, vis, crystals, result, recipe));
    }
    
    private static void addShapedArcaneRecipe(final String path, final String res, final int vis, final AspectList crystals, final Block result, final Object... recipe) {
        ThaumcraftApi.addArcaneCraftingRecipe(new ResourceLocation("thaumadditions", path), (IArcaneRecipe)new ShapedArcaneRecipe(RecipesTAR.defaultGroup, res, vis, crystals, result, recipe));
    }
    
    public void smelting() {
    }
    
    protected IRecipe recipe(final IRecipe recipe) {
        super.recipe(recipe);
        final Item it = recipe.func_77571_b().func_77973_b();
        List<ResourceLocation> locs = RecipesTAR.FAKE_RECIPE_MAP.get(it);
        if (locs == null) {
            RecipesTAR.FAKE_RECIPE_MAP.put(it, locs = new ArrayList<ResourceLocation>());
        }
        if (!locs.contains(recipe.getRegistryName())) {
            locs.add(recipe.getRegistryName());
        }
        ThaumcraftApi.addFakeCraftingRecipe(recipe.getRegistryName(), (Object)recipe);
        return recipe;
    }
    
    public static String[] getFakeRecipesFor(final Item it) {
        List<ResourceLocation> locs = RecipesTAR.FAKE_RECIPE_MAP.get(it);
        if (locs == null) {
            RecipesTAR.FAKE_RECIPE_MAP.put(it, locs = new ArrayList<ResourceLocation>());
        }
        return locs.stream().map(l -> l.toString()).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()).toArray(new String[locs.size()]);
    }
    
    public static String[] getFakeRecipes(final Item it, final String... appends) {
        return (String[])ArrayHelper.merge((Object[])getFakeRecipesFor(it), (Object[])appends);
    }
    
    public static String[] getFakeRecipesPreAll(final Item[] items, String... prepends) {
        for (final Item i : items) {
            prepends = getFakeRecipesPre(i, prepends);
        }
        return prepends;
    }
    
    public static String[] getFakeRecipesPre(final Item it, final String... prepends) {
        return (String[])ArrayHelper.merge((Object[])prepends, (Object[])getFakeRecipesFor(it));
    }
    
    static {
        crystalBlockRecipeIDFake = new ResourceLocation("thaumadditions", "crystal_block_recipes_all");
        crystalBlockRecipes = new ArrayList<ResourceLocation>();
        visSeedsRecipeIDFake = new ResourceLocation("thaumadditions", "vis_seeds_recipes_all");
        visSeedsRecipes = new ArrayList<ResourceLocation>();
        sealSymbolRecipeIDFake = new ResourceLocation("thaumadditions", "seal_symbol_recipes_all");
        sealSymbolRecipes = new ArrayList<ResourceLocation>();
        FAKE_RECIPE_MAP = new HashMap<Item, List<ResourceLocation>>();
        RecipesTAR.defaultGroup = new ResourceLocation("");
    }
}

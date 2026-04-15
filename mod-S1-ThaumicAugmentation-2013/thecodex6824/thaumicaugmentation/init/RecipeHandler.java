// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.init;

import thaumcraft.common.blocks.basic.BlockPillar;
import net.minecraftforge.fml.common.FMLCommonHandler;
import thaumcraft.api.crafting.IDustTrigger;
import thaumcraft.common.lib.crafting.DustTriggerMultiblock;
import thaumcraft.api.crafting.Part;
import thecodex6824.thaumicaugmentation.api.item.CapabilityBiomeSelector;
import thecodex6824.thaumicaugmentation.api.item.IBiomeSelector;
import thaumcraft.api.crafting.IArcaneRecipe;
import thecodex6824.thaumicaugmentation.common.recipe.ElementalAugmentCraftingRecipe;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import thecodex6824.thaumicaugmentation.api.augment.builder.caster.ICustomCasterAugment;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugment;
import thecodex6824.thaumicaugmentation.api.augment.IAugment;
import thaumcraft.api.crafting.ShapelessArcaneRecipe;
import thaumcraft.api.golems.GolemHelper;
import thecodex6824.thaumicaugmentation.api.augment.builder.caster.CasterAugmentBuilder;
import thaumcraft.api.crafting.CrucibleRecipe;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import thaumcraft.api.blocks.BlocksTC;
import thaumcraft.common.lib.enchantment.EnumInfusionEnchantment;
import thecodex6824.thaumicaugmentation.common.util.MorphicArmorHelper;
import net.minecraft.item.Item;
import thecodex6824.thaumicaugmentation.common.recipe.MorphicArmorBindingRecipe;
import thecodex6824.thaumicaugmentation.api.item.IMorphicTool;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.item.CapabilityMorphicTool;
import thecodex6824.thaumicaugmentation.api.item.IMorphicItem;
import thecodex6824.thaumicaugmentation.common.recipe.MorphicToolBindingRecipe;
import thecodex6824.thaumicaugmentation.common.recipe.FluxSeedGrowthRecipe;
import thaumcraft.api.ThaumcraftApiHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.init.Items;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.crafting.InfusionRecipe;
import thaumcraft.api.items.ItemsTC;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.api.TAItems;
import net.minecraft.util.ResourceLocation;
import java.lang.reflect.Field;

public final class RecipeHandler
{
    private static final Field TRIGGER_RESEARCH;
    
    private RecipeHandler() {
    }
    
    public static void initInfusionRecipes() {
        ThaumcraftApi.addInfusionCraftingRecipe(new ResourceLocation("thaumicaugmentation", "gauntlet_void"), new InfusionRecipe("GAUNTLET_VOID", (Object)new ItemStack(TAItems.GAUNTLET, 1, 1), 6, new AspectList().add(Aspect.ENERGY, 50).add(Aspect.ELDRITCH, 75).add(Aspect.VOID, 75), (Object)new ItemStack(ItemsTC.charmVoidseer), new Object[] { ItemsTC.fabric, "plateVoid", "plateVoid", "plateVoid", "plateVoid", ItemsTC.salisMundus }));
        ThaumcraftApi.addInfusionCraftingRecipe(new ResourceLocation("thaumicaugmentation", "seal_copier"), new InfusionRecipe("SEAL_COPIER", (Object)new ItemStack(TAItems.SEAL_COPIER), 1, new AspectList().add(Aspect.MIND, 25).add(Aspect.MECHANISM, 10), (Object)new ItemStack(ItemsTC.golemBell), new Object[] { ItemsTC.brain, ItemsTC.brain, new ItemStack(ItemsTC.seals, 1, 0) }));
        ThaumcraftApi.addInfusionCraftingRecipe(new ResourceLocation("thaumicaugmentation", "boots_void"), new InfusionRecipe("BOOTS_VOID", (Object)new ItemStack(TAItems.VOID_BOOTS), 6, new AspectList().add(Aspect.VOID, 50).add(Aspect.ELDRITCH, 50).add(Aspect.MOTION, 150).add(Aspect.FLIGHT, 150), (Object)ItemsTC.travellerBoots, new Object[] { ItemsTC.fabric, ItemsTC.fabric, "plateVoid", "plateVoid", "feather", Items.field_151115_aP, ItemsTC.primordialPearl, "quicksilver" }));
        for (int i = 1; i < 4; ++i) {
            final ItemStack in = new ItemStack(TAItems.RIFT_SEED, 1, 1);
            in.func_77982_d(new NBTTagCompound());
            in.func_77978_p().func_74768_a("flux", 100);
            in.func_77978_p().func_74757_a("grown", false);
            final ItemStack out = in.func_77946_l();
            out.func_77978_p().func_74768_a("flux", (i == 3) ? 1000 : (i * 100 + 100));
            out.func_77978_p().func_74757_a("grown", true);
            final Object[] inputs = new Object[(i == 3) ? 9 : i];
            for (int k = 0; k < ((i == 3) ? 9 : i); ++k) {
                inputs[k] = ThaumcraftApiHelper.makeCrystal(Aspect.FLUX);
            }
            ThaumcraftApi.addFakeCraftingRecipe(new ResourceLocation("thaumicaugmentation", "flux_seed_growth_fake" + ((i == 3) ? 1000 : (i * 100 + 100))), (Object)new InfusionRecipe("RIFT_STUDIES", (Object)out, (i == 3) ? 9 : i, new AspectList().add(Aspect.FLUX, (i == 3) ? 500 : (i * 50)), (Object)in, inputs));
        }
        ThaumcraftApi.addInfusionCraftingRecipe(new ResourceLocation("thaumicaugmentation", "flux_seed_growth"), (InfusionRecipe)new FluxSeedGrowthRecipe());
        ThaumcraftApi.addInfusionCraftingRecipe(new ResourceLocation("thaumicaugmentation", "rift_energy_cell"), new InfusionRecipe("RIFT_POWER@2", (Object)new ItemStack(TAItems.MATERIAL, 1, 3), 8, new AspectList().add(Aspect.ELDRITCH, 25).add(Aspect.VOID, 50).add(Aspect.ENERGY, 100), (Object)new ItemStack(ItemsTC.voidSeed), new Object[] { "plateVoid", ItemsTC.primordialPearl, "plateVoid", ThaumcraftApiHelper.makeCrystal(Aspect.ELDRITCH), "plateVoid", "dustRedstone", "plateVoid", "gemAmber" }));
        ThaumcraftApi.addInfusionCraftingRecipe(new ResourceLocation("thaumicaugmentation", "morphic_tool_binding"), (InfusionRecipe)new MorphicToolBindingRecipe());
        ItemStack morphicSample = new ItemStack(TAItems.MORPHIC_TOOL);
        final IMorphicItem tool = (IMorphicItem)morphicSample.getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null);
        tool.setDisplayStack(new ItemStack(Items.field_151013_M));
        ((IMorphicTool)tool).setFunctionalStack(new ItemStack(Items.field_151048_u));
        ThaumcraftApi.addFakeCraftingRecipe(new ResourceLocation("thaumicaugmentation", "morphic_tool_binding_fake"), (Object)new InfusionRecipe("MORPHIC_TOOL", (Object)morphicSample, 5, new AspectList().add(Aspect.VOID, 15), (Object)Items.field_151048_u, new Object[] { ItemsTC.primordialPearl, Items.field_151013_M, ItemsTC.quicksilver }));
        ThaumcraftApi.addInfusionCraftingRecipe(new ResourceLocation("thaumicaugmentation", "morphic_armor_binding"), (InfusionRecipe)new MorphicArmorBindingRecipe());
        morphicSample = new ItemStack((Item)Items.field_151163_ad);
        MorphicArmorHelper.setMorphicArmor(morphicSample, new ItemStack((Item)Items.field_151171_ah));
        ThaumcraftApi.addFakeCraftingRecipe(new ResourceLocation("thaumicaugmentation", "morphic_armor_binding_fake"), (Object)new InfusionRecipe("MORPHIC_ARMOR", (Object)morphicSample, 8, new AspectList().add(Aspect.VOID, 100), (Object)Items.field_151163_ad, new Object[] { ItemsTC.primordialPearl, Items.field_151171_ah, ItemsTC.quicksilver }));
        final ItemStack cutter = new ItemStack(TAItems.PRIMAL_CUTTER);
        EnumInfusionEnchantment.addInfusionEnchantment(cutter, EnumInfusionEnchantment.ARCING, 2);
        EnumInfusionEnchantment.addInfusionEnchantment(cutter, EnumInfusionEnchantment.BURROWING, 1);
        ThaumcraftApi.addInfusionCraftingRecipe(new ResourceLocation("thaumicaugmentation", "primal_cutter"), new InfusionRecipe("PRIMAL_CUTTER", (Object)cutter, 7, new AspectList().add(Aspect.EARTH, 75).add(Aspect.TOOL, 50).add(Aspect.MAGIC, 50).add(Aspect.VOID, 50).add(Aspect.AVERSION, 75).add(Aspect.ELDRITCH, 50).add(Aspect.DESIRE, 50), (Object)ItemsTC.primordialPearl, new Object[] { ItemsTC.voidAxe, ItemsTC.voidSword, ItemsTC.elementalAxe, ItemsTC.elementalSword }));
        ThaumcraftApi.addInfusionCraftingRecipe(new ResourceLocation("thaumicaugmentation", "autocaster"), new InfusionRecipe("AUTOCASTER", (Object)new ItemStack(TAItems.AUTOCASTER_PLACER, 1, 0), 4, new AspectList().add(Aspect.AURA, 25).add(Aspect.AVERSION, 25).add(Aspect.MIND, 30).add(Aspect.MECHANISM, 50).add(Aspect.SENSES, 25), (Object)new ItemStack(ItemsTC.mind, 1, 1), new Object[] { ItemsTC.visResonator, ItemsTC.morphicResonator, ItemsTC.mechanismSimple, BlocksTC.plankGreatwood, BlocksTC.plankGreatwood, "plateBrass", ItemsTC.casterBasic }));
        ThaumcraftApi.addInfusionCraftingRecipe(new ResourceLocation("thaumicaugmentation", "impetus_mirror"), new InfusionRecipe("IMPETUS_MIRROR", (Object)new ItemStack(TAItems.IMPETUS_MIRROR), 4, new AspectList().add(Aspect.MOTION, 25).add(Aspect.EXCHANGE, 25).add(Aspect.ENERGY, 25), (Object)ItemsTC.mirroredGlass, new Object[] { Items.field_151079_bi, BlocksTC.stoneEldritchTile, new ItemStack(TAItems.MATERIAL, 1, 5), "plateVoid" }));
        ThaumcraftApi.addInfusionCraftingRecipe(new ResourceLocation("thaumicaugmentation", "rift_mover_input"), new InfusionRecipe("RIFT_MOVING", (Object)new ItemStack(TABlocks.RIFT_MOVER_INPUT), 6, new AspectList().add(Aspect.FLUX, 25).add(Aspect.ELDRITCH, 20).add(Aspect.TRAP, 50).add(Aspect.EXCHANGE, 10).add(Aspect.MECHANISM, 30).add(Aspect.VOID, 30), (Object)"blockAmber", new Object[] { "plateIron", BlocksTC.stoneArcane, "plateVoid", ItemsTC.mechanismComplex, "plateBrass", BlocksTC.stoneArcane, "plateVoid", ItemsTC.voidSeed }));
        ThaumcraftApi.addInfusionCraftingRecipe(new ResourceLocation("thaumicaugmentation", "rift_mover_output"), new InfusionRecipe("RIFT_MOVING", (Object)new ItemStack(TABlocks.RIFT_MOVER_OUTPUT), 6, new AspectList().add(Aspect.FLUX, 25).add(Aspect.ELDRITCH, 20).add(Aspect.ENTROPY, 50).add(Aspect.EXCHANGE, 10).add(Aspect.MECHANISM, 30).add(Aspect.VOID, 30), (Object)ItemsTC.alumentum, new Object[] { ItemsTC.mechanismSimple, "plateVoid", BlocksTC.stoneEldritchTile, "plateBrass", "plateVoid", ItemsTC.voidSeed }));
        ThaumcraftApi.addInfusionCraftingRecipe(new ResourceLocation("thaumicaugmentation", "rift_feeder"), new InfusionRecipe("RIFT_FEEDER", (Object)new ItemStack(TABlocks.RIFT_FEEDER), 5, new AspectList().add(Aspect.FLUX, 30).add(Aspect.ELDRITCH, 10).add(Aspect.MECHANISM, 50).add(Aspect.VOID, 5), (Object)BlocksTC.essentiaTransportInput, new Object[] { ItemsTC.mechanismSimple, "plateBrass", BlocksTC.tube, ItemsTC.morphicResonator, BlocksTC.plankGreatwood, BlocksTC.tube }));
        ThaumcraftApi.addInfusionCraftingRecipe(new ResourceLocation("thaumicaugmentation", "thaumostatic_harness"), new InfusionRecipe("THAUMOSTATIC_HARNESS", (Object)new ItemStack(TAItems.THAUMOSTATIC_HARNESS), 6, new AspectList().add(Aspect.MECHANISM, 50).add(Aspect.MOTION, 25).add(Aspect.ENERGY, 50).add(Aspect.FLIGHT, 50), (Object)new ItemStack(TAItems.MATERIAL, 1, 4), new Object[] { ThaumcraftApiHelper.makeCrystal(Aspect.AIR), ThaumcraftApiHelper.makeCrystal(Aspect.AIR), BlocksTC.levitator, BlocksTC.plankGreatwood, BlocksTC.plankGreatwood, ItemsTC.morphicResonator }));
        ThaumcraftApi.addInfusionCraftingRecipe(new ResourceLocation("thaumicaugmentation", "thaumostatic_gyroscope"), new InfusionRecipe("THAUMOSTATIC_GYROSCOPE", (Object)new ItemStack(TAItems.THAUMOSTATIC_HARNESS_AUGMENT, 1, 0), 5, new AspectList().add(Aspect.TRAP, 35).add(Aspect.AIR, 25).add(Aspect.FLIGHT, 25), (Object)new ItemStack(ItemsTC.baubles, 1, 2), new Object[] { "dustRedstone", "plateThaumium", ThaumcraftApiHelper.makeCrystal(Aspect.TRAP), "plateThaumium" }));
        ThaumcraftApi.addInfusionCraftingRecipe(new ResourceLocation("thaumicaugmentation", "thaumostatic_girdle"), new InfusionRecipe("THAUMOSTATIC_GIRDLE", (Object)new ItemStack(TAItems.THAUMOSTATIC_HARNESS_AUGMENT, 1, 1), 8, new AspectList().add(Aspect.AIR, 50).add(Aspect.MOTION, 25).add(Aspect.FLIGHT, 25), (Object)new ItemStack(ItemsTC.baubles, 1, 2), new Object[] { "feather", ThaumcraftApiHelper.makeCrystal(Aspect.FLIGHT), "ingotGold", "feather", ThaumcraftApiHelper.makeCrystal(Aspect.AIR), "ingotGold" }));
        ThaumcraftApi.addInfusionCraftingRecipe(new ResourceLocation("thaumicaugmentation", "elytra_harness"), new InfusionRecipe("ELYTRA_HARNESS", (Object)new ItemStack(TAItems.ELYTRA_HARNESS), 9, new AspectList().add(Aspect.MOTION, 75).add(Aspect.ENERGY, 50).add(Aspect.FLIGHT, 50), (Object)new ItemStack(TAItems.MATERIAL, 1, 4), new Object[] { "plateVoid", ItemsTC.visResonator, "feather", Items.field_185160_cR }));
        ThaumcraftApi.addInfusionCraftingRecipe(new ResourceLocation("thaumicaugmentation", "elytra_booster"), new InfusionRecipe("ELYTRA_BOOSTER", (Object)new ItemStack(TAItems.ELYTRA_HARNESS_AUGMENT, 1, 0), 11, new AspectList().add(Aspect.MOTION, 75).add(Aspect.ENERGY, 50).add(Aspect.FLIGHT, 45).add(Aspect.ELDRITCH, 25), (Object)new ItemStack(ItemsTC.baubles, 1, 2), new Object[] { new ItemStack(TAItems.MATERIAL, 1, 3), ThaumcraftApiHelper.makeCrystal(Aspect.ELDRITCH), "plateVoid", new ItemStack(TAItems.MATERIAL, 1, 5), ThaumcraftApiHelper.makeCrystal(Aspect.VOID), "plateVoid" }));
        ThaumcraftApi.addInfusionCraftingRecipe(new ResourceLocation("thaumicaugmentation", "impulse_cannon"), new InfusionRecipe("IMPULSE_CANNON", (Object)new ItemStack(TAItems.IMPULSE_CANNON, 1, 0), 12, new AspectList().add(Aspect.ELDRITCH, 75).add(Aspect.AVERSION, 75).add(Aspect.ENERGY, 75).add(Aspect.MECHANISM, 50).add(Aspect.DEATH, 50).add(Aspect.VOID, 30).add(Aspect.DARKNESS, 25), (Object)new ItemStack(TAItems.MATERIAL, 1, 3), new Object[] { BlocksTC.stabilizer, ItemsTC.focus3, "plateBrass", ItemsTC.morphicResonator, BlocksTC.inlay, "plateVoid", new ItemStack(TAItems.MATERIAL, 1, 5), ItemsTC.mechanismComplex, "plateThaumium", "plateVoid" }));
    }
    
    public static void initCrucibleRecipes() {
        final ItemStack fluxSeedStack = new ItemStack(TAItems.RIFT_SEED, 1, 1);
        fluxSeedStack.func_77982_d(new NBTTagCompound());
        fluxSeedStack.func_77978_p().func_74768_a("flux", 100);
        ThaumcraftApi.addCrucibleRecipe(new ResourceLocation("thaumicaugmentation", "flux_seed"), new CrucibleRecipe("RIFT_STUDIES", fluxSeedStack, (Object)ItemsTC.voidSeed, new AspectList().add(Aspect.FLUX, 50)));
        ThaumcraftApi.addCrucibleRecipe(new ResourceLocation("thaumicaugmentation", "effect_provider_power"), new CrucibleRecipe("GAUNTLET_AUGMENTATION@2", CasterAugmentBuilder.createStackForEffectProvider(new ResourceLocation("thaumicaugmentation", "effect_power")), (Object)ThaumcraftApiHelper.makeCrystal(Aspect.ORDER), new AspectList().add(Aspect.AVERSION, 15).add(Aspect.CRYSTAL, 10).add(Aspect.MAGIC, 5)));
        ThaumcraftApi.addCrucibleRecipe(new ResourceLocation("thaumicaugmentation", "effect_provider_cost"), new CrucibleRecipe("GAUNTLET_AUGMENTATION@2", CasterAugmentBuilder.createStackForEffectProvider(new ResourceLocation("thaumicaugmentation", "effect_cost")), (Object)ThaumcraftApiHelper.makeCrystal(Aspect.ORDER), new AspectList().add(Aspect.AURA, 15).add(Aspect.CRYSTAL, 10).add(Aspect.MAGIC, 5)));
        ThaumcraftApi.addCrucibleRecipe(new ResourceLocation("thaumicaugmentation", "effect_provider_cast_speed"), new CrucibleRecipe("GAUNTLET_AUGMENTATION@2", CasterAugmentBuilder.createStackForEffectProvider(new ResourceLocation("thaumicaugmentation", "effect_cast_speed")), (Object)ThaumcraftApiHelper.makeCrystal(Aspect.ORDER), new AspectList().add(Aspect.ENERGY, 15).add(Aspect.CRYSTAL, 10).add(Aspect.MAGIC, 5)));
        ThaumcraftApi.addCrucibleRecipe(new ResourceLocation("thaumicaugmentation", "seal_secure"), new CrucibleRecipe("SEAL_SECURE", GolemHelper.getSealStack("thaumicaugmentation:attack"), (Object)ItemsTC.seals, new AspectList().add(Aspect.AVERSION, 30).add(Aspect.PROTECT, 10)));
        ThaumcraftApi.addCrucibleRecipe(new ResourceLocation("thaumicaugmentation", "seal_secure_advanced"), new CrucibleRecipe("SEAL_SECURE&&MINDBIOTHAUMIC", GolemHelper.getSealStack("thaumicaugmentation:attack_advanced"), (Object)GolemHelper.getSealStack("thaumicaugmentation:attack"), new AspectList().add(Aspect.SENSES, 20).add(Aspect.MIND, 20)));
        ThaumcraftApi.addCrucibleRecipe(new ResourceLocation("thaumicaugmentation", "eldritch_stone"), new CrucibleRecipe("VOID_STONE_USAGE", new ItemStack(BlocksTC.stoneEldritchTile), (Object)"stoneVoid", new AspectList().add(Aspect.ELDRITCH, 8)));
        ThaumcraftApi.addCrucibleRecipe(new ResourceLocation("thaumicaugmentation", "impetus_jewel"), new CrucibleRecipe("IMPETUS", new ItemStack(TAItems.MATERIAL, 2, 5), (Object)ItemsTC.voidSeed, new AspectList().add(Aspect.ORDER, 25).add(Aspect.ENERGY, 10)));
        ThaumcraftApi.addCrucibleRecipe(new ResourceLocation("thaumicaugmentation", "ancient_cobblestone"), new CrucibleRecipe("ELDRITCH_BOSS", new ItemStack(TABlocks.STONE, 1, 10), (Object)BlocksTC.stoneAncient, new AspectList().add(Aspect.ENTROPY, 2)));
    }
    
    public static void initArcaneCraftingRecipes() {
        final ResourceLocation defaultGroup = new ResourceLocation("");
        final ItemStack elemental = CasterAugmentBuilder.createStackForStrengthProvider(new ResourceLocation("thaumicaugmentation", "strength_elemental"));
        ThaumcraftApi.addFakeCraftingRecipe(new ResourceLocation("thaumicaugmentation", "strength_provider_elemental_fake"), (Object)new ShapelessArcaneRecipe(defaultGroup, "GAUNTLET_AUGMENTATION@2", 25, new AspectList().add(Aspect.AIR, 1).add(Aspect.EARTH, 1).add(Aspect.FIRE, 1).add(Aspect.ENTROPY, 1).add(Aspect.ORDER, 1).add(Aspect.WATER, 1), elemental, new Object[] { new ItemStack(ItemsTC.plate, 1, 2), ThaumcraftApiHelper.makeCrystal(Aspect.ORDER, 1), ItemsTC.visResonator }));
        final ItemStack customAugment = new ItemStack(TAItems.AUGMENT_CUSTOM);
        final IAugment aug = (IAugment)customAugment.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
        if (aug instanceof ICustomCasterAugment) {
            final ICustomCasterAugment custom = (ICustomCasterAugment)aug;
            custom.setStrengthProvider(elemental);
            custom.setEffectProvider(CasterAugmentBuilder.createStackForEffectProvider(new ResourceLocation("thaumicaugmentation", "effect_power")));
            ThaumcraftApi.addFakeCraftingRecipe(new ResourceLocation("thaumicaugmentation", "custom_augment_example"), (Object)new ShapelessOreRecipe(defaultGroup, customAugment, new Object[] { custom.getStrengthProvider(), custom.getEffectProvider() }));
        }
        ThaumcraftApi.addArcaneCraftingRecipe(new ResourceLocation("thaumicaugmentation", "strength_provider_elemental"), (IArcaneRecipe)new ElementalAugmentCraftingRecipe());
        final ItemStack biomeResult = new ItemStack(TAItems.BIOME_SELECTOR, 1);
        final IBiomeSelector selector = (IBiomeSelector)biomeResult.getCapability((Capability)CapabilityBiomeSelector.BIOME_SELECTOR, (EnumFacing)null);
        if (selector != null) {
            selector.setBiomeID(IBiomeSelector.RESET);
        }
        ThaumcraftApi.addFakeCraftingRecipe(new ResourceLocation("thaumicaugmentation", "biome_focus_special_reset"), (Object)new ShapelessOreRecipe(defaultGroup, biomeResult, new Object[] { TAItems.BIOME_SELECTOR, ItemsTC.primordialPearl }));
    }
    
    public static void initMultiblocks() {
        final Part matrix = new Part((Object)BlocksTC.infusionMatrix, (Object)TABlocks.IMPETUS_MATRIX);
        final Part base = new Part((Object)BlocksTC.pedestalEldritch, (Object)TABlocks.IMPETUS_MATRIX_BASE);
        final Part[][][] blueprint = { { { base } }, { { matrix } }, { { base } } };
        IDustTrigger.registerDustTrigger((IDustTrigger)new DustTriggerMultiblock("IMPETUS_MATRIX", blueprint));
        ThaumcraftApi.addMultiblockRecipeToCatalog(new ResourceLocation("thaumicaugmentation", "impetus_matrix"), new ThaumcraftApi.BluePrint("IMPETUS_MATRIX", blueprint, new ItemStack[] { new ItemStack(BlocksTC.infusionMatrix), new ItemStack(BlocksTC.pedestalEldritch, 2) }));
        fixInfusionAltarMultiblocks();
    }
    
    public static String getDustTriggerResearch(final DustTriggerMultiblock trigger) {
        try {
            return (String)RecipeHandler.TRIGGER_RESEARCH.get(trigger);
        }
        catch (final Exception ex) {
            FMLCommonHandler.instance().raiseException((Throwable)ex, "Failed to invoke Thaumcraft's DustTriggerMultiblock#research", true);
            return null;
        }
    }
    
    public static void fixInfusionAltarMultiblocks() {
        final Part matrix = new Part((Object)BlocksTC.infusionMatrix, (Object)null);
        final Part ancientStone = new Part((Object)BlocksTC.stoneAncient, (Object)"AIR");
        final Part ancientPillarEast = new Part((Object)BlocksTC.stoneAncient, (Object)new ItemStack(BlocksTC.pillarAncient, 1, BlockPillar.calcMeta(EnumFacing.EAST)));
        final Part ancientPillarNorth = new Part((Object)BlocksTC.stoneAncient, (Object)new ItemStack(BlocksTC.pillarAncient, 1, BlockPillar.calcMeta(EnumFacing.NORTH)));
        final Part ancientPillarSouth = new Part((Object)BlocksTC.stoneAncient, (Object)new ItemStack(BlocksTC.pillarAncient, 1, BlockPillar.calcMeta(EnumFacing.SOUTH)));
        final Part ancientPillarWest = new Part((Object)BlocksTC.stoneAncient, (Object)new ItemStack(BlocksTC.pillarAncient, 1, BlockPillar.calcMeta(EnumFacing.WEST)));
        final Part ancientPedestal = new Part((Object)BlocksTC.pedestalAncient, (Object)null);
        final Part[][][] ancientBlueprint = { { { null, null, null }, { null, matrix, null }, { null, null, null } }, { { ancientStone, null, ancientStone }, { null, null, null }, { ancientStone, null, ancientStone } }, { { ancientPillarEast, null, ancientPillarNorth }, { null, ancientPedestal, null }, { ancientPillarSouth, null, ancientPillarWest } } };
        for (int i = 0; i < IDustTrigger.triggers.size(); ++i) {
            final IDustTrigger trigger = IDustTrigger.triggers.get(i);
            if (trigger instanceof DustTriggerMultiblock && getDustTriggerResearch((DustTriggerMultiblock)trigger).equals("INFUSIONANCIENT")) {
                IDustTrigger.triggers.remove(i);
                break;
            }
        }
        IDustTrigger.registerDustTrigger((IDustTrigger)new DustTriggerMultiblock("INFUSIONANCIENT", ancientBlueprint));
        ThaumcraftApi.addMultiblockRecipeToCatalog(new ResourceLocation("thaumcraft", "infusionaltarancient"), new ThaumcraftApi.BluePrint("INFUSIONANCIENT", ancientBlueprint, new ItemStack[] { new ItemStack(BlocksTC.stoneAncient, 8), new ItemStack(BlocksTC.pedestalAncient), new ItemStack(BlocksTC.infusionMatrix) }));
        final Part eldritchStone = new Part((Object)BlocksTC.stoneEldritchTile, (Object)"AIR");
        final Part eldritchPillarEast = new Part((Object)BlocksTC.stoneEldritchTile, (Object)new ItemStack(BlocksTC.pillarEldritch, 1, BlockPillar.calcMeta(EnumFacing.EAST)));
        final Part eldritchPillarNorth = new Part((Object)BlocksTC.stoneEldritchTile, (Object)new ItemStack(BlocksTC.pillarEldritch, 1, BlockPillar.calcMeta(EnumFacing.NORTH)));
        final Part eldritchPillarSouth = new Part((Object)BlocksTC.stoneEldritchTile, (Object)new ItemStack(BlocksTC.pillarEldritch, 1, BlockPillar.calcMeta(EnumFacing.SOUTH)));
        final Part eldritchPillarWest = new Part((Object)BlocksTC.stoneEldritchTile, (Object)new ItemStack(BlocksTC.pillarEldritch, 1, BlockPillar.calcMeta(EnumFacing.WEST)));
        final Part eldritchPedestal = new Part((Object)BlocksTC.pedestalEldritch, (Object)null);
        final Part[][][] eldritchBlueprint = { { { null, null, null }, { null, matrix, null }, { null, null, null } }, { { eldritchStone, null, eldritchStone }, { null, null, null }, { eldritchStone, null, eldritchStone } }, { { eldritchPillarEast, null, eldritchPillarNorth }, { null, eldritchPedestal, null }, { eldritchPillarSouth, null, eldritchPillarWest } } };
        for (int j = 0; j < IDustTrigger.triggers.size(); ++j) {
            final IDustTrigger trigger2 = IDustTrigger.triggers.get(j);
            if (trigger2 instanceof DustTriggerMultiblock && getDustTriggerResearch((DustTriggerMultiblock)trigger2).equals("INFUSIONELDRITCH")) {
                IDustTrigger.triggers.remove(j);
                break;
            }
        }
        IDustTrigger.registerDustTrigger((IDustTrigger)new DustTriggerMultiblock("INFUSIONELDRITCH", eldritchBlueprint));
        ThaumcraftApi.addMultiblockRecipeToCatalog(new ResourceLocation("thaumcraft", "infusionaltareldritch"), new ThaumcraftApi.BluePrint("INFUSIONELDRITCH", eldritchBlueprint, new ItemStack[] { new ItemStack(BlocksTC.stoneEldritchTile, 8), new ItemStack(BlocksTC.pedestalEldritch), new ItemStack(BlocksTC.infusionMatrix) }));
    }
    
    static {
        Field f = null;
        try {
            f = DustTriggerMultiblock.class.getDeclaredField("research");
            f.setAccessible(true);
        }
        catch (final Exception ex) {
            FMLCommonHandler.instance().raiseException((Throwable)ex, "Failed to access Thaumcraft's DustTriggerMultiblock#research", true);
        }
        TRIGGER_RESEARCH = f;
    }
}

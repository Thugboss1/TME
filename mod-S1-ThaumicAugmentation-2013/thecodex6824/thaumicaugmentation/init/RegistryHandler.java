// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.init;

import com.google.common.collect.UnmodifiableIterator;
import thaumcraft.api.aspects.AspectEventProxy;
import thecodex6824.thaumicaugmentation.api.aspect.AspectElementInteractionManager;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.api.aspects.AspectRegistryEvent;
import thecodex6824.thaumicaugmentation.api.TASounds;
import net.minecraft.util.SoundEvent;
import thecodex6824.thaumicaugmentation.common.entity.EntityTAGolemOrb;
import thecodex6824.thaumicaugmentation.common.entity.EntityTAEldritchGolem;
import thecodex6824.thaumicaugmentation.common.entity.EntityPrimalWisp;
import thecodex6824.thaumicaugmentation.common.entity.EntityTAEldritchWarden;
import thecodex6824.thaumicaugmentation.common.entity.EntityTAEldritchGuardian;
import thecodex6824.thaumicaugmentation.common.entity.EntityAutocasterEldritch;
import thecodex6824.thaumicaugmentation.common.entity.EntityAutocaster;
import thecodex6824.thaumicaugmentation.common.entity.EntityFocusShield;
import thecodex6824.thaumicaugmentation.common.entity.EntityItemIndestructible;
import thecodex6824.thaumicaugmentation.common.entity.EntityItemBlockRiftJar;
import thecodex6824.thaumicaugmentation.common.entity.EntityDimensionalFracture;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;
import net.minecraftforge.fml.common.registry.EntityEntry;
import thecodex6824.thaumicaugmentation.common.world.biome.BiomeEmptinessHighlands;
import thecodex6824.thaumicaugmentation.common.world.biome.BiomeTaintedLands;
import net.minecraftforge.common.BiomeDictionary;
import thecodex6824.thaumicaugmentation.common.world.biome.BiomeEmptiness;
import net.minecraft.world.biome.Biome;
import thecodex6824.thaumicaugmentation.common.recipe.BiomeSelectorSpecialResetRecipe;
import thecodex6824.thaumicaugmentation.common.recipe.PrimalCutterAbilityRecipe;
import thecodex6824.thaumicaugmentation.common.recipe.MorphicArmorUnbindingRecipe;
import thecodex6824.thaumicaugmentation.common.recipe.MorphicToolUnbindingRecipe;
import thecodex6824.thaumicaugmentation.common.recipe.CustomAugmentCreationRecipe;
import thecodex6824.thaumicaugmentation.common.recipe.ElementChangeRecipe;
import thecodex6824.thaumicaugmentation.common.recipe.AugmentRemovalRecipe;
import thecodex6824.thaumicaugmentation.common.recipe.AugmentAdditionRecipe;
import thecodex6824.thaumicaugmentation.common.recipe.ThaumiumKeyCopyRecipe;
import thecodex6824.thaumicaugmentation.common.recipe.AuthorizedKeyCreationRecipe;
import thecodex6824.thaumicaugmentation.common.recipe.DyeableItemRecipe;
import thecodex6824.thaumicaugmentation.api.block.property.ITAStoneType;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.oredict.OreDictionary;
import thecodex6824.thaumicaugmentation.common.golem.SealAttackAdvanced;
import thaumcraft.api.golems.seals.ISeal;
import thaumcraft.common.golems.seals.SealHandler;
import thecodex6824.thaumicaugmentation.common.golem.SealAttack;
import thecodex6824.thaumicaugmentation.common.item.ItemVisBatteryCasterAugment;
import thecodex6824.thaumicaugmentation.common.item.ItemResearchNotes;
import thecodex6824.thaumicaugmentation.common.item.ItemObeliskPlacer;
import thecodex6824.thaumicaugmentation.common.item.ItemEldritchLockKey;
import thecodex6824.thaumicaugmentation.common.item.ItemFocusAncient;
import thecodex6824.thaumicaugmentation.common.item.ItemImpulseCannonAugment;
import thecodex6824.thaumicaugmentation.common.item.ItemImpulseCannon;
import thecodex6824.thaumicaugmentation.common.item.ItemAutocasterPlacer;
import thecodex6824.thaumicaugmentation.common.item.ItemElytraHarnessAugment;
import thecodex6824.thaumicaugmentation.common.item.ItemElytraHarness;
import thecodex6824.thaumicaugmentation.common.item.ItemThaumostaticHarnessAugment;
import thecodex6824.thaumicaugmentation.common.item.ItemThaumostaticHarness;
import thecodex6824.thaumicaugmentation.common.item.ItemBiomeSelector;
import thecodex6824.thaumicaugmentation.common.item.ItemImpetusLinker;
import thecodex6824.thaumicaugmentation.common.item.block.ItemBlockImpetusMirror;
import thecodex6824.thaumicaugmentation.common.item.block.ItemBlockRiftJar;
import thecodex6824.thaumicaugmentation.common.item.ItemPrimalCutter;
import thecodex6824.thaumicaugmentation.common.item.ItemMorphicTool;
import thecodex6824.thaumicaugmentation.common.item.ItemCustomCasterAugment;
import thecodex6824.thaumicaugmentation.common.item.ItemCustomCasterEffectProvider;
import thecodex6824.thaumicaugmentation.common.item.ItemCustomCasterStrengthProvider;
import thecodex6824.thaumicaugmentation.common.item.ItemFractureLocator;
import thecodex6824.thaumicaugmentation.common.item.ItemRiftEnergyCasterAugment;
import thecodex6824.thaumicaugmentation.common.item.ItemRiftSeed;
import thecodex6824.thaumicaugmentation.common.item.ItemVoidBoots;
import thecodex6824.thaumicaugmentation.common.item.ItemKey;
import thecodex6824.thaumicaugmentation.common.item.ItemArcaneDoor;
import thecodex6824.thaumicaugmentation.common.item.ItemSealCopier;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.common.item.prefab.ItemTABase;
import thecodex6824.thaumicaugmentation.common.item.ItemTieredCasterGauntlet;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import thecodex6824.thaumicaugmentation.common.block.BlockTAStairs;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import thecodex6824.thaumicaugmentation.common.tile.TileWardedPressurePlate;
import thecodex6824.thaumicaugmentation.common.tile.TileWardedButton;
import thecodex6824.thaumicaugmentation.common.tile.TileRiftBarrier;
import thecodex6824.thaumicaugmentation.common.tile.TileEldritchLock;
import thecodex6824.thaumicaugmentation.common.tile.TileCrabVent;
import thecodex6824.thaumicaugmentation.common.tile.TileAltar;
import thecodex6824.thaumicaugmentation.common.tile.TileObeliskVisual;
import thecodex6824.thaumicaugmentation.common.tile.TileObelisk;
import thecodex6824.thaumicaugmentation.common.tile.TileStarfieldGlass;
import thecodex6824.thaumicaugmentation.common.tile.TileImpetusGate;
import thecodex6824.thaumicaugmentation.common.tile.TileStabilityFieldGenerator;
import thecodex6824.thaumicaugmentation.common.tile.TileImpetusGenerator;
import thecodex6824.thaumicaugmentation.common.tile.TileRiftMonitor;
import thecodex6824.thaumicaugmentation.common.tile.TileArcaneTerraformer;
import thecodex6824.thaumicaugmentation.common.tile.TileImpetusMirror;
import thecodex6824.thaumicaugmentation.common.tile.TileVoidRechargePedestal;
import thecodex6824.thaumicaugmentation.common.tile.TileRiftMoverOutput;
import thecodex6824.thaumicaugmentation.common.tile.TileRiftMoverInput;
import thecodex6824.thaumicaugmentation.common.tile.TileRiftJar;
import thecodex6824.thaumicaugmentation.common.tile.TileRiftFeeder;
import thecodex6824.thaumicaugmentation.common.tile.TileImpetusMatrix;
import thecodex6824.thaumicaugmentation.common.tile.TileImpetusDiffuser;
import thecodex6824.thaumicaugmentation.common.tile.TileImpetusRelay;
import thecodex6824.thaumicaugmentation.common.tile.TileImpetusDrainer;
import thecodex6824.thaumicaugmentation.common.tile.TileArcaneTrapdoor;
import thecodex6824.thaumicaugmentation.common.tile.TileCastedLight;
import thecodex6824.thaumicaugmentation.common.tile.TileArcaneDoor;
import thecodex6824.thaumicaugmentation.common.tile.TileWardedChest;
import net.minecraftforge.fml.common.registry.GameRegistry;
import thecodex6824.thaumicaugmentation.common.tile.TileVisRegenerator;
import thecodex6824.thaumicaugmentation.common.block.BlockTAUrn;
import thecodex6824.thaumicaugmentation.common.block.BlockWardedPressurePlate;
import thecodex6824.thaumicaugmentation.common.block.BlockTAPressurePlate;
import net.minecraft.block.BlockPressurePlate;
import thecodex6824.thaumicaugmentation.common.block.BlockWardedButton;
import net.minecraft.block.material.MapColor;
import thecodex6824.thaumicaugmentation.common.block.BlockTAButton;
import net.minecraft.block.SoundType;
import thecodex6824.thaumicaugmentation.common.block.BlockEldritchLockImpetus;
import thecodex6824.thaumicaugmentation.common.block.BlockRiftBarrier;
import thecodex6824.thaumicaugmentation.common.block.BlockEldritchLock;
import thecodex6824.thaumicaugmentation.common.block.BlockCrabVent;
import thecodex6824.thaumicaugmentation.common.block.BlockStrangeCrystal;
import thecodex6824.thaumicaugmentation.common.block.BlockCapstone;
import thecodex6824.thaumicaugmentation.common.block.BlockObelisk;
import thecodex6824.thaumicaugmentation.common.block.BlockStarfieldGlass;
import thecodex6824.thaumicaugmentation.common.block.BlockFortifiedGlassPane;
import thecodex6824.thaumicaugmentation.common.block.BlockFortifiedGlass;
import thecodex6824.thaumicaugmentation.common.block.BlockTABars;
import thecodex6824.thaumicaugmentation.common.block.BlockTASlab;
import thecodex6824.thaumicaugmentation.common.block.BlockImpetusGate;
import thecodex6824.thaumicaugmentation.common.block.BlockStabilityFieldGenerator;
import thecodex6824.thaumicaugmentation.common.block.BlockImpetusGenerator;
import thecodex6824.thaumicaugmentation.common.block.BlockRiftMonitor;
import thecodex6824.thaumicaugmentation.common.block.BlockArcaneTerraformer;
import thecodex6824.thaumicaugmentation.common.block.BlockImpetusMirror;
import thecodex6824.thaumicaugmentation.common.block.BlockVoidRechargePedestal;
import thecodex6824.thaumicaugmentation.common.block.BlockRiftJar;
import thecodex6824.thaumicaugmentation.common.block.BlockRiftMoverOutput;
import thecodex6824.thaumicaugmentation.common.block.BlockRiftMoverInput;
import thecodex6824.thaumicaugmentation.common.block.BlockRiftFeeder;
import thecodex6824.thaumicaugmentation.common.block.BlockImpetusMatrixBase;
import thecodex6824.thaumicaugmentation.common.block.BlockImpetusMatrix;
import thecodex6824.thaumicaugmentation.common.block.BlockImpetusDiffuser;
import thecodex6824.thaumicaugmentation.common.block.BlockImpetusRelay;
import thecodex6824.thaumicaugmentation.common.block.BlockImpetusDrainer;
import thecodex6824.thaumicaugmentation.common.block.BlockTaintFlower;
import thecodex6824.thaumicaugmentation.common.block.BlockArcaneTrapdoor;
import thecodex6824.thaumicaugmentation.common.block.BlockTAStone;
import thecodex6824.thaumicaugmentation.common.block.BlockCastedLight;
import thecodex6824.thaumicaugmentation.common.block.BlockArcaneDoor;
import net.minecraft.block.material.Material;
import thecodex6824.thaumicaugmentation.common.block.BlockWardedChest;
import net.minecraftforge.registries.IForgeRegistryEntry;
import thecodex6824.thaumicaugmentation.common.block.BlockVisRegenerator;
import net.minecraftforge.event.RegistryEvent;
import thecodex6824.thaumicaugmentation.api.TAItems;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import java.util.function.Supplier;
import net.minecraft.util.ResourceLocation;
import java.util.HashMap;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicaugmentation")
public final class RegistryHandler
{
    private static final HashMap<ResourceLocation, Supplier<Item>> ITEM_REMAP;
    private static final HashMap<ResourceLocation, Supplier<Block>> BLOCK_REMAP;
    
    private RegistryHandler() {
    }
    
    private static Block setupBlock(final Block block, final String name) {
        return ((Block)block.setRegistryName(new ResourceLocation("thaumicaugmentation", name))).func_149663_c("thaumicaugmentation." + name).func_149647_a(TAItems.CREATIVE_TAB);
    }
    
    private static Item setupItem(final Item item, final String name) {
        return ((Item)item.setRegistryName(name)).func_77655_b("thaumicaugmentation." + name).func_77637_a(TAItems.CREATIVE_TAB);
    }
    
    @SubscribeEvent
    public static void registerBlocks(final RegistryEvent.Register<Block> event) {
        final IForgeRegistry<Block> registry = (IForgeRegistry<Block>)event.getRegistry();
        registry.register((IForgeRegistryEntry)setupBlock(new BlockVisRegenerator(), "vis_regenerator"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockWardedChest(), "warded_chest"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockArcaneDoor(Material.field_151575_d, 0), "arcane_door_greatwood"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockArcaneDoor(Material.field_151573_f, 1), "arcane_door_thaumium"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockArcaneDoor(Material.field_151575_d, 2), "arcane_door_silverwood"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockCastedLight(), "temporary_light"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockTAStone(), "stone"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockArcaneTrapdoor(Material.field_151575_d), "arcane_trapdoor_wood"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockArcaneTrapdoor(Material.field_151573_f), "arcane_trapdoor_metal"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockArcaneTrapdoor(Material.field_151575_d), "arcane_trapdoor_silverwood"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockTaintFlower(), "taint_flower"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockImpetusDrainer(), "impetus_drainer"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockImpetusRelay(), "impetus_relay"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockImpetusDiffuser(), "impetus_diffuser"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockImpetusMatrix(), "impetus_matrix"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockImpetusMatrixBase(), "impetus_matrix_base"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockRiftFeeder(), "rift_feeder"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockRiftMoverInput(), "rift_mover_input"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockRiftMoverOutput(), "rift_mover_output"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockRiftJar(), "rift_jar"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockVoidRechargePedestal(), "void_recharge_pedestal"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockImpetusMirror(), "impetus_mirror"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockArcaneTerraformer(), "arcane_terraformer"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockRiftMonitor(), "rift_monitor"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockImpetusGenerator(), "impetus_generator"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockStabilityFieldGenerator(), "stability_field_generator"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockImpetusGate(), "impetus_gate"));
        registry.register((IForgeRegistryEntry)setupBlock((Block)new BlockTASlab.Half(), "slab"));
        registry.register((IForgeRegistryEntry)setupBlock((Block)new BlockTASlab.Double(), "slab_double"));
        registry.register((IForgeRegistryEntry)setupBlock((Block)new BlockTABars(), "bars"));
        registry.register((IForgeRegistryEntry)setupBlock((Block)new BlockFortifiedGlass(), "fortified_glass"));
        registry.register((IForgeRegistryEntry)setupBlock((Block)new BlockFortifiedGlassPane(), "fortified_glass_pane"));
        registry.register((IForgeRegistryEntry)setupBlock((Block)new BlockStarfieldGlass(), "starfield_glass"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockObelisk(), "obelisk"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockCapstone(), "capstone"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockStrangeCrystal(), "strange_crystal"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockCrabVent(), "crab_vent"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockEldritchLock(), "eldritch_lock"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockRiftBarrier(), "rift_barrier"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockEldritchLockImpetus(), "eldritch_lock_impetus"));
        registry.register((IForgeRegistryEntry)setupBlock((Block)new BlockTAButton(SoundType.field_185848_a, 30, true), "button_greatwood"));
        registry.register((IForgeRegistryEntry)setupBlock((Block)new BlockTAButton(SoundType.field_185848_a, 30, true), "button_silverwood"));
        registry.register((IForgeRegistryEntry)setupBlock((Block)new BlockTAButton(SoundType.field_185851_d, 20, false), "button_arcane_stone"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockWardedButton(SoundType.field_185848_a, MapColor.field_151650_B, 30, true), "warded_button_greatwood"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockWardedButton(SoundType.field_185848_a, MapColor.field_151680_x, 30, true), "warded_button_silverwood"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockWardedButton(SoundType.field_185851_d, MapColor.field_151670_w, 20, false), "warded_button_arcane_stone"));
        registry.register((IForgeRegistryEntry)setupBlock((Block)new BlockTAPressurePlate(Material.field_151575_d, BlockPressurePlate.Sensitivity.EVERYTHING, SoundType.field_185848_a), "pressure_plate_greatwood"));
        registry.register((IForgeRegistryEntry)setupBlock((Block)new BlockTAPressurePlate(Material.field_151575_d, BlockPressurePlate.Sensitivity.EVERYTHING, SoundType.field_185848_a), "pressure_plate_silverwood"));
        registry.register((IForgeRegistryEntry)setupBlock((Block)new BlockTAPressurePlate(Material.field_151576_e, BlockPressurePlate.Sensitivity.MOBS, SoundType.field_185851_d), "pressure_plate_arcane_stone"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockWardedPressurePlate(Material.field_151575_d, BlockPressurePlate.Sensitivity.EVERYTHING, SoundType.field_185848_a), "warded_pressure_plate_greatwood"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockWardedPressurePlate(Material.field_151575_d, BlockPressurePlate.Sensitivity.EVERYTHING, SoundType.field_185848_a), "warded_pressure_plate_silverwood"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockWardedPressurePlate(Material.field_151576_e, BlockPressurePlate.Sensitivity.MOBS, SoundType.field_185851_d), "warded_pressure_plate_arcane_stone"));
        registry.register((IForgeRegistryEntry)setupBlock(new BlockTAUrn(), "urn"));
        GameRegistry.registerTileEntity((Class)TileVisRegenerator.class, new ResourceLocation("thaumicaugmentation", "vis_regenerator"));
        GameRegistry.registerTileEntity((Class)TileWardedChest.class, new ResourceLocation("thaumicaugmentation", "warded_chest"));
        GameRegistry.registerTileEntity((Class)TileArcaneDoor.class, new ResourceLocation("thaumicaugmentation", "arcane_door"));
        GameRegistry.registerTileEntity((Class)TileCastedLight.class, new ResourceLocation("thaumicaugmentation", "temporary_light"));
        GameRegistry.registerTileEntity((Class)TileArcaneTrapdoor.class, new ResourceLocation("thaumicaugmentation", "arcane_trapdoor"));
        GameRegistry.registerTileEntity((Class)TileImpetusDrainer.class, new ResourceLocation("thaumicaugmentation", "impetus_drainer"));
        GameRegistry.registerTileEntity((Class)TileImpetusRelay.class, new ResourceLocation("thaumicaugmentation", "impetus_relay"));
        GameRegistry.registerTileEntity((Class)TileImpetusDiffuser.class, new ResourceLocation("thaumicaugmentation", "impetus_diffuser"));
        GameRegistry.registerTileEntity((Class)TileImpetusMatrix.class, new ResourceLocation("thaumicaugmentation", "impetus_matrix"));
        GameRegistry.registerTileEntity((Class)TileRiftFeeder.class, new ResourceLocation("thaumicaugmentation", "rift_feeder"));
        GameRegistry.registerTileEntity((Class)TileRiftJar.class, new ResourceLocation("thaumicaugmentation", "rift_jar"));
        GameRegistry.registerTileEntity((Class)TileRiftMoverInput.class, new ResourceLocation("thaumicaugmentation", "rift_mover_input"));
        GameRegistry.registerTileEntity((Class)TileRiftMoverOutput.class, new ResourceLocation("thaumicaugmentation", "rift_mover_output"));
        GameRegistry.registerTileEntity((Class)TileVoidRechargePedestal.class, new ResourceLocation("thaumicaugmentation", "void_recharge_pedestal"));
        GameRegistry.registerTileEntity((Class)TileImpetusMirror.class, new ResourceLocation("thaumicaugmentation", "impetus_mirror"));
        GameRegistry.registerTileEntity((Class)TileArcaneTerraformer.class, new ResourceLocation("thaumicaugmentation", "arcane_terraformer"));
        GameRegistry.registerTileEntity((Class)TileRiftMonitor.class, new ResourceLocation("thaumicaugmentation", "rift_monitor"));
        GameRegistry.registerTileEntity((Class)TileImpetusGenerator.class, new ResourceLocation("thaumicaugmentation", "impetus_generator"));
        GameRegistry.registerTileEntity((Class)TileStabilityFieldGenerator.class, new ResourceLocation("thaumicaugmentation", "stability_field_generator"));
        GameRegistry.registerTileEntity((Class)TileImpetusGate.class, new ResourceLocation("thaumicaugmentation", "impetus_gate"));
        GameRegistry.registerTileEntity((Class)TileStarfieldGlass.class, new ResourceLocation("thaumicaugmentation", "starfield_glass"));
        GameRegistry.registerTileEntity((Class)TileObelisk.class, new ResourceLocation("thaumicaugmentation", "obelisk"));
        GameRegistry.registerTileEntity((Class)TileObeliskVisual.class, new ResourceLocation("thaumicaugmentation", "obelisk_visual"));
        GameRegistry.registerTileEntity((Class)TileAltar.class, new ResourceLocation("thaumicaugmentation", "altar"));
        GameRegistry.registerTileEntity((Class)TileCrabVent.class, new ResourceLocation("thaumicaugmentation", "crab_vent"));
        GameRegistry.registerTileEntity((Class)TileEldritchLock.class, new ResourceLocation("thaumicaugmentation", "eldritch_lock"));
        GameRegistry.registerTileEntity((Class)TileRiftBarrier.class, new ResourceLocation("thaumicaugmentation", "rift_barrier"));
        GameRegistry.registerTileEntity((Class)TileWardedButton.class, new ResourceLocation("thaumicaugmentation", "warded_button"));
        GameRegistry.registerTileEntity((Class)TileWardedPressurePlate.class, new ResourceLocation("thaumicaugmentation", "warded_pressure_plate"));
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public static void registerBlocksLater(final RegistryEvent.Register<Block> event) {
        final IForgeRegistry<Block> registry = (IForgeRegistry<Block>)event.getRegistry();
        registry.register((IForgeRegistryEntry)setupBlock((Block)new BlockTAStairs(BlocksTC.stoneAncient.func_176223_P()), "stairs_ancient"));
        registry.register((IForgeRegistryEntry)setupBlock((Block)new BlockTAStairs(BlocksTC.stoneEldritchTile.func_176223_P()), "stairs_eldritch_tile"));
    }
    
    @SubscribeEvent
    public static void registerItems(final RegistryEvent.Register<Item> event) {
        final IForgeRegistry<Item> registry = (IForgeRegistry<Item>)event.getRegistry();
        for (final Block b : TABlocks.getAllBlocks()) {
            if (b instanceof IItemBlockProvider) {
                registry.register(((IItemBlockProvider)b).createItemBlock().setRegistryName(b.getRegistryName()));
            }
        }
        registry.register((IForgeRegistryEntry)setupItem(new ItemTieredCasterGauntlet(), "gauntlet"));
        registry.register((IForgeRegistryEntry)setupItem(new ItemTABase(new String[] { "lattice", "warding_sigil", "amalgamated_gear", "rift_energy_cell", "harness_base", "impetus_resonator" }) {
            public IRarity getForgeRarity(final ItemStack stack) {
                switch (stack.func_77960_j()) {
                    case 0:
                    case 1:
                    case 2: {
                        return TAMaterials.RARITY_MAGICAL;
                    }
                    case 3:
                    case 5: {
                        return TAMaterials.RARITY_ELDRITCH;
                    }
                    default: {
                        return super.getForgeRarity(stack);
                    }
                }
            }
        }, "material"));
        registry.register((IForgeRegistryEntry)setupItem(new ItemSealCopier(), "seal_copier"));
        registry.register((IForgeRegistryEntry)setupItem(new ItemArcaneDoor(), "arcane_door"));
        registry.register((IForgeRegistryEntry)setupItem(new ItemKey(), "key"));
        registry.register((IForgeRegistryEntry)setupItem((Item)new ItemVoidBoots(), "void_boots"));
        registry.register((IForgeRegistryEntry)setupItem(new ItemRiftSeed(), "rift_seed"));
        registry.register((IForgeRegistryEntry)setupItem(new ItemRiftEnergyCasterAugment(), "augment_caster_rift_energy_storage"));
        registry.register((IForgeRegistryEntry)setupItem(new ItemFractureLocator(), "fracture_locator"));
        registry.register((IForgeRegistryEntry)setupItem(new ItemCustomCasterStrengthProvider(), "augment_builder_power"));
        registry.register((IForgeRegistryEntry)setupItem(new ItemCustomCasterEffectProvider(), "augment_builder_effect"));
        registry.register((IForgeRegistryEntry)setupItem(new ItemCustomCasterAugment(), "augment_custom"));
        registry.register((IForgeRegistryEntry)setupItem(new ItemMorphicTool(), "morphic_tool"));
        registry.register((IForgeRegistryEntry)setupItem((Item)new ItemPrimalCutter(), "primal_cutter"));
        registry.register((IForgeRegistryEntry)setupItem((Item)new ItemBlockRiftJar(), "rift_jar"));
        registry.register((IForgeRegistryEntry)setupItem((Item)new ItemBlockImpetusMirror(), "impetus_mirror"));
        registry.register((IForgeRegistryEntry)setupItem(new ItemImpetusLinker(), "impetus_linker"));
        registry.register((IForgeRegistryEntry)setupItem(new ItemBiomeSelector(), "biome_selector").func_77637_a(TAItems.BIOME_SELECTOR_CREATIVE_TAB));
        registry.register((IForgeRegistryEntry)setupItem(new ItemThaumostaticHarness(), "thaumostatic_harness"));
        registry.register((IForgeRegistryEntry)setupItem(new ItemThaumostaticHarnessAugment(), "thaumostatic_harness_augment"));
        registry.register((IForgeRegistryEntry)setupItem(new ItemElytraHarness(), "elytra_harness"));
        registry.register((IForgeRegistryEntry)setupItem(new ItemElytraHarnessAugment(), "elytra_harness_augment"));
        registry.register((IForgeRegistryEntry)setupItem(new ItemAutocasterPlacer(), "autocaster_placer"));
        registry.register((IForgeRegistryEntry)setupItem(new ItemImpulseCannon(), "impulse_cannon"));
        registry.register((IForgeRegistryEntry)setupItem(new ItemImpulseCannonAugment(), "impulse_cannon_augment"));
        registry.register((IForgeRegistryEntry)new ItemFocusAncient());
        registry.register((IForgeRegistryEntry)setupItem(new ItemEldritchLockKey(), "eldritch_lock_key"));
        registry.register((IForgeRegistryEntry)setupItem(new ItemObeliskPlacer(), "obelisk_placer"));
        registry.register((IForgeRegistryEntry)setupItem(new ItemResearchNotes(), "research_notes"));
        registry.register((IForgeRegistryEntry)setupItem(new ItemVisBatteryCasterAugment(), "augment_vis_battery"));
        AugmentHandler.registerAugmentBuilderComponents();
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public static void registerItemsLater(final RegistryEvent.Register<Item> event) {
        SealHandler.registerSeal((ISeal)new SealAttack());
        SealHandler.registerSeal((ISeal)new SealAttackAdvanced());
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public static void registerOreDict(final RegistryEvent.Register<Item> event) {
        OreDictionary.registerOre("blockAmber", BlocksTC.amberBlock);
        OreDictionary.registerOre("blockAmber", BlocksTC.amberBrick);
    }
    
    @SubscribeEvent
    public static void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        OreDictionary.registerOre("stoneVoid", new ItemStack(TABlocks.STONE, 1, ITAStoneType.StoneType.STONE_VOID.getMeta()));
        RecipeHandler.initInfusionRecipes();
        RecipeHandler.initCrucibleRecipes();
        RecipeHandler.initArcaneCraftingRecipes();
        RecipeHandler.initMultiblocks();
        event.getRegistry().register(new DyeableItemRecipe().setRegistryName(new ResourceLocation("thaumicaugmentation", "dyeable_item")));
        event.getRegistry().register(new AuthorizedKeyCreationRecipe().setRegistryName(new ResourceLocation("thaumicaugmentation", "bound_key_creation")));
        event.getRegistry().register(new ThaumiumKeyCopyRecipe().setRegistryName(new ResourceLocation("thaumicaugmentation", "thaumium_key_copy")));
        event.getRegistry().register(new AugmentAdditionRecipe().setRegistryName(new ResourceLocation("thaumicaugmentation", "augment_addition")));
        event.getRegistry().register(new AugmentRemovalRecipe().setRegistryName(new ResourceLocation("thaumicaugmentation", "augment_removal")));
        event.getRegistry().register(new ElementChangeRecipe().setRegistryName(new ResourceLocation("thaumicaugmentation", "element_swap")));
        event.getRegistry().register(new CustomAugmentCreationRecipe().setRegistryName(new ResourceLocation("thaumicaugmentation", "custom_augment")));
        event.getRegistry().register(new MorphicToolUnbindingRecipe().setRegistryName(new ResourceLocation("thaumicaugmentation", "morphic_tool_unbinding")));
        event.getRegistry().register(new MorphicArmorUnbindingRecipe().setRegistryName(new ResourceLocation("thaumicaugmentation", "morphic_armor_unbinding")));
        event.getRegistry().register(new PrimalCutterAbilityRecipe().setRegistryName(new ResourceLocation("thaumicaugmentation", "primal_cutter_ability")));
        event.getRegistry().register(new BiomeSelectorSpecialResetRecipe().setRegistryName(new ResourceLocation("thaumicaugmentation", "biome_focus_special_reset")));
    }
    
    @SubscribeEvent
    public static void registerBiomes(final RegistryEvent.Register<Biome> event) {
        final Biome emptiness = (Biome)new BiomeEmptiness().setRegistryName(new ResourceLocation("thaumicaugmentation", "emptiness"));
        event.getRegistry().register((IForgeRegistryEntry)emptiness);
        BiomeDictionary.addTypes(emptiness, new BiomeDictionary.Type[] { BiomeDictionary.Type.COLD, BiomeDictionary.Type.SPARSE, BiomeDictionary.Type.SPOOKY, BiomeDictionary.Type.VOID });
        final Biome tainted = (Biome)new BiomeTaintedLands().setRegistryName(new ResourceLocation("thaumicaugmentation", "tainted_lands"));
        event.getRegistry().register((IForgeRegistryEntry)tainted);
        BiomeDictionary.addTypes(tainted, new BiomeDictionary.Type[] { BiomeDictionary.Type.COLD, BiomeDictionary.Type.SPOOKY, BiomeDictionary.Type.VOID });
        final Biome highlands = (Biome)new BiomeEmptinessHighlands().setRegistryName(new ResourceLocation("thaumicaugmentation", "emptiness_highlands"));
        event.getRegistry().register((IForgeRegistryEntry)highlands);
        BiomeDictionary.addTypes(highlands, new BiomeDictionary.Type[] { BiomeDictionary.Type.COLD, BiomeDictionary.Type.SPARSE, BiomeDictionary.Type.SPOOKY, BiomeDictionary.Type.VOID, BiomeDictionary.Type.HILLS, BiomeDictionary.Type.MOUNTAIN });
    }
    
    @SubscribeEvent
    public static void registerEntities(final RegistryEvent.Register<EntityEntry> event) {
        int id = 0;
        event.getRegistry().register((IForgeRegistryEntry)EntityEntryBuilder.create().entity((Class)EntityDimensionalFracture.class).id(new ResourceLocation("thaumicaugmentation", "dimensional_fracture"), id++).name("thaumicaugmentation.dimensional_fracture").tracker(128, 4, false).build());
        event.getRegistry().register((IForgeRegistryEntry)EntityEntryBuilder.create().entity((Class)EntityItemBlockRiftJar.class).id(new ResourceLocation("thaumicaugmentation", "item_rift_jar"), id++).name("thaumicaugmentation.item_rift_jar").tracker(64, 20, true).build());
        event.getRegistry().register((IForgeRegistryEntry)EntityEntryBuilder.create().entity((Class)EntityItemIndestructible.class).id(new ResourceLocation("thaumicaugmentation", "item_indestructible"), id++).name("thaumicaugmentation.item_rift_jar").tracker(64, 20, true).build());
        event.getRegistry().register((IForgeRegistryEntry)EntityEntryBuilder.create().entity((Class)EntityFocusShield.class).id(new ResourceLocation("thaumicaugmentation", "shield_focus"), id++).name("thaumicaugmentation.shield_focus").tracker(256, 1, false).build());
        event.getRegistry().register((IForgeRegistryEntry)EntityEntryBuilder.create().entity((Class)EntityAutocaster.class).id(new ResourceLocation("thaumicaugmentation", "autocaster"), id++).name("thaumicaugmentation.autocaster").tracker(64, 3, false).build());
        event.getRegistry().register((IForgeRegistryEntry)EntityEntryBuilder.create().entity((Class)EntityAutocasterEldritch.class).id(new ResourceLocation("thaumicaugmentation", "autocaster_eldritch"), id++).name("thaumicaugmentation.autocaster_eldritch").tracker(64, 3, false).build());
        event.getRegistry().register((IForgeRegistryEntry)EntityEntryBuilder.create().entity((Class)EntityTAEldritchGuardian.class).id(new ResourceLocation("thaumicaugmentation", "eldritch_guardian"), id++).name("thaumicaugmentation.eldritch_guardian").tracker(64, 3, true).egg(8421504, 8912896).build());
        event.getRegistry().register((IForgeRegistryEntry)EntityEntryBuilder.create().entity((Class)EntityTAEldritchWarden.class).id(new ResourceLocation("thaumicaugmentation", "eldritch_warden"), id++).name("thaumicaugmentation.eldritch_warden").tracker(64, 3, true).egg(3684482, 8912896).build());
        event.getRegistry().register((IForgeRegistryEntry)EntityEntryBuilder.create().entity((Class)EntityPrimalWisp.class).id(new ResourceLocation("thaumicaugmentation", "primal_wisp"), id++).name("thaumicaugmentation.primal_wisp").tracker(64, 1, true).egg(13047173, 16716947).build());
        event.getRegistry().register((IForgeRegistryEntry)EntityEntryBuilder.create().entity((Class)EntityTAEldritchGolem.class).id(new ResourceLocation("thaumicaugmentation", "eldritch_golem"), id++).name("thaumicaugmentation.eldritch_golem").tracker(64, 3, true).egg(3684482, 8947848).build());
        event.getRegistry().register((IForgeRegistryEntry)EntityEntryBuilder.create().entity((Class)EntityTAGolemOrb.class).id(new ResourceLocation("thaumicaugmentation", "golem_orb"), id++).name("thaumicaugmentation.golem_orb").tracker(64, 1, true).build());
    }
    
    @SubscribeEvent
    public static void registerSounds(final RegistryEvent.Register<SoundEvent> event) {
        event.getRegistry().registerAll((IForgeRegistryEntry[])TASounds.getAllSounds());
    }
    
    @SubscribeEvent
    public static void registerAspects(final AspectRegistryEvent event) {
        final AspectEventProxy proxy = event.register;
        proxy.registerComplexObjectTag(new ItemStack(TAItems.ARCANE_DOOR, 1, 0), new AspectList().add(Aspect.PROTECT, 19));
        proxy.registerComplexObjectTag(new ItemStack(TAItems.ARCANE_DOOR, 1, 1), new AspectList().add(Aspect.PROTECT, 23));
        proxy.registerComplexObjectTag(new ItemStack(TAItems.ARCANE_DOOR, 1, 2), new AspectList().add(Aspect.PROTECT, 19));
        proxy.registerComplexObjectTag(new ItemStack(TAItems.GAUNTLET, 1, 0), new AspectList().add(Aspect.MAGIC, 8));
        proxy.registerComplexObjectTag(new ItemStack(TAItems.GAUNTLET, 1, 1), new AspectList().add(Aspect.ELDRITCH, 27).add(Aspect.VOID, 23));
        proxy.registerObjectTag(new ItemStack(TAItems.KEY, 1, 0), new AspectList().add(Aspect.PROTECT, 5).add(Aspect.MIND, 10).add(Aspect.METAL, 3));
        proxy.registerObjectTag(new ItemStack(TAItems.KEY, 1, 1), new AspectList().add(Aspect.PROTECT, 5).add(Aspect.MIND, 10).add(Aspect.METAL, 3));
        proxy.registerObjectTag(new ItemStack(TAItems.KEY, 1, 2), new AspectList().add(Aspect.PROTECT, 5).add(Aspect.MIND, 10).add(Aspect.METAL, 3));
        proxy.registerComplexObjectTag(new ItemStack(TAItems.MATERIAL, 1, 0), new AspectList().add(Aspect.AURA, 7).add(Aspect.PLANT, 6));
        proxy.registerObjectTag(new ItemStack(TAItems.MATERIAL, 1, 1), new AspectList().add(Aspect.PROTECT, 15).add(Aspect.MIND, 10));
        proxy.registerObjectTag(new ItemStack(TAItems.MATERIAL, 1, 3), new AspectList().add(Aspect.ELDRITCH, 10).add(Aspect.VOID, 15).add(Aspect.MECHANISM, 5));
        proxy.registerObjectTag(new ItemStack(TAItems.MATERIAL, 1, 5), new AspectList().add(Aspect.ORDER, 15).add(Aspect.ENERGY, 10));
        proxy.registerObjectTag(new ItemStack(TAItems.RIFT_SEED), new AspectList());
        proxy.registerObjectTag(new ItemStack(TAItems.SEAL_COPIER), new AspectList().add(Aspect.MIND, 15).add(Aspect.TOOL, 5));
        proxy.registerComplexObjectTag(new ItemStack(TAItems.VOID_BOOTS), new AspectList().add(Aspect.ELDRITCH, 43).add(Aspect.VOID, 23));
        proxy.registerComplexObjectTag(new ItemStack(TAItems.FRACTURE_LOCATOR), new AspectList().add(Aspect.VOID, 3).add(Aspect.TOOL, 5));
        proxy.registerComplexObjectTag(new ItemStack(TAItems.AUGMENT_CASTER_RIFT_ENERGY_STORAGE), new AspectList().add(Aspect.AVERSION, 3).add(Aspect.TOOL, 5).add(Aspect.MECHANISM, 5).add(Aspect.VOID, 5));
        proxy.registerComplexObjectTag(new ItemStack(TAItems.THAUMOSTATIC_HARNESS), new AspectList().add(Aspect.FLIGHT, 55));
        proxy.registerComplexObjectTag(new ItemStack(TAItems.ELYTRA_HARNESS), new AspectList().add(Aspect.FLIGHT, 35));
        proxy.registerObjectTag(new ItemStack(TAItems.FOCUS_ANCIENT), new AspectList().add(Aspect.CRYSTAL, 30).add(Aspect.ENERGY, 20).add(Aspect.AURA, 25).add(Aspect.ELDRITCH, 50).add(Aspect.MAGIC, 15));
        proxy.registerComplexObjectTag(new ItemStack(TABlocks.ARCANE_TRAPDOOR_METAL), new AspectList().add(Aspect.PROTECT, 7));
        proxy.registerComplexObjectTag(new ItemStack(TABlocks.ARCANE_TRAPDOOR_WOOD), new AspectList().add(Aspect.PROTECT, 7));
        proxy.registerComplexObjectTag(new ItemStack(TABlocks.ARCANE_TRAPDOOR_SILVERWOOD), new AspectList().add(Aspect.PROTECT, 7));
        proxy.registerObjectTag(new ItemStack(TABlocks.STONE, 1, 0), new AspectList().add(Aspect.EARTH, 5).add(Aspect.VOID, 5).add(Aspect.DARKNESS, 3));
        proxy.registerObjectTag(new ItemStack(TABlocks.STONE, 1, 1), new AspectList().add(Aspect.EARTH, 3).add(Aspect.VOID, 3).add(Aspect.DARKNESS, 3).add(Aspect.FLUX, 3));
        proxy.registerObjectTag(new ItemStack(TABlocks.STONE, 1, 2), new AspectList().add(Aspect.EARTH, 3).add(Aspect.VOID, 3).add(Aspect.DARKNESS, 3).add(Aspect.FLUX, 3));
        proxy.registerObjectTag(new ItemStack(TABlocks.STONE, 1, 3), new AspectList().add(Aspect.EARTH, 5).add(Aspect.ELDRITCH, 5).add(Aspect.MIND, 3));
        proxy.registerObjectTag(new ItemStack(TABlocks.STONE, 1, 4), new AspectList().add(Aspect.EARTH, 5).add(Aspect.ELDRITCH, 5).add(Aspect.MIND, 10));
        proxy.registerObjectTag(new ItemStack(TABlocks.STONE, 1, 5), new AspectList().add(Aspect.EARTH, 5).add(Aspect.ELDRITCH, 5).add(Aspect.ORDER, 3));
        proxy.registerObjectTag(new ItemStack(TABlocks.STONE, 1, 6), new AspectList().add(Aspect.EARTH, 5).add(Aspect.ELDRITCH, 5).add(Aspect.ENTROPY, 3).add(Aspect.LIFE, 3));
        proxy.registerObjectTag(new ItemStack(TABlocks.STONE, 1, 7), new AspectList().add(Aspect.EARTH, 5).add(Aspect.ELDRITCH, 5).add(Aspect.ENTROPY, 3).add(Aspect.LIFE, 3).add(Aspect.LIGHT, 10));
        proxy.registerObjectTag(new ItemStack(TABlocks.STONE, 1, 8), new AspectList().add(Aspect.EARTH, 5).add(Aspect.ELDRITCH, 5).add(Aspect.ORDER, 3));
        proxy.registerObjectTag(new ItemStack(TABlocks.STONE, 1, 9), new AspectList().add(Aspect.EARTH, 5).add(Aspect.ELDRITCH, 5).add(Aspect.ORDER, 3));
        proxy.registerObjectTag(new ItemStack(TABlocks.STONE, 1, 11), new AspectList().add(Aspect.EARTH, 5).add(Aspect.ELDRITCH, 5).add(Aspect.LIGHT, 10));
        proxy.registerObjectTag(new ItemStack(TABlocks.TAINT_FLOWER), new AspectList().add(Aspect.FLUX, 10).add(Aspect.PLANT, 5));
        proxy.registerComplexObjectTag(new ItemStack(TABlocks.VIS_REGENERATOR), new AspectList().add(Aspect.AURA, 20).add(Aspect.MECHANISM, 15).add(Aspect.ENERGY, 5));
        proxy.registerComplexObjectTag(new ItemStack(TABlocks.WARDED_CHEST), new AspectList().add(Aspect.PROTECT, 7));
        proxy.registerObjectTag(new ItemStack(TABlocks.BARS), new AspectList().add(Aspect.EARTH, 5).add(Aspect.ELDRITCH, 5).add(Aspect.TRAP, 5));
        proxy.registerObjectTag(new ItemStack(TABlocks.FORTIFIED_GLASS), new AspectList().add(Aspect.CRYSTAL, 30).add(Aspect.PROTECT, 12));
        proxy.registerObjectTag(new ItemStack(TABlocks.FORTIFIED_GLASS_PANE), new AspectList().add(Aspect.CRYSTAL, 5).add(Aspect.PROTECT, 2));
        proxy.registerObjectTag(new ItemStack(TABlocks.STARFIELD_GLASS, 1, 0), new AspectList().add(Aspect.CRYSTAL, 30).add(Aspect.PROTECT, 12).add(Aspect.ELDRITCH, 10));
        proxy.registerObjectTag(new ItemStack(TABlocks.STARFIELD_GLASS, 1, 1), new AspectList().add(Aspect.CRYSTAL, 30).add(Aspect.PROTECT, 12).add(Aspect.VOID, 5).add(Aspect.FLUX, 5));
        proxy.registerObjectTag(new ItemStack(TABlocks.STARFIELD_GLASS, 1, 1), new AspectList().add(Aspect.CRYSTAL, 30).add(Aspect.PROTECT, 12).add(Aspect.MAGIC, 5).add(Aspect.AURA, 5));
        proxy.registerObjectTag(new ItemStack(TABlocks.STRANGE_CRYSTAL), new AspectList().add(Aspect.AIR, 25).add(Aspect.EARTH, 25).add(Aspect.ENTROPY, 25).add(Aspect.FIRE, 25).add(Aspect.ORDER, 25).add(Aspect.WATER, 25));
        proxy.registerObjectTag(new ItemStack(TABlocks.RIFT_JAR), new AspectList());
        proxy.registerObjectTag(new ItemStack(TABlocks.URN, 1, 0), new AspectList().add(Aspect.DESIRE, 15).add(Aspect.EARTH, 5));
        proxy.registerObjectTag(new ItemStack(TABlocks.URN, 1, 1), new AspectList().add(Aspect.DESIRE, 30).add(Aspect.EARTH, 5));
        proxy.registerObjectTag(new ItemStack(TABlocks.URN, 1, 2), new AspectList().add(Aspect.DESIRE, 50).add(Aspect.EARTH, 5));
        proxy.registerObjectTag(new ItemStack(TABlocks.CAPSTONE, 1, 0), new AspectList().add(Aspect.EARTH, 5).add(Aspect.ELDRITCH, 10));
        proxy.registerObjectTag(new ItemStack(TABlocks.CAPSTONE, 1, 1), new AspectList().add(Aspect.EARTH, 5).add(Aspect.ELDRITCH, 10));
        proxy.registerObjectTag(new ItemStack(TABlocks.CAPSTONE, 1, 2), new AspectList().add(Aspect.EARTH, 5).add(Aspect.ELDRITCH, 15).add(Aspect.MAGIC, 5).add(Aspect.SOUL, 3));
        proxy.registerObjectTag(new ItemStack(TABlocks.CAPSTONE, 1, 3), new AspectList().add(Aspect.EARTH, 5).add(Aspect.ELDRITCH, 15).add(Aspect.MAGIC, 5).add(Aspect.SOUL, 3));
        proxy.registerObjectTag(new ItemStack(TABlocks.OBELISK), new AspectList().add(Aspect.EARTH, 5).add(Aspect.ELDRITCH, 10));
        AspectList shared = new AspectList().add(Aspect.EARTH, 5).add(Aspect.ELDRITCH, 15).add(Aspect.MECHANISM, 15);
        for (int i = 0; i < 16; ++i) {
            proxy.registerObjectTag(new ItemStack(TABlocks.ELDRITCH_LOCK, 1, i), shared.copy());
        }
        shared = new AspectList().add(Aspect.EARTH, 5).add(Aspect.ELDRITCH, 15).add(Aspect.MECHANISM, 15).add(Aspect.ENERGY, 10);
        for (int i = 0; i < 4; ++i) {
            proxy.registerObjectTag(new ItemStack(TABlocks.ELDRITCH_LOCK_IMPETUS, 1, i), shared.copy());
        }
        ThaumcraftApi.registerEntityTag("thaumicaugmentation.autocaster", new AspectList().add(Aspect.MECHANISM, 15).add(Aspect.AVERSION, 5).add(Aspect.SENSES, 3), new ThaumcraftApi.EntityTagsNBT[0]);
        ThaumcraftApi.registerEntityTag("thaumicaugmentation.autocaster_eldritch", new AspectList().add(Aspect.MECHANISM, 15).add(Aspect.ELDRITCH, 15).add(Aspect.AVERSION, 5).add(Aspect.SENSES, 3), new ThaumcraftApi.EntityTagsNBT[0]);
        ThaumcraftApi.registerEntityTag("thaumicaugmentation.eldritch_guardian", new AspectList().add(Aspect.ELDRITCH, 20).add(Aspect.DEATH, 20).add(Aspect.UNDEAD, 20), new ThaumcraftApi.EntityTagsNBT[0]);
        ThaumcraftApi.registerEntityTag("thaumicaugmentation.eldritch_warden", new AspectList().add(Aspect.ELDRITCH, 40).add(Aspect.DEATH, 40).add(Aspect.UNDEAD, 40), new ThaumcraftApi.EntityTagsNBT[0]);
        ThaumcraftApi.registerEntityTag("thaumicaugmentation.eldritch_golem", new AspectList().add(Aspect.ELDRITCH, 40).add(Aspect.ENERGY, 40).add(Aspect.MECHANISM, 40), new ThaumcraftApi.EntityTagsNBT[0]);
        ThaumcraftApi.registerEntityTag("thaumicaugmentation.primal_wisp", new AspectList().add(Aspect.AIR, 30).add(Aspect.EARTH, 30).add(Aspect.ENTROPY, 30).add(Aspect.FIRE, 30).add(Aspect.ORDER, 30).add(Aspect.WATER, 30), new ThaumcraftApi.EntityTagsNBT[0]);
        ThaumcraftApi.registerEntityTag("thaumicaugmentation.shield_focus", new AspectList().add(Aspect.PROTECT, 20).add(Aspect.MAGIC, 10).add(Aspect.ENERGY, 5).add(Aspect.VOID, 5), new ThaumcraftApi.EntityTagsNBT[0]);
        AspectElementInteractionManager.init();
    }
    
    @SubscribeEvent
    public static void onMissingItemMapping(final RegistryEvent.MissingMappings<Item> event) {
        for (final RegistryEvent.MissingMappings.Mapping<Item> mapping : event.getMappings()) {
            if (RegistryHandler.ITEM_REMAP.containsKey(mapping.key)) {
                mapping.remap((IForgeRegistryEntry)RegistryHandler.ITEM_REMAP.get(mapping.key).get());
            }
        }
    }
    
    @SubscribeEvent
    public static void onMissingBlockMapping(final RegistryEvent.MissingMappings<Block> event) {
        for (final RegistryEvent.MissingMappings.Mapping<Block> mapping : event.getMappings()) {
            if (RegistryHandler.BLOCK_REMAP.containsKey(mapping.key)) {
                mapping.remap((IForgeRegistryEntry)RegistryHandler.BLOCK_REMAP.get(mapping.key).get());
            }
        }
    }
    
    static {
        ITEM_REMAP = new HashMap<ResourceLocation, Supplier<Item>>();
        BLOCK_REMAP = new HashMap<ResourceLocation, Supplier<Block>>();
        RegistryHandler.ITEM_REMAP.put(new ResourceLocation("thaumicaugmentation", "augment_caster_elemental"), () -> TAItems.AUGMENT_CUSTOM);
        RegistryHandler.BLOCK_REMAP.put(new ResourceLocation("thaumicaugmentation", "arcane_door"), () -> TABlocks.ARCANE_DOOR_THAUMIUM);
    }
}

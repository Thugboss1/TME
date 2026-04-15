// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution;

import net.minecraft.inventory.EntityEquipmentSlot;
import com.brandon3055.draconicevolution.items.Debugger;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import com.brandon3055.brandonscore.blocks.BlockBCore;
import javax.annotation.Nullable;
import com.brandon3055.brandonscore.registry.Feature;
import com.brandon3055.draconicevolution.items.EnderEnergyManipulator;
import com.brandon3055.draconicevolution.items.tools.CreativeExchanger;
import com.brandon3055.draconicevolution.items.MobSoul;
import com.brandon3055.draconicevolution.items.InfoTablet;
import com.brandon3055.draconicevolution.items.armor.DraconicArmor;
import com.brandon3055.draconicevolution.items.armor.WyvernArmor;
import com.brandon3055.draconicevolution.items.tools.CrystalBinder;
import com.brandon3055.draconicevolution.items.tools.Magnet;
import com.brandon3055.draconicevolution.items.tools.DislocatorBound;
import com.brandon3055.draconicevolution.items.tools.DislocatorAdvanced;
import com.brandon3055.draconicevolution.items.tools.Dislocator;
import com.brandon3055.draconicevolution.items.ToolUpgrade;
import com.brandon3055.draconicevolution.items.tools.DraconicSword;
import com.brandon3055.draconicevolution.items.tools.DraconicStaffOfPower;
import com.brandon3055.draconicevolution.items.tools.DraconicShovel;
import com.brandon3055.draconicevolution.items.tools.DraconicPick;
import com.brandon3055.draconicevolution.items.tools.DraconicHoe;
import com.brandon3055.draconicevolution.items.tools.DraconicBow;
import com.brandon3055.draconicevolution.items.tools.DraconicAxe;
import com.brandon3055.draconicevolution.items.tools.WyvernSword;
import com.brandon3055.draconicevolution.items.tools.WyvernShovel;
import com.brandon3055.draconicevolution.items.tools.WyvernPick;
import com.brandon3055.draconicevolution.items.tools.WyvernBow;
import com.brandon3055.draconicevolution.items.tools.WyvernAxe;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.items.tools.DraconiumCapacitor;
import com.brandon3055.brandonscore.items.ItemSimpleSubs;
import com.brandon3055.draconicevolution.items.ItemPersistent;
import com.brandon3055.draconicevolution.items.ItemCore;
import net.minecraft.item.Item;
import com.brandon3055.draconicevolution.blocks.tileentity.TilePlacedItem;
import com.brandon3055.draconicevolution.blocks.PlacedItem;
import com.brandon3055.draconicevolution.blocks.tileentity.TileCreativeRFCapacitor;
import com.brandon3055.draconicevolution.blocks.CreativeRFSource;
import com.brandon3055.draconicevolution.blocks.ChaosShardAtmos;
import com.brandon3055.draconicevolution.blocks.tileentity.TileChaosCrystal;
import com.brandon3055.draconicevolution.blocks.ChaosCrystal;
import com.brandon3055.draconicevolution.blocks.tileentity.TileDraconiumChest;
import com.brandon3055.draconicevolution.blocks.DraconiumChest;
import com.brandon3055.draconicevolution.blocks.tileentity.TileStabilizedSpawner;
import com.brandon3055.draconicevolution.blocks.machines.StabilizedSpawner;
import com.brandon3055.draconicevolution.blocks.reactor.ReactorComponent;
import com.brandon3055.draconicevolution.items.ReactorPart;
import com.brandon3055.draconicevolution.blocks.reactor.tileentity.TileReactorCore;
import com.brandon3055.draconicevolution.blocks.reactor.ReactorCore;
import com.brandon3055.draconicevolution.blocks.machines.FlowGate;
import com.brandon3055.draconicevolution.blocks.energynet.EnergyCrystal;
import com.brandon3055.draconicevolution.blocks.tileentity.TileCelestialManipulator;
import com.brandon3055.draconicevolution.blocks.machines.CelestialManipulator;
import com.brandon3055.draconicevolution.blocks.tileentity.TileCraftingInjector;
import com.brandon3055.draconicevolution.blocks.machines.CraftingInjector;
import com.brandon3055.draconicevolution.blocks.tileentity.TileFusionCraftingCore;
import com.brandon3055.draconicevolution.blocks.machines.FusionCraftingCore;
import com.brandon3055.draconicevolution.blocks.tileentity.TileInvisECoreBlock;
import com.brandon3055.draconicevolution.blocks.InvisECoreBlock;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEnergyPylon;
import com.brandon3055.draconicevolution.blocks.machines.EnergyPylon;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEnergyStorageCore;
import com.brandon3055.draconicevolution.blocks.machines.EnergyStorageCore;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEntityDetector;
import com.brandon3055.draconicevolution.blocks.machines.EntityDetector;
import com.brandon3055.draconicevolution.blocks.tileentity.TilePotentiometer;
import com.brandon3055.draconicevolution.blocks.Potentiometer;
import com.brandon3055.draconicevolution.blocks.tileentity.TileDissEnchanter;
import com.brandon3055.draconicevolution.blocks.machines.DissEnchanter;
import com.brandon3055.draconicevolution.blocks.tileentity.TileRainSensor;
import com.brandon3055.draconicevolution.blocks.RainSensor;
import com.brandon3055.draconicevolution.blocks.tileentity.TileDislocatorPedestal;
import com.brandon3055.draconicevolution.blocks.DislocatorPedestal;
import com.brandon3055.draconicevolution.blocks.tileentity.TileDislocatorReceptacle;
import com.brandon3055.draconicevolution.blocks.DislocatorReceptacle;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEnergyInfuser;
import com.brandon3055.draconicevolution.blocks.machines.EnergyInfuser;
import com.brandon3055.draconicevolution.blocks.ParticleGenerator;
import com.brandon3055.draconicevolution.blocks.tileentity.TileGrinder;
import com.brandon3055.draconicevolution.blocks.machines.Grinder;
import com.brandon3055.draconicevolution.blocks.tileentity.TileGenerator;
import com.brandon3055.draconicevolution.blocks.machines.Generator;
import com.brandon3055.draconicevolution.blocks.ItemDislocationInhibitor;
import com.brandon3055.draconicevolution.blocks.tileentity.TilePortal;
import com.brandon3055.draconicevolution.blocks.Portal;
import com.brandon3055.brandonscore.blocks.BlockMobSafe;
import com.brandon3055.draconicevolution.blocks.itemblock.ItemDraconiumBlock;
import com.brandon3055.draconicevolution.blocks.DraconiumBlock;
import com.brandon3055.brandonscore.blocks.ItemBlockBCore;
import com.brandon3055.brandonscore.registry.ModFeature;
import com.brandon3055.draconicevolution.blocks.DraconiumOre;
import net.minecraft.creativetab.CreativeTabs;
import com.brandon3055.brandonscore.registry.ModFeatures;
import net.minecraftforge.fml.common.registry.GameRegistry;
import com.brandon3055.brandonscore.registry.IModFeatures;

@GameRegistry.ObjectHolder("draconicevolution")
@ModFeatures(modid = "draconicevolution")
public class DEFeatures implements IModFeatures
{
    private CreativeTabs[] tabs;
    @ModFeature(name = "draconium_ore", variantMap = { "0:type=normal", "1:type=nether", "2:type=end" }, itemBlock = ItemBlockBCore.class)
    public static DraconiumOre draconiumOre;
    @ModFeature(name = "draconium_block", variantMap = { "0:charged=false", "1:charged=true" }, itemBlock = ItemDraconiumBlock.class)
    public static DraconiumBlock draconiumBlock;
    @ModFeature(name = "draconic_block")
    public static BlockMobSafe draconicBlock;
    @ModFeature(name = "infused_obsidian")
    public static BlockMobSafe infusedObsidian;
    @ModFeature(name = "portal", tileEntity = TilePortal.class)
    public static Portal portal;
    @ModFeature(name = "item_dislocation_inhibitor")
    public static ItemDislocationInhibitor itemDislocationInhibitor;
    @ModFeature(name = "generator", tileEntity = TileGenerator.class, itemBlock = ItemBlockBCore.class, cTab = 1)
    public static Generator generator;
    @ModFeature(name = "grinder", tileEntity = TileGrinder.class, itemBlock = ItemBlockBCore.class, cTab = 1)
    public static Grinder grinder;
    @ModFeature(name = "particle_generator", variantMap = { "0:type=normal", "1:type=inverted", "2:type=stabilizer", "3:type=stabilizer" }, cTab = 1, itemBlock = ItemBlockBCore.class)
    public static ParticleGenerator particleGenerator;
    @ModFeature(name = "energy_infuser", tileEntity = TileEnergyInfuser.class, itemBlock = ItemBlockBCore.class, cTab = 1)
    public static EnergyInfuser energyInfuser;
    @ModFeature(name = "dislocator_receptacle", tileEntity = TileDislocatorReceptacle.class, itemBlock = ItemBlockBCore.class, cTab = 1)
    public static DislocatorReceptacle dislocatorReceptacle;
    @ModFeature(name = "dislocator_pedestal", tileEntity = TileDislocatorPedestal.class, cTab = 1)
    public static DislocatorPedestal dislocatorPedestal;
    @ModFeature(name = "rain_sensor", tileEntity = TileRainSensor.class, cTab = 1)
    public static RainSensor rainSensor;
    @ModFeature(name = "diss_enchanter", tileEntity = TileDissEnchanter.class, itemBlock = ItemBlockBCore.class, cTab = 1)
    public static DissEnchanter dissEnchanter;
    @ModFeature(name = "potentiometer", tileEntity = TilePotentiometer.class, cTab = 1)
    public static Potentiometer potentiometer;
    @ModFeature(name = "entity_detector", tileEntity = TileEntityDetector.class, variantMap = { "0:advanced=false", "1:advanced=true" }, itemBlock = ItemBlockBCore.class, cTab = 1)
    public static EntityDetector entityDetector;
    @ModFeature(name = "energy_storage_core", tileEntity = TileEnergyStorageCore.class, cTab = 1)
    public static EnergyStorageCore energyStorageCore;
    @ModFeature(name = "energy_pylon", tileEntity = TileEnergyPylon.class, cTab = 1)
    public static EnergyPylon energyPylon;
    @ModFeature(name = "invis_e_core_block", tileEntity = TileInvisECoreBlock.class, cTab = -1)
    public static InvisECoreBlock invisECoreBlock;
    @ModFeature(name = "fusion_crafting_core", tileEntity = TileFusionCraftingCore.class, itemBlock = ItemBlockBCore.class, cTab = 1)
    public static FusionCraftingCore fusionCraftingCore;
    @ModFeature(name = "crafting_injector", variantMap = { "0:facing=up,tier=basic", "1:facing=up,tier=wyvern", "2:facing=up,tier=draconic", "3:facing=up,tier=chaotic" }, tileEntity = TileCraftingInjector.class, itemBlock = ItemBlockBCore.class, cTab = 1)
    public static CraftingInjector craftingInjector;
    @ModFeature(name = "celestial_manipulator", tileEntity = TileCelestialManipulator.class, cTab = 1)
    public static CelestialManipulator celestialManipulator;
    @ModFeature(name = "energy_crystal", itemBlock = ItemBlockBCore.class)
    public static EnergyCrystal energyCrystal;
    @ModFeature(name = "flow_gate", variantMap = { "0:facing=north,type=flux", "8:facing=north,type=fluid" }, itemBlock = ItemBlockBCore.class, cTab = 1)
    public static FlowGate flowGate;
    @ModFeature(name = "reactor_core", tileEntity = TileReactorCore.class, itemBlock = ItemBlockBCore.class, cTab = 1)
    public static ReactorCore reactorCore;
    @ModFeature(name = "reactor_part", cTab = 1)
    public static ReactorPart reactorPart;
    @ModFeature(name = "reactor_component", itemBlock = ItemBlockBCore.class, cTab = 1)
    public static ReactorComponent reactorComponent;
    @ModFeature(name = "draconic_spawner", tileEntity = TileStabilizedSpawner.class, itemBlock = ItemBlockBCore.class)
    public static StabilizedSpawner stabilizedSpawner;
    @ModFeature(name = "draconium_chest", tileEntity = TileDraconiumChest.class, itemBlock = ItemBlockBCore.class)
    public static DraconiumChest draconiumChest;
    @ModFeature(name = "chaos_crystal", tileEntity = TileChaosCrystal.class, cTab = -1)
    public static ChaosCrystal chaosCrystal;
    @ModFeature(name = "chaos_shard_atmos", cTab = -1)
    public static ChaosShardAtmos chaosShardAtmos;
    @ModFeature(name = "creative_rf_source", tileEntity = TileCreativeRFCapacitor.class, cTab = 1)
    public static CreativeRFSource creativeRFSource;
    @ModFeature(name = "placed_item", tileEntity = TilePlacedItem.class, cTab = -1)
    public static PlacedItem placedItem;
    @ModFeature(name = "draconium_dust", stateOverride = "simple_components#type=draconiumDust")
    public static Item draconiumDust;
    @ModFeature(name = "draconium_ingot", stateOverride = "simple_components#type=draconiumIngot")
    public static Item draconiumIngot;
    @ModFeature(name = "draconic_ingot", stateOverride = "simple_components#type=draconicIngot")
    public static Item draconicIngot;
    @ModFeature(name = "draconic_core", stateOverride = "simple_components#type=draconicCore")
    public static ItemCore draconicCore;
    @ModFeature(name = "wyvern_core", stateOverride = "simple_components#type=wyvernCore")
    public static ItemCore wyvernCore;
    @ModFeature(name = "awakened_core", stateOverride = "simple_components#type=awakenedCore")
    public static ItemCore awakenedCore;
    @ModFeature(name = "chaotic_core", stateOverride = "simple_components#type=chaoticCore")
    public static ItemCore chaoticCore;
    @ModFeature(name = "wyvern_energy_core", stateOverride = "simple_components#type=wyvernECore")
    public static Item wyvernEnergyCore;
    @ModFeature(name = "draconic_energy_core", stateOverride = "simple_components#type=draconicECore")
    public static Item draconicEnergyCore;
    @ModFeature(name = "dragon_heart", stateOverride = "simple_components#type=dragonHeart")
    public static ItemPersistent dragonHeart;
    @ModFeature(name = "debugger", stateOverride = "simple_components#type=draconicIngot")
    public static Item debugger;
    @ModFeature(name = "nugget", variantMap = { "0:type=draconium", "1:type=awakened" })
    public static ItemSimpleSubs nugget;
    @ModFeature(name = "chaos_shard", variantMap = { "0:type=shard", "1:type=fragLarge", "2:type=fragMedium", "3:type=fragSmall" })
    public static ItemSimpleSubs chaosShard;
    @ModFeature(name = "draconium_capacitor", variantMap = { "0:type=wyvern", "1:type=draconic", "2:type=creative" }, cTab = 1)
    public static DraconiumCapacitor draconiumCapacitor;
    public static ItemStack wyvernCapacitor;
    public static ItemStack draconicCapacitor;
    public static ItemStack creativeCapacitor;
    @ModFeature(name = "wyvern_axe", cTab = 1)
    public static WyvernAxe wyvernAxe;
    @ModFeature(name = "wyvern_bow", cTab = 1)
    public static WyvernBow wyvernBow;
    @ModFeature(name = "wyvern_pick", cTab = 1)
    public static WyvernPick wyvernPick;
    @ModFeature(name = "wyvern_shovel", cTab = 1)
    public static WyvernShovel wyvernShovel;
    @ModFeature(name = "wyvern_sword", cTab = 1)
    public static WyvernSword wyvernSword;
    @ModFeature(name = "draconic_axe", cTab = 1)
    public static DraconicAxe draconicAxe;
    @ModFeature(name = "draconic_bow", cTab = 1)
    public static DraconicBow draconicBow;
    @ModFeature(name = "draconic_hoe", cTab = 1)
    public static DraconicHoe draconicHoe;
    @ModFeature(name = "draconic_pick", cTab = 1)
    public static DraconicPick draconicPick;
    @ModFeature(name = "draconic_shovel", cTab = 1)
    public static DraconicShovel draconicShovel;
    @ModFeature(name = "draconic_staff_of_power", cTab = 1)
    public static DraconicStaffOfPower draconicStaffOfPower;
    @ModFeature(name = "draconic_sword", cTab = 1)
    public static DraconicSword draconicSword;
    @ModFeature(name = "tool_upgrade", cTab = 1)
    public static ToolUpgrade toolUpgrade;
    @ModFeature(name = "dislocator", cTab = 1)
    public static Dislocator dislocator;
    @ModFeature(name = "dislocator_advanced", cTab = 1)
    public static DislocatorAdvanced dislocatorAdvanced;
    @ModFeature(name = "dislocator_bound", cTab = 1)
    public static DislocatorBound dislocatorBound;
    @ModFeature(name = "magnet", cTab = 1, stateOverride = "misc", variantMap = { "0:type=magnet_basic", "1:type=magnet_advanced" })
    public static Magnet magnet;
    @ModFeature(name = "crystal_binder", stateOverride = "misc#type=crystal_binder")
    public static CrystalBinder crystalBinder;
    @ModFeature(name = "wyvern_helm", cTab = 1, stateOverride = "armor#type=wyvernHelm")
    public static WyvernArmor wyvernHelm;
    @ModFeature(name = "wyvern_chest", cTab = 1, stateOverride = "armor#type=wyvernChest")
    public static WyvernArmor wyvernChest;
    @ModFeature(name = "wyvern_legs", cTab = 1, stateOverride = "armor#type=wyvernLegs")
    public static WyvernArmor wyvernLegs;
    @ModFeature(name = "wyvern_boots", cTab = 1, stateOverride = "armor#type=wyvernBoots")
    public static WyvernArmor wyvernBoots;
    @ModFeature(name = "draconic_helm", cTab = 1, stateOverride = "armor#type=draconicHelm")
    public static DraconicArmor draconicHelm;
    @ModFeature(name = "draconic_chest", cTab = 1, stateOverride = "armor#type=draconicChest")
    public static DraconicArmor draconicChest;
    @ModFeature(name = "draconic_legs", cTab = 1, stateOverride = "armor#type=draconicLegs")
    public static DraconicArmor draconicLegs;
    @ModFeature(name = "draconic_boots", cTab = 1, stateOverride = "armor#type=draconicBoots")
    public static DraconicArmor draconicBoots;
    @ModFeature(name = "info_tablet", stateOverride = "simple_components#type=info_tablet", cTab = 1)
    public static InfoTablet infoTablet;
    @ModFeature(name = "mob_soul")
    public static MobSoul mobSoul;
    @ModFeature(name = "creative_exchanger", stateOverride = "misc#type=creative_exchanger", cTab = 1)
    public static CreativeExchanger creativeExchanger;
    @ModFeature(name = "ender_energy_manipulator", cTab = 1)
    public static EnderEnergyManipulator enderEnergyManipulator;
    
    public DEFeatures() {
        this.tabs = new CreativeTabs[] { DraconicEvolution.tabBlocksItems, DraconicEvolution.tabToolsWeapons };
    }
    
    @Nullable
    public CreativeTabs getCreativeTab(final Feature feature) {
        return (feature.creativeTab() == -1) ? null : this.tabs[feature.creativeTab()];
    }
    
    static {
        DEFeatures.draconiumOre = (DraconiumOre)new DraconiumOre().func_149711_c(10.0f).func_149752_b(20.0f);
        DEFeatures.draconiumBlock = (DraconiumBlock)new DraconiumBlock().func_149711_c(10.0f).func_149752_b(20.0f);
        DEFeatures.draconicBlock = (BlockMobSafe)((BlockBCore)new BlockMobSafe(Material.field_151573_f) {
            public float getEnchantPowerBonus(final World world, final BlockPos pos) {
                return 12.0f;
            }
        }.func_149711_c(20.0f).func_149752_b(1000.0f)).setHarvestTool("pickaxe", 4);
        DEFeatures.infusedObsidian = (BlockMobSafe)((BlockBCore)new BlockMobSafe(Material.field_151573_f).func_149711_c(100.0f).func_149752_b(4000.0f)).setHarvestTool("pickaxe", 4);
        DEFeatures.portal = new Portal();
        DEFeatures.itemDislocationInhibitor = new ItemDislocationInhibitor();
        DEFeatures.generator = new Generator();
        DEFeatures.grinder = new Grinder();
        DEFeatures.particleGenerator = new ParticleGenerator();
        DEFeatures.energyInfuser = new EnergyInfuser();
        DEFeatures.dislocatorReceptacle = new DislocatorReceptacle();
        DEFeatures.dislocatorPedestal = new DislocatorPedestal();
        DEFeatures.rainSensor = new RainSensor();
        DEFeatures.dissEnchanter = new DissEnchanter();
        DEFeatures.potentiometer = new Potentiometer();
        DEFeatures.entityDetector = new EntityDetector();
        DEFeatures.energyStorageCore = new EnergyStorageCore();
        DEFeatures.energyPylon = new EnergyPylon();
        DEFeatures.invisECoreBlock = new InvisECoreBlock();
        DEFeatures.fusionCraftingCore = new FusionCraftingCore();
        DEFeatures.craftingInjector = new CraftingInjector();
        DEFeatures.celestialManipulator = new CelestialManipulator();
        DEFeatures.energyCrystal = new EnergyCrystal();
        DEFeatures.flowGate = new FlowGate();
        DEFeatures.reactorCore = new ReactorCore();
        DEFeatures.reactorPart = new ReactorPart();
        DEFeatures.reactorComponent = new ReactorComponent();
        DEFeatures.stabilizedSpawner = new StabilizedSpawner();
        DEFeatures.draconiumChest = new DraconiumChest();
        DEFeatures.chaosCrystal = new ChaosCrystal();
        DEFeatures.chaosShardAtmos = new ChaosShardAtmos();
        DEFeatures.creativeRFSource = new CreativeRFSource();
        DEFeatures.placedItem = new PlacedItem();
        DEFeatures.draconiumDust = new Item();
        DEFeatures.draconiumIngot = new Item();
        DEFeatures.draconicIngot = new Item();
        DEFeatures.draconicCore = new ItemCore();
        DEFeatures.wyvernCore = new ItemCore();
        DEFeatures.awakenedCore = new ItemCore();
        DEFeatures.chaoticCore = new ItemCore();
        DEFeatures.wyvernEnergyCore = new Item();
        DEFeatures.draconicEnergyCore = new Item();
        DEFeatures.dragonHeart = new ItemPersistent();
        DEFeatures.debugger = (Item)new Debugger();
        DEFeatures.nugget = new ItemSimpleSubs(new String[] { "0:draconium", "1:awakened" });
        DEFeatures.chaosShard = new ItemSimpleSubs(new String[] { "0:shard", "1:fragLarge", "2:fragMedium", "3:fragSmall" });
        DEFeatures.draconiumCapacitor = new DraconiumCapacitor();
        DEFeatures.wyvernCapacitor = new ItemStack((Item)DEFeatures.draconiumCapacitor, 1, 0);
        DEFeatures.draconicCapacitor = new ItemStack((Item)DEFeatures.draconiumCapacitor, 1, 1);
        DEFeatures.creativeCapacitor = new ItemStack((Item)DEFeatures.draconiumCapacitor, 1, 2);
        DEFeatures.wyvernAxe = new WyvernAxe();
        DEFeatures.wyvernBow = new WyvernBow();
        DEFeatures.wyvernPick = new WyvernPick();
        DEFeatures.wyvernShovel = new WyvernShovel();
        DEFeatures.wyvernSword = new WyvernSword();
        DEFeatures.draconicAxe = new DraconicAxe();
        DEFeatures.draconicBow = new DraconicBow();
        DEFeatures.draconicHoe = new DraconicHoe();
        DEFeatures.draconicPick = new DraconicPick();
        DEFeatures.draconicShovel = new DraconicShovel();
        DEFeatures.draconicStaffOfPower = new DraconicStaffOfPower();
        DEFeatures.draconicSword = new DraconicSword();
        DEFeatures.toolUpgrade = new ToolUpgrade();
        DEFeatures.dislocator = new Dislocator();
        DEFeatures.dislocatorAdvanced = new DislocatorAdvanced();
        DEFeatures.dislocatorBound = new DislocatorBound();
        DEFeatures.magnet = new Magnet();
        DEFeatures.crystalBinder = new CrystalBinder();
        DEFeatures.wyvernHelm = new WyvernArmor(0, EntityEquipmentSlot.HEAD);
        DEFeatures.wyvernChest = new WyvernArmor(1, EntityEquipmentSlot.CHEST);
        DEFeatures.wyvernLegs = new WyvernArmor(2, EntityEquipmentSlot.LEGS);
        DEFeatures.wyvernBoots = new WyvernArmor(3, EntityEquipmentSlot.FEET);
        DEFeatures.draconicHelm = new DraconicArmor(0, EntityEquipmentSlot.HEAD);
        DEFeatures.draconicChest = new DraconicArmor(1, EntityEquipmentSlot.CHEST);
        DEFeatures.draconicLegs = new DraconicArmor(2, EntityEquipmentSlot.LEGS);
        DEFeatures.draconicBoots = new DraconicArmor(3, EntityEquipmentSlot.FEET);
        DEFeatures.infoTablet = new InfoTablet();
        DEFeatures.mobSoul = new MobSoul();
        DEFeatures.creativeExchanger = new CreativeExchanger();
        DEFeatures.enderEnergyManipulator = new EnderEnergyManipulator();
    }
}

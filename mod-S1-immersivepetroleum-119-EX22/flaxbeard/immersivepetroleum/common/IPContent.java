// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityCrusher;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityExcavator;
import blusunrize.immersiveengineering.common.IEContent;
import flaxbeard.immersivepetroleum.api.crafting.LubricantHandler;
import blusunrize.immersiveengineering.api.crafting.MixerRecipe;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import flaxbeard.immersivepetroleum.common.blocks.multiblocks.MultiblockPumpjack;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import flaxbeard.immersivepetroleum.common.blocks.multiblocks.MultiblockDistillationTower;
import flaxbeard.immersivepetroleum.common.blocks.metal.TileEntityGasGenerator;
import flaxbeard.immersivepetroleum.common.blocks.metal.TileEntityAutoLubricator;
import flaxbeard.immersivepetroleum.common.blocks.metal.TileEntityPumpjack;
import net.minecraft.tileentity.TileEntity;
import flaxbeard.immersivepetroleum.common.blocks.metal.TileEntityDistillationTower;
import net.minecraft.util.DamageSource;
import blusunrize.immersiveengineering.api.tool.ChemthrowerHandler;
import flaxbeard.immersivepetroleum.api.crafting.LubricatedHandler;
import blusunrize.immersiveengineering.common.util.IEPotions;
import net.minecraft.potion.PotionEffect;
import flaxbeard.immersivepetroleum.common.items.ItemOilCan;
import flaxbeard.immersivepetroleum.common.items.ItemIPUpgrade;
import flaxbeard.immersivepetroleum.common.items.ItemSpeedboat;
import flaxbeard.immersivepetroleum.common.items.ItemProjector;
import flaxbeard.immersivepetroleum.common.items.ItemIPBase;
import flaxbeard.immersivepetroleum.common.blocks.metal.BlockTypes_Dummy;
import flaxbeard.immersivepetroleum.common.blocks.ItemBlockIPBase;
import net.minecraft.block.properties.PropertyEnum;
import flaxbeard.immersivepetroleum.common.blocks.stone.BlockTypes_IPStoneDecoration;
import flaxbeard.immersivepetroleum.common.blocks.BlockIPMetalDevice;
import flaxbeard.immersivepetroleum.common.blocks.BlockIPMetalMultiblocks;
import flaxbeard.immersivepetroleum.common.blocks.BlockNapalm;
import net.minecraft.block.material.Material;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import flaxbeard.immersivepetroleum.ImmersivePetroleum;
import flaxbeard.immersivepetroleum.common.entity.EntitySpeedboat;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.item.Item;
import flaxbeard.immersivepetroleum.common.blocks.BlockIPBase;
import flaxbeard.immersivepetroleum.common.blocks.BlockIPFluid;
import net.minecraft.block.Block;
import java.util.ArrayList;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "immersivepetroleum")
public class IPContent
{
    public static ArrayList<Block> registeredIPBlocks;
    public static BlockIPFluid blockFluidCrudeOil;
    public static BlockIPFluid blockFluidDiesel;
    public static BlockIPFluid blockFluidLubricant;
    public static BlockIPFluid blockFluidGasoline;
    public static BlockIPFluid blockFluidNapalm;
    public static BlockIPBase blockMetalMultiblock;
    public static BlockIPBase blockStoneDecoration;
    public static BlockIPBase blockMetalDevice;
    public static BlockIPBase blockDummy;
    public static ArrayList<Item> registeredIPItems;
    public static Item itemMaterial;
    public static Item itemProjector;
    public static Item itemSpeedboat;
    public static Item itemUpgrades;
    public static Item itemOilCan;
    public static Fluid fluidCrudeOil;
    public static Fluid fluidDiesel;
    public static Fluid fluidLubricant;
    public static Fluid fluidGasoline;
    public static Fluid fluidNapalm;
    
    public static void preInit() {
        EntityRegistry.registerModEntity(new ResourceLocation("immersivepetroleum", "speedboat"), (Class)EntitySpeedboat.class, "speedboat", 0, (Object)ImmersivePetroleum.INSTANCE, 80, 3, true);
        IPContent.fluidCrudeOil = new Fluid("oil", new ResourceLocation("immersivepetroleum:blocks/fluid/oil_still"), new ResourceLocation("immersivepetroleum:blocks/fluid/oil_flow")).setDensity(1000).setViscosity(2250);
        if (!FluidRegistry.registerFluid(IPContent.fluidCrudeOil)) {
            IPContent.fluidCrudeOil = FluidRegistry.getFluid("oil");
        }
        FluidRegistry.addBucketForFluid(IPContent.fluidCrudeOil);
        IPContent.fluidDiesel = new Fluid("diesel", new ResourceLocation("immersivepetroleum:blocks/fluid/diesel_still"), new ResourceLocation("immersivepetroleum:blocks/fluid/diesel_flow")).setDensity(789).setViscosity(1750);
        if (!FluidRegistry.registerFluid(IPContent.fluidDiesel)) {
            IPContent.fluidDiesel = FluidRegistry.getFluid("diesel");
        }
        FluidRegistry.addBucketForFluid(IPContent.fluidDiesel);
        IPContent.fluidLubricant = new Fluid("lubricant", new ResourceLocation("immersivepetroleum:blocks/fluid/lubricant_still"), new ResourceLocation("immersivepetroleum:blocks/fluid/lubricant_flow")).setDensity(925).setViscosity(1000);
        if (!FluidRegistry.registerFluid(IPContent.fluidLubricant)) {
            IPContent.fluidLubricant = FluidRegistry.getFluid("lubricant");
        }
        FluidRegistry.addBucketForFluid(IPContent.fluidLubricant);
        IPContent.fluidGasoline = new Fluid("gasoline", new ResourceLocation("immersivepetroleum:blocks/fluid/gasoline_still"), new ResourceLocation("immersivepetroleum:blocks/fluid/gasoline_flow")).setDensity(789).setViscosity(1200);
        if (!FluidRegistry.registerFluid(IPContent.fluidGasoline)) {
            IPContent.fluidGasoline = FluidRegistry.getFluid("gasoline");
        }
        FluidRegistry.addBucketForFluid(IPContent.fluidGasoline);
        IPContent.fluidNapalm = new Fluid("napalm", new ResourceLocation("immersivepetroleum:blocks/fluid/napalm_still"), new ResourceLocation("immersivepetroleum:blocks/fluid/napalm_flow")).setDensity(1000).setViscosity(4000);
        if (!FluidRegistry.registerFluid(IPContent.fluidNapalm)) {
            IPContent.fluidNapalm = FluidRegistry.getFluid("napalm");
        }
        FluidRegistry.addBucketForFluid(IPContent.fluidNapalm);
        IPContent.blockFluidCrudeOil = new BlockIPFluid("fluid_crude_oil", IPContent.fluidCrudeOil, Material.field_151586_h).setFlammability(60, 200);
        IPContent.blockFluidDiesel = new BlockIPFluid("fluid_diesel", IPContent.fluidDiesel, Material.field_151586_h).setFlammability(60, 600);
        IPContent.blockFluidLubricant = new BlockIPFluid("fluid_lubricant", IPContent.fluidLubricant, Material.field_151586_h);
        IPContent.blockFluidGasoline = new BlockIPFluid("fluid_gasoline", IPContent.fluidGasoline, Material.field_151586_h).setFlammability(60, 200);
        IPContent.blockFluidNapalm = new BlockNapalm("fluid_napalm", IPContent.fluidNapalm, Material.field_151586_h).setFlammability(100, 600);
        IPContent.blockMetalMultiblock = new BlockIPMetalMultiblocks();
        IPContent.blockMetalDevice = new BlockIPMetalDevice();
        IPContent.blockStoneDecoration = (BlockIPBase)new BlockIPBase("stone_decoration", Material.field_151576_e, PropertyEnum.func_177709_a("type", (Class)BlockTypes_IPStoneDecoration.class), ItemBlockIPBase.class, new Object[0]).func_149711_c(2.0f).func_149752_b(10.0f);
        IPContent.blockDummy = new BlockIPBase("dummy", Material.field_151576_e, (PropertyEnum<E>)PropertyEnum.func_177709_a("type", (Class)BlockTypes_Dummy.class), ItemBlockIPBase.class, new Object[0]);
        IPContent.itemMaterial = new ItemIPBase("material", 64, new String[] { "bitumen" });
        IPContent.itemProjector = new ItemProjector("schematic");
        IPContent.itemSpeedboat = new ItemSpeedboat("speedboat");
        IPContent.itemUpgrades = new ItemIPUpgrade("upgrades");
        IPContent.itemOilCan = new ItemOilCan("oil_can");
    }
    
    public static void init() {
        IPContent.blockFluidCrudeOil.setPotionEffects(new PotionEffect(IEPotions.flammable, 100, 1));
        IPContent.blockFluidDiesel.setPotionEffects(new PotionEffect(IEPotions.flammable, 100, 1));
        IPContent.blockFluidLubricant.setPotionEffects(new PotionEffect(IEPotions.slippery, 100, 1));
        IPContent.blockFluidNapalm.setPotionEffects(new PotionEffect(IEPotions.flammable, 140, 2));
        ChemthrowerHandler.registerEffect("lubricant", (ChemthrowerHandler.ChemthrowerEffect)new LubricatedHandler.LubricantEffect());
        ChemthrowerHandler.registerEffect("plantoil", (ChemthrowerHandler.ChemthrowerEffect)new LubricatedHandler.LubricantEffect());
        ChemthrowerHandler.registerEffect("gasoline", (ChemthrowerHandler.ChemthrowerEffect)new ChemthrowerHandler.ChemthrowerEffect_Potion((DamageSource)null, 0.0f, IEPotions.flammable, 60, 1));
        ChemthrowerHandler.registerFlammable("gasoline");
        ChemthrowerHandler.registerEffect("lubricant", (ChemthrowerHandler.ChemthrowerEffect)new ChemthrowerHandler.ChemthrowerEffect_Potion((DamageSource)null, 0.0f, IEPotions.slippery, 60, 1));
        ChemthrowerHandler.registerEffect("napalm", (ChemthrowerHandler.ChemthrowerEffect)new ChemthrowerHandler.ChemthrowerEffect_Potion((DamageSource)null, 0.0f, IEPotions.flammable, 60, 2));
        ChemthrowerHandler.registerFlammable("napalm");
        registerTile((Class<? extends TileEntity>)TileEntityDistillationTower.class);
        registerTile((Class<? extends TileEntity>)TileEntityDistillationTower.TileEntityDistillationTowerParent.class);
        registerTile((Class<? extends TileEntity>)TileEntityPumpjack.class);
        registerTile((Class<? extends TileEntity>)TileEntityPumpjack.TileEntityPumpjackParent.class);
        registerTile((Class<? extends TileEntity>)TileEntityAutoLubricator.class);
        registerTile((Class<? extends TileEntity>)TileEntityGasGenerator.class);
        MultiblockHandler.registerMultiblock((MultiblockHandler.IMultiblock)MultiblockDistillationTower.instance);
        MultiblockHandler.registerMultiblock((MultiblockHandler.IMultiblock)MultiblockPumpjack.instance);
        ForgeRegistries.RECIPES.register(new SchematicCraftingHandler().setRegistryName("immersivepetroleum", "projector"));
        final Config.IPConfig.Extraction extraction = Config.IPConfig.extraction;
        Config.addConfigReservoirs(Config.IPConfig.Extraction.reservoirs);
        Config.addFuel(Config.IPConfig.Generation.fuels);
        Config.addBoatFuel(Config.IPConfig.Miscellaneous.boat_fuels);
        Config.addDistillationRecipes(Config.IPConfig.Refining.towerRecipes, Config.IPConfig.Refining.towerByproduct);
        MixerRecipe.addRecipe(new FluidStack(IPContent.fluidNapalm, 500), new FluidStack(IPContent.fluidGasoline, 500), new Object[] { "dustAluminum", "dustAluminum", "dustAluminum" }, 3200);
        LubricantHandler.registerLubricant(IPContent.fluidLubricant, 3);
        LubricantHandler.registerLubricant(IEContent.fluidPlantoil, 12);
        LubricatedHandler.registerLubricatedTile((Class<? extends TileEntity>)TileEntityPumpjack.class, new TileEntityAutoLubricator.PumpjackLubricationHandler());
        LubricatedHandler.registerLubricatedTile((Class<? extends TileEntity>)TileEntityExcavator.class, new TileEntityAutoLubricator.ExcavatorLubricationHandler());
        LubricatedHandler.registerLubricatedTile((Class<? extends TileEntity>)TileEntityCrusher.class, new TileEntityAutoLubricator.CrusherLubricationHandler());
    }
    
    public static void registerTile(final Class<? extends TileEntity> tile) {
        String s = tile.getSimpleName();
        s = s.substring(s.indexOf("TileEntity") + "TileEntity".length());
        GameRegistry.registerTileEntity((Class)tile, "immersivepetroleum:" + s);
    }
    
    @SubscribeEvent
    public static void registerBlocks(final RegistryEvent.Register<Block> event) {
        for (final Block block : IPContent.registeredIPBlocks) {
            event.getRegistry().register(block.setRegistryName(createRegistryName(block.func_149739_a())));
        }
    }
    
    @SubscribeEvent
    public static void registerItems(final RegistryEvent.Register<Item> event) {
        for (final Item item : IPContent.registeredIPItems) {
            event.getRegistry().register(item.setRegistryName(createRegistryName(item.func_77658_a())));
        }
    }
    
    private static ResourceLocation createRegistryName(String unlocalized) {
        unlocalized = unlocalized.substring(unlocalized.indexOf("immersive"));
        unlocalized = unlocalized.replaceFirst("\\.", ":");
        return new ResourceLocation(unlocalized);
    }
    
    static {
        IPContent.registeredIPBlocks = new ArrayList<Block>();
        IPContent.registeredIPItems = new ArrayList<Item>();
    }
}

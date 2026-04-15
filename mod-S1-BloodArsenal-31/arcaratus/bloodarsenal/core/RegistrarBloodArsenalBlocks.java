// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.core;

import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraftforge.client.event.ModelRegistryEvent;
import arcaratus.bloodarsenal.tile.TileBloodCapacitor;
import arcaratus.bloodarsenal.tile.TileStasisPlate;
import net.minecraft.tileentity.TileEntity;
import arcaratus.bloodarsenal.tile.TileAltareAenigmatica;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.google.common.collect.Lists;
import arcaratus.bloodarsenal.block.BlockBloodCapacitor;
import arcaratus.bloodarsenal.block.fluid.BlockFluidRefinedLifeEssence;
import arcaratus.bloodarsenal.block.BlockStasisPlate;
import arcaratus.bloodarsenal.block.BlockAltareAenigmatica;
import arcaratus.bloodarsenal.block.BlockBloodBurnedString;
import arcaratus.bloodarsenal.block.BlockGlassShards;
import arcaratus.bloodarsenal.block.BlockBloodInfusedGlowstone;
import arcaratus.bloodarsenal.block.BlockBloodInfusedIron;
import arcaratus.bloodarsenal.block.BlockBloodTorch;
import arcaratus.bloodarsenal.block.BlockBloodStainedGlassPane;
import arcaratus.bloodarsenal.block.BlockBloodStainedGlass;
import arcaratus.bloodarsenal.block.BlockBloodInfusedWoodenFenceGate;
import arcaratus.bloodarsenal.block.BlockBloodInfusedWoodenFence;
import arcaratus.bloodarsenal.block.BlockBloodInfusedWoodenStairs;
import arcaratus.bloodarsenal.block.BlockBloodInfusedWoodenLog;
import arcaratus.bloodarsenal.block.BlockSlate;
import arcaratus.bloodarsenal.block.BlockBloodInfusedWoodenSlab;
import arcaratus.bloodarsenal.block.BlockBloodInfusedWoodenPlanks;
import net.minecraftforge.fluids.FluidRegistry;
import arcaratus.bloodarsenal.fluid.FluidCore;
import net.minecraftforge.event.RegistryEvent;
import java.util.List;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "bloodarsenal")
@GameRegistry.ObjectHolder("bloodarsenal")
public class RegistrarBloodArsenalBlocks
{
    public static final Block SLATE;
    public static final Block BLOOD_INFUSED_WOODEN_LOG;
    public static Block BLOOD_INFUSED_WOODEN_PLANKS;
    public static final Block BLOOD_INFUSED_WOODEN_STAIRS;
    public static Block BLOOD_INFUSED_WOODEN_DOUBLE_SLAB;
    public static Block BLOOD_INFUSED_WOODEN_SLAB;
    public static final Block BLOOD_INFUSED_WOODEN_FENCE;
    public static final Block BLOOD_INFUSED_WOODEN_FENCE_GATE;
    public static final Block BLOOD_STAINED_GLASS;
    public static final Block BLOOD_STAINED_GLASS_PANE;
    public static final Block BLOOD_TORCH;
    public static final Block BLOOD_INFUSED_IRON_BLOCK;
    public static final Block BLOOD_INFUSED_GLOWSTONE;
    public static final Block GLASS_SHARD_BLOCK;
    public static final Block BLOCK_BLOOD_BURNED_STRING;
    public static final Block ALTARE_AENIGMATICA;
    public static final Block STASIS_PLATE;
    public static final Block BLOOD_CAPACITOR;
    public static final Block REFINED_LIFE_ESSENCE;
    public static Fluid FLUID_REFINED_LIFE_ESSENCE;
    static List<Block> blocks;
    
    @SubscribeEvent
    public static void registerBlocks(final RegistryEvent.Register<Block> event) {
        FluidRegistry.registerFluid(RegistrarBloodArsenalBlocks.FLUID_REFINED_LIFE_ESSENCE = new FluidCore("refined_life_essence").setDensity(1200).setViscosity(1200));
        FluidRegistry.addBucketForFluid(RegistrarBloodArsenalBlocks.FLUID_REFINED_LIFE_ESSENCE);
        RegistrarBloodArsenalBlocks.BLOOD_INFUSED_WOODEN_PLANKS = registerBlock(event, new BlockBloodInfusedWoodenPlanks("blood_infused_wooden_planks"));
        RegistrarBloodArsenalBlocks.BLOOD_INFUSED_WOODEN_SLAB = registerBlock(event, (Block)new BlockBloodInfusedWoodenSlab.Half("blood_infused_wooden_slab"));
        RegistrarBloodArsenalBlocks.BLOOD_INFUSED_WOODEN_DOUBLE_SLAB = registerBlock(event, (Block)new BlockBloodInfusedWoodenSlab.Double("blood_infused_wooden_double_slab"));
        RegistrarBloodArsenalBlocks.blocks = Lists.newArrayList((Object[])new Block[] { (Block)new BlockSlate("slate"), (Block)new BlockBloodInfusedWoodenLog("blood_infused_wooden_log"), (Block)new BlockBloodInfusedWoodenStairs(RegistrarBloodArsenalBlocks.BLOOD_INFUSED_WOODEN_PLANKS.func_176223_P(), "blood_infused_wooden_stairs"), (Block)new BlockBloodInfusedWoodenFence("blood_infused_wooden_fence"), (Block)new BlockBloodInfusedWoodenFenceGate("blood_infused_wooden_fence_gate"), (Block)new BlockBloodStainedGlass("blood_stained_glass"), (Block)new BlockBloodStainedGlassPane("blood_stained_glass_pane"), (Block)new BlockBloodTorch("blood_torch"), new BlockBloodInfusedIron("blood_infused_iron_block"), new BlockBloodInfusedGlowstone("blood_infused_glowstone"), new BlockGlassShards("glass_shards"), (Block)new BlockBloodBurnedString("block_blood_burned_string"), new BlockAltareAenigmatica("altare_aenigmatica"), new BlockStasisPlate("stasis_plate"), (Block)new BlockFluidRefinedLifeEssence("refined_life_essence"), new BlockBloodCapacitor("blood_capacitor") });
        event.getRegistry().registerAll((IForgeRegistryEntry[])RegistrarBloodArsenalBlocks.blocks.toArray((IForgeRegistryEntry[])new Block[0]));
        RegistrarBloodArsenalBlocks.blocks.add(RegistrarBloodArsenalBlocks.BLOOD_INFUSED_WOODEN_PLANKS);
        RegistrarBloodArsenalBlocks.blocks.add(RegistrarBloodArsenalBlocks.BLOOD_INFUSED_WOODEN_SLAB);
        registerTileEntities();
    }
    
    private static void registerTileEntities() {
        registerTile((Class<? extends TileEntity>)TileAltareAenigmatica.class, "altare_aenigmatica");
        registerTile((Class<? extends TileEntity>)TileStasisPlate.class, "stasis_plate");
        registerTile((Class<? extends TileEntity>)TileBloodCapacitor.class, "blood_capacitor");
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public static void registerModels(final ModelRegistryEvent event) {
        ModelLoader.setCustomStateMapper(RegistrarBloodArsenalBlocks.REFINED_LIFE_ESSENCE, (IStateMapper)new StateMapperBase() {
            protected ModelResourceLocation func_178132_a(final IBlockState state) {
                return new ModelResourceLocation(state.func_177230_c().getRegistryName(), "fluid");
            }
        });
    }
    
    private static Block registerBlock(final RegistryEvent.Register<Block> event, final Block block) {
        event.getRegistry().register((IForgeRegistryEntry)block);
        return block;
    }
    
    private static void registerTile(final Class<? extends TileEntity> tile, final String name) {
        GameRegistry.registerTileEntity((Class)tile, new ResourceLocation("bloodarsenal", name));
    }
    
    static {
        SLATE = Blocks.field_150350_a;
        BLOOD_INFUSED_WOODEN_LOG = Blocks.field_150350_a;
        RegistrarBloodArsenalBlocks.BLOOD_INFUSED_WOODEN_PLANKS = Blocks.field_150350_a;
        BLOOD_INFUSED_WOODEN_STAIRS = Blocks.field_150350_a;
        RegistrarBloodArsenalBlocks.BLOOD_INFUSED_WOODEN_DOUBLE_SLAB = Blocks.field_150350_a;
        RegistrarBloodArsenalBlocks.BLOOD_INFUSED_WOODEN_SLAB = Blocks.field_150350_a;
        BLOOD_INFUSED_WOODEN_FENCE = Blocks.field_150350_a;
        BLOOD_INFUSED_WOODEN_FENCE_GATE = Blocks.field_150350_a;
        BLOOD_STAINED_GLASS = Blocks.field_150350_a;
        BLOOD_STAINED_GLASS_PANE = Blocks.field_150350_a;
        BLOOD_TORCH = Blocks.field_150350_a;
        BLOOD_INFUSED_IRON_BLOCK = Blocks.field_150350_a;
        BLOOD_INFUSED_GLOWSTONE = Blocks.field_150350_a;
        GLASS_SHARD_BLOCK = Blocks.field_150350_a;
        BLOCK_BLOOD_BURNED_STRING = Blocks.field_150350_a;
        ALTARE_AENIGMATICA = Blocks.field_150350_a;
        STASIS_PLATE = Blocks.field_150350_a;
        BLOOD_CAPACITOR = Blocks.field_150350_a;
        REFINED_LIFE_ESSENCE = Blocks.field_150350_a;
    }
}

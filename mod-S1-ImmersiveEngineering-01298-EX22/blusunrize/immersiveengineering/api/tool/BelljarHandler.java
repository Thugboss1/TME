// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.tool;

import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.BlockStem;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.BlockCrops;
import net.minecraftforge.fluids.FluidRegistry;
import java.util.List;
import com.google.common.collect.ImmutableList;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockChorusPlant;
import net.minecraft.block.Block;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.oredict.OreDictionary;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraft.util.ResourceLocation;
import blusunrize.immersiveengineering.api.ComparableItemStack;
import java.util.HashMap;
import java.util.HashSet;

public class BelljarHandler
{
    private static HashSet<IPlantHandler> plantHandlers;
    private static HashMap<ComparableItemStack, ResourceLocation> soilTextureMap;
    private static HashSet<FluidFertilizerHandler> fluidFertilizers;
    private static HashSet<ItemFertilizerHandler> itemFertilizers;
    public static float solidFertilizerModifier;
    public static float fluidFertilizerModifier;
    private static HashMap<ComparableItemStack, IngredientStack> seedSoilMap;
    private static HashMap<ComparableItemStack, ItemStack[]> seedOutputMap;
    private static HashMap<ComparableItemStack, IBlockState[]> seedRenderMap;
    public static DefaultPlantHandler cropHandler;
    public static DefaultPlantHandler stemHandler;
    public static DefaultPlantHandler stackingHandler;
    
    public static void registerHandler(final IPlantHandler handler) {
        BelljarHandler.plantHandlers.add(handler);
    }
    
    public static IPlantHandler getHandler(final ItemStack seed) {
        if (seed.func_190926_b()) {
            return null;
        }
        for (final IPlantHandler handler : BelljarHandler.plantHandlers) {
            if (handler.isValid(seed)) {
                return handler;
            }
        }
        return null;
    }
    
    public static void registerFluidFertilizer(final FluidFertilizerHandler handler) {
        BelljarHandler.fluidFertilizers.add(handler);
    }
    
    public static FluidFertilizerHandler getFluidFertilizerHandler(final FluidStack fluid) {
        if (fluid == null) {
            return null;
        }
        for (final FluidFertilizerHandler handler : BelljarHandler.fluidFertilizers) {
            if (handler.isValid(fluid)) {
                return handler;
            }
        }
        return null;
    }
    
    public static void registerItemFertilizer(final ItemFertilizerHandler handler) {
        BelljarHandler.itemFertilizers.add(handler);
    }
    
    public static ItemFertilizerHandler getItemFertilizerHandler(final ItemStack itemStack) {
        if (itemStack.func_190926_b()) {
            return null;
        }
        for (final ItemFertilizerHandler handler : BelljarHandler.itemFertilizers) {
            if (handler.isValid(itemStack)) {
                return handler;
            }
        }
        return null;
    }
    
    public static void registerBasicItemFertilizer(final ItemStack stack, final float growthMultiplier) {
        registerItemFertilizer(new ItemFertilizerHandler() {
            @Override
            public boolean isValid(@Nullable final ItemStack fertilizer) {
                return OreDictionary.itemMatches(stack, fertilizer, false);
            }
            
            @Override
            public float getGrowthMultiplier(final ItemStack fertilizer, final ItemStack seed, final ItemStack soil, final TileEntity tile) {
                return BelljarHandler.solidFertilizerModifier * growthMultiplier;
            }
        });
    }
    
    public static ResourceLocation getSoilTexture(final ItemStack soil) {
        return BelljarHandler.soilTextureMap.get(new ComparableItemStack(soil, false, false));
    }
    
    public static void init() {
        BelljarHandler.soilTextureMap.put(new ComparableItemStack(new ItemStack(Blocks.field_150346_d), false, false), new ResourceLocation("minecraft:blocks/farmland_wet"));
        registerHandler(BelljarHandler.cropHandler);
        registerHandler(BelljarHandler.stemHandler);
        registerHandler(BelljarHandler.stackingHandler);
        BelljarHandler.cropHandler.register(new ItemStack(Items.field_151014_N), new ItemStack[] { new ItemStack(Items.field_151015_O, 2), new ItemStack(Items.field_151014_N, 1) }, new ItemStack(Blocks.field_150346_d), Blocks.field_150464_aj.func_176223_P());
        BelljarHandler.cropHandler.register(new ItemStack(Items.field_151174_bG), new ItemStack[] { new ItemStack(Items.field_151174_bG, 2) }, new ItemStack(Blocks.field_150346_d), Blocks.field_150469_bN.func_176223_P());
        BelljarHandler.cropHandler.register(new ItemStack(Items.field_151172_bF), new ItemStack[] { new ItemStack(Items.field_151172_bF, 2) }, new ItemStack(Blocks.field_150346_d), Blocks.field_150459_bM.func_176223_P());
        BelljarHandler.cropHandler.register(new ItemStack(Items.field_185163_cU), new ItemStack[] { new ItemStack(Items.field_185164_cV, 2), new ItemStack(Items.field_185163_cU, 1) }, new ItemStack(Blocks.field_150346_d), Blocks.field_185773_cZ.func_176223_P());
        BelljarHandler.cropHandler.register(new ItemStack(Items.field_151075_bm), new ItemStack[] { new ItemStack(Items.field_151075_bm, 2) }, new ItemStack(Blocks.field_150425_aM), Blocks.field_150388_bm.func_176223_P());
        BelljarHandler.stemHandler.register(new ItemStack(Items.field_151080_bb), new ItemStack[] { new ItemStack(Blocks.field_150423_aK) }, new ItemStack(Blocks.field_150346_d), Blocks.field_150393_bb.func_176223_P());
        BelljarHandler.stemHandler.register(new ItemStack(Items.field_151081_bc), new ItemStack[] { new ItemStack(Blocks.field_150440_ba) }, new ItemStack(Blocks.field_150346_d), Blocks.field_150394_bc.func_176223_P());
        BelljarHandler.stackingHandler.register(new ItemStack(Items.field_151120_aE), new ItemStack[] { new ItemStack(Items.field_151120_aE, 2) }, "sand", Blocks.field_150436_aH.func_176223_P(), Blocks.field_150436_aH.func_176223_P());
        BelljarHandler.stackingHandler.register(new ItemStack((Block)Blocks.field_150434_aF), new ItemStack[] { new ItemStack((Block)Blocks.field_150434_aF, 2) }, "sand", Blocks.field_150434_aF.func_176223_P(), Blocks.field_150434_aF.func_176223_P());
        BelljarHandler.stackingHandler.register(new ItemStack(Blocks.field_185766_cS), new ItemStack[] { new ItemStack(Items.field_185161_cS, 1) }, new ItemStack(Blocks.field_150377_bs), Blocks.field_185765_cR.func_176223_P().func_177226_a((IProperty)BlockChorusPlant.field_185614_f, (Comparable)true).func_177226_a((IProperty)BlockChorusPlant.field_185613_e, (Comparable)true), Blocks.field_185765_cR.func_176223_P().func_177226_a((IProperty)BlockChorusPlant.field_185614_f, (Comparable)true).func_177226_a((IProperty)BlockChorusPlant.field_185613_e, (Comparable)true), Blocks.field_185766_cS.func_176223_P());
        final IngredientStack shroomSoil = new IngredientStack((List<ItemStack>)ImmutableList.of((Object)new ItemStack((Block)Blocks.field_150391_bh), (Object)new ItemStack(Blocks.field_150346_d, 1, 2)));
        BelljarHandler.cropHandler.register(new ItemStack((Block)Blocks.field_150337_Q), new ItemStack[] { new ItemStack((Block)Blocks.field_150337_Q, 2) }, shroomSoil, Blocks.field_150337_Q.func_176223_P());
        BelljarHandler.cropHandler.register(new ItemStack((Block)Blocks.field_150338_P), new ItemStack[] { new ItemStack((Block)Blocks.field_150338_P, 2) }, shroomSoil, Blocks.field_150338_P.func_176223_P());
        registerFluidFertilizer(new FluidFertilizerHandler() {
            @Override
            public boolean isValid(@Nullable final FluidStack fertilizer) {
                return fertilizer != null && fertilizer.getFluid() == FluidRegistry.WATER;
            }
            
            @Override
            public float getGrowthMultiplier(final FluidStack fertilizer, final ItemStack seed, final ItemStack soil, final TileEntity tile) {
                return BelljarHandler.fluidFertilizerModifier;
            }
        });
        registerItemFertilizer(new ItemFertilizerHandler() {
            final ItemStack bonemeal = new ItemStack(Items.field_151100_aR, 1, 15);
            
            @Override
            public boolean isValid(final ItemStack fertilizer) {
                return !fertilizer.func_190926_b() && OreDictionary.itemMatches(this.bonemeal, fertilizer, true);
            }
            
            @Override
            public float getGrowthMultiplier(final ItemStack fertilizer, final ItemStack seed, final ItemStack soil, final TileEntity tile) {
                return BelljarHandler.solidFertilizerModifier * 1.25f;
            }
        });
    }
    
    static {
        BelljarHandler.plantHandlers = new HashSet<IPlantHandler>();
        BelljarHandler.soilTextureMap = new HashMap<ComparableItemStack, ResourceLocation>();
        BelljarHandler.fluidFertilizers = new HashSet<FluidFertilizerHandler>();
        BelljarHandler.itemFertilizers = new HashSet<ItemFertilizerHandler>();
        BelljarHandler.solidFertilizerModifier = 1.0f;
        BelljarHandler.fluidFertilizerModifier = 1.0f;
        BelljarHandler.seedSoilMap = new HashMap<ComparableItemStack, IngredientStack>();
        BelljarHandler.seedOutputMap = new HashMap<ComparableItemStack, ItemStack[]>();
        BelljarHandler.seedRenderMap = new HashMap<ComparableItemStack, IBlockState[]>();
        BelljarHandler.cropHandler = new DefaultPlantHandler() {
            private HashSet<ComparableItemStack> validSeeds = new HashSet<ComparableItemStack>();
            
            @Override
            protected HashSet<ComparableItemStack> getSeedSet() {
                return this.validSeeds;
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public IBlockState[] getRenderedPlant(final ItemStack seed, final ItemStack soil, final float growth, final TileEntity tile) {
                final IBlockState[] states = BelljarHandler.seedRenderMap.get(new ComparableItemStack(seed, false, false));
                if (states != null) {
                    final IBlockState[] ret = new IBlockState[states.length];
                    for (int i = 0; i < states.length; ++i) {
                        if (states[i] != null) {
                            if (states[i].func_177230_c() instanceof BlockCrops) {
                                final int max = ((BlockCrops)states[i].func_177230_c()).func_185526_g();
                                ret[i] = ((BlockCrops)states[i].func_177230_c()).func_185528_e(Math.min(max, Math.round(max * growth)));
                            }
                            else {
                                for (final IProperty prop : states[i].func_177227_a()) {
                                    if ("age".equals(prop.func_177701_a()) && prop instanceof PropertyInteger) {
                                        int max2 = 0;
                                        for (final Integer allowed : ((PropertyInteger)prop).func_177700_c()) {
                                            if (allowed != null && allowed > max2) {
                                                max2 = allowed;
                                            }
                                        }
                                        ret[i] = states[i].func_177226_a(prop, (Comparable)Math.min(max2, Math.round(max2 * growth)));
                                    }
                                }
                                if (ret[i] == null) {
                                    ret[i] = states[i];
                                }
                            }
                        }
                    }
                    return ret;
                }
                return null;
            }
        };
        BelljarHandler.stemHandler = new DefaultPlantHandler() {
            private HashSet<ComparableItemStack> validSeeds = new HashSet<ComparableItemStack>();
            
            @Override
            protected HashSet<ComparableItemStack> getSeedSet() {
                return this.validSeeds;
            }
            
            @Override
            public float getGrowthStep(final ItemStack seed, final ItemStack soil, final float growth, final TileEntity tile, final float fertilizer, final boolean render) {
                return ((growth < 0.5) ? 0.00625f : 0.0015625f) * fertilizer;
            }
            
            @Override
            public float resetGrowth(final ItemStack seed, final ItemStack soil, final float growth, final TileEntity tile, final boolean render) {
                return 0.5f;
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public IBlockState[] getRenderedPlant(final ItemStack seed, final ItemStack soil, final float growth, final TileEntity tile) {
                return new IBlockState[0];
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public float getRenderSize(final ItemStack seed, final ItemStack soil, final float growth, final TileEntity tile) {
                return 1.0f;
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public boolean overrideRender(final ItemStack seed, final ItemStack soil, final float growth, final TileEntity tile, final BlockRendererDispatcher blockRenderer) {
                final ComparableItemStack comp = new ComparableItemStack(seed, false, false);
                final IBlockState[] renderStates = BelljarHandler.seedRenderMap.get(comp);
                if (renderStates.length > 0 && renderStates[0] != null && renderStates[0].func_177230_c() instanceof BlockStem) {
                    GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
                    final BlockStem stem = (BlockStem)renderStates[0].func_177230_c();
                    IBlockState state = stem.func_176223_P().func_177226_a((IProperty)BlockStem.field_176484_a, (Comparable)(int)((growth >= 0.5) ? 7.0f : (2.0f * growth * 7.0f)));
                    if (growth >= 0.5) {
                        state = state.func_177226_a((IProperty)BlockStem.field_176483_b, (Comparable)EnumFacing.NORTH);
                    }
                    IBakedModel model = blockRenderer.func_184389_a(state);
                    GlStateManager.func_179109_b(0.25f, 0.0625f, 0.0f);
                    GlStateManager.func_179094_E();
                    blockRenderer.func_175019_b().func_178266_a(model, state, 1.0f, true);
                    GlStateManager.func_179121_F();
                    if (growth >= 0.5) {
                        final ItemStack[] fruit = BelljarHandler.seedOutputMap.get(new ComparableItemStack(seed, false, false));
                        if (fruit != null && fruit.length > 0 && !fruit[0].func_190926_b()) {
                            final Block fruitBlock = Block.func_149634_a(fruit[0].func_77973_b());
                            if (fruitBlock != null) {
                                state = fruitBlock.func_176223_P();
                                model = blockRenderer.func_184389_a(state);
                                GlStateManager.func_179094_E();
                                final float scale = (growth - 0.5f) * 0.5f;
                                GlStateManager.func_179137_b((double)(-scale / 2.0f), 0.5 - scale, -0.5 + scale / 2.0f);
                                GlStateManager.func_179152_a(scale, scale, scale);
                                blockRenderer.func_175019_b().func_178266_a(model, state, 1.0f, true);
                                GlStateManager.func_179121_F();
                            }
                        }
                    }
                }
                return true;
            }
        };
        BelljarHandler.stackingHandler = new DefaultPlantHandler() {
            private HashSet<ComparableItemStack> validSeeds = new HashSet<ComparableItemStack>();
            
            @Override
            protected HashSet<ComparableItemStack> getSeedSet() {
                return this.validSeeds;
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public IBlockState[] getRenderedPlant(final ItemStack seed, final ItemStack soil, final float growth, final TileEntity tile) {
                final IBlockState[] states = BelljarHandler.seedRenderMap.get(new ComparableItemStack(seed, false, false));
                if (states != null) {
                    return states;
                }
                return null;
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public float getRenderSize(final ItemStack seed, final ItemStack soil, final float growth, final TileEntity tile) {
                final IBlockState[] states = BelljarHandler.seedRenderMap.get(new ComparableItemStack(seed, false, false));
                if (states != null && states.length > 2) {
                    return 0.6875f - states.length * 0.0625f;
                }
                return 0.6875f;
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public boolean overrideRender(final ItemStack seed, final ItemStack soil, final float growth, final TileEntity tile, final BlockRendererDispatcher blockRenderer) {
                final IBlockState[] states = BelljarHandler.seedRenderMap.get(new ComparableItemStack(seed, false, false));
                if (states != null) {
                    GlStateManager.func_179109_b(0.0f, (-1.0f + growth) * (states.length - 1), 0.0f);
                }
                return false;
            }
        };
    }
    
    public interface IPlantHandler extends IPlantRenderer
    {
        boolean isCorrectSoil(final ItemStack p0, final ItemStack p1);
        
        float getGrowthStep(final ItemStack p0, final ItemStack p1, final float p2, final TileEntity p3, final float p4, final boolean p5);
        
        ItemStack[] getOutput(final ItemStack p0, final ItemStack p1, final TileEntity p2);
        
        default float resetGrowth(final ItemStack seed, final ItemStack soil, final float growth, final TileEntity tile, final boolean render) {
            return 0.0f;
        }
        
        default ResourceLocation getSoilTexture(final ItemStack seed, final ItemStack soil, final TileEntity tile) {
            return null;
        }
    }
    
    public interface IPlantRenderer
    {
        boolean isValid(final ItemStack p0);
        
        @SideOnly(Side.CLIENT)
        IBlockState[] getRenderedPlant(final ItemStack p0, final ItemStack p1, final float p2, final TileEntity p3);
        
        @SideOnly(Side.CLIENT)
        default boolean overrideRender(final ItemStack seed, final ItemStack soil, final float growth, final TileEntity tile, final BlockRendererDispatcher blockRenderer) {
            return false;
        }
        
        @SideOnly(Side.CLIENT)
        default float getRenderSize(final ItemStack seed, final ItemStack soil, final float growth, final TileEntity tile) {
            return 0.875f;
        }
    }
    
    public abstract static class DefaultPlantHandler implements IPlantHandler
    {
        protected abstract HashSet<ComparableItemStack> getSeedSet();
        
        @Override
        public boolean isValid(final ItemStack seed) {
            return seed != null && this.getSeedSet().contains(new ComparableItemStack(seed, false, false));
        }
        
        @Override
        public boolean isCorrectSoil(final ItemStack seed, final ItemStack soil) {
            final IngredientStack reqSoil = BelljarHandler.seedSoilMap.get(new ComparableItemStack(seed, false, false));
            return reqSoil.matchesItemStack(soil);
        }
        
        @Override
        public float getGrowthStep(final ItemStack seed, final ItemStack soil, final float growth, final TileEntity tile, final float fertilizer, final boolean render) {
            return 0.003125f * fertilizer;
        }
        
        @Override
        public ItemStack[] getOutput(final ItemStack seed, final ItemStack soil, final TileEntity tile) {
            return BelljarHandler.seedOutputMap.get(new ComparableItemStack(seed, false, false));
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public IBlockState[] getRenderedPlant(final ItemStack seed, final ItemStack soil, final float growth, final TileEntity tile) {
            final IBlockState[] states = BelljarHandler.seedRenderMap.get(new ComparableItemStack(seed, false, false));
            if (states != null) {
                return states;
            }
            return null;
        }
        
        public void register(final ItemStack seed, final ItemStack[] output, final Object soil, final IBlockState... render) {
            this.register(seed, output, ApiUtils.createIngredientStack(soil), render);
        }
        
        public void register(final ItemStack seed, final ItemStack[] output, final IngredientStack soil, final IBlockState... render) {
            final ComparableItemStack comp = new ComparableItemStack(seed, false, false);
            this.getSeedSet().add(comp);
            BelljarHandler.seedSoilMap.put(comp, soil);
            BelljarHandler.seedOutputMap.put(comp, output);
            BelljarHandler.seedRenderMap.put(comp, render);
        }
    }
    
    public interface ItemFertilizerHandler
    {
        boolean isValid(final ItemStack p0);
        
        float getGrowthMultiplier(final ItemStack p0, final ItemStack p1, final ItemStack p2, final TileEntity p3);
    }
    
    public interface FluidFertilizerHandler
    {
        boolean isValid(@Nullable final FluidStack p0);
        
        float getGrowthMultiplier(final FluidStack p0, final ItemStack p1, final ItemStack p2, final TileEntity p3);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat;

import net.minecraft.init.Items;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockCrops;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.api.tool.BelljarHandler;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;

public class AttainedDropsHelper extends IECompatModule
{
    public static final String AD_MODID = "attaineddrops2";
    private static Int2ObjectMap<ItemStack[]> outputMap;
    private static Int2ObjectMap<IBlockState> bulbMap;
    private Item seed;
    private Block plant;
    private Block bulb;
    private Block soil;
    private Item soilItem;
    
    @Override
    public void preInit() {
    }
    
    @Override
    public void registerRecipes() {
    }
    
    @Override
    public void init() {
        this.seed = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation("attaineddrops2", "seed"));
        this.plant = (Block)ForgeRegistries.BLOCKS.getValue(new ResourceLocation("attaineddrops2", "plant"));
        this.bulb = (Block)ForgeRegistries.BLOCKS.getValue(new ResourceLocation("attaineddrops2", "bulb"));
        this.soil = (Block)ForgeRegistries.BLOCKS.getValue(new ResourceLocation("attaineddrops2", "soil"));
        this.soilItem = Item.func_150898_a(this.soil);
        this.addTypes();
        BelljarHandler.registerHandler(new BelljarHandler.IPlantHandler() {
            @Override
            public boolean isCorrectSoil(final ItemStack seed, final ItemStack soil) {
                return soil.func_77973_b() == AttainedDropsHelper.this.soilItem && soil.func_77960_j() > 0 && soil.func_77960_j() <= 15;
            }
            
            @Override
            public float getGrowthStep(final ItemStack seed, final ItemStack soil, final float growth, final TileEntity tile, final float fertilizer, final boolean render) {
                return ((growth < 0.5) ? 0.003125f : 0.0015625f) * fertilizer;
            }
            
            @Override
            public float resetGrowth(final ItemStack seed, final ItemStack soil, final float growth, final TileEntity tile, final boolean render) {
                return 0.5f;
            }
            
            @Override
            public ItemStack[] getOutput(final ItemStack seed, final ItemStack soil, final TileEntity tile) {
                final ItemStack[] out = (ItemStack[])AttainedDropsHelper.outputMap.get(soil.func_77960_j());
                if (out == null) {
                    return new ItemStack[0];
                }
                return out;
            }
            
            @Override
            public boolean isValid(final ItemStack seed) {
                return seed.func_77973_b() == AttainedDropsHelper.this.seed;
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public IBlockState[] getRenderedPlant(final ItemStack seed, final ItemStack soil, final float growth, final TileEntity tile) {
                return new IBlockState[0];
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public float getRenderSize(final ItemStack seed, final ItemStack soil, final float growth, final TileEntity tile) {
                return 0.875f;
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public boolean overrideRender(final ItemStack seed, final ItemStack soil, final float growth, final TileEntity tile, final BlockRendererDispatcher blockRenderer) {
                IBlockState state = AttainedDropsHelper.this.plant.func_176223_P().func_177226_a((IProperty)BlockCrops.field_176488_a, (Comparable)((growth >= 0.5) ? 7 : Math.min(7, Math.round(7.0f * growth * 2.0f))));
                IBakedModel model = blockRenderer.func_184389_a(state);
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b(0.0f, 0.0f, 1.0f);
                blockRenderer.func_175019_b().func_178266_a(model, state, 1.0f, true);
                GlStateManager.func_179121_F();
                if (growth >= 0.5) {
                    state = (IBlockState)AttainedDropsHelper.bulbMap.get(soil.func_77960_j());
                    model = blockRenderer.func_184389_a(state);
                    if (model == null) {
                        return false;
                    }
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179109_b(0.0f, 0.0f, 1.0f);
                    final float scale = (growth - 0.5f) * 2.0f;
                    GlStateManager.func_179137_b(0.5 - scale / 2.0f, 1.0, -0.5 + scale / 2.0f);
                    GlStateManager.func_179152_a(scale, scale, scale);
                    blockRenderer.func_175019_b().func_178266_a(model, state, 1.0f, true);
                    GlStateManager.func_179121_F();
                }
                return true;
            }
        });
    }
    
    void addTypes() {
        for (final ADType type : ADType.values()) {
            AttainedDropsHelper.outputMap.put(type.ordinal() + 1, (Object)new ItemStack[] { type.getDrop() });
            AttainedDropsHelper.bulbMap.put(type.ordinal() + 1, (Object)this.bulb.func_176203_a(type.ordinal()));
        }
    }
    
    @Override
    public void postInit() {
    }
    
    static {
        AttainedDropsHelper.outputMap = (Int2ObjectMap<ItemStack[]>)new Int2ObjectOpenHashMap();
        AttainedDropsHelper.bulbMap = (Int2ObjectMap<IBlockState>)new Int2ObjectOpenHashMap();
    }
    
    private enum ADType
    {
        BLAZE(new ItemStack(Items.field_151072_bj)), 
        PEARL(new ItemStack(Items.field_151079_bi)), 
        BONE(new ItemStack(Items.field_151103_aS)), 
        SLIME(new ItemStack(Items.field_151123_aH)), 
        FLESH(new ItemStack(Items.field_151078_bh)), 
        TEAR(new ItemStack(Items.field_151073_bk)), 
        GUNPOWDER(new ItemStack(Items.field_151016_H)), 
        STRING(new ItemStack(Items.field_151007_F)), 
        EYE(new ItemStack(Items.field_151070_bp)), 
        PRISMARINE(new ItemStack(Items.field_179562_cC)), 
        WITHER(new ItemStack(Items.field_151144_bL, 1, 1)), 
        SHULKER(new ItemStack(Items.field_190930_cZ)), 
        LEATHER(new ItemStack(Items.field_151116_aA)), 
        FEATHER(new ItemStack(Items.field_151008_G)), 
        PRISMARINE_C(new ItemStack(Items.field_179563_cD));
        
        private final ItemStack drop;
        
        private ADType(final ItemStack drop) {
            this.drop = drop;
        }
        
        public ItemStack getDrop() {
            return this.drop;
        }
    }
}

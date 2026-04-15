// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat;

import java.util.Iterator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.api.ComparableItemStack;
import java.util.HashSet;
import blusunrize.immersiveengineering.api.tool.BelljarHandler;
import net.minecraft.block.properties.IProperty;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;

public class ExtraUtilsHelper extends IECompatModule
{
    @Override
    public void preInit() {
    }
    
    @Override
    public void registerRecipes() {
    }
    
    @Override
    public void init() {
        final Item lillySeeds = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("extrautils2:enderlilly"));
        final Block lillyBlock = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation("extrautils2:enderlilly"));
        final Item orchidSeeds = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("extrautils2:redorchid"));
        final Block orchidBlock = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation("extrautils2:redorchid"));
        if (lillySeeds != null && lillyBlock != null) {
            registerXUPlant(new ItemStack(lillySeeds), lillyBlock, new ItemStack(Blocks.field_150377_bs), new ItemStack[] { new ItemStack(Items.field_151079_bi) }, 7, 1.25E-5f, false);
        }
        if (orchidSeeds != null && orchidBlock != null) {
            registerXUPlant(new ItemStack(orchidSeeds), orchidBlock, new ItemStack(Blocks.field_150450_ax), new ItemStack[] { new ItemStack(Items.field_151137_ax) }, 6, 0.0125f, true);
        }
    }
    
    @Override
    public void postInit() {
    }
    
    static void registerXUPlant(final ItemStack seed, final Block block, final ItemStack soil, final ItemStack[] output, final int maxAge, final float growthStep, final boolean useFertilizer) {
        IProperty propGrowth = null;
        final IBlockState state = block.func_176223_P();
        for (final IProperty prop : state.func_177227_a()) {
            if ("growth".equals(prop.func_177701_a())) {
                propGrowth = prop;
            }
        }
        if (propGrowth != null) {
            final IProperty finalPropGrowth = propGrowth;
            final BelljarHandler.DefaultPlantHandler handler = new BelljarHandler.DefaultPlantHandler() {
                private HashSet<ComparableItemStack> validSeeds = new HashSet<ComparableItemStack>();
                
                @Override
                protected HashSet<ComparableItemStack> getSeedSet() {
                    return this.validSeeds;
                }
                
                @Override
                public float getGrowthStep(final ItemStack seed, final ItemStack soil, final float growth, final TileEntity tile, final float fertilizer, final boolean render) {
                    return useFertilizer ? (growthStep * fertilizer) : growthStep;
                }
                
                @SideOnly(Side.CLIENT)
                @Override
                public IBlockState[] getRenderedPlant(final ItemStack seed, final ItemStack soil, final float growth, final TileEntity tile) {
                    return new IBlockState[] { state.func_177226_a(finalPropGrowth, (Comparable)Math.min(maxAge, Math.round(maxAge * growth))) };
                }
            };
            handler.register(seed, output, soil, state);
            BelljarHandler.registerHandler(handler);
        }
    }
}

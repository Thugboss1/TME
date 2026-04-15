// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks;

import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import com.brandon3055.draconicevolution.blocks.tileentity.TileDislocatorReceptacle;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class DislocatorReceptacle extends BlockBCore implements ITileEntityProvider
{
    public static final PropertyBool ACTIVE;
    public static final PropertyBool CAMO;
    
    public DislocatorReceptacle() {
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)DislocatorReceptacle.ACTIVE, (Comparable)false).func_177226_a((IProperty)DislocatorReceptacle.CAMO, (Comparable)false));
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)DislocatorReceptacle.ACTIVE, (Comparable)(meta == 1));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((boolean)state.func_177229_b((IProperty)DislocatorReceptacle.ACTIVE)) ? 1 : 0;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)DislocatorReceptacle.ACTIVE, (IProperty)DislocatorReceptacle.CAMO });
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileDislocatorReceptacle();
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final TileEntity tile = worldIn.func_175625_s(pos);
        return state.func_177226_a((IProperty)DislocatorReceptacle.CAMO, (Comparable)(tile instanceof TileDislocatorReceptacle && ((TileDislocatorReceptacle)tile).CAMO.value));
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileEntity tile = worldIn.func_175625_s(pos);
        if (!(tile instanceof TileDislocatorReceptacle)) {
            return false;
        }
        final ItemStack stack = playerIn.func_184586_b(hand);
        if (stack.func_77973_b() instanceof ItemBlock && ((ItemBlock)stack.func_77973_b()).func_179223_d() == DEFeatures.infusedObsidian) {
            ((TileDislocatorReceptacle)tile).CAMO.value = !((TileDislocatorReceptacle)tile).CAMO.value;
            ((TileDislocatorReceptacle)tile).updateBlock();
            return true;
        }
        return ((TileDislocatorReceptacle)tile).onBlockActivated(playerIn);
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        final TileEntity tile = worldIn.func_175625_s(pos);
        if (tile instanceof TileDislocatorReceptacle) {
            ((TileDislocatorReceptacle)tile).deactivate();
        }
        super.func_180663_b(worldIn, pos, state);
    }
    
    public void func_176213_c(final World worldIn, final BlockPos pos, final IBlockState state) {
        final TileEntity tile = worldIn.func_175625_s(pos);
        if (tile instanceof TileDislocatorReceptacle) {
            ((TileDislocatorReceptacle)tile).attemptIgnition();
        }
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final TileEntity t = world.func_175625_s(pos);
        if (t instanceof TileDislocatorReceptacle) {
            final TileDislocatorReceptacle tile = (TileDislocatorReceptacle)t;
            final boolean powered = world.func_175687_A(pos) > 0;
            if (!powered && tile.LT_REDSTONE.value) {
                tile.LT_REDSTONE.value = false;
                tile.deactivate();
            }
            else if (powered && !tile.LT_REDSTONE.value) {
                tile.LT_REDSTONE.value = true;
                tile.updateBlock();
                if (!tile.ACTIVE.value) {
                    tile.attemptIgnition();
                }
            }
        }
    }
    
    static {
        ACTIVE = PropertyBool.func_177716_a("active");
        CAMO = PropertyBool.func_177716_a("camo");
    }
}

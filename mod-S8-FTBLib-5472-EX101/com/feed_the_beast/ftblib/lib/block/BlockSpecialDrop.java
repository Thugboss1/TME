// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.block;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.tileentity.TileEntity;
import com.feed_the_beast.ftblib.lib.tile.TileBase;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;

public class BlockSpecialDrop extends Block
{
    public BlockSpecialDrop(final Material material, final MapColor color) {
        super(material, color);
    }
    
    @Deprecated
    public ItemStack func_185473_a(final World world, final BlockPos pos, final IBlockState state) {
        final ItemStack stack = super.func_185473_a(world, pos, state);
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileBase) {
            ((TileBase)tileEntity).writeToPickBlock(stack);
        }
        return stack;
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        if (this.hasTileEntity(state)) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof TileBase) {
                ((TileBase)tile).readFromItem(stack);
            }
        }
    }
    
    public void func_180653_a(final World world, final BlockPos pos, final IBlockState state, final float chance, final int fortune) {
    }
    
    public void func_176208_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        if (player.field_71075_bZ.field_75098_d) {
            final TileEntity tileEntity = world.func_175625_s(pos);
            if (tileEntity instanceof TileBase) {
                ((TileBase)tileEntity).brokenByCreative = true;
            }
        }
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final ItemStack stack = super.func_185473_a(world, pos, state);
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileBase) {
            if (((TileBase)tileEntity).brokenByCreative) {
                return;
            }
            ((TileBase)tileEntity).writeToItem(stack);
        }
        func_180635_a(world, pos, stack);
        super.func_180663_b(world, pos, state);
    }
}

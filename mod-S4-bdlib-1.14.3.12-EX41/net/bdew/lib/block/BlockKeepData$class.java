// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.block;

import net.minecraft.item.ItemBlock;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import java.util.ArrayList;
import scala.Function1;
import net.minecraft.world.World;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

public abstract class BlockKeepData$class
{
    public static ItemStack getSavedBlock(final BlockKeepData $this, final IBlockAccess world, final BlockPos pos, final IBlockState state) {
        final ItemStack stack = new ItemStack(((Block)$this).func_180660_a(state, new Random(), 0), 1, ((Block)$this).func_180651_a(state));
        if (!(world instanceof World) || ((World)world).func_72863_F() != null) {
            ((HasTE)$this).getTE(world, pos).foreach((Function1)new BlockKeepData$$anonfun$getSavedBlock.BlockKeepData$$anonfun$getSavedBlock$1($this, stack));
        }
        return stack;
    }
    
    public static ArrayList getDrops(final BlockKeepData $this, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final ArrayList drops = new ArrayList();
        drops.add($this.getSavedBlock(world, pos, state));
        return drops;
    }
    
    public static boolean removedByPlayer(final BlockKeepData $this, final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        return willHarvest || $this.net$bdew$lib$block$BlockKeepData$$super$removedByPlayer(state, world, pos, player, willHarvest);
    }
    
    public static void harvestBlock(final BlockKeepData $this, final World world, final EntityPlayer player, final BlockPos pos, final IBlockState state, final TileEntity te, final ItemStack stack) {
        $this.net$bdew$lib$block$BlockKeepData$$super$harvestBlock(world, player, pos, state, te, stack);
        world.func_175698_g(pos);
    }
    
    public static ItemStack getPickBlock(final BlockKeepData $this, final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return $this.getSavedBlock((IBlockAccess)world, pos, state);
    }
    
    public static void restoreTileEntity(final BlockKeepData $this, final World world, final BlockPos pos, final ItemStack is, final EntityPlayer player) {
        ((HasTE)$this).getTE(world, pos).loadFromItem(is);
    }
    
    public static void $init$(final BlockKeepData $this) {
        $this.net$bdew$lib$block$BlockKeepData$_setter_$itemBlockInstance_$eq(new ItemBlockKeepData((Block)$this));
    }
}

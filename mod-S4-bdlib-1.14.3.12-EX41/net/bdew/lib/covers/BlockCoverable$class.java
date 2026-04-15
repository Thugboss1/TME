// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.covers;

import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import scala.runtime.NonLocalReturnControl;
import scala.Option$;
import net.bdew.lib.data.base.DataSlotVal;
import net.bdew.lib.data.base.DataSlotVal$;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import scala.Option;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.BlockRenderLayer;
import scala.Function0;
import scala.Function1;
import net.bdew.lib.block.HasTE;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import scala.collection.immutable.List$;
import scala.collection.immutable.List;

public abstract class BlockCoverable$class
{
    public static List getUnlistedProperties(final BlockCoverable $this) {
        return (List)$this.net$bdew$lib$covers$BlockCoverable$$super$getUnlistedProperties().$colon$plus((Object)CoversProperty$.MODULE$, List$.MODULE$.canBuildFrom());
    }
    
    public static IBlockState getExtendedState(final BlockCoverable $this, final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return (IBlockState)((HasTE)$this).getTE(world, pos).map((Function1)new BlockCoverable$$anonfun$getExtendedState.BlockCoverable$$anonfun$getExtendedState$1($this, state, world, pos)).getOrElse((Function0)new BlockCoverable$$anonfun$getExtendedState.BlockCoverable$$anonfun$getExtendedState$2($this, state));
    }
    
    public static boolean canRenderInLayer(final BlockCoverable $this, final IBlockState state, final BlockRenderLayer layer) {
        final BlockRenderLayer solid = BlockRenderLayer.SOLID;
        if (layer == null) {
            if (solid == null) {
                return true;
            }
        }
        else if (layer.equals(solid)) {
            return true;
        }
        final BlockRenderLayer cutout = BlockRenderLayer.CUTOUT;
        if (layer == null) {
            if (cutout == null) {
                return true;
            }
        }
        else if (layer.equals(cutout)) {
            return true;
        }
        return false;
        b = true;
        return b;
    }
    
    private static Option getCoverItem(final BlockCoverable $this, final IBlockAccess w, final BlockPos pos, final EnumFacing side) {
        return ((HasTE)$this).getTE(w, pos).flatMap((Function1)new BlockCoverable$$anonfun$getCoverItem.BlockCoverable$$anonfun$getCoverItem$1($this, side));
    }
    
    public static boolean onBlockActivated(final BlockCoverable $this, final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final Object o = new Object();
        boolean b;
        try {
            final TileCoverable te = ((HasTE)$this).getTE(world, pos);
            final ItemStack heldItem = player.func_184586_b(hand);
            if (heldItem.func_190926_b() && player.func_70093_af()) {
                DataSlotVal$.MODULE$.slot2val((DataSlotVal<Option>)te.covers().apply((Object)side)).foreach((Function1)new BlockCoverable$$anonfun$onBlockActivated.BlockCoverable$$anonfun$onBlockActivated$1($this, te, o, world, pos, player, side));
            }
            Option$.MODULE$.apply((Object)heldItem.func_77973_b()).foreach((Function1)new BlockCoverable$$anonfun$onBlockActivated.BlockCoverable$$anonfun$onBlockActivated$2($this, te, heldItem, o, world, pos, player, side));
            getCoverItem($this, (IBlockAccess)world, pos, side).withFilter((Function1)new BlockCoverable$$anonfun$onBlockActivated.BlockCoverable$$anonfun$onBlockActivated$3($this)).foreach((Function1)new BlockCoverable$$anonfun$onBlockActivated.BlockCoverable$$anonfun$onBlockActivated$4($this, o, player, side));
            b = $this.net$bdew$lib$covers$BlockCoverable$$super$onBlockActivated(world, pos, state, player, hand, side, hitX, hitY, hitZ);
        }
        catch (final NonLocalReturnControl nonLocalReturnControl) {
            if (nonLocalReturnControl.key() != o) {
                throw nonLocalReturnControl;
            }
            b = nonLocalReturnControl.value$mcZ$sp();
        }
        return b;
    }
    
    public static boolean canProvidePower(final BlockCoverable $this, final IBlockState state) {
        return true;
    }
    
    public static int getWeakPower(final BlockCoverable $this, final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        final Object o = new Object();
        int value$mcI$sp;
        try {
            getCoverItem($this, blockAccess, pos, side.func_176734_d()).withFilter((Function1)new BlockCoverable$$anonfun$getWeakPower.BlockCoverable$$anonfun$getWeakPower$1($this)).foreach((Function1)new BlockCoverable$$anonfun$getWeakPower.BlockCoverable$$anonfun$getWeakPower$2($this, o, side));
            value$mcI$sp = 0;
        }
        catch (final NonLocalReturnControl nonLocalReturnControl) {
            if (nonLocalReturnControl.key() != o) {
                throw nonLocalReturnControl;
            }
            value$mcI$sp = nonLocalReturnControl.value$mcI$sp();
        }
        return value$mcI$sp;
    }
    
    public static void coverChanged(final BlockCoverable $this, final World w, final BlockPos pos, final EnumFacing side) {
        final BlockPos neighbour = pos.func_177972_a(side);
        w.func_190524_a(pos.func_177972_a(side), (Block)$this, pos);
    }
    
    public static void breakBlock(final BlockCoverable $this, final World world, final BlockPos pos, final IBlockState state) {
        if (!world.field_72995_K) {
            final TileCoverable te = ((HasTE)$this).getTE(world, pos);
            te.covers().withFilter((Function1)new BlockCoverable$$anonfun$breakBlock.BlockCoverable$$anonfun$breakBlock$1($this)).foreach((Function1)new BlockCoverable$$anonfun$breakBlock.BlockCoverable$$anonfun$breakBlock$2($this, te, world, pos));
        }
        $this.net$bdew$lib$covers$BlockCoverable$$super$breakBlock(world, pos, state);
    }
    
    public static void $init$(final BlockCoverable $this) {
    }
}

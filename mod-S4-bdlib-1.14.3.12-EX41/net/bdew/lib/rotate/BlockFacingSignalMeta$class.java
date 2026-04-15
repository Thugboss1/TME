// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.rotate;

import net.bdew.lib.block.BaseBlockMixin;
import scala.runtime.BoxesRunTime;
import net.minecraft.block.Block;
import scala.Predef$;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import scala.Function1;
import net.bdew.lib.PimpVanilla$;
import net.bdew.lib.rich.RichWorld$;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import scala.collection.immutable.List$;
import scala.collection.SeqLike;
import scala.collection.immutable.List;

public abstract class BlockFacingSignalMeta$class
{
    public static List getProperties(final BlockFacingSignalMeta $this) {
        return (List)((SeqLike)$this.net$bdew$lib$rotate$BlockFacingSignalMeta$$super$getProperties().$colon$plus((Object)Properties$.MODULE$.FACING(), List$.MODULE$.canBuildFrom())).$colon$plus((Object)Properties$.MODULE$.SIGNAL(), List$.MODULE$.canBuildFrom());
    }
    
    public static void setFacing(final BlockFacingSignalMeta $this, final World world, final BlockPos pos, final EnumFacing facing) {
        RichWorld$.MODULE$.changeBlockState$extension(PimpVanilla$.MODULE$.pimpWorld(world), pos, 3, (Function1<IBlockState, IBlockState>)new BlockFacingSignalMeta$$anonfun$setFacing.BlockFacingSignalMeta$$anonfun$setFacing$1($this, facing));
    }
    
    public static EnumFacing getFacing(final BlockFacingSignalMeta $this, final IBlockState state) {
        return (EnumFacing)state.func_177229_b((IProperty)Properties$.MODULE$.FACING());
    }
    
    public static EnumFacing getFacing(final BlockFacingSignalMeta $this, final IBlockAccess world, final BlockPos pos) {
        return $this.getFacing(world.func_180495_p(pos));
    }
    
    public static boolean getSignal(final BlockFacingSignalMeta $this, final IBlockState state) {
        return Predef$.MODULE$.Boolean2boolean((Boolean)state.func_177229_b((IProperty)Properties$.MODULE$.SIGNAL()));
    }
    
    public static boolean getSignal(final BlockFacingSignalMeta $this, final IBlockAccess world, final BlockPos pos) {
        return $this.getSignal(world.func_180495_p(pos));
    }
    
    public static void setSignal(final BlockFacingSignalMeta $this, final World world, final BlockPos pos, final boolean signal) {
        RichWorld$.MODULE$.changeBlockState$extension(PimpVanilla$.MODULE$.pimpWorld(world), pos, 3, (Function1<IBlockState, IBlockState>)new BlockFacingSignalMeta$$anonfun$setSignal.BlockFacingSignalMeta$$anonfun$setSignal$1($this, signal));
    }
    
    public static IBlockState getStateFromMeta(final BlockFacingSignalMeta $this, final int meta) {
        return ((Block)$this).func_176223_P().func_177226_a((IProperty)Properties$.MODULE$.FACING(), (Comparable)EnumFacing.func_82600_a(meta & 0x7)).func_177226_a((IProperty)Properties$.MODULE$.SIGNAL(), (Comparable)BoxesRunTime.boxToBoolean((meta & 0x8) > 0));
    }
    
    public static int getMetaFromState(final BlockFacingSignalMeta $this, final IBlockState state) {
        return ((Enum)state.func_177229_b((IProperty)Properties$.MODULE$.FACING())).ordinal() | (Predef$.MODULE$.Boolean2boolean((Boolean)state.func_177229_b((IProperty)Properties$.MODULE$.SIGNAL())) ? 8 : 0);
    }
    
    public static void $init$(final BlockFacingSignalMeta $this) {
        ((BaseBlockMixin)$this).setDefaultBlockState(((Block)$this).func_176223_P().func_177226_a((IProperty)Properties$.MODULE$.FACING(), (Comparable)$this.getDefaultFacing()).func_177226_a((IProperty)Properties$.MODULE$.SIGNAL(), (Comparable)BoxesRunTime.boxToBoolean(false)));
    }
}

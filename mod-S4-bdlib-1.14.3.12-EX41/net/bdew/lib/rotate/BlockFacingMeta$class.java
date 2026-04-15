// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.rotate;

import net.bdew.lib.block.BaseBlockMixin;
import net.minecraft.block.Block;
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
import scala.collection.immutable.List;

public abstract class BlockFacingMeta$class
{
    public static List getProperties(final BlockFacingMeta $this) {
        return (List)$this.net$bdew$lib$rotate$BlockFacingMeta$$super$getProperties().$colon$plus((Object)Properties$.MODULE$.FACING(), List$.MODULE$.canBuildFrom());
    }
    
    public static void setFacing(final BlockFacingMeta $this, final World world, final BlockPos pos, final EnumFacing facing) {
        RichWorld$.MODULE$.changeBlockState$extension(PimpVanilla$.MODULE$.pimpWorld(world), pos, 3, (Function1<IBlockState, IBlockState>)new BlockFacingMeta$$anonfun$setFacing.BlockFacingMeta$$anonfun$setFacing$1($this, facing));
    }
    
    public static EnumFacing getFacing(final BlockFacingMeta $this, final IBlockState state) {
        return (EnumFacing)state.func_177229_b((IProperty)Properties$.MODULE$.FACING());
    }
    
    public static EnumFacing getFacing(final BlockFacingMeta $this, final IBlockAccess world, final BlockPos pos) {
        return $this.getFacing(world.func_180495_p(pos));
    }
    
    public static IBlockState getStateFromMeta(final BlockFacingMeta $this, final int meta) {
        return ((Block)$this).func_176223_P().func_177226_a((IProperty)Properties$.MODULE$.FACING(), (Comparable)EnumFacing.func_82600_a(meta));
    }
    
    public static int getMetaFromState(final BlockFacingMeta $this, final IBlockState state) {
        return ((Enum)state.func_177229_b((IProperty)Properties$.MODULE$.FACING())).ordinal();
    }
    
    public static void $init$(final BlockFacingMeta $this) {
        ((BaseBlockMixin)$this).setDefaultBlockState(((Block)$this).func_176223_P().func_177226_a((IProperty)Properties$.MODULE$.FACING(), (Comparable)$this.getDefaultFacing()));
    }
}

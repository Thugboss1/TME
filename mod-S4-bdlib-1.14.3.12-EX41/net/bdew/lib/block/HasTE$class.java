// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.block;

import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.ChunkCache;
import net.minecraft.block.Block;
import scala.runtime.BoxesRunTime;
import net.bdew.lib.BdLib$;
import scala.collection.Seq;
import scala.StringContext;
import scala.Predef$;
import scala.sys.package$;
import scala.Function0;
import scala.Function1;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import scala.None$;
import scala.Some;
import scala.Option;
import net.minecraft.tileentity.TileEntity;

public abstract class HasTE$class
{
    private static Option checkCast(final HasTE $this, final TileEntity t) {
        return (Option)((t != null && $this.TEClass().isInstance(t)) ? new Some((Object)t) : None$.MODULE$);
    }
    
    public static TileEntity createNewTileEntity(final HasTE $this, final World world, final int meta) {
        return (TileEntity)$this.TEClass().newInstance();
    }
    
    public static IBlockState getExtendedState(final HasTE $this, final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return (state instanceof IExtendedBlockState) ? $this.getTE(world, pos).map((Function1)new HasTE$$anonfun$getExtendedState.HasTE$$anonfun$getExtendedState$1($this, state, world, pos)).getOrElse((Function0)new HasTE$$anonfun$getExtendedState.HasTE$$anonfun$getExtendedState$2($this, state)) : state;
    }
    
    public static Object getTE(final HasTE $this, final World w, final BlockPos pos) {
        TileEntity t = w.func_175625_s(pos);
        if (t == null || !$this.TEClass().isInstance(t)) {
            final Block func_177230_c = w.func_180495_p(pos).func_177230_c();
            if (func_177230_c == null) {
                if ($this != null) {
                    throw package$.MODULE$.error(new StringContext((Seq)Predef$.MODULE$.wrapRefArray((Object[])new String[] { "Attempt to get TE ", " on a mismatched block ", " at ", "" })).s((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { $this.TEClass().getName(), w.func_180495_p(pos), pos })));
                }
            }
            else if (!func_177230_c.equals($this)) {
                throw package$.MODULE$.error(new StringContext((Seq)Predef$.MODULE$.wrapRefArray((Object[])new String[] { "Attempt to get TE ", " on a mismatched block ", " at ", "" })).s((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { $this.TEClass().getName(), w.func_180495_p(pos), pos })));
            }
            BdLib$.MODULE$.logWarn("Tile entity for block %s at (%d,%d,%d) is corrupt or missing - recreating", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { $this, BoxesRunTime.boxToInteger(pos.func_177958_n()), BoxesRunTime.boxToInteger(pos.func_177956_o()), BoxesRunTime.boxToInteger(pos.func_177952_p()) }));
            t = ((Block)$this).createTileEntity(w, w.func_180495_p(pos));
            w.func_175690_a(pos, t);
            return t;
        }
        return t;
    }
    
    public static Option getTE(final HasTE $this, final IBlockAccess w, final BlockPos pos) {
        None$ module$ = null;
        try {
            if (w instanceof ChunkCache) {
                checkCast($this, ((ChunkCache)w).func_190300_a(pos, Chunk.EnumCreateEntityType.CHECK));
            }
            else if (w instanceof World) {
                final Some some = new Some($this.getTE((World)w, pos));
            }
            else {
                checkCast($this, w.func_175625_s(pos));
            }
        }
        finally {
            final Throwable t;
            BdLib$.MODULE$.logWarnException("Error retrieving TE of type %s at %s (world is %s)", t, (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { $this.getClass().getName(), pos.toString(), w.getClass().getName() }));
            module$ = None$.MODULE$;
        }
        return (Option)module$;
    }
    
    public static IExtendedBlockState getExtendedStateFromTE(final HasTE $this, final IExtendedBlockState state, final IBlockAccess world, final BlockPos pos, final Object te) {
        return state;
    }
    
    public static void $init$(final HasTE $this) {
    }
}

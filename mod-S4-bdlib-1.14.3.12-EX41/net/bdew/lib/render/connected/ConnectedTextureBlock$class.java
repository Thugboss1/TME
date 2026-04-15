// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.connected;

import net.minecraft.util.BlockRenderLayer;
import scala.Function1;
import scala.collection.immutable.IndexedSeq$;
import scala.runtime.RichInt$;
import scala.collection.immutable.IndexedSeq;
import net.minecraftforge.common.property.IUnlistedProperty;
import scala.Predef$;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import scala.collection.immutable.List$;
import scala.collection.immutable.List;

public abstract class ConnectedTextureBlock$class
{
    public static List getUnlistedProperties(final ConnectedTextureBlock $this) {
        return (List)$this.net$bdew$lib$render$connected$ConnectedTextureBlock$$super$getUnlistedProperties().$colon$plus((Object)ConnectionsProperty$.MODULE$, List$.MODULE$.canBuildFrom());
    }
    
    public static IExtendedBlockState getExtendedState(final ConnectedTextureBlock $this, final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return ((IExtendedBlockState)$this.net$bdew$lib$render$connected$ConnectedTextureBlock$$super$getExtendedState(state, world, pos)).withProperty((IUnlistedProperty)ConnectionsProperty$.MODULE$, (Object)$this.getConnections(world, pos).toMap(Predef$.MODULE$.$conforms()));
    }
    
    public static IndexedSeq getConnections(final ConnectedTextureBlock $this, final IBlockAccess world, final BlockPos pos) {
        return (IndexedSeq)RichInt$.MODULE$.to$extension0(Predef$.MODULE$.intWrapper(-1), 1).flatMap((Function1)new ConnectedTextureBlock$$anonfun$getConnections.ConnectedTextureBlock$$anonfun$getConnections$1($this, world, pos), IndexedSeq$.MODULE$.canBuildFrom());
    }
    
    public static boolean canRenderInLayer(final ConnectedTextureBlock $this, final IBlockState state, final BlockRenderLayer layer) {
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
    
    public static void $init$(final ConnectedTextureBlock $this) {
    }
}

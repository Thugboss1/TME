// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.block;

import scala.Some;
import scala.None$;
import scala.Option;
import net.minecraft.util.math.BlockPos;
import scala.runtime.BoxedUnit;
import scala.Function1;
import scala.Tuple2;
import scala.reflect.ClassTag$;
import scala.Array$;
import scala.Predef$;
import net.minecraft.util.EnumFacing;
import scala.collection.immutable.Map;
import scala.Serializable;

public final class BlockFace$ implements Serializable
{
    public static final BlockFace$ MODULE$;
    private Map<EnumFacing, BlockFace.NeighbourFaces> neighbourFaces;
    private volatile boolean bitmap$0;
    
    static {
        new BlockFace$();
    }
    
    private Map neighbourFaces$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.neighbourFaces = (Map<EnumFacing, BlockFace.NeighbourFaces>)Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])EnumFacing.values()).map((Function1)new BlockFace$$anonfun$neighbourFaces.BlockFace$$anonfun$neighbourFaces$1(), Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply((Class)Tuple2.class)))).toMap(Predef$.MODULE$.$conforms());
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.neighbourFaces;
        }
    }
    
    public BlockFace apply(final int x, final int y, final int z, final EnumFacing f) {
        return new BlockFace(new BlockPos(x, y, z), f);
    }
    
    public Map<EnumFacing, BlockFace.NeighbourFaces> neighbourFaces() {
        return (Map<EnumFacing, BlockFace.NeighbourFaces>)(this.bitmap$0 ? this.neighbourFaces : this.neighbourFaces$lzycompute());
    }
    
    public BlockFace apply(final BlockPos pos, final EnumFacing face) {
        return new BlockFace(pos, face);
    }
    
    public Option<Tuple2<BlockPos, EnumFacing>> unapply(final BlockFace x$0) {
        return (Option<Tuple2<BlockPos, EnumFacing>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.pos(), (Object)x$0.face())));
    }
    
    private Object readResolve() {
        return BlockFace$.MODULE$;
    }
    
    private BlockFace$() {
        MODULE$ = this;
    }
}

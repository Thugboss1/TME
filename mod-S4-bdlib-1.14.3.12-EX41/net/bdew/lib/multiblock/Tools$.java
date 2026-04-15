// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock;

import scala.collection.mutable.Queue$;
import scala.collection.mutable.Queue;
import scala.collection.mutable.Set$;
import scala.collection.TraversableLike;
import scala.collection.Iterable;
import scala.collection.mutable.Set;
import scala.Function1;
import scala.collection.Iterable$;
import net.bdew.lib.rich.RichBlockPos$;
import scala.collection.TraversableOnce;
import scala.collection.immutable.List;
import scala.runtime.NonLocalReturnControl;
import scala.runtime.BoxesRunTime;
import scala.Function0;
import scala.reflect.ClassTag;
import scala.reflect.ClassTag$;
import net.minecraft.world.IBlockAccess;
import net.bdew.lib.PimpVanilla$;
import net.bdew.lib.rich.RichBlockAccess$;
import net.bdew.lib.multiblock.tile.TileController;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class Tools$
{
    public static final Tools$ MODULE$;
    
    static {
        new Tools$();
    }
    
    public boolean canConnect(final World world, final BlockPos core, final String kind) {
        final Object o = new Object();
        boolean value$mcZ$sp;
        try {
            final TileController t = (TileController)RichBlockAccess$.MODULE$.getTileSafe$extension(PimpVanilla$.MODULE$.pimpBlockAccess((IBlockAccess)world), core, (scala.reflect.ClassTag<Object>)ClassTag$.MODULE$.apply((Class)TileController.class)).getOrElse((Function0)new Tools$$anonfun.Tools$$anonfun$1(o));
            value$mcZ$sp = (t.getNumOfModules(kind) < BoxesRunTime.unboxToInt(t.cfg().modules().getOrElse((Object)kind, (Function0)new Tools$$anonfun$canConnect.Tools$$anonfun$canConnect$1(o))));
        }
        catch (final NonLocalReturnControl nonLocalReturnControl) {
            if (nonLocalReturnControl.key() != o) {
                throw nonLocalReturnControl;
            }
            value$mcZ$sp = nonLocalReturnControl.value$mcZ$sp();
        }
        return value$mcZ$sp;
    }
    
    public List<BlockPos> findConnections(final World world, final BlockPos start, final String kind) {
        return (List<BlockPos>)((TraversableOnce)RichBlockPos$.MODULE$.neighbours$extension(PimpVanilla$.MODULE$.pimpBlockPos(start)).values().flatMap((Function1)new Tools$$anonfun$findConnections.Tools$$anonfun$findConnections$1(world, kind), Iterable$.MODULE$.canBuildFrom())).toList().distinct();
    }
    
    public Iterable<BlockPos> getConnectedNeighbours(final World w, final BlockPos core, final BlockPos pos, final Set<BlockPos> seen) {
        return (Iterable<BlockPos>)((TraversableLike)((TraversableLike)((TraversableLike)RichBlockPos$.MODULE$.neighbours$extension(PimpVanilla$.MODULE$.pimpBlockPos(pos)).values().filterNot((Function1)new Tools$$anonfun$getConnectedNeighbours.Tools$$anonfun$getConnectedNeighbours$1((Set)seen))).flatMap((Function1)new Tools$$anonfun$getConnectedNeighbours.Tools$$anonfun$getConnectedNeighbours$2(w), Iterable$.MODULE$.canBuildFrom())).filter((Function1)new Tools$$anonfun$getConnectedNeighbours.Tools$$anonfun$getConnectedNeighbours$3(core))).map((Function1)new Tools$$anonfun$getConnectedNeighbours.Tools$$anonfun$getConnectedNeighbours$4(), Iterable$.MODULE$.canBuildFrom());
    }
    
    public scala.collection.immutable.Set<BlockPos> findReachableModules(final World world, final BlockPos core) {
        final Set seen = Set$.MODULE$.empty();
        final Queue queue = (Queue)Queue$.MODULE$.empty();
        queue.$plus$plus$eq((TraversableOnce)this.getConnectedNeighbours(world, core, core, (Set<BlockPos>)seen));
        while (queue.nonEmpty()) {
            final BlockPos current = (BlockPos)queue.dequeue();
            seen.add((Object)current);
            queue.$plus$plus$eq((TraversableOnce)this.getConnectedNeighbours(world, core, current, (Set<BlockPos>)seen));
        }
        return (scala.collection.immutable.Set<BlockPos>)seen.toSet();
    }
    
    private Tools$() {
        MODULE$ = this;
    }
}

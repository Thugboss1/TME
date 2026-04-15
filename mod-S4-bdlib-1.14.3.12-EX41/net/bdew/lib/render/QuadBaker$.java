// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render;

import scala.runtime.BoxedUnit;
import scala.Function1;
import scala.Tuple2;
import scala.reflect.ClassTag$;
import scala.Array$;
import scala.Predef$;
import net.minecraft.util.EnumFacing;
import scala.collection.immutable.Map;

public final class QuadBaker$
{
    public static final QuadBaker$ MODULE$;
    private Map<EnumFacing, float[]> net$bdew$lib$render$QuadBaker$$normals;
    private volatile boolean bitmap$0;
    
    static {
        new QuadBaker$();
    }
    
    private Map net$bdew$lib$render$QuadBaker$$normals$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.net$bdew$lib$render$QuadBaker$$normals = (Map<EnumFacing, float[]>)Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])EnumFacing.values()).map((Function1)new QuadBaker$$anonfun$net$bdew$lib$render$QuadBaker$$normals.QuadBaker$$anonfun$net$bdew$lib$render$QuadBaker$$normals$1(), Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply((Class)Tuple2.class)))).toMap(Predef$.MODULE$.$conforms());
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.net$bdew$lib$render$QuadBaker$$normals;
        }
    }
    
    public Map<EnumFacing, float[]> net$bdew$lib$render$QuadBaker$$normals() {
        return (Map<EnumFacing, float[]>)(this.bitmap$0 ? this.net$bdew$lib$render$QuadBaker$$normals : this.net$bdew$lib$render$QuadBaker$$normals$lzycompute());
    }
    
    private QuadBaker$() {
        MODULE$ = this;
    }
}

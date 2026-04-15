// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib;

import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxedUnit;
import scala.collection.mutable.Buffer$;
import scala.Function1;
import scala.math.Ordering;
import scala.collection.JavaConversions$;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import java.util.Map;
import java.util.List;
import net.minecraftforge.fml.common.ModAPIManager;
import java.util.HashMap;
import java.util.ArrayList;
import net.minecraftforge.fml.common.ICrashCallable;

public final class ApiReporter$ implements ICrashCallable
{
    public static final ApiReporter$ MODULE$;
    private String APIs;
    private volatile boolean bitmap$0;
    
    static {
        new ApiReporter$();
    }
    
    private String APIs$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                final ArrayList mods = new ArrayList();
                final HashMap nameLookup = new HashMap();
                ModAPIManager.INSTANCE.injectAPIModContainers((List)mods, (Map)nameLookup);
                this.APIs = ((TraversableOnce)((TraversableLike)JavaConversions$.MODULE$.asScalaBuffer((List)mods).sortBy((Function1)new ApiReporter$$anonfun$APIs.ApiReporter$$anonfun$APIs$1(), (Ordering)Ordering.Ordering$String$.MODULE$)).map((Function1)new ApiReporter$$anonfun$APIs.ApiReporter$$anonfun$APIs$2(), Buffer$.MODULE$.canBuildFrom())).mkString(Misc$.MODULE$.lineSeparator());
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.APIs;
        }
    }
    
    public String APIs() {
        return this.bitmap$0 ? this.APIs : this.APIs$lzycompute();
    }
    
    public String getLabel() {
        return "List of loaded APIs";
    }
    
    public String call() {
        return new StringBuilder().append((Object)Misc$.MODULE$.lineSeparator()).append((Object)this.APIs()).toString();
    }
    
    private ApiReporter$() {
        MODULE$ = this;
    }
}

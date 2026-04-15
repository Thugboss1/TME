// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.data;

import scala.Function1;
import scala.Predef$;
import scala.Predef;
import scala.Function0;
import scala.collection.immutable.Map;

public final class OutputConfigManager$
{
    public static final OutputConfigManager$ MODULE$;
    private Map<String, Function0<OutputConfig>> loaders;
    
    static {
        new OutputConfigManager$();
    }
    
    public Map<String, Function0<OutputConfig>> loaders() {
        return this.loaders;
    }
    
    public void loaders_$eq(final Map<String, Function0<OutputConfig>> x$1) {
        this.loaders = x$1;
    }
    
    public void register(final String id, final Function0<OutputConfig> loader) {
        this.loaders_$eq((Map<String, Function0<OutputConfig>>)this.loaders().$plus(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)id), (Object)loader)));
    }
    
    public OutputConfig create(final String id) {
        return (OutputConfig)this.loaders().get((Object)id).map((Function1)new OutputConfigManager$$anonfun$create.OutputConfigManager$$anonfun$create$1()).getOrElse((Function0)new OutputConfigManager$$anonfun$create.OutputConfigManager$$anonfun$create$2());
    }
    
    private OutputConfigManager$() {
        MODULE$ = this;
        this.loaders = (Map<String, Function0<OutputConfig>>)Predef$.MODULE$.Map().empty();
        this.register("fluid", (Function0<OutputConfig>)new OutputConfigManager$$anonfun.OutputConfigManager$$anonfun$1());
        this.register("power", (Function0<OutputConfig>)new OutputConfigManager$$anonfun.OutputConfigManager$$anonfun$2());
    }
}

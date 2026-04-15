// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.computers;

import scala.Some;
import scala.None$;
import scala.Tuple3;
import scala.Option;
import net.bdew.lib.multiblock.tile.TileController;
import net.bdew.lib.multiblock.tile.TileModule;
import scala.Serializable;

public final class ModuleSelector$ implements Serializable
{
    public static final ModuleSelector$ MODULE$;
    
    static {
        new ModuleSelector$();
    }
    
    @Override
    public final String toString() {
        return "ModuleSelector";
    }
    
    public <M extends TileModule, C extends TileController> ModuleSelector<M, C> apply(final String kind, final Class<C> cls, final ModuleCommandHandler<C, M> commands) {
        return new ModuleSelector<M, C>(kind, cls, commands);
    }
    
    public <M extends TileModule, C extends TileController> Option<Tuple3<String, Class<C>, ModuleCommandHandler<C, M>>> unapply(final ModuleSelector<M, C> x$0) {
        return (Option<Tuple3<String, Class<C>, ModuleCommandHandler<C, M>>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)x$0.kind(), (Object)x$0.cls(), (Object)x$0.commands())));
    }
    
    private Object readResolve() {
        return ModuleSelector$.MODULE$;
    }
    
    private ModuleSelector$() {
        MODULE$ = this;
    }
}

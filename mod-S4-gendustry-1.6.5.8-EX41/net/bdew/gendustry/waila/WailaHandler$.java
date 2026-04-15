// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.waila;

import net.bdew.gendustry.machines.apiary.TileApiary;
import mcp.mobius.waila.api.IWailaDataProvider;
import net.bdew.gendustry.power.TilePowered;
import scala.collection.Seq;
import scala.Predef$;
import net.bdew.gendustry.Gendustry$;
import mcp.mobius.waila.api.IWailaRegistrar;

public final class WailaHandler$
{
    public static final WailaHandler$ MODULE$;
    
    static {
        new WailaHandler$();
    }
    
    public void loadCallback(final IWailaRegistrar reg) {
        Gendustry$.MODULE$.logInfo("WAILA callback received, loading...", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
        reg.registerBodyProvider((IWailaDataProvider)WailaDataSlotsDataProvider$.MODULE$, (Class)TilePowered.class);
        reg.registerBodyProvider((IWailaDataProvider)WailaApiaryDataProvider$.MODULE$, (Class)TileApiary.class);
        reg.registerNBTProvider((IWailaDataProvider)WailaDataSlotsDataProvider$.MODULE$, (Class)TilePowered.class);
        reg.registerNBTProvider((IWailaDataProvider)WailaApiaryDataProvider$.MODULE$, (Class)TileApiary.class);
    }
    
    private WailaHandler$() {
        MODULE$ = this;
    }
}

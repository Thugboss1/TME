// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.tooltip;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import scala.Predef$;
import scala.collection.TraversableOnce;
import scala.collection.JavaConversions$;
import scala.Function1;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import scala.collection.immutable.List$;
import net.minecraftforge.common.MinecraftForge;
import scala.collection.immutable.List;

public final class TooltipHandler$
{
    public static final TooltipHandler$ MODULE$;
    private List<TooltipProvider> registry;
    
    static {
        new TooltipHandler$();
    }
    
    public List<TooltipProvider> registry() {
        return this.registry;
    }
    
    public void registry_$eq(final List<TooltipProvider> x$1) {
        this.registry = x$1;
    }
    
    public void init() {
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public void register(final TooltipProvider p) {
        this.registry_$eq((List<TooltipProvider>)this.registry().$colon$plus((Object)p, List$.MODULE$.canBuildFrom()));
    }
    
    @SubscribeEvent
    public void handleTooltipEvent(final ItemTooltipEvent ev) {
        if (ev.getItemStack().func_190926_b()) {
            return;
        }
        final List toAdd = (List)this.registry().map((Function1)new TooltipHandler$$anonfun.TooltipHandler$$anonfun$1(ev), List$.MODULE$.canBuildFrom());
        JavaConversions$.MODULE$.asScalaBuffer(ev.getToolTip()).$plus$plus$eq((TraversableOnce)toAdd.flatten((Function1)new TooltipHandler$$anonfun$handleTooltipEvent.TooltipHandler$$anonfun$handleTooltipEvent$1()).flatten((Function1)Predef$.MODULE$.$conforms()));
    }
    
    private TooltipHandler$() {
        MODULE$ = this;
        this.registry = (List<TooltipProvider>)List$.MODULE$.empty();
    }
}

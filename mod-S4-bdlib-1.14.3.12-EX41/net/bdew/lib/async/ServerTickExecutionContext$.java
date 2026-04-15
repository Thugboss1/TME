// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.async;

import net.minecraftforge.common.MinecraftForge;
import scala.collection.mutable.Queue$;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import scala.Function1;
import scala.collection.Seq;
import scala.Predef$;
import net.bdew.lib.BdLib$;
import scala.collection.immutable.List$;
import scala.collection.immutable.List;
import scala.concurrent.ExecutionContext$class;
import scala.collection.mutable.Queue;
import scala.concurrent.ExecutionContext;

public final class ServerTickExecutionContext$ implements ExecutionContext
{
    public static final ServerTickExecutionContext$ MODULE$;
    private final Queue<Runnable> queue;
    
    static {
        new ServerTickExecutionContext$();
    }
    
    public ExecutionContext prepare() {
        return ExecutionContext$class.prepare((ExecutionContext)this);
    }
    
    private Queue<Runnable> queue() {
        return this.queue;
    }
    
    private synchronized List<Runnable> getNextBatch() {
        List empty;
        if (this.queue().nonEmpty()) {
            final List res = this.queue().toList();
            this.queue().clear();
            empty = res;
        }
        else {
            empty = List$.MODULE$.empty();
        }
        return (List<Runnable>)empty;
    }
    
    public void execute(final Runnable runnable) {
        synchronized (this) {
            this.queue().$plus$eq((Object)runnable);
        }
    }
    
    public void reportFailure(final Throwable cause) {
        BdLib$.MODULE$.logErrorException("Error in execution context", cause, (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
    }
    
    public void doSingleLoop() {
        this.getNextBatch().foreach((Function1)new ServerTickExecutionContext$$anonfun$doSingleLoop.ServerTickExecutionContext$$anonfun$doSingleLoop$1());
    }
    
    @SubscribeEvent
    public void onTick(final TickEvent.ServerTickEvent ev) {
        this.doSingleLoop();
    }
    
    private ServerTickExecutionContext$() {
        ExecutionContext$class.$init$((ExecutionContext)(MODULE$ = this));
        this.queue = (Queue<Runnable>)Queue$.MODULE$.empty();
        MinecraftForge.EVENT_BUS.register((Object)this);
        BdLib$.MODULE$.logDebug("Installed ServerTickExecutionContext", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
    }
}

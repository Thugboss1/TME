// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.async;

import scala.concurrent.ExecutionContext;
import scala.concurrent.Future$;
import scala.concurrent.Promise;
import scala.concurrent.Promise$;
import scala.concurrent.Future;
import scala.Function0;

public final class Async$
{
    public static final Async$ MODULE$;
    
    static {
        new Async$();
    }
    
    public <T> Future<T> inOtherThread(final Function0<T> f) {
        final Promise p = Promise$.MODULE$.apply();
        final Thread t = new Thread((Runnable)new Async$$anon.Async$$anon$1((Function0)f, p));
        t.start();
        return (Future<T>)p.future();
    }
    
    public <T> Future<T> inServerThread(final Function0<T> f) {
        return (Future<T>)Future$.MODULE$.apply((Function0)f, (ExecutionContext)ServerTickExecutionContext$.MODULE$);
    }
    
    private Async$() {
        MODULE$ = this;
    }
}

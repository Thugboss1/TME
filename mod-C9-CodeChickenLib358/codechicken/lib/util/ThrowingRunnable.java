// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.util;

@FunctionalInterface
public interface ThrowingRunnable<T extends Throwable>
{
    void run() throws T, Throwable;
}

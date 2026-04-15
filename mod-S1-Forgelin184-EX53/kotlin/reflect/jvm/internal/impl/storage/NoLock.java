// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.storage;

import java.util.concurrent.locks.Condition;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;

class NoLock implements Lock
{
    public static final Lock INSTANCE;
    
    private NoLock() {
    }
    
    @Override
    public void lock() {
    }
    
    @Override
    public void unlock() {
    }
    
    @Override
    public void lockInterruptibly() throws InterruptedException {
        throw new UnsupportedOperationException("Should not be called");
    }
    
    @Override
    public boolean tryLock() {
        throw new UnsupportedOperationException("Should not be called");
    }
    
    @Override
    public boolean tryLock(final long time, @NotNull final TimeUnit unit) throws InterruptedException {
        if (unit == null) {
            $$$reportNull$$$0(0);
        }
        throw new UnsupportedOperationException("Should not be called");
    }
    
    @NotNull
    @Override
    public Condition newCondition() {
        throw new UnsupportedOperationException("Should not be called");
    }
    
    static {
        INSTANCE = new NoLock();
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "unit", "kotlin/reflect/jvm/internal/impl/storage/NoLock", "tryLock"));
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.util;

import java.util.function.Supplier;
import java.util.function.Consumer;
import java.util.Iterator;
import java.util.function.Predicate;

public class LambdaUtils
{
    public static <T> boolean forEach(final Iterable<T> iterable, final Predicate<T> predicate) {
        for (final T e : iterable) {
            if (!predicate.test(e)) {
                return false;
            }
        }
        return true;
    }
    
    public static <E> void forEach(final E[] elements, final Consumer<E> consumer) {
        for (final E element : elements) {
            consumer.accept(element);
        }
    }
    
    public static <E> void checkArgument(final E argument, final String log, final Predicate<E> predicate) {
        if (predicate.test(argument)) {
            throw new RuntimeException("Argument check failed! Reason: " + log);
        }
    }
    
    public static void tryQuietly(final ThrowingRunnable<Throwable> runnable) {
        try {
            runnable.run();
        }
        catch (final Throwable t) {}
    }
    
    public static <T> T tryOrNull(final Supplier<T> supplier) {
        try {
            return supplier.get();
        }
        catch (final Throwable t) {
            return null;
        }
    }
}

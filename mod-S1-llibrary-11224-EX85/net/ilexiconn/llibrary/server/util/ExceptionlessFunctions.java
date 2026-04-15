// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.util;

import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.Consumer;

public class ExceptionlessFunctions
{
    public static <E extends Throwable> Runnable uncheckedRunnable(final ThrowingRunnable<E> t) throws E, Throwable {
        return () -> {
            try {
                t.accept();
            }
            catch (final Throwable exception) {
                throwActualException(exception);
            }
        };
    }
    
    public static <T, E extends Exception> Consumer<T> uncheckedConsumer(final ThrowingConsumer<T, E> consumer) throws E, Exception {
        return t -> {
            try {
                consumer.accept(t);
            }
            catch (final Throwable exception) {
                throwActualException(exception);
            }
        };
    }
    
    public static <T, E extends Exception> Supplier<T> uncheckedSupplier(final ThrowingSupplier<T, E> supplier) throws E, Exception {
        return (Supplier<T>)(() -> {
            try {
                return supplier.get();
            }
            catch (final Throwable exception) {
                return throwActualException(exception);
            }
        });
    }
    
    public static <T, R, E extends Exception> Function<T, R> uncheckedFunction(final ThrowingFunction<T, R, E> function) throws E, Exception {
        return (Function<T, R>)(t -> {
            try {
                return function.apply(t);
            }
            catch (final Throwable exception) {
                return throwActualException(exception);
            }
        });
    }
    
    private static <E extends Exception, T> T throwActualException(final Throwable exception) throws E, Exception {
        throw (Exception)exception;
    }
    
    public interface ThrowingFunction<T, R, E extends Throwable>
    {
        R apply(final T p0) throws E, Throwable;
    }
    
    public interface ThrowingSupplier<T, E extends Throwable>
    {
        T get() throws E, Throwable;
    }
    
    public interface ThrowingConsumer<T, E extends Throwable>
    {
        void accept(final T p0) throws E, Throwable;
    }
    
    public interface ThrowingRunnable<E extends Throwable>
    {
        void accept() throws E, Throwable;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.util;

import java.util.function.Consumer;
import java.util.function.Supplier;

public interface IValueAccess<T> extends Supplier<T>, Consumer<T>
{
}

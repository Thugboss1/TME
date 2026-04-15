// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;

public interface ModuleClassResolver
{
    @Nullable
    ClassDescriptor resolveClass(@NotNull final JavaClass p0);
}

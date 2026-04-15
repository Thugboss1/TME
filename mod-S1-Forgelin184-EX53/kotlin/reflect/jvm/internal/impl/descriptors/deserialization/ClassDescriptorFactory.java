// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.deserialization;

import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public interface ClassDescriptorFactory
{
    boolean shouldCreateClass(@NotNull final FqName p0, @NotNull final Name p1);
    
    @Nullable
    ClassDescriptor createClass(@NotNull final ClassId p0);
    
    @NotNull
    Collection<ClassDescriptor> getAllContributedClassesIfPossible(@NotNull final FqName p0);
}

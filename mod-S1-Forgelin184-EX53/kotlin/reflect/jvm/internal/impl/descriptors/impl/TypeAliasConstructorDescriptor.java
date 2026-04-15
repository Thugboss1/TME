// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;

public interface TypeAliasConstructorDescriptor extends ConstructorDescriptor
{
    @NotNull
    ClassConstructorDescriptor getUnderlyingConstructorDescriptor();
}

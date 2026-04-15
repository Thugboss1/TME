// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotatedImpl;

public final class FieldDescriptorImpl extends AnnotatedImpl implements FieldDescriptor
{
    @NotNull
    private final PropertyDescriptor correspondingProperty;
    
    public FieldDescriptorImpl(@NotNull final Annotations annotations, @NotNull final PropertyDescriptor correspondingProperty) {
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        Intrinsics.checkParameterIsNotNull(correspondingProperty, "correspondingProperty");
        super(annotations);
        this.correspondingProperty = correspondingProperty;
    }
}

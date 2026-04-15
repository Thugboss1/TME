// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import java.util.List;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public final class NonEmptyDeserializedAnnotations extends DeserializedAnnotations
{
    @Override
    public boolean isEmpty() {
        return false;
    }
    
    public NonEmptyDeserializedAnnotations(@NotNull final StorageManager storageManager, @NotNull final Function0<? extends List<? extends AnnotationDescriptor>> compute) {
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(compute, "compute");
        super(storageManager, compute);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import org.jetbrains.annotations.Nullable;
import kotlin._Assertions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassData;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDataFinder;

public final class JavaClassDataFinder implements ClassDataFinder
{
    @NotNull
    private final KotlinClassFinder kotlinClassFinder;
    private final DeserializedDescriptorResolver deserializedDescriptorResolver;
    
    @Nullable
    @Override
    public ClassData findClassData(@NotNull final ClassId classId) {
        Intrinsics.checkParameterIsNotNull(classId, "classId");
        final KotlinJvmBinaryClass kotlinClass2 = KotlinClassFinderKt.findKotlinClass(this.kotlinClassFinder, classId);
        if (kotlinClass2 == null) {
            return null;
        }
        final KotlinJvmBinaryClass kotlinClass = kotlinClass2;
        final boolean equal = Intrinsics.areEqual(kotlinClass.getClassId(), classId);
        if (_Assertions.ENABLED && !equal) {
            final int n = 0;
            throw new AssertionError((Object)("Class with incorrect id found: expected " + classId + ", actual " + kotlinClass.getClassId()));
        }
        return this.deserializedDescriptorResolver.readClassData$descriptors_jvm(kotlinClass);
    }
    
    public JavaClassDataFinder(@NotNull final KotlinClassFinder kotlinClassFinder, @NotNull final DeserializedDescriptorResolver deserializedDescriptorResolver) {
        Intrinsics.checkParameterIsNotNull(kotlinClassFinder, "kotlinClassFinder");
        Intrinsics.checkParameterIsNotNull(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        this.kotlinClassFinder = kotlinClassFinder;
        this.deserializedDescriptorResolver = deserializedDescriptorResolver;
    }
}

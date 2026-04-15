// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

public interface AdditionalClassPartsProvider
{
    @NotNull
    Collection<KotlinType> getSupertypes(@NotNull final ClassDescriptor p0);
    
    @NotNull
    Collection<SimpleFunctionDescriptor> getFunctions(@NotNull final Name p0, @NotNull final ClassDescriptor p1);
    
    @NotNull
    Collection<ClassConstructorDescriptor> getConstructors(@NotNull final ClassDescriptor p0);
    
    @NotNull
    Collection<Name> getFunctionsNames(@NotNull final ClassDescriptor p0);
    
    public static final class None implements AdditionalClassPartsProvider
    {
        public static final None INSTANCE;
        
        @NotNull
        @Override
        public Collection<KotlinType> getSupertypes(@NotNull final ClassDescriptor classDescriptor) {
            Intrinsics.checkParameterIsNotNull(classDescriptor, "classDescriptor");
            return (Collection)CollectionsKt__CollectionsKt.emptyList();
        }
        
        @NotNull
        @Override
        public Collection<SimpleFunctionDescriptor> getFunctions(@NotNull final Name name, @NotNull final ClassDescriptor classDescriptor) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            Intrinsics.checkParameterIsNotNull(classDescriptor, "classDescriptor");
            return (Collection)CollectionsKt__CollectionsKt.emptyList();
        }
        
        @NotNull
        @Override
        public Collection<Name> getFunctionsNames(@NotNull final ClassDescriptor classDescriptor) {
            Intrinsics.checkParameterIsNotNull(classDescriptor, "classDescriptor");
            return (Collection)CollectionsKt__CollectionsKt.emptyList();
        }
        
        @NotNull
        @Override
        public Collection<ClassConstructorDescriptor> getConstructors(@NotNull final ClassDescriptor classDescriptor) {
            Intrinsics.checkParameterIsNotNull(classDescriptor, "classDescriptor");
            return (Collection)CollectionsKt__CollectionsKt.emptyList();
        }
        
        private None() {
        }
        
        static {
            INSTANCE = new None();
        }
    }
}

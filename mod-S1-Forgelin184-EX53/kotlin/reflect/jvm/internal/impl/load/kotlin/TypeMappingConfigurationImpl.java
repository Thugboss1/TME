// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Collection;

public final class TypeMappingConfigurationImpl implements TypeMappingConfiguration<JvmType>
{
    public static final TypeMappingConfigurationImpl INSTANCE;
    
    @NotNull
    @Override
    public KotlinType commonSupertype(@NotNull final Collection<? extends KotlinType> types) {
        Intrinsics.checkParameterIsNotNull(types, "types");
        throw new AssertionError((Object)("There should be no intersection type in existing descriptors, but found: " + CollectionsKt___CollectionsKt.joinToString$default(types, null, null, null, 0, null, null, 63, null)));
    }
    
    @Nullable
    @Override
    public JvmType getPredefinedTypeForClass(@NotNull final ClassDescriptor classDescriptor) {
        Intrinsics.checkParameterIsNotNull(classDescriptor, "classDescriptor");
        return null;
    }
    
    @Nullable
    @Override
    public String getPredefinedInternalNameForClass(@NotNull final ClassDescriptor classDescriptor) {
        Intrinsics.checkParameterIsNotNull(classDescriptor, "classDescriptor");
        return null;
    }
    
    @Override
    public void processErrorType(@NotNull final KotlinType kotlinType, @NotNull final ClassDescriptor descriptor) {
        Intrinsics.checkParameterIsNotNull(kotlinType, "kotlinType");
        Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
    }
    
    private TypeMappingConfigurationImpl() {
    }
    
    static {
        INSTANCE = new TypeMappingConfigurationImpl();
    }
    
    @Nullable
    @Override
    public KotlinType preprocessType(@NotNull final KotlinType kotlinType) {
        Intrinsics.checkParameterIsNotNull(kotlinType, "kotlinType");
        return DefaultImpls.preprocessType((TypeMappingConfiguration<?>)this, kotlinType);
    }
    
    @Override
    public boolean releaseCoroutines() {
        return DefaultImpls.releaseCoroutines((TypeMappingConfiguration<?>)this);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

public final class IntegerValueTypeConstructor implements TypeConstructor
{
    private final ArrayList<KotlinType> supertypes;
    private final long value;
    private final ModuleDescriptor module;
    
    @NotNull
    @Override
    public Collection<KotlinType> getSupertypes() {
        return this.supertypes;
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getParameters() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @Override
    public boolean isDenotable() {
        return false;
    }
    
    @Nullable
    public Void getDeclarationDescriptor() {
        return null;
    }
    
    @NotNull
    @Override
    public KotlinBuiltIns getBuiltIns() {
        return this.module.getBuiltIns();
    }
    
    @NotNull
    @Override
    public String toString() {
        return "IntegerValueType(" + this.value + ')';
    }
}

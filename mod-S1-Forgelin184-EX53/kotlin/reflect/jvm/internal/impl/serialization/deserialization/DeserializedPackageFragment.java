// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageFragmentDescriptorImpl;

public abstract class DeserializedPackageFragment extends PackageFragmentDescriptorImpl
{
    @NotNull
    private final StorageManager storageManager;
    
    public abstract void initialize(@NotNull final DeserializationComponents p0);
    
    @NotNull
    public abstract ClassDataFinder getClassDataFinder();
    
    public boolean hasTopLevelClass(@NotNull final Name name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        final MemberScope scope = this.getMemberScope();
        return scope instanceof DeserializedMemberScope && ((DeserializedMemberScope)scope).getClassNames$deserialization().contains(name);
    }
    
    public DeserializedPackageFragment(@NotNull final FqName fqName, @NotNull final StorageManager storageManager, @NotNull final ModuleDescriptor module) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(module, "module");
        super(module, fqName);
        this.storageManager = storageManager;
    }
}

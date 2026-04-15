// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;

public final class DeserializedClassDataFinder implements ClassDataFinder
{
    private final PackageFragmentProvider packageFragmentProvider;
    
    @Nullable
    @Override
    public ClassData findClassData(@NotNull final ClassId classId) {
        Intrinsics.checkParameterIsNotNull(classId, "classId");
        final PackageFragmentProvider packageFragmentProvider = this.packageFragmentProvider;
        final FqName packageFqName = classId.getPackageFqName();
        Intrinsics.checkExpressionValueIsNotNull(packageFqName, "classId.packageFqName");
        final List packageFragments = packageFragmentProvider.getPackageFragments(packageFqName);
        for (final PackageFragmentDescriptor fragment : packageFragments) {
            if (!(fragment instanceof DeserializedPackageFragment)) {
                continue;
            }
            final ClassData classData = ((DeserializedPackageFragment)fragment).getClassDataFinder().findClassData(classId);
            if (classData != null) {
                final ClassData it = classData;
                final int n = 0;
                return it;
            }
        }
        return null;
    }
    
    public DeserializedClassDataFinder(@NotNull final PackageFragmentProvider packageFragmentProvider) {
        Intrinsics.checkParameterIsNotNull(packageFragmentProvider, "packageFragmentProvider");
        this.packageFragmentProvider = packageFragmentProvider;
    }
}

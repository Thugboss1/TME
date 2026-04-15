// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.incremental;

import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LocationInfo;
import kotlin.reflect.jvm.internal.impl.incremental.components.ScopeKind;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.Position;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;

public final class UtilsKt
{
    public static final void record(@NotNull final LookupTracker $this$record, @NotNull final LookupLocation from, @NotNull final ClassDescriptor scopeOwner, @NotNull final Name name) {
        Intrinsics.checkParameterIsNotNull($this$record, "$this$record");
        Intrinsics.checkParameterIsNotNull(from, "from");
        Intrinsics.checkParameterIsNotNull(scopeOwner, "scopeOwner");
        Intrinsics.checkParameterIsNotNull(name, "name");
        if ($this$record == LookupTracker.DO_NOTHING.INSTANCE) {
            return;
        }
        final LocationInfo location2 = from.getLocation();
        if (location2 != null) {
            final LocationInfo location = location2;
            final Position position = $this$record.getRequiresPosition() ? location.getPosition() : Position.Companion.getNO_POSITION();
            final String filePath = location.getFilePath();
            final Position position2 = position;
            final String string = DescriptorUtils.getFqName(scopeOwner).asString();
            Intrinsics.checkExpressionValueIsNotNull(string, "DescriptorUtils.getFqName(scopeOwner).asString()");
            final ScopeKind classifier = ScopeKind.CLASSIFIER;
            final String string2 = name.asString();
            Intrinsics.checkExpressionValueIsNotNull(string2, "name.asString()");
            $this$record.record(filePath, position2, string, classifier, string2);
        }
    }
    
    public static final void record(@NotNull final LookupTracker $this$record, @NotNull final LookupLocation from, @NotNull final PackageFragmentDescriptor scopeOwner, @NotNull final Name name) {
        Intrinsics.checkParameterIsNotNull($this$record, "$this$record");
        Intrinsics.checkParameterIsNotNull(from, "from");
        Intrinsics.checkParameterIsNotNull(scopeOwner, "scopeOwner");
        Intrinsics.checkParameterIsNotNull(name, "name");
        final String string = scopeOwner.getFqName().asString();
        Intrinsics.checkExpressionValueIsNotNull(string, "scopeOwner.fqName.asString()");
        final String string2 = name.asString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "name.asString()");
        recordPackageLookup($this$record, from, string, string2);
    }
    
    public static final void recordPackageLookup(@NotNull final LookupTracker $this$recordPackageLookup, @NotNull final LookupLocation from, @NotNull final String packageFqName, @NotNull final String name) {
        Intrinsics.checkParameterIsNotNull($this$recordPackageLookup, "$this$recordPackageLookup");
        Intrinsics.checkParameterIsNotNull(from, "from");
        Intrinsics.checkParameterIsNotNull(packageFqName, "packageFqName");
        Intrinsics.checkParameterIsNotNull(name, "name");
        if ($this$recordPackageLookup == LookupTracker.DO_NOTHING.INSTANCE) {
            return;
        }
        final LocationInfo location2 = from.getLocation();
        if (location2 != null) {
            final LocationInfo location = location2;
            final Position position = $this$recordPackageLookup.getRequiresPosition() ? location.getPosition() : Position.Companion.getNO_POSITION();
            $this$recordPackageLookup.record(location.getFilePath(), position, packageFqName, ScopeKind.PACKAGE, name);
        }
    }
}

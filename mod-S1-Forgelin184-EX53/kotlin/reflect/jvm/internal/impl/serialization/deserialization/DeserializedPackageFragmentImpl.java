// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPackageMemberScope;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Collection;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolverImpl;

public abstract class DeserializedPackageFragmentImpl extends DeserializedPackageFragment
{
    @NotNull
    private final NameResolverImpl nameResolver;
    @NotNull
    private final ProtoBasedClassDataFinder classDataFinder;
    private ProtoBuf.PackageFragment _proto;
    private MemberScope _memberScope;
    private final BinaryVersion metadataVersion;
    private final DeserializedContainerSource containerSource;
    
    @NotNull
    @Override
    public ProtoBasedClassDataFinder getClassDataFinder() {
        return this.classDataFinder;
    }
    
    @Override
    public void initialize(@NotNull final DeserializationComponents components) {
        Intrinsics.checkParameterIsNotNull(components, "components");
        final ProtoBuf.PackageFragment proto2 = this._proto;
        if (proto2 != null) {
            final ProtoBuf.PackageFragment proto = proto2;
            this._proto = null;
            final PackageFragmentDescriptor packageDescriptor = this;
            final ProtoBuf.Package package1 = proto.getPackage();
            Intrinsics.checkExpressionValueIsNotNull(package1, "proto.`package`");
            this._memberScope = new DeserializedPackageMemberScope(packageDescriptor, package1, this.nameResolver, this.metadataVersion, this.containerSource, components, (Function0<? extends Collection<Name>>)new DeserializedPackageFragmentImpl$initialize.DeserializedPackageFragmentImpl$initialize$1(this));
            return;
        }
        throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize".toString());
    }
    
    @NotNull
    @Override
    public MemberScope getMemberScope() {
        final MemberScope memberScope = this._memberScope;
        if (memberScope == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_memberScope");
        }
        return memberScope;
    }
    
    public DeserializedPackageFragmentImpl(@NotNull final FqName fqName, @NotNull final StorageManager storageManager, @NotNull final ModuleDescriptor module, @NotNull final ProtoBuf.PackageFragment proto, @NotNull final BinaryVersion metadataVersion, @Nullable final DeserializedContainerSource containerSource) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(module, "module");
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        Intrinsics.checkParameterIsNotNull(metadataVersion, "metadataVersion");
        super(fqName, storageManager, module);
        this.metadataVersion = metadataVersion;
        this.containerSource = containerSource;
        final ProtoBuf.StringTable strings = proto.getStrings();
        Intrinsics.checkExpressionValueIsNotNull(strings, "proto.strings");
        final ProtoBuf.QualifiedNameTable qualifiedNames = proto.getQualifiedNames();
        Intrinsics.checkExpressionValueIsNotNull(qualifiedNames, "proto.qualifiedNames");
        this.nameResolver = new NameResolverImpl(strings, qualifiedNames);
        this.classDataFinder = new ProtoBasedClassDataFinder(proto, this.nameResolver, this.metadataVersion, (Function1<? super ClassId, ? extends SourceElement>)new DeserializedPackageFragmentImpl$classDataFinder.DeserializedPackageFragmentImpl$classDataFinder$1(this));
        this._proto = proto;
    }
}

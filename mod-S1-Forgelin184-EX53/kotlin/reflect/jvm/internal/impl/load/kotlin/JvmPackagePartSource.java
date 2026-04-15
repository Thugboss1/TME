// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.IncompatibleVersionErrorData;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;

public final class JvmPackagePartSource implements DeserializedContainerSource
{
    @NotNull
    private final String moduleName;
    @NotNull
    private final JvmClassName className;
    @Nullable
    private final JvmClassName facadeClassName;
    @Nullable
    private final IncompatibleVersionErrorData<JvmMetadataVersion> incompatibility;
    private final boolean isPreReleaseInvisible;
    @Nullable
    private final KotlinJvmBinaryClass knownJvmBinaryClass;
    
    @NotNull
    @Override
    public String getPresentableString() {
        return "Class '" + this.getClassId().asSingleFqName().asString() + '\'';
    }
    
    @NotNull
    public final Name getSimpleName() {
        final String internalName = this.className.getInternalName();
        Intrinsics.checkExpressionValueIsNotNull(internalName, "className.internalName");
        final Name identifier = Name.identifier(StringsKt__StringsKt.substringAfterLast$default(internalName, '/', null, 2, null));
        Intrinsics.checkExpressionValueIsNotNull(identifier, "Name.identifier(classNam\u2026.substringAfterLast('/'))");
        return identifier;
    }
    
    @NotNull
    public final ClassId getClassId() {
        return new ClassId(this.className.getPackageFqName(), this.getSimpleName());
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + ": " + this.className;
    }
    
    @NotNull
    @Override
    public SourceFile getContainingFile() {
        final SourceFile no_SOURCE_FILE = SourceFile.NO_SOURCE_FILE;
        Intrinsics.checkExpressionValueIsNotNull(no_SOURCE_FILE, "SourceFile.NO_SOURCE_FILE");
        return no_SOURCE_FILE;
    }
    
    @Nullable
    public final JvmClassName getFacadeClassName() {
        return this.facadeClassName;
    }
    
    @Nullable
    public final KotlinJvmBinaryClass getKnownJvmBinaryClass() {
        return this.knownJvmBinaryClass;
    }
    
    public JvmPackagePartSource(@NotNull final JvmClassName className, @Nullable final JvmClassName facadeClassName, @NotNull final ProtoBuf.Package packageProto, @NotNull final NameResolver nameResolver, @Nullable final IncompatibleVersionErrorData<JvmMetadataVersion> incompatibility, final boolean isPreReleaseInvisible, @Nullable final KotlinJvmBinaryClass knownJvmBinaryClass) {
        Intrinsics.checkParameterIsNotNull(className, "className");
        Intrinsics.checkParameterIsNotNull(packageProto, "packageProto");
        Intrinsics.checkParameterIsNotNull(nameResolver, "nameResolver");
        this.className = className;
        this.facadeClassName = facadeClassName;
        this.incompatibility = incompatibility;
        this.isPreReleaseInvisible = isPreReleaseInvisible;
        this.knownJvmBinaryClass = knownJvmBinaryClass;
        JvmPackagePartSource jvmPackagePartSource = this;
        final GeneratedMessageLite.ExtendableMessage $this$getExtensionOrNull = (GeneratedMessageLite.ExtendableMessage)packageProto;
        final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Package, Integer> packageModuleName = JvmProtoBuf.packageModuleName;
        Intrinsics.checkExpressionValueIsNotNull(packageModuleName, "JvmProtoBuf.packageModuleName");
        final Integer n = ProtoBufUtilKt.getExtensionOrNull($this$getExtensionOrNull, (GeneratedMessageLite.GeneratedExtension<GeneratedMessageLite.ExtendableMessage, Integer>)packageModuleName);
        String moduleName = null;
        Label_0123: {
            if (n != null) {
                final int p1 = n.intValue();
                final int n2 = 0;
                final String string = nameResolver.getString(p1);
                jvmPackagePartSource = this;
                if ((moduleName = string) != null) {
                    break Label_0123;
                }
            }
            moduleName = "main";
        }
        jvmPackagePartSource.moduleName = moduleName;
    }
    
    public JvmPackagePartSource(@NotNull final KotlinJvmBinaryClass kotlinClass, @NotNull final ProtoBuf.Package packageProto, @NotNull final NameResolver nameResolver, @Nullable final IncompatibleVersionErrorData<JvmMetadataVersion> incompatibility, final boolean isPreReleaseInvisible) {
        Intrinsics.checkParameterIsNotNull(kotlinClass, "kotlinClass");
        Intrinsics.checkParameterIsNotNull(packageProto, "packageProto");
        Intrinsics.checkParameterIsNotNull(nameResolver, "nameResolver");
        JvmPackagePartSource jvmPackagePartSource = this;
        JvmClassName byClassId;
        final JvmClassName value = byClassId = JvmClassName.byClassId(kotlinClass.getClassId());
        Intrinsics.checkExpressionValueIsNotNull(value, "JvmClassName.byClassId(kotlinClass.classId)");
        final String multifileClassName = kotlinClass.getClassHeader().getMultifileClassName();
        JvmClassName facadeClassName;
        if (multifileClassName != null) {
            final String s = multifileClassName;
            final JvmClassName jvmClassName = value;
            final String it = s;
            final int n = 0;
            final JvmClassName jvmClassName2 = (it.length() > 0) ? JvmClassName.byInternalName(it) : null;
            jvmPackagePartSource = this;
            byClassId = jvmClassName;
            facadeClassName = jvmClassName2;
        }
        else {
            facadeClassName = null;
        }
        new JvmPackagePartSource(byClassId, facadeClassName, packageProto, nameResolver, incompatibility, isPreReleaseInvisible, kotlinClass);
    }
}

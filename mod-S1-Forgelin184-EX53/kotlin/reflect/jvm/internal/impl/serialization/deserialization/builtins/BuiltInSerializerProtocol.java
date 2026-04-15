// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.metadata.builtins.BuiltInsProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.serialization.SerializerExtensionProtocol;

public final class BuiltInSerializerProtocol extends SerializerExtensionProtocol
{
    public static final BuiltInSerializerProtocol INSTANCE;
    
    @NotNull
    public final String getBuiltInsFilePath(@NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        final StringBuilder sb = new StringBuilder();
        final String string = fqName.asString();
        Intrinsics.checkExpressionValueIsNotNull(string, "fqName.asString()");
        return sb.append(StringsKt__StringsJVMKt.replace$default(string, '.', '/', false, 4, null)).append("/").append(this.getBuiltInsFileName(fqName)).toString();
    }
    
    @NotNull
    public final String getBuiltInsFileName(@NotNull final FqName fqName) {
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        return this.shortName(fqName) + "." + "kotlin_builtins";
    }
    
    private final String shortName(final FqName fqName) {
        String string;
        if (fqName.isRoot()) {
            string = "default-package";
        }
        else {
            Intrinsics.checkExpressionValueIsNotNull(string = fqName.shortName().asString(), "fqName.shortName().asString()");
        }
        return string;
    }
    
    private BuiltInSerializerProtocol() {
        final ExtensionRegistryLite p1 = ExtensionRegistryLite.newInstance();
        final int n = 0;
        BuiltInsProtoBuf.registerAllExtensions(p1);
        final ExtensionRegistryLite extensionRegistryLite = p1;
        Intrinsics.checkExpressionValueIsNotNull(extensionRegistryLite, "ExtensionRegistryLite.ne\u2026f::registerAllExtensions)");
        final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Package, Integer> packageFqName = BuiltInsProtoBuf.packageFqName;
        Intrinsics.checkExpressionValueIsNotNull(packageFqName, "BuiltInsProtoBuf.packageFqName");
        final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Constructor, List<ProtoBuf.Annotation>> constructorAnnotation = BuiltInsProtoBuf.constructorAnnotation;
        Intrinsics.checkExpressionValueIsNotNull(constructorAnnotation, "BuiltInsProtoBuf.constructorAnnotation");
        final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, List<ProtoBuf.Annotation>> classAnnotation = BuiltInsProtoBuf.classAnnotation;
        Intrinsics.checkExpressionValueIsNotNull(classAnnotation, "BuiltInsProtoBuf.classAnnotation");
        final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Function, List<ProtoBuf.Annotation>> functionAnnotation = BuiltInsProtoBuf.functionAnnotation;
        Intrinsics.checkExpressionValueIsNotNull(functionAnnotation, "BuiltInsProtoBuf.functionAnnotation");
        final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, List<ProtoBuf.Annotation>> propertyAnnotation = BuiltInsProtoBuf.propertyAnnotation;
        Intrinsics.checkExpressionValueIsNotNull(propertyAnnotation, "BuiltInsProtoBuf.propertyAnnotation");
        final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, List<ProtoBuf.Annotation>> propertyGetterAnnotation = BuiltInsProtoBuf.propertyGetterAnnotation;
        Intrinsics.checkExpressionValueIsNotNull(propertyGetterAnnotation, "BuiltInsProtoBuf.propertyGetterAnnotation");
        final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, List<ProtoBuf.Annotation>> propertySetterAnnotation = BuiltInsProtoBuf.propertySetterAnnotation;
        Intrinsics.checkExpressionValueIsNotNull(propertySetterAnnotation, "BuiltInsProtoBuf.propertySetterAnnotation");
        final GeneratedMessageLite.GeneratedExtension<ProtoBuf.EnumEntry, List<ProtoBuf.Annotation>> enumEntryAnnotation = BuiltInsProtoBuf.enumEntryAnnotation;
        Intrinsics.checkExpressionValueIsNotNull(enumEntryAnnotation, "BuiltInsProtoBuf.enumEntryAnnotation");
        final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, ProtoBuf.Annotation.Argument.Value> compileTimeValue = BuiltInsProtoBuf.compileTimeValue;
        Intrinsics.checkExpressionValueIsNotNull(compileTimeValue, "BuiltInsProtoBuf.compileTimeValue");
        final GeneratedMessageLite.GeneratedExtension<ProtoBuf.ValueParameter, List<ProtoBuf.Annotation>> parameterAnnotation = BuiltInsProtoBuf.parameterAnnotation;
        Intrinsics.checkExpressionValueIsNotNull(parameterAnnotation, "BuiltInsProtoBuf.parameterAnnotation");
        final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Type, List<ProtoBuf.Annotation>> typeAnnotation = BuiltInsProtoBuf.typeAnnotation;
        Intrinsics.checkExpressionValueIsNotNull(typeAnnotation, "BuiltInsProtoBuf.typeAnnotation");
        final GeneratedMessageLite.GeneratedExtension<ProtoBuf.TypeParameter, List<ProtoBuf.Annotation>> typeParameterAnnotation = BuiltInsProtoBuf.typeParameterAnnotation;
        Intrinsics.checkExpressionValueIsNotNull(typeParameterAnnotation, "BuiltInsProtoBuf.typeParameterAnnotation");
        super(extensionRegistryLite, packageFqName, constructorAnnotation, classAnnotation, functionAnnotation, propertyAnnotation, propertyGetterAnnotation, propertySetterAnnotation, enumEntryAnnotation, compileTimeValue, parameterAnnotation, typeAnnotation, typeParameterAnnotation);
    }
    
    static {
        INSTANCE = new BuiltInSerializerProtocol();
    }
}

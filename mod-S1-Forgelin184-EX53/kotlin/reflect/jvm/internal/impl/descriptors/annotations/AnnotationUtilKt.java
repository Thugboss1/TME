// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.jvm.functions.Function1;
import kotlin.TuplesKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class AnnotationUtilKt
{
    private static final Name DEPRECATED_MESSAGE_NAME;
    private static final Name DEPRECATED_REPLACE_WITH_NAME;
    private static final Name DEPRECATED_LEVEL_NAME;
    private static final Name REPLACE_WITH_EXPRESSION_NAME;
    private static final Name REPLACE_WITH_IMPORTS_NAME;
    
    @NotNull
    public static final AnnotationDescriptor createDeprecatedAnnotation(@NotNull final KotlinBuiltIns $this$createDeprecatedAnnotation, @NotNull final String message, @NotNull final String replaceWith, @NotNull final String level) {
        Intrinsics.checkParameterIsNotNull($this$createDeprecatedAnnotation, "$this$createDeprecatedAnnotation");
        Intrinsics.checkParameterIsNotNull(message, "message");
        Intrinsics.checkParameterIsNotNull(replaceWith, "replaceWith");
        Intrinsics.checkParameterIsNotNull(level, "level");
        final FqName replaceWith2 = KotlinBuiltIns.FQ_NAMES.replaceWith;
        Intrinsics.checkExpressionValueIsNotNull(replaceWith2, "KotlinBuiltIns.FQ_NAMES.replaceWith");
        final BuiltInAnnotationDescriptor replaceWithAnnotation = new BuiltInAnnotationDescriptor($this$createDeprecatedAnnotation, replaceWith2, MapsKt__MapsKt.mapOf(TuplesKt.to(AnnotationUtilKt.REPLACE_WITH_EXPRESSION_NAME, new StringValue(replaceWith)), TuplesKt.to(AnnotationUtilKt.REPLACE_WITH_IMPORTS_NAME, new ArrayValue(CollectionsKt__CollectionsKt.emptyList(), (Function1<? super ModuleDescriptor, ? extends KotlinType>)new AnnotationUtilKt$createDeprecatedAnnotation$replaceWithAnnotation.AnnotationUtilKt$createDeprecatedAnnotation$replaceWithAnnotation$1($this$createDeprecatedAnnotation)))));
        final FqName deprecated = KotlinBuiltIns.FQ_NAMES.deprecated;
        Intrinsics.checkExpressionValueIsNotNull(deprecated, "KotlinBuiltIns.FQ_NAMES.deprecated");
        final Pair[] pairs = { TuplesKt.to(AnnotationUtilKt.DEPRECATED_MESSAGE_NAME, new StringValue(message)), TuplesKt.to(AnnotationUtilKt.DEPRECATED_REPLACE_WITH_NAME, new AnnotationValue(replaceWithAnnotation)), null };
        final int n = 2;
        final Name deprecated_LEVEL_NAME = AnnotationUtilKt.DEPRECATED_LEVEL_NAME;
        final ClassId topLevel = ClassId.topLevel(KotlinBuiltIns.FQ_NAMES.deprecationLevel);
        Intrinsics.checkExpressionValueIsNotNull(topLevel, "ClassId.topLevel(KotlinB\u2026Q_NAMES.deprecationLevel)");
        final Name identifier = Name.identifier(level);
        Intrinsics.checkExpressionValueIsNotNull(identifier, "Name.identifier(level)");
        pairs[n] = TuplesKt.to(deprecated_LEVEL_NAME, new EnumValue(topLevel, identifier));
        return new BuiltInAnnotationDescriptor($this$createDeprecatedAnnotation, deprecated, (Map<Name, ? extends ConstantValue<?>>)MapsKt__MapsKt.mapOf((Pair<?, ?>[])pairs));
    }
    
    static {
        final Name identifier = Name.identifier("message");
        Intrinsics.checkExpressionValueIsNotNull(identifier, "Name.identifier(\"message\")");
        DEPRECATED_MESSAGE_NAME = identifier;
        final Name identifier2 = Name.identifier("replaceWith");
        Intrinsics.checkExpressionValueIsNotNull(identifier2, "Name.identifier(\"replaceWith\")");
        DEPRECATED_REPLACE_WITH_NAME = identifier2;
        final Name identifier3 = Name.identifier("level");
        Intrinsics.checkExpressionValueIsNotNull(identifier3, "Name.identifier(\"level\")");
        DEPRECATED_LEVEL_NAME = identifier3;
        final Name identifier4 = Name.identifier("expression");
        Intrinsics.checkExpressionValueIsNotNull(identifier4, "Name.identifier(\"expression\")");
        REPLACE_WITH_EXPRESSION_NAME = identifier4;
        final Name identifier5 = Name.identifier("imports");
        Intrinsics.checkExpressionValueIsNotNull(identifier5, "Name.identifier(\"imports\")");
        REPLACE_WITH_IMPORTS_NAME = identifier5;
    }
}

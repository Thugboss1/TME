// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmField;

public final class TypeMappingMode
{
    private final boolean needPrimitiveBoxing;
    private final boolean needInlineClassWrapping;
    private final boolean isForAnnotationParameter;
    private final boolean skipDeclarationSiteWildcards;
    private final boolean skipDeclarationSiteWildcardsIfPossible;
    private final TypeMappingMode genericArgumentMode;
    private final boolean kotlinCollectionsToJavaCollections;
    private final TypeMappingMode genericContravariantArgumentMode;
    private final TypeMappingMode genericInvariantArgumentMode;
    @JvmField
    @NotNull
    public static final TypeMappingMode GENERIC_ARGUMENT;
    @JvmField
    @NotNull
    public static final TypeMappingMode RETURN_TYPE_BOXED;
    @JvmField
    @NotNull
    public static final TypeMappingMode DEFAULT;
    @JvmField
    @NotNull
    public static final TypeMappingMode CLASS_DECLARATION;
    @JvmField
    @NotNull
    public static final TypeMappingMode SUPER_TYPE;
    @JvmField
    @NotNull
    public static final TypeMappingMode SUPER_TYPE_KOTLIN_COLLECTIONS_AS_IS;
    @JvmField
    @NotNull
    public static final TypeMappingMode VALUE_FOR_ANNOTATION;
    public static final Companion Companion;
    
    @NotNull
    public final TypeMappingMode toGenericArgumentMode(@NotNull final Variance effectiveVariance) {
        Intrinsics.checkParameterIsNotNull(effectiveVariance, "effectiveVariance");
        TypeMappingMode typeMappingMode = null;
        switch (TypeMappingMode$WhenMappings.$EnumSwitchMapping$0[effectiveVariance.ordinal()]) {
            case 1: {
                if ((typeMappingMode = this.genericContravariantArgumentMode) != null) {
                    break;
                }
                typeMappingMode = this;
                break;
            }
            case 2: {
                if ((typeMappingMode = this.genericInvariantArgumentMode) != null) {
                    break;
                }
                typeMappingMode = this;
                break;
            }
            default: {
                if ((typeMappingMode = this.genericArgumentMode) != null) {
                    break;
                }
                typeMappingMode = this;
                break;
            }
        }
        return typeMappingMode;
    }
    
    @NotNull
    public final TypeMappingMode wrapInlineClassesMode() {
        return new TypeMappingMode(this.needPrimitiveBoxing, true, this.isForAnnotationParameter, this.skipDeclarationSiteWildcards, this.skipDeclarationSiteWildcardsIfPossible, this.genericArgumentMode, this.kotlinCollectionsToJavaCollections, this.genericContravariantArgumentMode, this.genericInvariantArgumentMode);
    }
    
    public final boolean getNeedPrimitiveBoxing() {
        return this.needPrimitiveBoxing;
    }
    
    public final boolean getNeedInlineClassWrapping() {
        return this.needInlineClassWrapping;
    }
    
    public final boolean isForAnnotationParameter() {
        return this.isForAnnotationParameter;
    }
    
    public final boolean getKotlinCollectionsToJavaCollections() {
        return this.kotlinCollectionsToJavaCollections;
    }
    
    private TypeMappingMode(final boolean needPrimitiveBoxing, final boolean needInlineClassWrapping, final boolean isForAnnotationParameter, final boolean skipDeclarationSiteWildcards, final boolean skipDeclarationSiteWildcardsIfPossible, final TypeMappingMode genericArgumentMode, final boolean kotlinCollectionsToJavaCollections, final TypeMappingMode genericContravariantArgumentMode, final TypeMappingMode genericInvariantArgumentMode) {
        this.needPrimitiveBoxing = needPrimitiveBoxing;
        this.needInlineClassWrapping = needInlineClassWrapping;
        this.isForAnnotationParameter = isForAnnotationParameter;
        this.skipDeclarationSiteWildcards = skipDeclarationSiteWildcards;
        this.skipDeclarationSiteWildcardsIfPossible = skipDeclarationSiteWildcardsIfPossible;
        this.genericArgumentMode = genericArgumentMode;
        this.kotlinCollectionsToJavaCollections = kotlinCollectionsToJavaCollections;
        this.genericContravariantArgumentMode = genericContravariantArgumentMode;
        this.genericInvariantArgumentMode = genericInvariantArgumentMode;
    }
    
    static {
        Companion = new Companion(null);
        GENERIC_ARGUMENT = new TypeMappingMode(false, false, false, false, false, null, false, null, null, 511, null);
        RETURN_TYPE_BOXED = new TypeMappingMode(false, true, false, false, false, null, false, null, null, 509, null);
        DEFAULT = new TypeMappingMode(false, false, false, false, false, TypeMappingMode.GENERIC_ARGUMENT, false, null, null, 476, null);
        CLASS_DECLARATION = new TypeMappingMode(false, true, false, false, false, TypeMappingMode.GENERIC_ARGUMENT, false, null, null, 476, null);
        SUPER_TYPE = new TypeMappingMode(false, false, false, true, false, TypeMappingMode.GENERIC_ARGUMENT, false, null, null, 471, null);
        SUPER_TYPE_KOTLIN_COLLECTIONS_AS_IS = new TypeMappingMode(false, false, false, true, false, TypeMappingMode.GENERIC_ARGUMENT, false, null, null, 407, null);
        VALUE_FOR_ANNOTATION = new TypeMappingMode(false, false, true, false, false, new TypeMappingMode(false, false, true, false, false, TypeMappingMode.GENERIC_ARGUMENT, false, null, null, 475, null), false, null, null, 472, null);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}

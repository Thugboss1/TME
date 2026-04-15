// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

public final class KClassValue extends ConstantValue<Value>
{
    public static final Companion Companion;
    
    @NotNull
    @Override
    public KotlinType getType(@NotNull final ModuleDescriptor module) {
        Intrinsics.checkParameterIsNotNull(module, "module");
        final Annotations empty = Annotations.Companion.getEMPTY();
        final ClassDescriptor kClass = module.getBuiltIns().getKClass();
        Intrinsics.checkExpressionValueIsNotNull(kClass, "module.builtIns.kClass");
        return KotlinTypeFactory.simpleNotNullType(empty, kClass, CollectionsKt__CollectionsJVMKt.listOf(new TypeProjectionImpl(this.getArgumentType(module))));
    }
    
    @NotNull
    public final KotlinType getArgumentType(@NotNull final ModuleDescriptor module) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "module"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue.getValue:()Ljava/lang/Object;
        //    10: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value;
        //    13: astore_2       
        //    14: aload_2        
        //    15: instanceof      Lkotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value$LocalClass;
        //    18: ifeq            32
        //    21: aload_0         /* this */
        //    22: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue.getValue:()Ljava/lang/Object;
        //    25: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value$LocalClass;
        //    28: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value$LocalClass.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    31: areturn        
        //    32: aload_2        
        //    33: instanceof      Lkotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value$NormalClass;
        //    36: ifeq            209
        //    39: aload_0         /* this */
        //    40: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue.getValue:()Ljava/lang/Object;
        //    43: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value$NormalClass;
        //    46: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/KClassValue$Value$NormalClass.getValue:()Lkotlin/reflect/jvm/internal/impl/resolve/constants/ClassLiteralValue;
        //    49: astore          5
        //    51: aload           5
        //    53: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/ClassLiteralValue.component1:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //    56: astore_3       
        //    57: aload           5
        //    59: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/ClassLiteralValue.component2:()I
        //    62: istore          arrayDimensions
        //    64: aload_1         /* module */
        //    65: aload_3         /* classId */
        //    66: invokestatic    kotlin/reflect/jvm/internal/impl/descriptors/FindClassInModuleKt.findClassAcrossModuleDependencies:(Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    69: dup            
        //    70: ifnull          76
        //    73: goto            124
        //    76: pop            
        //    77: new             Ljava/lang/StringBuilder;
        //    80: dup            
        //    81: invokespecial   java/lang/StringBuilder.<init>:()V
        //    84: ldc             "Unresolved type: "
        //    86: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    89: aload_3         /* classId */
        //    90: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    93: ldc             " (arrayDimensions="
        //    95: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    98: iload           arrayDimensions
        //   100: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   103: bipush          41
        //   105: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   108: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   111: invokestatic    kotlin/reflect/jvm/internal/impl/types/ErrorUtils.createErrorType:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   114: dup            
        //   115: ldc             "ErrorUtils.createErrorTy\u2026sions=$arrayDimensions)\")"
        //   117: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   120: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   123: areturn        
        //   124: astore          descriptor
        //   126: aload           descriptor
        //   128: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDefaultType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   133: dup            
        //   134: ldc             "descriptor.defaultType"
        //   136: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   139: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   142: invokestatic    kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.replaceArgumentsWithStarProjections:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   145: astore          type
        //   147: iconst_0       
        //   148: istore          7
        //   150: iconst_0       
        //   151: istore          8
        //   153: iconst_0       
        //   154: istore          8
        //   156: iload           arrayDimensions
        //   158: istore          9
        //   160: iload           8
        //   162: iload           9
        //   164: if_icmpge       206
        //   167: iload           8
        //   169: istore          it
        //   171: iconst_0       
        //   172: istore          $i$a$-repeat-KClassValue$getArgumentType$1
        //   174: aload_1         /* module */
        //   175: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor.getBuiltIns:()Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //   180: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   183: aload           type
        //   185: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getArrayType:(Lkotlin/reflect/jvm/internal/impl/types/Variance;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   188: dup            
        //   189: ldc             "module.builtIns.getArray\u2026Variance.INVARIANT, type)"
        //   191: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   194: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   197: astore          type
        //   199: nop            
        //   200: iinc            8, 1
        //   203: goto            160
        //   206: aload           type
        //   208: areturn        
        //   209: new             Lkotlin/NoWhenBranchMatchedException;
        //   212: dup            
        //   213: invokespecial   kotlin/NoWhenBranchMatchedException.<init>:()V
        //   216: athrow         
        //    StackMapTable: 00 06 FC 00 20 07 00 08 FF 00 2B 00 05 00 00 00 07 00 6E 01 00 01 07 00 70 FF 00 2F 00 05 00 07 00 25 00 00 01 00 01 07 00 70 FF 00 23 00 0A 00 07 00 25 00 00 00 00 07 00 4B 00 01 01 00 00 FF 00 2D 00 07 00 00 00 00 00 00 07 00 4B 00 00 FF 00 02 00 00 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public KClassValue(@NotNull final Value value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        super(value);
    }
    
    public KClassValue(@NotNull final ClassLiteralValue value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        this(new Value.NormalClass(value));
    }
    
    public KClassValue(@NotNull final ClassId classId, final int arrayDimensions) {
        Intrinsics.checkParameterIsNotNull(classId, "classId");
        this(new ClassLiteralValue(classId, arrayDimensions));
    }
    
    static {
        Companion = new Companion(null);
    }
    
    public abstract static class Value
    {
        private Value() {
        }
        
        public static final class NormalClass extends Value
        {
            @NotNull
            private final ClassLiteralValue value;
            
            @NotNull
            public final ClassId getClassId() {
                return this.value.getClassId();
            }
            
            public final int getArrayDimensions() {
                return this.value.getArrayNestedness();
            }
            
            @NotNull
            public final ClassLiteralValue getValue() {
                return this.value;
            }
            
            public NormalClass(@NotNull final ClassLiteralValue value) {
                Intrinsics.checkParameterIsNotNull(value, "value");
                super(null);
                this.value = value;
            }
            
            @NotNull
            @Override
            public String toString() {
                return "NormalClass(value=" + this.value + ")";
            }
            
            @Override
            public int hashCode() {
                final ClassLiteralValue value = this.value;
                return (value != null) ? value.hashCode() : 0;
            }
            
            @Override
            public boolean equals(@Nullable final Object o) {
                return this == o || (o instanceof NormalClass && Intrinsics.areEqual(this.value, ((NormalClass)o).value));
            }
        }
        
        public static final class LocalClass extends Value
        {
            @NotNull
            private final KotlinType type;
            
            @NotNull
            public final KotlinType getType() {
                return this.type;
            }
            
            public LocalClass(@NotNull final KotlinType type) {
                Intrinsics.checkParameterIsNotNull(type, "type");
                super(null);
                this.type = type;
            }
            
            @NotNull
            @Override
            public String toString() {
                return "LocalClass(type=" + this.type + ")";
            }
            
            @Override
            public int hashCode() {
                final KotlinType type = this.type;
                return (type != null) ? type.hashCode() : 0;
            }
            
            @Override
            public boolean equals(@Nullable final Object o) {
                return this == o || (o instanceof LocalClass && Intrinsics.areEqual(this.type, ((LocalClass)o).type));
            }
        }
    }
    
    public static final class Companion
    {
        @Nullable
        public final ConstantValue<?> create(@NotNull final KotlinType argumentType) {
            Intrinsics.checkParameterIsNotNull(argumentType, "argumentType");
            if (KotlinTypeKt.isError(argumentType)) {
                return null;
            }
            KotlinType type;
            int arrayDimensions;
            KotlinType type2;
            for (type = argumentType, arrayDimensions = 0; KotlinBuiltIns.isArray(type); type = type2, ++arrayDimensions) {
                type2 = CollectionsKt___CollectionsKt.single((List<? extends TypeProjection>)type.getArguments()).getType();
                Intrinsics.checkExpressionValueIsNotNull(type2, "type.arguments.single().type");
            }
            final ClassifierDescriptor descriptor = type.getConstructor().getDeclarationDescriptor();
            ConstantValue<?> constantValue;
            if (descriptor instanceof ClassDescriptor) {
                final ClassId classId2 = DescriptorUtilsKt.getClassId(descriptor);
                if (classId2 == null) {
                    return new KClassValue(new Value.LocalClass(argumentType));
                }
                final ClassId classId = classId2;
                constantValue = new KClassValue(classId, arrayDimensions);
            }
            else if (descriptor instanceof TypeParameterDescriptor) {
                final ClassId topLevel = ClassId.topLevel(KotlinBuiltIns.FQ_NAMES.any.toSafe());
                Intrinsics.checkExpressionValueIsNotNull(topLevel, "ClassId.topLevel(KotlinB\u2026ns.FQ_NAMES.any.toSafe())");
                constantValue = new KClassValue(topLevel, 0);
            }
            else {
                constantValue = null;
            }
            return constantValue;
        }
        
        private Companion() {
        }
    }
}

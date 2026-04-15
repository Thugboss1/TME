// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins.functions;

import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypesKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor;

public final class FunctionClassDescriptor extends AbstractClassDescriptor
{
    private final FunctionTypeConstructor typeConstructor;
    private final FunctionClassScope memberScope;
    private final List<TypeParameterDescriptor> parameters;
    private final StorageManager storageManager;
    private final PackageFragmentDescriptor containingDeclaration;
    @NotNull
    private final Kind functionKind;
    private final int arity;
    private static final ClassId functionClassId;
    private static final ClassId kFunctionClassId;
    public static final Companion Companion;
    
    @NotNull
    @Override
    public PackageFragmentDescriptor getContainingDeclaration() {
        return this.containingDeclaration;
    }
    
    @NotNull
    @Override
    public MemberScope.Empty getStaticScope() {
        return MemberScope.Empty.INSTANCE;
    }
    
    @NotNull
    @Override
    public TypeConstructor getTypeConstructor() {
        return this.typeConstructor;
    }
    
    @NotNull
    @Override
    public FunctionClassScope getUnsubstitutedMemberScope() {
        return this.memberScope;
    }
    
    @Nullable
    public Void getCompanionObjectDescriptor() {
        return null;
    }
    
    @NotNull
    @Override
    public List<ClassConstructorDescriptor> getConstructors() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public ClassKind getKind() {
        return ClassKind.INTERFACE;
    }
    
    @NotNull
    @Override
    public Modality getModality() {
        return Modality.ABSTRACT;
    }
    
    @Nullable
    public Void getUnsubstitutedPrimaryConstructor() {
        return null;
    }
    
    @NotNull
    @Override
    public Visibility getVisibility() {
        final Visibility public1 = Visibilities.PUBLIC;
        Intrinsics.checkExpressionValueIsNotNull(public1, "Visibilities.PUBLIC");
        return public1;
    }
    
    @Override
    public boolean isCompanionObject() {
        return false;
    }
    
    @Override
    public boolean isInner() {
        return false;
    }
    
    @Override
    public boolean isData() {
        return false;
    }
    
    @Override
    public boolean isInline() {
        return false;
    }
    
    @Override
    public boolean isExpect() {
        return false;
    }
    
    @Override
    public boolean isActual() {
        return false;
    }
    
    @Override
    public boolean isExternal() {
        return false;
    }
    
    @NotNull
    @Override
    public Annotations getAnnotations() {
        return Annotations.Companion.getEMPTY();
    }
    
    @NotNull
    @Override
    public SourceElement getSource() {
        final SourceElement no_SOURCE = SourceElement.NO_SOURCE;
        Intrinsics.checkExpressionValueIsNotNull(no_SOURCE, "SourceElement.NO_SOURCE");
        return no_SOURCE;
    }
    
    @NotNull
    @Override
    public List<ClassDescriptor> getSealedSubclasses() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
        return this.parameters;
    }
    
    @NotNull
    @Override
    public String toString() {
        final String string = this.getName().asString();
        Intrinsics.checkExpressionValueIsNotNull(string, "name.asString()");
        return string;
    }
    
    @NotNull
    public final Kind getFunctionKind() {
        return this.functionKind;
    }
    
    public final int getArity() {
        return this.arity;
    }
    
    public FunctionClassDescriptor(@NotNull final StorageManager storageManager, @NotNull final PackageFragmentDescriptor containingDeclaration, @NotNull final Kind functionKind, final int arity) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "storageManager"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* containingDeclaration */
        //     7: ldc             "containingDeclaration"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* functionKind */
        //    13: ldc             "functionKind"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_0         /* this */
        //    19: aload_1         /* storageManager */
        //    20: aload_3         /* functionKind */
        //    21: iload           arity
        //    23: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.numberedClassName:(I)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //    26: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor.<init>:(Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;Lkotlin/reflect/jvm/internal/impl/name/Name;)V
        //    29: aload_0         /* this */
        //    30: aload_1         /* storageManager */
        //    31: putfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.storageManager:Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //    34: aload_0         /* this */
        //    35: aload_2         /* containingDeclaration */
        //    36: putfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.containingDeclaration:Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;
        //    39: aload_0         /* this */
        //    40: aload_3         /* functionKind */
        //    41: putfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.functionKind:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind;
        //    44: aload_0         /* this */
        //    45: iload           arity
        //    47: putfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.arity:I
        //    50: aload_0         /* this */
        //    51: new             Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor;
        //    54: dup            
        //    55: aload_0         /* this */
        //    56: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor.<init>:(Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;)V
        //    59: putfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.typeConstructor:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor;
        //    62: aload_0         /* this */
        //    63: new             Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassScope;
        //    66: dup            
        //    67: aload_0         /* this */
        //    68: getfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.storageManager:Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //    71: aload_0         /* this */
        //    72: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassScope.<init>:(Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;)V
        //    75: putfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.memberScope:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassScope;
        //    78: new             Ljava/util/ArrayList;
        //    81: dup            
        //    82: invokespecial   java/util/ArrayList.<init>:()V
        //    85: astore          result
        //    87: new             Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$1;
        //    90: dup            
        //    91: aload_0         /* this */
        //    92: aload           result
        //    94: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$1.<init>:(Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;Ljava/util/ArrayList;)V
        //    97: astore          $fun$typeParameter$1
        //    99: iconst_1       
        //   100: istore          7
        //   102: new             Lkotlin/ranges/IntRange;
        //   105: dup            
        //   106: iload           7
        //   108: aload_0         /* this */
        //   109: getfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.arity:I
        //   112: invokespecial   kotlin/ranges/IntRange.<init>:(II)V
        //   115: checkcast       Ljava/lang/Iterable;
        //   118: astore          $this$map$iv
        //   120: iconst_0       
        //   121: istore          $i$f$map
        //   123: aload           $this$map$iv
        //   125: astore          9
        //   127: new             Ljava/util/ArrayList;
        //   130: dup            
        //   131: aload           $this$map$iv
        //   133: bipush          10
        //   135: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   138: invokespecial   java/util/ArrayList.<init>:(I)V
        //   141: checkcast       Ljava/util/Collection;
        //   144: astore          destination$iv$iv
        //   146: iconst_0       
        //   147: istore          $i$f$mapTo
        //   149: aload           $this$mapTo$iv$iv
        //   151: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   156: astore          12
        //   158: aload           12
        //   160: invokeinterface java/util/Iterator.hasNext:()Z
        //   165: ifeq            235
        //   168: aload           12
        //   170: checkcast       Lkotlin/collections/IntIterator;
        //   173: invokevirtual   kotlin/collections/IntIterator.nextInt:()I
        //   176: istore          item$iv$iv
        //   178: aload           destination$iv$iv
        //   180: iload           item$iv$iv
        //   182: istore          14
        //   184: astore          16
        //   186: iconst_0       
        //   187: istore          $i$a$-map-FunctionClassDescriptor$2
        //   189: aload           $fun$typeParameter$1
        //   191: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.IN_VARIANCE:Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   194: new             Ljava/lang/StringBuilder;
        //   197: dup            
        //   198: invokespecial   java/lang/StringBuilder.<init>:()V
        //   201: bipush          80
        //   203: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   206: iload           i
        //   208: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   211: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   214: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$1.invoke:(Lkotlin/reflect/jvm/internal/impl/types/Variance;Ljava/lang/String;)V
        //   217: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   220: astore          17
        //   222: aload           16
        //   224: aload           17
        //   226: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   231: pop            
        //   232: goto            158
        //   235: aload           destination$iv$iv
        //   237: checkcast       Ljava/util/List;
        //   240: pop            
        //   241: aload           $fun$typeParameter$1
        //   243: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.OUT_VARIANCE:Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   246: ldc_w           "R"
        //   249: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$1.invoke:(Lkotlin/reflect/jvm/internal/impl/types/Variance;Ljava/lang/String;)V
        //   252: aload_0         /* this */
        //   253: aload           result
        //   255: checkcast       Ljava/lang/Iterable;
        //   258: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   261: putfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.parameters:Ljava/util/List;
        //   264: return         
        //    StackMapTable: 00 02 FF 00 9E 00 0D 07 00 02 00 00 00 00 07 00 D6 07 00 0D 00 00 00 07 00 5C 00 07 00 F0 00 00 F9 00 4C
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
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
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
    
    static {
        Companion = new Companion(null);
        functionClassId = new ClassId(KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAME, Name.identifier("Function"));
        kFunctionClassId = new ClassId(ReflectionTypesKt.getKOTLIN_REFLECT_FQ_NAME(), Name.identifier("KFunction"));
    }
    
    public static final /* synthetic */ List access$getParameters$p(final FunctionClassDescriptor $this) {
        return $this.parameters;
    }
    
    public static final /* synthetic */ StorageManager access$getStorageManager$p(final FunctionClassDescriptor $this) {
        return $this.storageManager;
    }
    
    public enum Kind
    {
        Function(built_INS_PACKAGE_FQ_NAME, "Function"), 
        SuspendFunction(coroutines_PACKAGE_FQ_NAME_RELEASE, "SuspendFunction"), 
        KFunction(ReflectionTypesKt.getKOTLIN_REFLECT_FQ_NAME(), "KFunction"), 
        KSuspendFunction(ReflectionTypesKt.getKOTLIN_REFLECT_FQ_NAME(), "KSuspendFunction");
        
        @NotNull
        private final FqName packageFqName;
        @NotNull
        private final String classNamePrefix;
        public static final Companion Companion;
        
        static {
            final Kind[] $values = new Kind[4];
            final int n = 0;
            final String $enum_name_or_ordinal$0 = "Function";
            final int $enum_name_or_ordinal$2 = 0;
            final FqName built_INS_PACKAGE_FQ_NAME = KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAME;
            Intrinsics.checkExpressionValueIsNotNull(built_INS_PACKAGE_FQ_NAME, "BUILT_INS_PACKAGE_FQ_NAME");
            final int n2 = 1;
            final String $enum_name_or_ordinal$3 = "SuspendFunction";
            final int $enum_name_or_ordinal$4 = 1;
            final FqName coroutines_PACKAGE_FQ_NAME_RELEASE = DescriptorUtils.COROUTINES_PACKAGE_FQ_NAME_RELEASE;
            Intrinsics.checkExpressionValueIsNotNull(coroutines_PACKAGE_FQ_NAME_RELEASE, "COROUTINES_PACKAGE_FQ_NAME_RELEASE");
            $VALUES = $values;
            Companion = new Companion(null);
        }
        
        @NotNull
        public final Name numberedClassName(final int arity) {
            final Name identifier = Name.identifier(this.classNamePrefix + arity);
            Intrinsics.checkExpressionValueIsNotNull(identifier, "Name.identifier(\"$classNamePrefix$arity\")");
            return identifier;
        }
        
        @NotNull
        public final FqName getPackageFqName() {
            return this.packageFqName;
        }
        
        @NotNull
        public final String getClassNamePrefix() {
            return this.classNamePrefix;
        }
        
        private Kind(final FqName packageFqName, final String classNamePrefix) {
            this.packageFqName = packageFqName;
            this.classNamePrefix = classNamePrefix;
        }
        
        public static final class Companion
        {
            @Nullable
            public final Kind byClassNamePrefix(@NotNull final FqName packageFqName, @NotNull final String className) {
                Intrinsics.checkParameterIsNotNull(packageFqName, "packageFqName");
                Intrinsics.checkParameterIsNotNull(className, "className");
                final Object[] $this$firstOrNull$iv = Kind.values();
                final int $i$f$firstOrNull = 0;
                for (final Kind it : $this$firstOrNull$iv) {
                    final Object element$iv = it;
                    final int n = 0;
                    if (Intrinsics.areEqual(it.getPackageFqName(), packageFqName) && StringsKt__StringsJVMKt.startsWith$default(className, it.getClassNamePrefix(), false, 2, null)) {
                        final Object o = element$iv;
                        return (Kind)o;
                    }
                }
                final Object o = null;
                return (Kind)o;
            }
            
            private Companion() {
            }
        }
    }
    
    private final class FunctionTypeConstructor extends AbstractClassTypeConstructor
    {
        @NotNull
        @Override
        protected Collection<KotlinType> computeSupertypes() {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: getfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor.this$0:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;
            //     4: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.getFunctionKind:()Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind;
            //     7: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor$WhenMappings.$EnumSwitchMapping$0:[I
            //    10: swap           
            //    11: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.ordinal:()I
            //    14: iaload         
            //    15: tableswitch {
            //                2: 44
            //                3: 53
            //                4: 95
            //                5: 104
            //          default: 146
            //        }
            //    44: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.access$getFunctionClassId$cp:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //    47: invokestatic    kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
            //    50: goto            154
            //    53: iconst_2       
            //    54: anewarray       Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //    57: dup            
            //    58: iconst_0       
            //    59: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.access$getKFunctionClassId$cp:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //    62: aastore        
            //    63: dup            
            //    64: iconst_1       
            //    65: new             Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //    68: dup            
            //    69: getstatic       kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.BUILT_INS_PACKAGE_FQ_NAME:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //    72: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.Function:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind;
            //    75: aload_0         /* this */
            //    76: getfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor.this$0:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;
            //    79: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.getArity:()I
            //    82: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.numberedClassName:(I)Lkotlin/reflect/jvm/internal/impl/name/Name;
            //    85: invokespecial   kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/Name;)V
            //    88: aastore        
            //    89: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
            //    92: goto            154
            //    95: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.access$getFunctionClassId$cp:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //    98: invokestatic    kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
            //   101: goto            154
            //   104: iconst_2       
            //   105: anewarray       Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   108: dup            
            //   109: iconst_0       
            //   110: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.access$getKFunctionClassId$cp:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   113: aastore        
            //   114: dup            
            //   115: iconst_1       
            //   116: new             Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   119: dup            
            //   120: getstatic       kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils.COROUTINES_PACKAGE_FQ_NAME_RELEASE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   123: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.SuspendFunction:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind;
            //   126: aload_0         /* this */
            //   127: getfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor.this$0:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;
            //   130: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.getArity:()I
            //   133: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$Kind.numberedClassName:(I)Lkotlin/reflect/jvm/internal/impl/name/Name;
            //   136: invokespecial   kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/Name;)V
            //   139: aastore        
            //   140: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
            //   143: goto            154
            //   146: new             Lkotlin/NoWhenBranchMatchedException;
            //   149: dup            
            //   150: invokespecial   kotlin/NoWhenBranchMatchedException.<init>:()V
            //   153: athrow         
            //   154: astore_1        /* supertypes */
            //   155: aload_0         /* this */
            //   156: getfield        kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor.this$0:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;
            //   159: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor.access$getContainingDeclaration$p:(Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;
            //   162: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor.getContainingDeclaration:()Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
            //   167: astore_2        /* moduleDescriptor */
            //   168: aload_1         /* supertypes */
            //   169: checkcast       Ljava/lang/Iterable;
            //   172: astore_3        /* $this$map$iv */
            //   173: iconst_0       
            //   174: istore          $i$f$map
            //   176: aload_3         /* $this$map$iv */
            //   177: astore          5
            //   179: new             Ljava/util/ArrayList;
            //   182: dup            
            //   183: aload_3         /* $this$map$iv */
            //   184: bipush          10
            //   186: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   189: invokespecial   java/util/ArrayList.<init>:(I)V
            //   192: checkcast       Ljava/util/Collection;
            //   195: astore          destination$iv$iv
            //   197: iconst_0       
            //   198: istore          $i$f$mapTo
            //   200: aload           $this$mapTo$iv$iv
            //   202: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   207: astore          8
            //   209: aload           8
            //   211: invokeinterface java/util/Iterator.hasNext:()Z
            //   216: ifeq            478
            //   219: aload           8
            //   221: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   226: astore          item$iv$iv
            //   228: aload           destination$iv$iv
            //   230: aload           item$iv$iv
            //   232: checkcast       Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   235: astore          10
            //   237: astore          25
            //   239: iconst_0       
            //   240: istore          $i$a$-map-FunctionClassDescriptor$FunctionTypeConstructor$computeSupertypes$1
            //   242: aload_2         /* moduleDescriptor */
            //   243: aload           id
            //   245: invokestatic    kotlin/reflect/jvm/internal/impl/descriptors/FindClassInModuleKt.findClassAcrossModuleDependencies:(Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
            //   248: dup            
            //   249: ifnull          255
            //   252: goto            302
            //   255: pop            
            //   256: new             Ljava/lang/StringBuilder;
            //   259: dup            
            //   260: invokespecial   java/lang/StringBuilder.<init>:()V
            //   263: ldc             "Built-in class "
            //   265: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   268: aload           id
            //   270: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
            //   273: ldc             " not found"
            //   275: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
            //   278: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
            //   281: astore          12
            //   283: iconst_0       
            //   284: istore          13
            //   286: new             Ljava/lang/IllegalStateException;
            //   289: dup            
            //   290: aload           12
            //   292: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
            //   295: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
            //   298: checkcast       Ljava/lang/Throwable;
            //   301: athrow         
            //   302: astore          descriptor
            //   304: aload_0         /* this */
            //   305: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionClassDescriptor$FunctionTypeConstructor.getParameters:()Ljava/util/List;
            //   308: aload           descriptor
            //   310: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   315: dup            
            //   316: ldc             "descriptor.typeConstructor"
            //   318: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   321: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
            //   326: invokeinterface java/util/List.size:()I
            //   331: invokestatic    kotlin/collections/CollectionsKt.takeLast:(Ljava/util/List;I)Ljava/util/List;
            //   334: checkcast       Ljava/lang/Iterable;
            //   337: astore          $this$map$iv
            //   339: iconst_0       
            //   340: istore          $i$f$map
            //   342: aload           $this$map$iv
            //   344: astore          16
            //   346: new             Ljava/util/ArrayList;
            //   349: dup            
            //   350: aload           $this$map$iv
            //   352: bipush          10
            //   354: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //   357: invokespecial   java/util/ArrayList.<init>:(I)V
            //   360: checkcast       Ljava/util/Collection;
            //   363: astore          destination$iv$iv
            //   365: iconst_0       
            //   366: istore          $i$f$mapTo
            //   368: aload           $this$mapTo$iv$iv
            //   370: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   375: astore          19
            //   377: aload           19
            //   379: invokeinterface java/util/Iterator.hasNext:()Z
            //   384: ifeq            442
            //   387: aload           19
            //   389: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   394: astore          item$iv$iv
            //   396: aload           destination$iv$iv
            //   398: aload           item$iv$iv
            //   400: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //   403: astore          21
            //   405: astore          22
            //   407: iconst_0       
            //   408: istore          $i$a$-map-FunctionClassDescriptor$FunctionTypeConstructor$computeSupertypes$1$arguments$1
            //   410: new             Lkotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl;
            //   413: dup            
            //   414: aload           it
            //   416: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getDefaultType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   421: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
            //   424: invokespecial   kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)V
            //   427: astore          24
            //   429: aload           22
            //   431: aload           24
            //   433: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   438: pop            
            //   439: goto            377
            //   442: aload           destination$iv$iv
            //   444: checkcast       Ljava/util/List;
            //   447: astore          arguments
            //   449: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
            //   452: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.getEMPTY:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
            //   455: aload           descriptor
            //   457: aload           arguments
            //   459: invokestatic    kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.simpleNotNullType:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
            //   462: nop            
            //   463: astore          26
            //   465: aload           25
            //   467: aload           26
            //   469: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   474: pop            
            //   475: goto            209
            //   478: aload           destination$iv$iv
            //   480: checkcast       Ljava/util/List;
            //   483: checkcast       Ljava/lang/Iterable;
            //   486: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
            //   489: checkcast       Ljava/util/Collection;
            //   492: areturn        
            //    Signature:
            //  ()Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/types/KotlinType;>;
            //    StackMapTable: 00 0C 2C 08 29 08 FA 00 29 FF 00 07 00 01 07 00 02 00 01 07 00 55 FF 00 36 00 09 07 00 02 00 07 00 72 00 00 00 07 00 6C 00 07 00 74 00 00 FF 00 2D 00 0B 00 00 00 00 00 00 00 00 00 00 07 00 2B 00 01 07 00 84 FF 00 2E 00 1A 07 00 02 00 07 00 72 00 00 00 07 00 6C 00 07 00 74 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 6C 00 01 07 00 84 FF 00 4A 00 1A 07 00 02 00 07 00 72 00 00 00 07 00 6C 00 07 00 74 00 00 00 00 00 07 00 84 00 00 07 00 6C 00 07 00 74 00 00 00 00 00 07 00 6C 00 00 FF 00 40 00 1A 07 00 02 00 07 00 72 00 00 00 07 00 6C 00 07 00 74 00 00 00 00 00 07 00 84 00 00 07 00 6C 00 00 00 00 00 00 00 07 00 6C 00 00 FF 00 23 00 07 00 00 00 00 00 00 07 00 6C 00 00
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
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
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
        
        @NotNull
        @Override
        public List<TypeParameterDescriptor> getParameters() {
            return FunctionClassDescriptor.access$getParameters$p(FunctionClassDescriptor.this);
        }
        
        @NotNull
        @Override
        public FunctionClassDescriptor getDeclarationDescriptor() {
            return FunctionClassDescriptor.this;
        }
        
        @Override
        public boolean isDenotable() {
            return true;
        }
        
        @NotNull
        @Override
        public String toString() {
            return this.getDeclarationDescriptor().toString();
        }
        
        @NotNull
        @Override
        protected SupertypeLoopChecker getSupertypeLoopChecker() {
            return SupertypeLoopChecker.EMPTY.INSTANCE;
        }
        
        public FunctionTypeConstructor() {
            super(FunctionClassDescriptor.access$getStorageManager$p(FunctionClassDescriptor.this));
        }
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}

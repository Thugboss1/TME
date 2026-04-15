// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.incremental.UtilsKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import java.util.LinkedHashSet;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.load.java.JavaVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import java.util.Collections;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaConstructor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.load.java.components.SignaturePropagator;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaForKotlinOverridePropertyDescriptor;
import kotlin._Assertions;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinSpecialProperties;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.JavaIncompatibilityRulesOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithDifferentJvmName;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.builtins.SuspendFunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAbi;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.load.java.PropertiesConventionUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import java.util.HashSet;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorBase;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;

public final class LazyJavaClassMemberScope extends LazyJavaScope
{
    @NotNull
    private final NotNullLazyValue<List<ClassConstructorDescriptor>> constructors;
    private final NotNullLazyValue<Set<Name>> nestedClassIndex;
    private final NotNullLazyValue<Map<Name, JavaField>> enumEntryIndex;
    private final MemoizedFunctionToNullable<Name, ClassDescriptorBase> nestedClasses;
    @NotNull
    private final ClassDescriptor ownerDescriptor;
    private final JavaClass jClass;
    
    @NotNull
    @Override
    protected ClassDeclaredMemberIndex computeMemberIndex() {
        return new ClassDeclaredMemberIndex(this.jClass, (Function1<? super JavaMember, Boolean>)LazyJavaClassMemberScope$computeMemberIndex.LazyJavaClassMemberScope$computeMemberIndex$1.INSTANCE);
    }
    
    @NotNull
    @Override
    protected HashSet<Name> computeFunctionNames(@NotNull final DescriptorKindFilter kindFilter, @Nullable final Function1<? super Name, Boolean> nameFilter) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "kindFilter"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getOwnerDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    10: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    15: dup            
        //    16: ldc             "ownerDescriptor.typeConstructor"
        //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    21: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getSupertypes:()Ljava/util/Collection;
        //    26: dup            
        //    27: ldc             "ownerDescriptor.typeConstructor.supertypes"
        //    29: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    32: checkcast       Ljava/lang/Iterable;
        //    35: astore_3       
        //    36: iconst_0       
        //    37: istore          4
        //    39: new             Ljava/util/HashSet;
        //    42: dup            
        //    43: invokespecial   java/util/HashSet.<init>:()V
        //    46: checkcast       Ljava/util/Collection;
        //    49: astore          destination$iv
        //    51: iconst_0       
        //    52: istore          $i$f$flatMapTo
        //    54: aload_3         /* $this$flatMapTo$iv */
        //    55: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    60: astore          6
        //    62: aload           6
        //    64: invokeinterface java/util/Iterator.hasNext:()Z
        //    69: ifeq            117
        //    72: aload           6
        //    74: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    79: astore          element$iv
        //    81: aload           element$iv
        //    83: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    86: astore          it
        //    88: iconst_0       
        //    89: istore          $i$a$-flatMapTo-LazyJavaClassMemberScope$computeFunctionNames$1
        //    91: aload           it
        //    93: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getMemberScope:()Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    96: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getFunctionNames:()Ljava/util/Set;
        //   101: checkcast       Ljava/lang/Iterable;
        //   104: astore          list$iv
        //   106: aload           destination$iv
        //   108: aload           list$iv
        //   110: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   113: pop            
        //   114: goto            62
        //   117: aload           destination$iv
        //   119: astore_3        /* $this$flatMapTo$iv */
        //   120: iconst_0       
        //   121: istore          4
        //   123: iconst_0       
        //   124: istore          5
        //   126: aload_3        
        //   127: checkcast       Ljava/util/HashSet;
        //   130: astore          $this$apply
        //   132: iconst_0       
        //   133: istore          $i$a$-apply-LazyJavaClassMemberScope$computeFunctionNames$2
        //   135: aload           $this$apply
        //   137: aload_0         /* this */
        //   138: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getDeclaredMemberIndex:()Lkotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
        //   141: invokeinterface kotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue.invoke:()Ljava/lang/Object;
        //   146: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/DeclaredMemberIndex;
        //   149: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/DeclaredMemberIndex.getMethodNames:()Ljava/util/Set;
        //   154: checkcast       Ljava/util/Collection;
        //   157: invokevirtual   java/util/HashSet.addAll:(Ljava/util/Collection;)Z
        //   160: pop            
        //   161: aload           $this$apply
        //   163: aload_0         /* this */
        //   164: aload_1         /* kindFilter */
        //   165: aload_2         /* nameFilter */
        //   166: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.computeClassNames:(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lkotlin/jvm/functions/Function1;)Ljava/util/Set;
        //   169: checkcast       Ljava/util/Collection;
        //   172: invokevirtual   java/util/HashSet.addAll:(Ljava/util/Collection;)Z
        //   175: pop            
        //   176: nop            
        //   177: aload_3        
        //   178: checkcast       Ljava/util/HashSet;
        //   181: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lkotlin/jvm/functions/Function1<-Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/lang/Boolean;>;)Ljava/util/HashSet<Lkotlin/reflect/jvm/internal/impl/name/Name;>;
        //    StackMapTable: 00 02 FF 00 3E 00 07 07 00 02 07 00 6E 07 00 32 00 07 00 68 00 07 00 70 00 00 F9 00 36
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
    
    @NotNull
    public final NotNullLazyValue<List<ClassConstructorDescriptor>> getConstructors$descriptors_jvm() {
        return this.constructors;
    }
    
    @Override
    protected boolean isVisibleAsFunction(@NotNull final JavaMethodDescriptor $this$isVisibleAsFunction) {
        Intrinsics.checkParameterIsNotNull($this$isVisibleAsFunction, "$this$isVisibleAsFunction");
        return !this.jClass.isAnnotationType() && this.isVisibleAsFunctionInCurrentClass($this$isVisibleAsFunction);
    }
    
    private final boolean isVisibleAsFunctionInCurrentClass(final SimpleFunctionDescriptor function) {
        final Name name = function.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "function.name");
        final Iterable $this$any$iv = PropertiesConventionUtilKt.getPropertyNamesCandidatesByAccessorName(name);
        final int $i$f$any = 0;
        boolean b;
        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            b = false;
        }
        else {
            for (final Object element$iv : $this$any$iv) {
                final Name propertyName = (Name)element$iv;
                final int n = 0;
                final Iterable $this$any$iv2 = this.getPropertiesFromSupertypes(propertyName);
                final int $i$f$any2 = 0;
                boolean b2 = false;
                Label_0217: {
                    if ($this$any$iv2 instanceof Collection && ((Collection)$this$any$iv2).isEmpty()) {
                        b2 = false;
                    }
                    else {
                        for (final Object element$iv2 : $this$any$iv2) {
                            final PropertyDescriptor property = (PropertyDescriptor)element$iv2;
                            final int n2 = 0;
                            if (this.doesClassOverridesProperty(property, new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>(this, function) {
                                @NotNull
                                @Override
                                public final Collection<SimpleFunctionDescriptor> invoke(@NotNull final Name accessorName) {
                                    Intrinsics.checkParameterIsNotNull(accessorName, "accessorName");
                                    return Intrinsics.areEqual(this.$function$inlined.getName(), accessorName) ? CollectionsKt__CollectionsJVMKt.listOf(this.$function$inlined) : ((Collection)CollectionsKt___CollectionsKt.plus((Collection<?>)this.this$0.searchMethodsByNameWithoutBuiltinMagic(accessorName), (Iterable<?>)this.this$0.searchMethodsInSupertypesWithoutBuiltinMagic(accessorName)));
                                }
                            }) && (property.isVar() || !JvmAbi.isSetterName(function.getName().asString()))) {
                                b2 = true;
                                break Label_0217;
                            }
                        }
                        b2 = false;
                    }
                }
                if (b2) {
                    b = true;
                    return !b && !this.doesOverrideRenamedBuiltins(function) && !this.shouldBeVisibleAsOverrideOfBuiltInWithErasedValueParameters(function) && !this.doesOverrideSuspendFunction(function);
                }
            }
            b = false;
        }
        return !b && !this.doesOverrideRenamedBuiltins(function) && !this.shouldBeVisibleAsOverrideOfBuiltInWithErasedValueParameters(function) && !this.doesOverrideSuspendFunction(function);
    }
    
    private final boolean shouldBeVisibleAsOverrideOfBuiltInWithErasedValueParameters(@NotNull final SimpleFunctionDescriptor $this$shouldBeVisibleAsOverrideOfBuiltInWithErasedValueParameters) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: aload_1         /* $this$shouldBeVisibleAsOverrideOfBuiltInWithErasedValueParameters */
        //     4: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //     9: dup            
        //    10: ldc_w           "name"
        //    13: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    16: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature.getSameAsBuiltinMethodWithErasedValueParameters:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Z
        //    19: ifne            24
        //    22: iconst_0       
        //    23: ireturn        
        //    24: aload_0         /* this */
        //    25: aload_1         /* $this$shouldBeVisibleAsOverrideOfBuiltInWithErasedValueParameters */
        //    26: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //    31: dup            
        //    32: ldc_w           "name"
        //    35: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    38: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getFunctionsFromSupertypes:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Set;
        //    41: checkcast       Ljava/lang/Iterable;
        //    44: astore_3        /* $this$mapNotNull$iv */
        //    45: iconst_0       
        //    46: istore          $i$f$mapNotNull
        //    48: aload_3         /* $this$mapNotNull$iv */
        //    49: astore          5
        //    51: new             Ljava/util/ArrayList;
        //    54: dup            
        //    55: invokespecial   java/util/ArrayList.<init>:()V
        //    58: checkcast       Ljava/util/Collection;
        //    61: astore          destination$iv$iv
        //    63: iconst_0       
        //    64: istore          $i$f$mapNotNullTo
        //    66: aload           $this$mapNotNullTo$iv$iv
        //    68: astore          $this$forEach$iv$iv$iv
        //    70: iconst_0       
        //    71: istore          $i$f$forEach
        //    73: aload           $this$forEach$iv$iv$iv
        //    75: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    80: astore          10
        //    82: aload           10
        //    84: invokeinterface java/util/Iterator.hasNext:()Z
        //    89: ifeq            163
        //    92: aload           10
        //    94: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    99: astore          element$iv$iv$iv
        //   101: aload           element$iv$iv$iv
        //   103: astore          element$iv$iv
        //   105: iconst_0       
        //   106: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   108: aload           element$iv$iv
        //   110: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   113: astore          it
        //   115: iconst_0       
        //   116: istore          $i$a$-mapNotNull-LazyJavaClassMemberScope$shouldBeVisibleAsOverrideOfBuiltInWithErasedValueParameters$candidatesToOverride$1
        //   118: aload           it
        //   120: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   123: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava:(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   126: dup            
        //   127: ifnull          158
        //   130: astore          16
        //   132: iconst_0       
        //   133: istore          17
        //   135: iconst_0       
        //   136: istore          18
        //   138: aload           16
        //   140: astore          it$iv$iv
        //   142: iconst_0       
        //   143: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   145: aload           destination$iv$iv
        //   147: aload           it$iv$iv
        //   149: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   154: pop            
        //   155: goto            159
        //   158: pop            
        //   159: nop            
        //   160: goto            82
        //   163: nop            
        //   164: aload           destination$iv$iv
        //   166: checkcast       Ljava/util/List;
        //   169: astore_2        /* candidatesToOverride */
        //   170: aload_2         /* candidatesToOverride */
        //   171: checkcast       Ljava/lang/Iterable;
        //   174: astore_3        /* $this$any$iv */
        //   175: iconst_0       
        //   176: istore          $i$f$any
        //   178: aload_3         /* $this$any$iv */
        //   179: instanceof      Ljava/util/Collection;
        //   182: ifeq            201
        //   185: aload_3         /* $this$any$iv */
        //   186: checkcast       Ljava/util/Collection;
        //   189: invokeinterface java/util/Collection.isEmpty:()Z
        //   194: ifeq            201
        //   197: iconst_0       
        //   198: goto            253
        //   201: aload_3         /* $this$any$iv */
        //   202: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   207: astore          5
        //   209: aload           5
        //   211: invokeinterface java/util/Iterator.hasNext:()Z
        //   216: ifeq            252
        //   219: aload           5
        //   221: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   226: astore          element$iv
        //   228: aload           element$iv
        //   230: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   233: astore          candidate
        //   235: iconst_0       
        //   236: istore          $i$a$-any-LazyJavaClassMemberScope$shouldBeVisibleAsOverrideOfBuiltInWithErasedValueParameters$1
        //   238: aload_0         /* this */
        //   239: aload_1         /* $this$shouldBeVisibleAsOverrideOfBuiltInWithErasedValueParameters */
        //   240: aload           candidate
        //   242: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.hasSameJvmDescriptorButDoesNotOverride:(Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Z
        //   245: ifeq            209
        //   248: iconst_1       
        //   249: goto            253
        //   252: iconst_0       
        //   253: ireturn        
        //    StackMapTable: 00 09 18 FF 00 39 00 0B 07 00 02 07 00 C1 00 00 00 00 07 00 68 00 00 00 07 00 70 00 00 F7 00 4B 07 01 19 00 FF 00 03 00 07 07 00 02 07 00 C1 00 00 00 00 07 00 68 00 00 FF 00 25 00 04 07 00 02 07 00 C1 00 07 00 61 00 00 FF 00 07 00 06 07 00 02 07 00 C1 00 00 00 07 00 70 00 00 FF 00 2A 00 00 00 00 40 01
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
    
    private final Collection<SimpleFunctionDescriptor> searchMethodsByNameWithoutBuiltinMagic(final Name name) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getDeclaredMemberIndex:()Lkotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
        //     4: invokeinterface kotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue.invoke:()Ljava/lang/Object;
        //     9: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/DeclaredMemberIndex;
        //    12: aload_1         /* name */
        //    13: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/DeclaredMemberIndex.findMethodsByName:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection;
        //    18: checkcast       Ljava/lang/Iterable;
        //    21: astore_2        /* $this$map$iv */
        //    22: iconst_0       
        //    23: istore_3        /* $i$f$map */
        //    24: aload_2         /* $this$map$iv */
        //    25: astore          4
        //    27: new             Ljava/util/ArrayList;
        //    30: dup            
        //    31: aload_2         /* $this$map$iv */
        //    32: bipush          10
        //    34: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    37: invokespecial   java/util/ArrayList.<init>:(I)V
        //    40: checkcast       Ljava/util/Collection;
        //    43: astore          destination$iv$iv
        //    45: iconst_0       
        //    46: istore          $i$f$mapTo
        //    48: aload           $this$mapTo$iv$iv
        //    50: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    55: astore          7
        //    57: aload           7
        //    59: invokeinterface java/util/Iterator.hasNext:()Z
        //    64: ifeq            111
        //    67: aload           7
        //    69: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    74: astore          item$iv$iv
        //    76: aload           destination$iv$iv
        //    78: aload           item$iv$iv
        //    80: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod;
        //    83: astore          9
        //    85: astore          11
        //    87: iconst_0       
        //    88: istore          $i$a$-map-LazyJavaClassMemberScope$searchMethodsByNameWithoutBuiltinMagic$1
        //    90: aload_0         /* this */
        //    91: aload           it
        //    93: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.resolveMethodToFunctionDescriptor:(Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod;)Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor;
        //    96: astore          12
        //    98: aload           11
        //   100: aload           12
        //   102: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   107: pop            
        //   108: goto            57
        //   111: aload           destination$iv$iv
        //   113: checkcast       Ljava/util/List;
        //   116: checkcast       Ljava/util/Collection;
        //   119: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;
        //    StackMapTable: 00 02 FF 00 39 00 08 07 00 02 00 00 00 00 07 00 68 00 07 00 70 00 00 FF 00 35 00 06 00 00 00 00 00 07 00 68 00 00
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
    
    private final Collection<SimpleFunctionDescriptor> searchMethodsInSupertypesWithoutBuiltinMagic(final Name name) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_1         /* name */
        //     2: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getFunctionsFromSupertypes:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Set;
        //     5: checkcast       Ljava/lang/Iterable;
        //     8: astore_2        /* $this$filterNot$iv */
        //     9: iconst_0       
        //    10: istore_3        /* $i$f$filterNot */
        //    11: aload_2         /* $this$filterNot$iv */
        //    12: astore          4
        //    14: new             Ljava/util/ArrayList;
        //    17: dup            
        //    18: invokespecial   java/util/ArrayList.<init>:()V
        //    21: checkcast       Ljava/util/Collection;
        //    24: astore          destination$iv$iv
        //    26: iconst_0       
        //    27: istore          $i$f$filterNotTo
        //    29: aload           $this$filterNotTo$iv$iv
        //    31: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    36: astore          7
        //    38: aload           7
        //    40: invokeinterface java/util/Iterator.hasNext:()Z
        //    45: ifeq            110
        //    48: aload           7
        //    50: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    55: astore          element$iv$iv
        //    57: aload           element$iv$iv
        //    59: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //    62: astore          it
        //    64: iconst_0       
        //    65: istore          $i$a$-filterNot-LazyJavaClassMemberScope$searchMethodsInSupertypesWithoutBuiltinMagic$1
        //    67: aload           it
        //    69: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //    72: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.doesOverrideBuiltinWithDifferentJvmName:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Z
        //    75: ifne            89
        //    78: aload           it
        //    80: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //    83: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava:(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //    86: ifnull          93
        //    89: iconst_1       
        //    90: goto            94
        //    93: iconst_0       
        //    94: ifne            38
        //    97: aload           destination$iv$iv
        //    99: aload           element$iv$iv
        //   101: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   106: pop            
        //   107: goto            38
        //   110: aload           destination$iv$iv
        //   112: checkcast       Ljava/util/List;
        //   115: checkcast       Ljava/util/Collection;
        //   118: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;
        //    StackMapTable: 00 05 FF 00 26 00 08 00 00 00 00 00 07 00 68 00 07 00 70 00 00 FC 00 32 07 01 5E 03 40 01 F8 00 0F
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
    
    private final boolean doesOverrideRenamedBuiltins(@NotNull final SimpleFunctionDescriptor $this$doesOverrideRenamedBuiltins) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: aload_1         /* $this$doesOverrideRenamedBuiltins */
        //     4: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //     9: dup            
        //    10: ldc_w           "name"
        //    13: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    16: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithDifferentJvmName.getBuiltinFunctionNamesByJvmName:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/List;
        //    19: checkcast       Ljava/lang/Iterable;
        //    22: astore_2        /* $this$any$iv */
        //    23: iconst_0       
        //    24: istore_3        /* $i$f$any */
        //    25: aload_2         /* $this$any$iv */
        //    26: instanceof      Ljava/util/Collection;
        //    29: ifeq            48
        //    32: aload_2         /* $this$any$iv */
        //    33: checkcast       Ljava/util/Collection;
        //    36: invokeinterface java/util/Collection.isEmpty:()Z
        //    41: ifeq            48
        //    44: iconst_0       
        //    45: goto            311
        //    48: aload_2         /* $this$any$iv */
        //    49: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    54: astore          4
        //    56: aload           4
        //    58: invokeinterface java/util/Iterator.hasNext:()Z
        //    63: ifeq            310
        //    66: aload           4
        //    68: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    73: astore          element$iv
        //    75: aload           element$iv
        //    77: checkcast       Lkotlin/reflect/jvm/internal/impl/name/Name;
        //    80: astore          builtinName
        //    82: iconst_0       
        //    83: istore          $i$a$-any-LazyJavaClassMemberScope$doesOverrideRenamedBuiltins$1
        //    85: aload_0         /* this */
        //    86: aload           builtinName
        //    88: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getFunctionsFromSupertypes:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Set;
        //    91: checkcast       Ljava/lang/Iterable;
        //    94: astore          $this$filter$iv
        //    96: iconst_0       
        //    97: istore          $i$f$filter
        //    99: aload           $this$filter$iv
        //   101: astore          10
        //   103: new             Ljava/util/ArrayList;
        //   106: dup            
        //   107: invokespecial   java/util/ArrayList.<init>:()V
        //   110: checkcast       Ljava/util/Collection;
        //   113: astore          destination$iv$iv
        //   115: iconst_0       
        //   116: istore          $i$f$filterTo
        //   118: aload           $this$filterTo$iv$iv
        //   120: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   125: astore          13
        //   127: aload           13
        //   129: invokeinterface java/util/Iterator.hasNext:()Z
        //   134: ifeq            180
        //   137: aload           13
        //   139: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   144: astore          element$iv$iv
        //   146: aload           element$iv$iv
        //   148: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   151: astore          it
        //   153: iconst_0       
        //   154: istore          $i$a$-filter-LazyJavaClassMemberScope$doesOverrideRenamedBuiltins$1$builtinSpecialFromSuperTypes$1
        //   156: aload           it
        //   158: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   161: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.doesOverrideBuiltinWithDifferentJvmName:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Z
        //   164: ifeq            127
        //   167: aload           destination$iv$iv
        //   169: aload           element$iv$iv
        //   171: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   176: pop            
        //   177: goto            127
        //   180: aload           destination$iv$iv
        //   182: checkcast       Ljava/util/List;
        //   185: astore          builtinSpecialFromSuperTypes
        //   187: aload           builtinSpecialFromSuperTypes
        //   189: invokeinterface java/util/List.isEmpty:()Z
        //   194: ifeq            201
        //   197: iconst_0       
        //   198: goto            303
        //   201: aload_0         /* this */
        //   202: aload_1         /* $this$doesOverrideRenamedBuiltins */
        //   203: aload           builtinName
        //   205: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.createRenamedCopy:(Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   208: astore          methodDescriptor
        //   210: aload           builtinSpecialFromSuperTypes
        //   212: checkcast       Ljava/lang/Iterable;
        //   215: astore          $this$any$iv
        //   217: iconst_0       
        //   218: istore          $i$f$any
        //   220: aload           $this$any$iv
        //   222: instanceof      Ljava/util/Collection;
        //   225: ifeq            245
        //   228: aload           $this$any$iv
        //   230: checkcast       Ljava/util/Collection;
        //   233: invokeinterface java/util/Collection.isEmpty:()Z
        //   238: ifeq            245
        //   241: iconst_0       
        //   242: goto            302
        //   245: aload           $this$any$iv
        //   247: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   252: astore          11
        //   254: aload           11
        //   256: invokeinterface java/util/Iterator.hasNext:()Z
        //   261: ifeq            301
        //   264: aload           11
        //   266: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   271: astore          element$iv
        //   273: aload           element$iv
        //   275: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   278: astore          it
        //   280: iconst_0       
        //   281: istore          $i$a$-any-LazyJavaClassMemberScope$doesOverrideRenamedBuiltins$1$1
        //   283: aload_0         /* this */
        //   284: aload           it
        //   286: aload           methodDescriptor
        //   288: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   291: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.doesOverrideRenamedDescriptor:(Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Z
        //   294: ifeq            254
        //   297: iconst_1       
        //   298: goto            302
        //   301: iconst_0       
        //   302: nop            
        //   303: ifeq            56
        //   306: iconst_1       
        //   307: goto            311
        //   310: iconst_0       
        //   311: ireturn        
        //    StackMapTable: 00 0C FC 00 30 07 00 61 FF 00 07 00 05 07 00 02 07 00 C1 00 00 07 00 70 00 00 FF 00 46 00 0E 07 00 02 07 00 C1 00 00 07 00 70 00 07 00 D7 00 00 00 00 07 00 68 00 07 00 70 00 00 F9 00 34 FF 00 14 00 12 07 00 02 07 00 C1 00 00 07 00 70 00 07 00 D7 00 00 00 00 00 00 00 00 00 00 07 01 23 00 00 FF 00 2B 00 0A 07 00 02 07 00 C1 00 00 07 00 70 00 00 00 07 00 C1 07 00 61 00 00 FF 00 08 00 0C 07 00 02 07 00 C1 00 00 07 00 70 00 00 00 07 00 C1 00 00 07 00 70 00 00 FF 00 2E 00 05 07 00 02 07 00 C1 00 00 07 00 70 00 00 40 01 40 01 FF 00 06 00 00 00 00 40 01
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
    
    private final boolean doesOverrideSuspendFunction(@NotNull final SimpleFunctionDescriptor $this$doesOverrideSuspendFunction) {
        final SimpleFunctionDescriptor suspendView2 = this.createSuspendView($this$doesOverrideSuspendFunction);
        if (suspendView2 != null) {
            final SimpleFunctionDescriptor suspendView = suspendView2;
            final Name name = $this$doesOverrideSuspendFunction.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "name");
            final Iterable $this$any$iv = this.getFunctionsFromSupertypes(name);
            final int $i$f$any = 0;
            boolean b;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                b = false;
            }
            else {
                for (final Object element$iv : $this$any$iv) {
                    final SimpleFunctionDescriptor overriddenCandidate = (SimpleFunctionDescriptor)element$iv;
                    final int n = 0;
                    if (overriddenCandidate.isSuspend() && this.doesOverride(suspendView, overriddenCandidate)) {
                        b = true;
                        return b;
                    }
                }
                b = false;
            }
            return b;
        }
        return false;
    }
    
    private final SimpleFunctionDescriptor createSuspendView(@NotNull final SimpleFunctionDescriptor $this$createSuspendView) {
        final List<ValueParameterDescriptor> valueParameters = $this$createSuspendView.getValueParameters();
        Intrinsics.checkExpressionValueIsNotNull(valueParameters, "valueParameters");
        final ValueParameterDescriptor valueParameterDescriptor = CollectionsKt___CollectionsKt.lastOrNull((List<? extends ValueParameterDescriptor>)valueParameters);
        if (valueParameterDescriptor != null) {
            final ValueParameterDescriptor it = valueParameterDescriptor;
            final int n = 0;
            final ClassifierDescriptor declarationDescriptor = it.getType().getConstructor().getDeclarationDescriptor();
            FqName safe = null;
            Label_0106: {
                if (declarationDescriptor != null) {
                    final FqNameUnsafe fqNameUnsafe = DescriptorUtilsKt.getFqNameUnsafe(declarationDescriptor);
                    if (fqNameUnsafe != null) {
                        final FqNameUnsafe p1 = fqNameUnsafe;
                        final int n2 = 0;
                        final FqNameUnsafe fqNameUnsafe2 = p1.isSafe() ? p1 : null;
                        if (fqNameUnsafe2 != null) {
                            safe = fqNameUnsafe2.toSafe();
                            break Label_0106;
                        }
                    }
                }
                safe = null;
            }
            final ValueParameterDescriptor valueParameterDescriptor2 = SuspendFunctionTypesKt.isContinuation(safe, this.getC().getComponents().getSettings().isReleaseCoroutines()) ? it : null;
            if (valueParameterDescriptor2 != null) {
                final ValueParameterDescriptor continuationParameter = valueParameterDescriptor2;
                final FunctionDescriptor.CopyBuilder<? extends SimpleFunctionDescriptor> copyBuilder = $this$createSuspendView.newCopyBuilder();
                final List<ValueParameterDescriptor> valueParameters2 = $this$createSuspendView.getValueParameters();
                Intrinsics.checkExpressionValueIsNotNull(valueParameters2, "valueParameters");
                final SimpleFunctionDescriptor functionDescriptor = (SimpleFunctionDescriptor)copyBuilder.setValueParameters((List<ValueParameterDescriptor>)CollectionsKt___CollectionsKt.dropLast((List<?>)valueParameters2, 1)).setReturnType(continuationParameter.getType().getArguments().get(0).getType()).build();
                final SimpleFunctionDescriptorImpl simpleFunctionDescriptorImpl = (SimpleFunctionDescriptorImpl)functionDescriptor;
                if (simpleFunctionDescriptorImpl != null) {
                    simpleFunctionDescriptorImpl.setSuspend(true);
                }
                return functionDescriptor;
            }
        }
        return null;
    }
    
    private final SimpleFunctionDescriptor createRenamedCopy(@NotNull final SimpleFunctionDescriptor $this$createRenamedCopy, final Name builtinName) {
        final FunctionDescriptor.CopyBuilder $this$apply;
        final FunctionDescriptor.CopyBuilder copyBuilder = $this$apply = (FunctionDescriptor.CopyBuilder)$this$createRenamedCopy.newCopyBuilder();
        final int n = 0;
        $this$apply.setName(builtinName);
        $this$apply.setSignatureChange();
        $this$apply.setPreserveSourceElement();
        final SimpleFunctionDescriptor build = (SimpleFunctionDescriptor)copyBuilder.build();
        if (build == null) {
            Intrinsics.throwNpe();
        }
        return build;
    }
    
    private final boolean doesOverrideRenamedDescriptor(final SimpleFunctionDescriptor superDescriptor, final FunctionDescriptor subDescriptor) {
        FunctionDescriptor original;
        FunctionDescriptor functionDescriptor;
        if (BuiltinMethodsWithDifferentJvmName.INSTANCE.isRemoveAtByIndex(superDescriptor)) {
            functionDescriptor = (original = subDescriptor.getOriginal());
        }
        else {
            functionDescriptor = subDescriptor;
            original = subDescriptor;
        }
        Intrinsics.checkExpressionValueIsNotNull(original, "if (superDescriptor.isRe\u2026iginal else subDescriptor");
        final FunctionDescriptor subDescriptorToCheck = functionDescriptor;
        return this.doesOverride(subDescriptorToCheck, superDescriptor);
    }
    
    private final boolean doesOverride(@NotNull final CallableDescriptor $this$doesOverride, final CallableDescriptor superDescriptor) {
        final OverridingUtil.OverrideCompatibilityInfo overridableByWithoutExternalConditions = OverridingUtil.DEFAULT.isOverridableByWithoutExternalConditions(superDescriptor, $this$doesOverride, true);
        Intrinsics.checkExpressionValueIsNotNull(overridableByWithoutExternalConditions, "OverridingUtil.DEFAULT.i\u2026erDescriptor, this, true)");
        final OverridingUtil.OverrideCompatibilityInfo.Result result = overridableByWithoutExternalConditions.getResult();
        Intrinsics.checkExpressionValueIsNotNull(result, "OverridingUtil.DEFAULT.i\u2026iptor, this, true).result");
        final OverridingUtil.OverrideCompatibilityInfo.Result commonOverridabilityResult = result;
        return commonOverridabilityResult == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE && !JavaIncompatibilityRulesOverridabilityCondition.Companion.doesJavaOverrideHaveIncompatibleValueParameterKinds(superDescriptor, $this$doesOverride);
    }
    
    private final SimpleFunctionDescriptor findGetterOverride(@NotNull final PropertyDescriptor $this$findGetterOverride, final Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions) {
        final PropertyGetterDescriptor getter = $this$findGetterOverride.getGetter();
        final PropertyGetterDescriptor propertyGetterDescriptor;
        final PropertyGetterDescriptor overriddenBuiltinProperty = propertyGetterDescriptor = ((getter != null) ? SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName(getter) : null);
        final String specialGetterName = (propertyGetterDescriptor != null) ? BuiltinSpecialProperties.INSTANCE.getBuiltinSpecialPropertyGetterName(propertyGetterDescriptor) : null;
        if (specialGetterName != null && !SpecialBuiltinMembers.hasRealKotlinSuperClassWithOverrideOf(this.getOwnerDescriptor(), overriddenBuiltinProperty)) {
            return this.findGetterByName($this$findGetterOverride, specialGetterName, functions);
        }
        final String getterName = JvmAbi.getterName($this$findGetterOverride.getName().asString());
        Intrinsics.checkExpressionValueIsNotNull(getterName, "JvmAbi.getterName(name.asString())");
        return this.findGetterByName($this$findGetterOverride, getterName, functions);
    }
    
    private final SimpleFunctionDescriptor findGetterByName(@NotNull final PropertyDescriptor $this$findGetterByName, final String getterName, final Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions) {
        final Name identifier = Name.identifier(getterName);
        Intrinsics.checkExpressionValueIsNotNull(identifier, "Name.identifier(getterName)");
        final Iterable $this$firstNotNullResult$iv = (Iterable)functions.invoke(identifier);
        final int $i$f$firstNotNullResult = 0;
        for (final Object element$iv : $this$firstNotNullResult$iv) {
            final SimpleFunctionDescriptor descriptor = (SimpleFunctionDescriptor)element$iv;
            final int n = 0;
            Object o;
            if (descriptor.getValueParameters().size() != 0) {
                o = null;
            }
            else {
                final SimpleFunctionDescriptor it = descriptor;
                final int n2 = 0;
                final KotlinTypeChecker default1 = KotlinTypeChecker.DEFAULT;
                final KotlinType returnType = descriptor.getReturnType();
                o = ((returnType != null && default1.isSubtypeOf(returnType, $this$findGetterByName.getType())) ? it : null);
            }
            final Object result$iv = o;
            if (result$iv != null) {
                final Object o2 = result$iv;
                return (SimpleFunctionDescriptor)o2;
            }
        }
        final Object o2 = null;
        return (SimpleFunctionDescriptor)o2;
    }
    
    private final SimpleFunctionDescriptor findSetterOverride(@NotNull final PropertyDescriptor $this$findSetterOverride, final Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions) {
        final Name identifier = Name.identifier(JvmAbi.setterName($this$findSetterOverride.getName().asString()));
        Intrinsics.checkExpressionValueIsNotNull(identifier, "Name.identifier(JvmAbi.s\u2026terName(name.asString()))");
        final Iterable $this$firstNotNullResult$iv = (Iterable)functions.invoke(identifier);
        final int $i$f$firstNotNullResult = 0;
        for (final Object element$iv : $this$firstNotNullResult$iv) {
            final SimpleFunctionDescriptor descriptor = (SimpleFunctionDescriptor)element$iv;
            final int n = 0;
            Object o;
            if (descriptor.getValueParameters().size() != 1) {
                o = null;
            }
            else {
                final KotlinType returnType = descriptor.getReturnType();
                if (returnType != null) {
                    if (!KotlinBuiltIns.isUnit(returnType)) {
                        o = null;
                    }
                    else {
                        final SimpleFunctionDescriptor it = descriptor;
                        final int n2 = 0;
                        final KotlinTypeChecker default1 = KotlinTypeChecker.DEFAULT;
                        final List<ValueParameterDescriptor> valueParameters = descriptor.getValueParameters();
                        Intrinsics.checkExpressionValueIsNotNull(valueParameters, "descriptor.valueParameters");
                        final Object single = CollectionsKt___CollectionsKt.single((List<?>)valueParameters);
                        Intrinsics.checkExpressionValueIsNotNull(single, "descriptor.valueParameters.single()");
                        o = (default1.equalTypes(((ValueParameterDescriptor)single).getType(), $this$findSetterOverride.getType()) ? it : null);
                    }
                }
                else {
                    o = null;
                }
            }
            final Object result$iv = o;
            if (result$iv != null) {
                final Object o2 = result$iv;
                return (SimpleFunctionDescriptor)o2;
            }
        }
        final Object o2 = null;
        return (SimpleFunctionDescriptor)o2;
    }
    
    private final boolean doesClassOverridesProperty(final PropertyDescriptor property, final Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions) {
        if (JavaDescriptorUtilKt.isJavaField(property)) {
            return false;
        }
        final SimpleFunctionDescriptor getter = this.findGetterOverride(property, functions);
        final SimpleFunctionDescriptor setter = this.findSetterOverride(property, functions);
        return getter != null && (!property.isVar() || (setter != null && setter.getModality() == getter.getModality()));
    }
    
    @Override
    protected void computeNonDeclaredFunctions(@NotNull final Collection<SimpleFunctionDescriptor> result, @NotNull final Name name) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "result"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* name */
        //     8: ldc_w           "name"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_0         /* this */
        //    15: aload_2         /* name */
        //    16: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getFunctionsFromSupertypes:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Set;
        //    19: astore_3        /* functionsFromSupertypes */
        //    20: getstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithDifferentJvmName.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithDifferentJvmName;
        //    23: aload_2         /* name */
        //    24: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithDifferentJvmName.getSameAsRenamedInJvmBuiltin:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Z
        //    27: ifne            250
        //    30: getstatic       kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature.INSTANCE:Lkotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature;
        //    33: aload_2         /* name */
        //    34: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature.getSameAsBuiltinMethodWithErasedValueParameters:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Z
        //    37: ifne            250
        //    40: aload_3         /* functionsFromSupertypes */
        //    41: checkcast       Ljava/lang/Iterable;
        //    44: astore          $this$none$iv
        //    46: iconst_0       
        //    47: istore          $i$f$none
        //    49: aload           $this$none$iv
        //    51: instanceof      Ljava/util/Collection;
        //    54: ifeq            74
        //    57: aload           $this$none$iv
        //    59: checkcast       Ljava/util/Collection;
        //    62: invokeinterface java/util/Collection.isEmpty:()Z
        //    67: ifeq            74
        //    70: iconst_1       
        //    71: goto            127
        //    74: aload           $this$none$iv
        //    76: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    81: astore          6
        //    83: aload           6
        //    85: invokeinterface java/util/Iterator.hasNext:()Z
        //    90: ifeq            126
        //    93: aload           6
        //    95: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   100: astore          element$iv
        //   102: aload           element$iv
        //   104: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   107: astore          p1
        //   109: iconst_0       
        //   110: istore          $i$a$-unknown-LazyJavaClassMemberScope$computeNonDeclaredFunctions$1
        //   112: aload           p1
        //   114: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.isSuspend:()Z
        //   119: ifeq            83
        //   122: iconst_0       
        //   123: goto            127
        //   126: iconst_1       
        //   127: ifeq            250
        //   130: aload_0         /* this */
        //   131: aload_1         /* result */
        //   132: aload_2         /* name */
        //   133: aload_3         /* functionsFromSupertypes */
        //   134: checkcast       Ljava/lang/Iterable;
        //   137: astore          4
        //   139: astore          18
        //   141: astore          17
        //   143: astore          16
        //   145: iconst_0       
        //   146: istore          $i$f$filter
        //   148: aload           $this$filter$iv
        //   150: astore          6
        //   152: new             Ljava/util/ArrayList;
        //   155: dup            
        //   156: invokespecial   java/util/ArrayList.<init>:()V
        //   159: checkcast       Ljava/util/Collection;
        //   162: astore          destination$iv$iv
        //   164: iconst_0       
        //   165: istore          $i$f$filterTo
        //   167: aload           $this$filterTo$iv$iv
        //   169: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   174: astore          9
        //   176: aload           9
        //   178: invokeinterface java/util/Iterator.hasNext:()Z
        //   183: ifeq            227
        //   186: aload           9
        //   188: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   193: astore          element$iv$iv
        //   195: aload           element$iv$iv
        //   197: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   200: astore          it
        //   202: iconst_0       
        //   203: istore          $i$a$-filter-LazyJavaClassMemberScope$computeNonDeclaredFunctions$2
        //   205: aload_0         /* this */
        //   206: aload           it
        //   208: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.isVisibleAsFunctionInCurrentClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;)Z
        //   211: ifeq            176
        //   214: aload           destination$iv$iv
        //   216: aload           element$iv$iv
        //   218: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   223: pop            
        //   224: goto            176
        //   227: aload           destination$iv$iv
        //   229: checkcast       Ljava/util/List;
        //   232: astore          19
        //   234: aload           16
        //   236: aload           17
        //   238: aload           18
        //   240: aload           19
        //   242: checkcast       Ljava/util/Collection;
        //   245: iconst_0       
        //   246: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.addFunctionFromSupertypes:(Ljava/util/Collection;Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/Collection;Z)V
        //   249: return         
        //   250: getstatic       kotlin/reflect/jvm/internal/impl/utils/SmartSet.Companion:Lkotlin/reflect/jvm/internal/impl/utils/SmartSet$Companion;
        //   253: invokevirtual   kotlin/reflect/jvm/internal/impl/utils/SmartSet$Companion.create:()Lkotlin/reflect/jvm/internal/impl/utils/SmartSet;
        //   256: astore          specialBuiltinsFromSuperTypes
        //   258: aload_2         /* name */
        //   259: aload_3         /* functionsFromSupertypes */
        //   260: checkcast       Ljava/util/Collection;
        //   263: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   266: checkcast       Ljava/util/Collection;
        //   269: aload_0         /* this */
        //   270: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getOwnerDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   273: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter.DO_NOTHING:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter;
        //   276: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils.resolveOverridesForNonStaticMembers:(Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/Collection;Ljava/util/Collection;Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter;)Ljava/util/Collection;
        //   279: dup            
        //   280: ldc_w           "resolveOverridesForNonSt\u2026rter.DO_NOTHING\n        )"
        //   283: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   286: astore          mergedFunctionFromSuperTypes
        //   288: aload_0         /* this */
        //   289: aload_2         /* name */
        //   290: aload_1         /* result */
        //   291: aload           mergedFunctionFromSuperTypes
        //   293: aload_1         /* result */
        //   294: new             Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope$computeNonDeclaredFunctions$3;
        //   297: dup            
        //   298: aload_0         /* this */
        //   299: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope;
        //   302: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope$computeNonDeclaredFunctions$3.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope;)V
        //   305: checkcast       Lkotlin/jvm/functions/Function1;
        //   308: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.addOverriddenSpecialMethods:(Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)V
        //   311: aload_0         /* this */
        //   312: aload_2         /* name */
        //   313: aload_1         /* result */
        //   314: aload           mergedFunctionFromSuperTypes
        //   316: aload           specialBuiltinsFromSuperTypes
        //   318: checkcast       Ljava/util/Collection;
        //   321: new             Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope$computeNonDeclaredFunctions$4;
        //   324: dup            
        //   325: aload_0         /* this */
        //   326: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope;
        //   329: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope$computeNonDeclaredFunctions$4.<init>:(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope;)V
        //   332: checkcast       Lkotlin/jvm/functions/Function1;
        //   335: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.addOverriddenSpecialMethods:(Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)V
        //   338: aload_3         /* functionsFromSupertypes */
        //   339: checkcast       Ljava/lang/Iterable;
        //   342: astore          $this$filter$iv
        //   344: iconst_0       
        //   345: istore          $i$f$filter
        //   347: aload           $this$filter$iv
        //   349: astore          9
        //   351: new             Ljava/util/ArrayList;
        //   354: dup            
        //   355: invokespecial   java/util/ArrayList.<init>:()V
        //   358: checkcast       Ljava/util/Collection;
        //   361: astore          destination$iv$iv
        //   363: iconst_0       
        //   364: istore          $i$f$filterTo
        //   366: aload           $this$filterTo$iv$iv
        //   368: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   373: astore          12
        //   375: aload           12
        //   377: invokeinterface java/util/Iterator.hasNext:()Z
        //   382: ifeq            426
        //   385: aload           12
        //   387: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   392: astore          element$iv$iv
        //   394: aload           element$iv$iv
        //   396: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   399: astore          it
        //   401: iconst_0       
        //   402: istore          $i$a$-filter-LazyJavaClassMemberScope$computeNonDeclaredFunctions$visibleFunctionsFromSupertypes$1
        //   404: aload_0         /* this */
        //   405: aload           it
        //   407: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.isVisibleAsFunctionInCurrentClass:(Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;)Z
        //   410: ifeq            375
        //   413: aload           destination$iv$iv
        //   415: aload           element$iv$iv
        //   417: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   422: pop            
        //   423: goto            375
        //   426: aload           destination$iv$iv
        //   428: checkcast       Ljava/util/List;
        //   431: checkcast       Ljava/util/Collection;
        //   434: aload           specialBuiltinsFromSuperTypes
        //   436: checkcast       Ljava/lang/Iterable;
        //   439: invokestatic    kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
        //   442: astore          visibleFunctionsFromSupertypes
        //   444: aload_0         /* this */
        //   445: aload_1         /* result */
        //   446: aload_2         /* name */
        //   447: aload           visibleFunctionsFromSupertypes
        //   449: checkcast       Ljava/util/Collection;
        //   452: iconst_1       
        //   453: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.addFunctionFromSupertypes:(Ljava/util/Collection;Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/Collection;Z)V
        //   456: return         
        //    Signature:
        //  (Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;Lkotlin/reflect/jvm/internal/impl/name/Name;)V
        //    StackMapTable: 00 09 FD 00 4A 07 00 B3 07 00 61 FF 00 08 00 07 07 00 02 07 00 68 07 00 D7 07 00 B3 00 00 07 00 70 00 00 F8 00 2A 40 01 FF 00 30 00 13 07 00 02 00 00 00 00 00 00 07 00 68 00 07 00 70 00 00 00 00 00 00 07 00 02 07 00 68 07 00 D7 00 00 FF 00 32 00 13 00 00 00 00 00 00 00 07 00 68 00 00 00 00 00 00 00 00 07 00 02 07 00 68 07 00 D7 00 00 FF 00 16 00 04 07 00 02 07 00 68 07 00 D7 07 00 B3 00 00 FF 00 7C 00 0D 07 00 02 07 00 68 07 00 D7 00 07 02 C9 00 00 00 00 00 07 00 68 00 07 00 70 00 00 F9 00 32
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
    
    private final void addFunctionFromSupertypes(final Collection<SimpleFunctionDescriptor> result, final Name name, final Collection<? extends SimpleFunctionDescriptor> functionsFromSupertypes, final boolean isSpecialBuiltinName) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_3         /* functionsFromSupertypes */
        //     2: aload_1         /* result */
        //     3: aload_0         /* this */
        //     4: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getOwnerDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //     7: aload_0         /* this */
        //     8: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getC:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    11: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //    14: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getErrorReporter:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter;
        //    17: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils.resolveOverridesForNonStaticMembers:(Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/Collection;Ljava/util/Collection;Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter;)Ljava/util/Collection;
        //    20: dup            
        //    21: ldc_w           "resolveOverridesForNonSt\u2026s.errorReporter\n        )"
        //    24: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    27: astore          additionalOverrides
        //    29: iload           isSpecialBuiltinName
        //    31: ifne            46
        //    34: aload_1         /* result */
        //    35: aload           additionalOverrides
        //    37: invokeinterface java/util/Collection.addAll:(Ljava/util/Collection;)Z
        //    42: pop            
        //    43: goto            223
        //    46: aload_1         /* result */
        //    47: aload           additionalOverrides
        //    49: checkcast       Ljava/lang/Iterable;
        //    52: invokestatic    kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
        //    55: astore          allDescriptors
        //    57: aload_1         /* result */
        //    58: aload           additionalOverrides
        //    60: checkcast       Ljava/lang/Iterable;
        //    63: astore          7
        //    65: astore          17
        //    67: iconst_0       
        //    68: istore          $i$f$map
        //    70: aload           $this$map$iv
        //    72: astore          9
        //    74: new             Ljava/util/ArrayList;
        //    77: dup            
        //    78: aload           $this$map$iv
        //    80: bipush          10
        //    82: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    85: invokespecial   java/util/ArrayList.<init>:(I)V
        //    88: checkcast       Ljava/util/Collection;
        //    91: astore          destination$iv$iv
        //    93: iconst_0       
        //    94: istore          $i$f$mapTo
        //    96: aload           $this$mapTo$iv$iv
        //    98: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   103: astore          12
        //   105: aload           12
        //   107: invokeinterface java/util/Iterator.hasNext:()Z
        //   112: ifeq            203
        //   115: aload           12
        //   117: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   122: astore          item$iv$iv
        //   124: aload           destination$iv$iv
        //   126: aload           item$iv$iv
        //   128: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   131: astore          14
        //   133: astore          18
        //   135: iconst_0       
        //   136: istore          $i$a$-map-LazyJavaClassMemberScope$addFunctionFromSupertypes$1
        //   138: aload           resolvedOverride
        //   140: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   143: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.getOverriddenSpecialBuiltin:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   146: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   149: dup            
        //   150: ifnull          156
        //   153: goto            162
        //   156: pop            
        //   157: aload           resolvedOverride
        //   159: goto            188
        //   162: astore          overriddenBuiltin
        //   164: aload_0         /* this */
        //   165: aload           resolvedOverride
        //   167: dup            
        //   168: ldc_w           "resolvedOverride"
        //   171: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   174: aload           overriddenBuiltin
        //   176: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   179: aload           allDescriptors
        //   181: checkcast       Ljava/util/Collection;
        //   184: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden:(Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;Ljava/util/Collection;)Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   187: nop            
        //   188: astore          19
        //   190: aload           18
        //   192: aload           19
        //   194: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   199: pop            
        //   200: goto            105
        //   203: aload           destination$iv$iv
        //   205: checkcast       Ljava/util/List;
        //   208: astore          18
        //   210: aload           17
        //   212: aload           18
        //   214: checkcast       Ljava/util/Collection;
        //   217: invokeinterface java/util/Collection.addAll:(Ljava/util/Collection;)Z
        //   222: pop            
        //   223: return         
        //    Signature:
        //  (Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/Collection<+Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;Z)V
        //    StackMapTable: 00 07 FF 00 2E 00 06 07 00 02 07 00 68 00 00 00 07 00 68 00 00 FF 00 3A 00 12 07 00 02 00 00 00 00 00 07 01 23 00 00 00 07 00 68 00 07 00 70 00 00 00 00 07 00 68 00 00 FF 00 32 00 13 07 00 02 00 00 00 00 00 07 01 23 00 00 00 07 00 68 00 07 00 70 00 07 00 C1 00 00 07 00 68 07 00 68 00 01 07 00 C1 45 07 00 C1 FF 00 19 00 13 07 00 02 00 00 00 00 00 07 01 23 00 00 00 07 00 68 00 07 00 70 00 00 00 00 07 00 68 07 00 68 00 01 07 00 C1 FF 00 0E 00 12 00 00 00 00 00 00 00 00 00 00 07 00 68 00 00 00 00 00 00 07 00 68 00 00 FF 00 13 00 00 00 00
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
    
    private final void addOverriddenSpecialMethods(final Name name, final Collection<? extends SimpleFunctionDescriptor> alreadyDeclaredFunctions, final Collection<? extends SimpleFunctionDescriptor> candidatesForOverride, final Collection<SimpleFunctionDescriptor> result, final Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions) {
        for (final SimpleFunctionDescriptor descriptor : candidatesForOverride) {
            CollectionsKt.addIfNotNull(result, this.obtainOverrideForBuiltinWithDifferentJvmName(descriptor, functions, name, alreadyDeclaredFunctions));
            CollectionsKt.addIfNotNull(result, this.obtainOverrideForBuiltInWithErasedValueParametersInJava(descriptor, functions, alreadyDeclaredFunctions));
            CollectionsKt.addIfNotNull(result, this.obtainOverrideForSuspend(descriptor, functions));
        }
    }
    
    private final SimpleFunctionDescriptor obtainOverrideForBuiltInWithErasedValueParametersInJava(final SimpleFunctionDescriptor descriptor, final Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions, final Collection<? extends SimpleFunctionDescriptor> alreadyDeclaredFunctions) {
        final FunctionDescriptor overriddenBuiltinFunctionWithErasedValueParametersInJava = BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava(descriptor);
        if (overriddenBuiltinFunctionWithErasedValueParametersInJava != null) {
            final FunctionDescriptor overriddenBuiltin = overriddenBuiltinFunctionWithErasedValueParametersInJava;
            final SimpleFunctionDescriptor overrideForBuiltinFunctionWithErasedParameterIfNeeded = this.createOverrideForBuiltinFunctionWithErasedParameterIfNeeded(overriddenBuiltin, functions);
            if (overrideForBuiltinFunctionWithErasedParameterIfNeeded != null) {
                final SimpleFunctionDescriptor p1 = overrideForBuiltinFunctionWithErasedParameterIfNeeded;
                final int n = 0;
                final SimpleFunctionDescriptor $this$createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden = this.isVisibleAsFunctionInCurrentClass(p1) ? p1 : null;
                if ($this$createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden != null) {
                    return this.createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden($this$createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden, overriddenBuiltin, alreadyDeclaredFunctions);
                }
            }
            return null;
        }
        return null;
    }
    
    private final SimpleFunctionDescriptor obtainOverrideForBuiltinWithDifferentJvmName(final SimpleFunctionDescriptor descriptor, final Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions, final Name name, final Collection<? extends SimpleFunctionDescriptor> alreadyDeclaredFunctions) {
        final SimpleFunctionDescriptor simpleFunctionDescriptor = SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName(descriptor);
        if (simpleFunctionDescriptor != null) {
            final SimpleFunctionDescriptor overriddenBuiltin = simpleFunctionDescriptor;
            final String jvmMethodNameIfSpecial = SpecialBuiltinMembers.getJvmMethodNameIfSpecial(overriddenBuiltin);
            if (jvmMethodNameIfSpecial == null) {
                Intrinsics.throwNpe();
            }
            final String nameInJava = jvmMethodNameIfSpecial;
            final Name identifier = Name.identifier(nameInJava);
            Intrinsics.checkExpressionValueIsNotNull(identifier, "Name.identifier(nameInJava)");
            for (final SimpleFunctionDescriptor method : (Collection)functions.invoke(identifier)) {
                final SimpleFunctionDescriptor renamedCopy = this.createRenamedCopy(method, name);
                if (this.doesOverrideRenamedDescriptor(overriddenBuiltin, renamedCopy)) {
                    return this.createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden(renamedCopy, overriddenBuiltin, alreadyDeclaredFunctions);
                }
            }
            return null;
        }
        return null;
    }
    
    private final SimpleFunctionDescriptor obtainOverrideForSuspend(final SimpleFunctionDescriptor descriptor, final Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions) {
        if (!descriptor.isSuspend()) {
            return null;
        }
        final Name name = descriptor.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "descriptor.name");
        final Iterable $this$firstNotNullResult$iv = (Iterable)functions.invoke(name);
        final int $i$f$firstNotNullResult = 0;
        for (final Object element$iv : $this$firstNotNullResult$iv) {
            final SimpleFunctionDescriptor overrideCandidate = (SimpleFunctionDescriptor)element$iv;
            final int n = 0;
            final SimpleFunctionDescriptor suspendView2 = this.createSuspendView(overrideCandidate);
            Object o;
            if (suspendView2 != null) {
                final SimpleFunctionDescriptor suspendView = suspendView2;
                final int n2 = 0;
                o = (this.doesOverride(suspendView, descriptor) ? suspendView : null);
            }
            else {
                o = null;
            }
            final Object result$iv = o;
            if (result$iv != null) {
                final Object o2 = result$iv;
                return (SimpleFunctionDescriptor)o2;
            }
        }
        final Object o2 = null;
        return (SimpleFunctionDescriptor)o2;
    }
    
    private final SimpleFunctionDescriptor createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden(@NotNull final SimpleFunctionDescriptor $this$createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden, final CallableDescriptor specialBuiltin, final Collection<? extends SimpleFunctionDescriptor> alreadyDeclaredFunctions) {
        final Iterable $this$none$iv = alreadyDeclaredFunctions;
        final int $i$f$none = 0;
        boolean b = false;
        Label_0119: {
            if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
                b = true;
            }
            else {
                for (final Object element$iv : $this$none$iv) {
                    final SimpleFunctionDescriptor it = (SimpleFunctionDescriptor)element$iv;
                    final int n = 0;
                    if ((Intrinsics.areEqual($this$createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden, it) ^ true) && it.getInitialSignatureDescriptor() == null && this.doesOverride(it, specialBuiltin)) {
                        b = false;
                        break Label_0119;
                    }
                }
                b = true;
            }
        }
        SimpleFunctionDescriptor simpleFunctionDescriptor;
        if (b) {
            simpleFunctionDescriptor = $this$createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden;
        }
        else {
            final SimpleFunctionDescriptor build = (SimpleFunctionDescriptor)$this$createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden.newCopyBuilder().setHiddenToOvercomeSignatureClash().build();
            if (build == null) {
                Intrinsics.throwNpe();
            }
            simpleFunctionDescriptor = build;
        }
        return simpleFunctionDescriptor;
    }
    
    private final SimpleFunctionDescriptor createOverrideForBuiltinFunctionWithErasedParameterIfNeeded(final FunctionDescriptor overridden, final Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_1         /* overridden */
        //     2: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //     7: dup            
        //     8: ldc_w           "overridden.name"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    19: checkcast       Ljava/lang/Iterable;
        //    22: astore_3        /* $this$firstOrNull$iv */
        //    23: iconst_0       
        //    24: istore          $i$f$firstOrNull
        //    26: aload_3         /* $this$firstOrNull$iv */
        //    27: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    32: astore          5
        //    34: aload           5
        //    36: invokeinterface java/util/Iterator.hasNext:()Z
        //    41: ifeq            78
        //    44: aload           5
        //    46: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    51: astore          element$iv
        //    53: aload           element$iv
        //    55: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //    58: astore          it
        //    60: iconst_0       
        //    61: istore          $i$a$-firstOrNull-LazyJavaClassMemberScope$createOverrideForBuiltinFunctionWithErasedParameterIfNeeded$1
        //    63: aload_0         /* this */
        //    64: aload           it
        //    66: aload_1         /* overridden */
        //    67: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.hasSameJvmDescriptorButDoesNotOverride:(Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Z
        //    70: ifeq            34
        //    73: aload           element$iv
        //    75: goto            79
        //    78: aconst_null    
        //    79: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //    82: dup            
        //    83: ifnull          338
        //    86: astore_3       
        //    87: iconst_0       
        //    88: istore          4
        //    90: iconst_0       
        //    91: istore          5
        //    93: aload_3        
        //    94: astore          override
        //    96: iconst_0       
        //    97: istore          $i$a$-let-LazyJavaClassMemberScope$createOverrideForBuiltinFunctionWithErasedParameterIfNeeded$2
        //    99: aload           override
        //   101: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.newCopyBuilder:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   106: astore          8
        //   108: iconst_0       
        //   109: istore          9
        //   111: iconst_0       
        //   112: istore          10
        //   114: aload           8
        //   116: astore          $this$apply
        //   118: iconst_0       
        //   119: istore          $i$a$-apply-LazyJavaClassMemberScope$createOverrideForBuiltinFunctionWithErasedParameterIfNeeded$2$1
        //   121: aload           $this$apply
        //   123: aload_1         /* overridden */
        //   124: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getValueParameters:()Ljava/util/List;
        //   129: dup            
        //   130: ldc_w           "overridden.valueParameters"
        //   133: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   136: checkcast       Ljava/lang/Iterable;
        //   139: astore          13
        //   141: astore          14
        //   143: iconst_0       
        //   144: istore          $i$f$map
        //   146: aload           $this$map$iv
        //   148: astore          16
        //   150: new             Ljava/util/ArrayList;
        //   153: dup            
        //   154: aload           $this$map$iv
        //   156: bipush          10
        //   158: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   161: invokespecial   java/util/ArrayList.<init>:(I)V
        //   164: checkcast       Ljava/util/Collection;
        //   167: astore          destination$iv$iv
        //   169: iconst_0       
        //   170: istore          $i$f$mapTo
        //   172: aload           $this$mapTo$iv$iv
        //   174: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   179: astore          19
        //   181: aload           19
        //   183: invokeinterface java/util/Iterator.hasNext:()Z
        //   188: ifeq            264
        //   191: aload           19
        //   193: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   198: astore          item$iv$iv
        //   200: aload           destination$iv$iv
        //   202: aload           item$iv$iv
        //   204: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   207: astore          21
        //   209: astore          22
        //   211: iconst_0       
        //   212: istore          $i$a$-map-LazyJavaClassMemberScope$createOverrideForBuiltinFunctionWithErasedParameterIfNeeded$2$1$1
        //   214: new             Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/ValueParameterData;
        //   217: dup            
        //   218: aload           it
        //   220: dup            
        //   221: ldc_w           "it"
        //   224: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   227: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   232: dup            
        //   233: ldc_w           "it.type"
        //   236: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   239: aload           it
        //   241: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.declaresDefaultValue:()Z
        //   246: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/descriptors/ValueParameterData.<init>:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Z)V
        //   249: astore          24
        //   251: aload           22
        //   253: aload           24
        //   255: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   260: pop            
        //   261: goto            181
        //   264: aload           destination$iv$iv
        //   266: checkcast       Ljava/util/List;
        //   269: astore          22
        //   271: aload           14
        //   273: aload           22
        //   275: checkcast       Ljava/util/Collection;
        //   278: aload           override
        //   280: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getValueParameters:()Ljava/util/List;
        //   285: dup            
        //   286: ldc_w           "override.valueParameters"
        //   289: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   292: checkcast       Ljava/util/Collection;
        //   295: aload_1         /* overridden */
        //   296: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   299: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/descriptors/UtilKt.copyValueParameters:(Ljava/util/Collection;Ljava/util/Collection;Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;)Ljava/util/List;
        //   302: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setValueParameters:(Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   307: pop            
        //   308: aload           $this$apply
        //   310: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setSignatureChange:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   315: pop            
        //   316: aload           $this$apply
        //   318: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setPreserveSourceElement:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   323: pop            
        //   324: nop            
        //   325: aload           8
        //   327: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.build:()Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   332: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   335: goto            340
        //   338: pop            
        //   339: aconst_null    
        //   340: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;Lkotlin/jvm/functions/Function1<-Lkotlin/reflect/jvm/internal/impl/name/Name;+Ljava/util/Collection<+Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;>;)Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //    StackMapTable: 00 07 FF 00 22 00 06 07 00 02 07 01 19 00 00 00 07 00 70 00 00 FF 00 2B 00 02 00 07 01 19 00 00 40 07 01 5E FF 00 65 00 14 00 07 01 19 00 00 00 00 07 00 C1 00 07 01 DE 00 00 07 01 DE 00 00 07 01 DE 00 00 07 00 68 00 07 00 70 00 00 F9 00 52 FF 00 49 00 00 00 01 07 00 C1 41 07 00 C1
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
    
    private final Set<SimpleFunctionDescriptor> getFunctionsFromSupertypes(final Name name) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getOwnerDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //     4: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //     9: dup            
        //    10: ldc             "ownerDescriptor.typeConstructor"
        //    12: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    15: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getSupertypes:()Ljava/util/Collection;
        //    20: dup            
        //    21: ldc             "ownerDescriptor.typeConstructor.supertypes"
        //    23: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    26: checkcast       Ljava/lang/Iterable;
        //    29: astore_2       
        //    30: new             Ljava/util/LinkedHashSet;
        //    33: dup            
        //    34: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    37: checkcast       Ljava/util/Collection;
        //    40: astore_3        /* destination$iv */
        //    41: iconst_0       
        //    42: istore          $i$f$flatMapTo
        //    44: aload_2         /* $this$flatMapTo$iv */
        //    45: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    50: astore          5
        //    52: aload           5
        //    54: invokeinterface java/util/Iterator.hasNext:()Z
        //    59: ifeq            113
        //    62: aload           5
        //    64: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    69: astore          element$iv
        //    71: aload           element$iv
        //    73: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    76: astore          it
        //    78: iconst_0       
        //    79: istore          $i$a$-flatMapTo-LazyJavaClassMemberScope$getFunctionsFromSupertypes$1
        //    81: aload           it
        //    83: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getMemberScope:()Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    86: aload_1         /* name */
        //    87: getstatic       kotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation.WHEN_GET_SUPER_MEMBERS:Lkotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation;
        //    90: checkcast       Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;
        //    93: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedFunctions:(Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //    98: checkcast       Ljava/lang/Iterable;
        //   101: astore          list$iv
        //   103: aload_3         /* destination$iv */
        //   104: aload           list$iv
        //   106: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   109: pop            
        //   110: goto            52
        //   113: aload_3         /* destination$iv */
        //   114: checkcast       Ljava/util/Set;
        //   117: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Set<Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;
        //    StackMapTable: 00 02 FF 00 34 00 06 00 07 00 D7 00 07 00 68 00 07 00 70 00 00 FF 00 3C 00 04 00 00 00 07 00 68 00 00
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
    
    @Override
    protected void computeNonDeclaredProperties(@NotNull final Name name, @NotNull final Collection<PropertyDescriptor> result) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(result, "result");
        if (this.jClass.isAnnotationType()) {
            this.computeAnnotationProperties(name, result);
        }
        final Set propertiesFromSupertypes = this.getPropertiesFromSupertypes(name);
        if (propertiesFromSupertypes.isEmpty()) {
            return;
        }
        final SmartSet propertiesOverridesFromSuperTypes = SmartSet.Companion.create();
        this.addPropertyOverrideByMethod(propertiesFromSupertypes, result, (Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>>)new LazyJavaClassMemberScope$computeNonDeclaredProperties.LazyJavaClassMemberScope$computeNonDeclaredProperties$1(this));
        this.addPropertyOverrideByMethod(propertiesFromSupertypes, propertiesOverridesFromSuperTypes, (Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>>)new LazyJavaClassMemberScope$computeNonDeclaredProperties.LazyJavaClassMemberScope$computeNonDeclaredProperties$2(this));
        final Collection<CallableMemberDescriptor> resolveOverridesForNonStaticMembers = DescriptorResolverUtils.resolveOverridesForNonStaticMembers(name, (Collection<CallableMemberDescriptor>)SetsKt___SetsKt.plus((Set<?>)propertiesFromSupertypes, (Iterable<?>)propertiesOverridesFromSuperTypes), (Collection<CallableMemberDescriptor>)result, this.getOwnerDescriptor(), this.getC().getComponents().getErrorReporter());
        Intrinsics.checkExpressionValueIsNotNull(resolveOverridesForNonStaticMembers, "resolveOverridesForNonSt\u2026rorReporter\n            )");
        result.addAll((Collection<? extends CallableMemberDescriptor>)resolveOverridesForNonStaticMembers);
    }
    
    private final void addPropertyOverrideByMethod(final Set<? extends PropertyDescriptor> propertiesFromSupertypes, final Collection<PropertyDescriptor> result, final Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions) {
        for (final PropertyDescriptor property : propertiesFromSupertypes) {
            final JavaPropertyDescriptor newProperty = this.createPropertyDescriptorByMethods(property, functions);
            if (newProperty != null) {
                result.add(newProperty);
                break;
            }
        }
    }
    
    private final void computeAnnotationProperties(final Name name, final Collection<PropertyDescriptor> result) {
        final JavaMethod javaMethod = CollectionsKt___CollectionsKt.singleOrNull((Iterable<? extends JavaMethod>)this.getDeclaredMemberIndex().invoke().findMethodsByName(name));
        if (javaMethod != null) {
            final JavaMethod method = javaMethod;
            result.add(createPropertyDescriptorWithDefaultGetter$default(this, method, null, Modality.FINAL, 2, null));
        }
    }
    
    private final JavaPropertyDescriptor createPropertyDescriptorWithDefaultGetter(final JavaMethod method, final KotlinType givenType, final Modality modality) {
        final Annotations annotations = LazyJavaAnnotationsKt.resolveAnnotations(this.getC(), method);
        final JavaPropertyDescriptor create = JavaPropertyDescriptor.create(this.getOwnerDescriptor(), annotations, modality, method.getVisibility(), false, method.getName(), this.getC().getComponents().getSourceElementFactory().source(method), false);
        Intrinsics.checkExpressionValueIsNotNull(create, "JavaPropertyDescriptor.c\u2026inal = */ false\n        )");
        final JavaPropertyDescriptor propertyDescriptor = create;
        final PropertyGetterDescriptorImpl defaultGetter = DescriptorFactory.createDefaultGetter(propertyDescriptor, Annotations.Companion.getEMPTY());
        Intrinsics.checkExpressionValueIsNotNull(defaultGetter, "DescriptorFactory.create\u2026iptor, Annotations.EMPTY)");
        final PropertyGetterDescriptorImpl getter = defaultGetter;
        propertyDescriptor.initialize(getter, null);
        KotlinType computeMethodReturnType = givenType;
        if (givenType == null) {
            computeMethodReturnType = this.computeMethodReturnType(method, ContextKt.childForMethod$default(this.getC(), propertyDescriptor, method, 0, 4, null));
        }
        final KotlinType returnType = computeMethodReturnType;
        propertyDescriptor.setType(returnType, CollectionsKt__CollectionsKt.emptyList(), this.getDispatchReceiverParameter(), null);
        getter.initialize(returnType);
        return propertyDescriptor;
    }
    
    static /* synthetic */ JavaPropertyDescriptor createPropertyDescriptorWithDefaultGetter$default(final LazyJavaClassMemberScope lazyJavaClassMemberScope, final JavaMethod method, KotlinType givenType, final Modality modality, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            givenType = null;
        }
        return lazyJavaClassMemberScope.createPropertyDescriptorWithDefaultGetter(method, givenType, modality);
    }
    
    private final JavaPropertyDescriptor createPropertyDescriptorByMethods(final PropertyDescriptor overriddenProperty, final Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions) {
        if (!this.doesClassOverridesProperty(overriddenProperty, functions)) {
            return null;
        }
        final SimpleFunctionDescriptor getterOverride = this.findGetterOverride(overriddenProperty, functions);
        if (getterOverride == null) {
            Intrinsics.throwNpe();
        }
        final SimpleFunctionDescriptor getterMethod = getterOverride;
        SimpleFunctionDescriptor setterOverride;
        if (overriddenProperty.isVar()) {
            if ((setterOverride = this.findSetterOverride(overriddenProperty, functions)) == null) {
                Intrinsics.throwNpe();
            }
        }
        else {
            setterOverride = null;
        }
        final SimpleFunctionDescriptor simpleFunctionDescriptor;
        final SimpleFunctionDescriptor setterMethod = simpleFunctionDescriptor = setterOverride;
        boolean b;
        if (simpleFunctionDescriptor != null) {
            final SimpleFunctionDescriptor it = simpleFunctionDescriptor;
            final int n = 0;
            b = (it.getModality() == getterMethod.getModality());
        }
        else {
            b = true;
        }
        final boolean b2 = b;
        if (_Assertions.ENABLED && !b2) {
            final int n2 = 0;
            final StringBuilder append = new StringBuilder().append("Different accessors modalities when creating overrides for ").append(overriddenProperty).append(" in ").append(this.getOwnerDescriptor()).append("for getter is ").append(getterMethod.getModality()).append(", but for setter is ");
            final SimpleFunctionDescriptor simpleFunctionDescriptor2 = setterMethod;
            throw new AssertionError((Object)append.append((simpleFunctionDescriptor2 != null) ? simpleFunctionDescriptor2.getModality() : null).toString());
        }
        final JavaForKotlinOverridePropertyDescriptor javaForKotlinOverridePropertyDescriptor;
        final JavaForKotlinOverridePropertyDescriptor propertyDescriptor = javaForKotlinOverridePropertyDescriptor = new JavaForKotlinOverridePropertyDescriptor(this.getOwnerDescriptor(), getterMethod, setterMethod, overriddenProperty);
        final KotlinType returnType = getterMethod.getReturnType();
        if (returnType == null) {
            Intrinsics.throwNpe();
        }
        javaForKotlinOverridePropertyDescriptor.setType(returnType, CollectionsKt__CollectionsKt.emptyList(), this.getDispatchReceiverParameter(), null);
        final PropertyGetterDescriptorImpl $this$apply;
        final PropertyGetterDescriptorImpl propertyGetterDescriptorImpl = $this$apply = DescriptorFactory.createGetter(propertyDescriptor, getterMethod.getAnnotations(), (boolean)(0 != 0), (boolean)(0 != 0), (boolean)(0 != 0), getterMethod.getSource());
        final int n3 = 0;
        $this$apply.setInitialSignatureDescriptor(getterMethod);
        $this$apply.initialize(propertyDescriptor.getType());
        final PropertyGetterDescriptorImpl value = propertyGetterDescriptorImpl;
        Intrinsics.checkExpressionValueIsNotNull(value, "DescriptorFactory.create\u2026escriptor.type)\n        }");
        final PropertyGetterDescriptorImpl getter = value;
        PropertySetterDescriptorImpl propertySetterDescriptorImpl;
        if (setterMethod != null) {
            final List<ValueParameterDescriptor> valueParameters = setterMethod.getValueParameters();
            Intrinsics.checkExpressionValueIsNotNull(valueParameters, "setterMethod.valueParameters");
            final ValueParameterDescriptor valueParameterDescriptor = CollectionsKt___CollectionsKt.firstOrNull((List<? extends ValueParameterDescriptor>)valueParameters);
            if (valueParameterDescriptor == null) {
                throw new AssertionError((Object)("No parameter found for " + setterMethod));
            }
            final ValueParameterDescriptor parameter = valueParameterDescriptor;
            final PropertySetterDescriptorImpl $this$apply2 = DescriptorFactory.createSetter(propertyDescriptor, setterMethod.getAnnotations(), parameter.getAnnotations(), false, false, false, setterMethod.getVisibility(), setterMethod.getSource());
            final int n4 = 0;
            $this$apply2.setInitialSignatureDescriptor(setterMethod);
            propertySetterDescriptorImpl = $this$apply2;
        }
        else {
            propertySetterDescriptorImpl = null;
        }
        final PropertySetterDescriptorImpl setter = propertySetterDescriptorImpl;
        final JavaForKotlinOverridePropertyDescriptor $this$apply3 = propertyDescriptor;
        final int n5 = 0;
        $this$apply3.initialize(getter, setter);
        return $this$apply3;
    }
    
    private final Set<PropertyDescriptor> getPropertiesFromSupertypes(final Name name) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getOwnerDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //     4: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getTypeConstructor:()Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //     9: dup            
        //    10: ldc             "ownerDescriptor.typeConstructor"
        //    12: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    15: invokeinterface kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getSupertypes:()Ljava/util/Collection;
        //    20: dup            
        //    21: ldc             "ownerDescriptor.typeConstructor.supertypes"
        //    23: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    26: checkcast       Ljava/lang/Iterable;
        //    29: astore_2        /* $this$flatMap$iv */
        //    30: iconst_0       
        //    31: istore_3        /* $i$f$flatMap */
        //    32: aload_2         /* $this$flatMap$iv */
        //    33: astore          4
        //    35: new             Ljava/util/ArrayList;
        //    38: dup            
        //    39: invokespecial   java/util/ArrayList.<init>:()V
        //    42: checkcast       Ljava/util/Collection;
        //    45: astore          destination$iv$iv
        //    47: iconst_0       
        //    48: istore          $i$f$flatMapTo
        //    50: aload           $this$flatMapTo$iv$iv
        //    52: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    57: astore          7
        //    59: aload           7
        //    61: invokeinterface java/util/Iterator.hasNext:()Z
        //    66: ifeq            220
        //    69: aload           7
        //    71: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    76: astore          element$iv$iv
        //    78: aload           element$iv$iv
        //    80: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    83: astore          it
        //    85: iconst_0       
        //    86: istore          $i$a$-flatMap-LazyJavaClassMemberScope$getPropertiesFromSupertypes$1
        //    88: aload           it
        //    90: invokevirtual   kotlin/reflect/jvm/internal/impl/types/KotlinType.getMemberScope:()Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    93: aload_1         /* name */
        //    94: getstatic       kotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation.WHEN_GET_SUPER_MEMBERS:Lkotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation;
        //    97: checkcast       Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;
        //   100: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedVariables:(Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //   105: checkcast       Ljava/lang/Iterable;
        //   108: astore          $this$map$iv
        //   110: iconst_0       
        //   111: istore          $i$f$map
        //   113: aload           $this$map$iv
        //   115: astore          13
        //   117: new             Ljava/util/ArrayList;
        //   120: dup            
        //   121: aload           $this$map$iv
        //   123: bipush          10
        //   125: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   128: invokespecial   java/util/ArrayList.<init>:(I)V
        //   131: checkcast       Ljava/util/Collection;
        //   134: astore          destination$iv$iv
        //   136: iconst_0       
        //   137: istore          $i$f$mapTo
        //   139: aload           $this$mapTo$iv$iv
        //   141: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   146: astore          16
        //   148: aload           16
        //   150: invokeinterface java/util/Iterator.hasNext:()Z
        //   155: ifeq            198
        //   158: aload           16
        //   160: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   165: astore          item$iv$iv
        //   167: aload           destination$iv$iv
        //   169: aload           item$iv$iv
        //   171: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   174: astore          18
        //   176: astore          19
        //   178: iconst_0       
        //   179: istore          $i$a$-map-LazyJavaClassMemberScope$getPropertiesFromSupertypes$1$1
        //   181: aload           p
        //   183: astore          21
        //   185: aload           19
        //   187: aload           21
        //   189: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   194: pop            
        //   195: goto            148
        //   198: aload           destination$iv$iv
        //   200: checkcast       Ljava/util/List;
        //   203: nop            
        //   204: checkcast       Ljava/lang/Iterable;
        //   207: astore          list$iv$iv
        //   209: aload           destination$iv$iv
        //   211: aload           list$iv$iv
        //   213: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   216: pop            
        //   217: goto            59
        //   220: aload           destination$iv$iv
        //   222: checkcast       Ljava/util/List;
        //   225: checkcast       Ljava/lang/Iterable;
        //   228: invokestatic    kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
        //   231: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Set<Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;>;
        //    StackMapTable: 00 04 FF 00 3B 00 08 00 07 00 D7 00 00 00 07 00 68 00 07 00 70 00 00 FF 00 58 00 11 00 07 00 D7 00 00 00 07 00 68 00 07 00 70 00 00 00 00 00 00 07 00 68 00 07 00 70 00 00 F9 00 31 FF 00 15 00 06 00 00 00 00 00 07 00 68 00 00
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
    
    @NotNull
    @Override
    protected MethodSignatureData resolveMethodSignature(@NotNull final JavaMethod method, @NotNull final List<? extends TypeParameterDescriptor> methodTypeParameters, @NotNull final KotlinType returnType, @NotNull final List<? extends ValueParameterDescriptor> valueParameters) {
        Intrinsics.checkParameterIsNotNull(method, "method");
        Intrinsics.checkParameterIsNotNull(methodTypeParameters, "methodTypeParameters");
        Intrinsics.checkParameterIsNotNull(returnType, "returnType");
        Intrinsics.checkParameterIsNotNull(valueParameters, "valueParameters");
        final SignaturePropagator.PropagatedSignature resolvePropagatedSignature = this.getC().getComponents().getSignaturePropagator().resolvePropagatedSignature(method, this.getOwnerDescriptor(), returnType, null, (List<ValueParameterDescriptor>)valueParameters, (List<TypeParameterDescriptor>)methodTypeParameters);
        Intrinsics.checkExpressionValueIsNotNull(resolvePropagatedSignature, "c.components.signaturePr\u2026dTypeParameters\n        )");
        final SignaturePropagator.PropagatedSignature propagated = resolvePropagatedSignature;
        final KotlinType returnType2 = propagated.getReturnType();
        Intrinsics.checkExpressionValueIsNotNull(returnType2, "propagated.returnType");
        final KotlinType receiverType = propagated.getReceiverType();
        final List<ValueParameterDescriptor> valueParameters2 = propagated.getValueParameters();
        Intrinsics.checkExpressionValueIsNotNull(valueParameters2, "propagated.valueParameters");
        final List<TypeParameterDescriptor> typeParameters = propagated.getTypeParameters();
        Intrinsics.checkExpressionValueIsNotNull(typeParameters, "propagated.typeParameters");
        final boolean hasStableParameterNames = propagated.hasStableParameterNames();
        final List<String> errors = propagated.getErrors();
        Intrinsics.checkExpressionValueIsNotNull(errors, "propagated.errors");
        return new MethodSignatureData(returnType2, receiverType, valueParameters2, typeParameters, hasStableParameterNames, errors);
    }
    
    private final boolean hasSameJvmDescriptorButDoesNotOverride(@NotNull final SimpleFunctionDescriptor $this$hasSameJvmDescriptorButDoesNotOverride, final FunctionDescriptor builtinWithErasedParameters) {
        final String computeJvmDescriptor$default = MethodSignatureMappingKt.computeJvmDescriptor$default($this$hasSameJvmDescriptorButDoesNotOverride, false, false, 2, null);
        final FunctionDescriptor original = builtinWithErasedParameters.getOriginal();
        Intrinsics.checkExpressionValueIsNotNull(original, "builtinWithErasedParameters.original");
        return Intrinsics.areEqual(computeJvmDescriptor$default, MethodSignatureMappingKt.computeJvmDescriptor$default(original, false, false, 2, null)) && !this.doesOverride($this$hasSameJvmDescriptorButDoesNotOverride, builtinWithErasedParameters);
    }
    
    private final JavaClassConstructorDescriptor resolveConstructor(final JavaConstructor constructor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getOwnerDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //     4: astore_2        /* classDescriptor */
        //     5: aload_2         /* classDescriptor */
        //     6: aload_0         /* this */
        //     7: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getC:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    10: aload_1         /* constructor */
        //    11: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationOwner;
        //    14: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaAnnotationsKt.resolveAnnotations:(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationOwner;)Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    17: iconst_0       
        //    18: aload_0         /* this */
        //    19: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getC:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    22: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //    25: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getSourceElementFactory:()Lkotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElementFactory;
        //    28: aload_1         /* constructor */
        //    29: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaElement;
        //    32: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElementFactory.source:(Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaElement;)Lkotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElement;
        //    37: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //    40: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor.createJavaConstructor:(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;ZLkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;)Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor;
        //    43: dup            
        //    44: ldc_w           "JavaClassConstructorDesc\u2026ce(constructor)\n        )"
        //    47: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    50: astore_3        /* constructorDescriptor */
        //    51: aload_0         /* this */
        //    52: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getC:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    55: aload_3         /* constructorDescriptor */
        //    56: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    59: aload_1         /* constructor */
        //    60: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaTypeParameterListOwner;
        //    63: aload_2         /* classDescriptor */
        //    64: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDeclaredTypeParameters:()Ljava/util/List;
        //    69: invokeinterface java/util/List.size:()I
        //    74: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/lazy/ContextKt.childForMethod:(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaTypeParameterListOwner;I)Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    77: astore          c
        //    79: aload_0         /* this */
        //    80: aload           c
        //    82: aload_3         /* constructorDescriptor */
        //    83: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //    86: aload_1         /* constructor */
        //    87: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaConstructor.getValueParameters:()Ljava/util/List;
        //    92: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.resolveValueParameters:(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$ResolvedValueParameters;
        //    95: astore          valueParameters
        //    97: aload_2         /* classDescriptor */
        //    98: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDeclaredTypeParameters:()Ljava/util/List;
        //   103: dup            
        //   104: ldc_w           "classDescriptor.declaredTypeParameters"
        //   107: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   110: checkcast       Ljava/util/Collection;
        //   113: aload_1         /* constructor */
        //   114: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaConstructor.getTypeParameters:()Ljava/util/List;
        //   119: checkcast       Ljava/lang/Iterable;
        //   122: astore          7
        //   124: astore          16
        //   126: iconst_0       
        //   127: istore          $i$f$map
        //   129: aload           $this$map$iv
        //   131: astore          9
        //   133: new             Ljava/util/ArrayList;
        //   136: dup            
        //   137: aload           $this$map$iv
        //   139: bipush          10
        //   141: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   144: invokespecial   java/util/ArrayList.<init>:(I)V
        //   147: checkcast       Ljava/util/Collection;
        //   150: astore          destination$iv$iv
        //   152: iconst_0       
        //   153: istore          $i$f$mapTo
        //   155: aload           $this$mapTo$iv$iv
        //   157: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   162: astore          12
        //   164: aload           12
        //   166: invokeinterface java/util/Iterator.hasNext:()Z
        //   171: ifeq            231
        //   174: aload           12
        //   176: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   181: astore          item$iv$iv
        //   183: aload           destination$iv$iv
        //   185: aload           item$iv$iv
        //   187: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaTypeParameter;
        //   190: astore          14
        //   192: astore          17
        //   194: iconst_0       
        //   195: istore          $i$a$-map-LazyJavaClassMemberScope$resolveConstructor$constructorTypeParameters$1
        //   197: aload           c
        //   199: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getTypeParameterResolver:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/TypeParameterResolver;
        //   202: aload           p
        //   204: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/lazy/TypeParameterResolver.resolveTypeParameter:(Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaTypeParameter;)Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   209: dup            
        //   210: ifnonnull       216
        //   213: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //   216: astore          18
        //   218: aload           17
        //   220: aload           18
        //   222: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   227: pop            
        //   228: goto            164
        //   231: aload           destination$iv$iv
        //   233: checkcast       Ljava/util/List;
        //   236: astore          17
        //   238: aload           16
        //   240: aload           17
        //   242: checkcast       Ljava/lang/Iterable;
        //   245: invokestatic    kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
        //   248: astore          constructorTypeParameters
        //   250: aload_3         /* constructorDescriptor */
        //   251: aload           valueParameters
        //   253: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$ResolvedValueParameters.getDescriptors:()Ljava/util/List;
        //   256: aload_1         /* constructor */
        //   257: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaConstructor.getVisibility:()Lkotlin/reflect/jvm/internal/impl/descriptors/Visibility;
        //   262: aload           constructorTypeParameters
        //   264: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor.initialize:(Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/descriptors/Visibility;Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl;
        //   267: pop            
        //   268: aload_3         /* constructorDescriptor */
        //   269: iconst_0       
        //   270: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor.setHasStableParameterNames:(Z)V
        //   273: aload_3         /* constructorDescriptor */
        //   274: aload           valueParameters
        //   276: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$ResolvedValueParameters.getHasSynthesizedNames:()Z
        //   279: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor.setHasSynthesizedParameterNames:(Z)V
        //   282: aload_3         /* constructorDescriptor */
        //   283: aload_2         /* classDescriptor */
        //   284: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDefaultType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   289: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   292: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor.setReturnType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //   295: aload           c
        //   297: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //   300: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getJavaResolverCache:()Lkotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache;
        //   303: aload_1         /* constructor */
        //   304: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaElement;
        //   307: aload_3         /* constructorDescriptor */
        //   308: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //   311: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache.recordConstructor:(Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaElement;Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;)V
        //   316: aload_3         /* constructorDescriptor */
        //   317: areturn        
        //    StackMapTable: 00 03 FF 00 A4 00 11 00 07 04 AF 07 00 4E 07 04 A0 07 01 BF 07 04 B9 00 00 00 00 07 00 68 00 07 00 70 00 00 00 07 00 68 00 00 FF 00 33 00 12 00 07 04 AF 07 00 4E 07 04 A0 07 01 BF 07 04 B9 00 00 00 00 07 00 68 00 07 00 70 00 00 00 07 00 68 07 00 68 00 01 07 04 C7 FF 00 0E 00 11 00 07 04 AF 07 00 4E 07 04 A0 07 01 BF 07 04 B9 00 00 00 00 07 00 68 00 00 00 00 00 07 00 68 00 00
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
    
    private final ClassConstructorDescriptor createDefaultConstructor() {
        final boolean isAnnotation = this.jClass.isAnnotationType();
        if (this.jClass.isInterface() && !isAnnotation) {
            return null;
        }
        final ClassDescriptor classDescriptor = this.getOwnerDescriptor();
        final JavaClassConstructorDescriptor javaConstructor = JavaClassConstructorDescriptor.createJavaConstructor(classDescriptor, Annotations.Companion.getEMPTY(), true, this.getC().getComponents().getSourceElementFactory().source(this.jClass));
        Intrinsics.checkExpressionValueIsNotNull(javaConstructor, "JavaClassConstructorDesc\u2026.source(jClass)\n        )");
        final JavaClassConstructorDescriptor constructorDescriptor = javaConstructor;
        final List valueParameters = isAnnotation ? this.createAnnotationConstructorParameters(constructorDescriptor) : Collections.emptyList();
        constructorDescriptor.setHasSynthesizedParameterNames(false);
        constructorDescriptor.initialize(valueParameters, this.getConstructorVisibility(classDescriptor));
        constructorDescriptor.setHasStableParameterNames(true);
        constructorDescriptor.setReturnType(classDescriptor.getDefaultType());
        this.getC().getComponents().getJavaResolverCache().recordConstructor(this.jClass, constructorDescriptor);
        return constructorDescriptor;
    }
    
    private final Visibility getConstructorVisibility(final ClassDescriptor classDescriptor) {
        final Visibility visibility2 = classDescriptor.getVisibility();
        Intrinsics.checkExpressionValueIsNotNull(visibility2, "classDescriptor.visibility");
        final Visibility visibility = visibility2;
        if (Intrinsics.areEqual(visibility, JavaVisibilities.PROTECTED_STATIC_VISIBILITY)) {
            final Visibility protected_AND_PACKAGE = JavaVisibilities.PROTECTED_AND_PACKAGE;
            Intrinsics.checkExpressionValueIsNotNull(protected_AND_PACKAGE, "JavaVisibilities.PROTECTED_AND_PACKAGE");
            return protected_AND_PACKAGE;
        }
        return visibility;
    }
    
    private final List<ValueParameterDescriptor> createAnnotationConstructorParameters(final ClassConstructorDescriptorImpl constructor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.jClass:Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;
        //     4: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass.getMethods:()Ljava/util/Collection;
        //     9: astore_2        /* methods */
        //    10: new             Ljava/util/ArrayList;
        //    13: dup            
        //    14: aload_2         /* methods */
        //    15: invokeinterface java/util/Collection.size:()I
        //    20: invokespecial   java/util/ArrayList.<init>:(I)V
        //    23: astore_3        /* result */
        //    24: getstatic       kotlin/reflect/jvm/internal/impl/load/java/components/TypeUsage.COMMON:Lkotlin/reflect/jvm/internal/impl/load/java/components/TypeUsage;
        //    27: iconst_1       
        //    28: aconst_null    
        //    29: iconst_2       
        //    30: aconst_null    
        //    31: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolverKt.toAttributes$default:(Lkotlin/reflect/jvm/internal/impl/load/java/components/TypeUsage;ZLkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;ILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;
        //    34: astore          attr
        //    36: aload_2         /* methods */
        //    37: checkcast       Ljava/lang/Iterable;
        //    40: astore          $this$partition$iv
        //    42: iconst_0       
        //    43: istore          $i$f$partition
        //    45: new             Ljava/util/ArrayList;
        //    48: dup            
        //    49: invokespecial   java/util/ArrayList.<init>:()V
        //    52: astore          first$iv
        //    54: new             Ljava/util/ArrayList;
        //    57: dup            
        //    58: invokespecial   java/util/ArrayList.<init>:()V
        //    61: astore          second$iv
        //    63: aload           $this$partition$iv
        //    65: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    70: astore          12
        //    72: aload           12
        //    74: invokeinterface java/util/Iterator.hasNext:()Z
        //    79: ifeq            139
        //    82: aload           12
        //    84: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    89: astore          element$iv
        //    91: aload           element$iv
        //    93: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod;
        //    96: astore          it
        //    98: iconst_0       
        //    99: istore          $i$a$-partition-LazyJavaClassMemberScope$createAnnotationConstructorParameters$1
        //   101: aload           it
        //   103: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   108: getstatic       kotlin/reflect/jvm/internal/impl/load/java/JvmAnnotationNames.DEFAULT_ANNOTATION_MEMBER_NAME:Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   111: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   114: ifeq            128
        //   117: aload           first$iv
        //   119: aload           element$iv
        //   121: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   124: pop            
        //   125: goto            136
        //   128: aload           second$iv
        //   130: aload           element$iv
        //   132: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   135: pop            
        //   136: goto            72
        //   139: new             Lkotlin/Pair;
        //   142: dup            
        //   143: aload           first$iv
        //   145: aload           second$iv
        //   147: invokespecial   kotlin/Pair.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   150: astore          7
        //   152: aload           7
        //   154: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //   157: checkcast       Ljava/util/List;
        //   160: astore          5
        //   162: aload           7
        //   164: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //   167: checkcast       Ljava/util/List;
        //   170: astore          otherMethods
        //   172: aload           methodsNamedValue
        //   174: invokeinterface java/util/List.size:()I
        //   179: iconst_1       
        //   180: if_icmpgt       187
        //   183: iconst_1       
        //   184: goto            188
        //   187: iconst_0       
        //   188: istore          7
        //   190: iconst_0       
        //   191: istore          8
        //   193: getstatic       kotlin/_Assertions.ENABLED:Z
        //   196: ifeq            245
        //   199: iload           7
        //   201: ifne            245
        //   204: iconst_0       
        //   205: istore          $i$a$-assert-LazyJavaClassMemberScope$createAnnotationConstructorParameters$2
        //   207: new             Ljava/lang/StringBuilder;
        //   210: dup            
        //   211: invokespecial   java/lang/StringBuilder.<init>:()V
        //   214: ldc_w           "There can't be more than one method named 'value' in annotation class: "
        //   217: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   220: aload_0         /* this */
        //   221: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.jClass:Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;
        //   224: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   227: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   230: astore          null
        //   232: new             Ljava/lang/AssertionError;
        //   235: dup            
        //   236: aload           9
        //   238: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   241: checkcast       Ljava/lang/Throwable;
        //   244: athrow         
        //   245: aload           methodsNamedValue
        //   247: invokestatic    kotlin/collections/CollectionsKt.firstOrNull:(Ljava/util/List;)Ljava/lang/Object;
        //   250: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod;
        //   253: astore          methodNamedValue
        //   255: aload           methodNamedValue
        //   257: ifnull          390
        //   260: aload           methodNamedValue
        //   262: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod.getReturnType:()Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;
        //   267: astore          parameterNamedValueJavaType
        //   269: aload           parameterNamedValueJavaType
        //   271: instanceof      Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaArrayType;
        //   274: ifeq            327
        //   277: new             Lkotlin/Pair;
        //   280: dup            
        //   281: aload_0         /* this */
        //   282: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getC:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //   285: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getTypeResolver:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver;
        //   288: aload           parameterNamedValueJavaType
        //   290: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaArrayType;
        //   293: aload           attr
        //   295: iconst_1       
        //   296: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver.transformArrayType:(Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaArrayType;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;Z)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   299: aload_0         /* this */
        //   300: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getC:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //   303: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getTypeResolver:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver;
        //   306: aload           parameterNamedValueJavaType
        //   308: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaArrayType;
        //   311: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaArrayType.getComponentType:()Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;
        //   316: aload           attr
        //   318: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver.transformJavaType:(Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   321: invokespecial   kotlin/Pair.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   324: goto            349
        //   327: new             Lkotlin/Pair;
        //   330: dup            
        //   331: aload_0         /* this */
        //   332: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getC:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //   335: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getTypeResolver:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver;
        //   338: aload           parameterNamedValueJavaType
        //   340: aload           attr
        //   342: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver.transformJavaType:(Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   345: aconst_null    
        //   346: invokespecial   kotlin/Pair.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   349: astore          11
        //   351: aload           11
        //   353: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //   356: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   359: astore          9
        //   361: aload           11
        //   363: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //   366: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   369: astore          varargType
        //   371: aload_0         /* this */
        //   372: aload_3         /* result */
        //   373: checkcast       Ljava/util/List;
        //   376: aload_1         /* constructor */
        //   377: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //   380: iconst_0       
        //   381: aload           methodNamedValue
        //   383: aload           parameterType
        //   385: aload           varargType
        //   387: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.addAnnotationValueParameter:(Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;ILkotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //   390: aload           methodNamedValue
        //   392: ifnull          399
        //   395: iconst_1       
        //   396: goto            400
        //   399: iconst_0       
        //   400: istore          startIndex
        //   402: iconst_0       
        //   403: istore          9
        //   405: aload           otherMethods
        //   407: checkcast       Ljava/lang/Iterable;
        //   410: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   415: astore          11
        //   417: aload           11
        //   419: invokeinterface java/util/Iterator.hasNext:()Z
        //   424: ifeq            488
        //   427: aload           11
        //   429: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   434: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod;
        //   437: astore          method
        //   439: aload_0         /* this */
        //   440: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getC:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //   443: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getTypeResolver:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver;
        //   446: aload           method
        //   448: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod.getReturnType:()Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;
        //   453: aload           attr
        //   455: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver.transformJavaType:(Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   458: astore          parameterType
        //   460: aload_0         /* this */
        //   461: aload_3         /* result */
        //   462: checkcast       Ljava/util/List;
        //   465: aload_1         /* constructor */
        //   466: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //   469: iload           index
        //   471: iload           startIndex
        //   473: iadd           
        //   474: aload           method
        //   476: aload           parameterType
        //   478: aconst_null    
        //   479: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.addAnnotationValueParameter:(Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;ILkotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //   482: iinc            index, 1
        //   485: goto            417
        //   488: aload_3         /* result */
        //   489: checkcast       Ljava/util/List;
        //   492: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl;)Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;>;
        //    StackMapTable: 00 0E FF 00 48 00 0D 07 00 02 07 04 FD 00 07 01 16 07 05 31 00 00 00 00 00 07 01 16 07 01 16 07 00 70 00 00 FC 00 37 07 01 5E FA 00 07 FA 00 02 FF 00 2F 00 07 07 00 02 07 04 FD 00 07 01 16 07 05 31 07 01 23 07 01 23 00 00 40 01 38 FF 00 51 00 09 07 00 02 07 04 FD 00 07 01 16 07 05 31 00 07 01 23 07 01 48 07 05 5C 00 00 FF 00 15 00 08 07 00 02 07 04 FD 00 07 01 16 07 05 31 00 07 01 23 07 01 48 00 01 07 05 39 28 FA 00 08 40 01 FF 00 10 00 0C 07 00 02 07 04 FD 00 07 01 16 07 05 31 00 00 00 01 01 00 07 00 70 00 00 FF 00 46 00 04 00 00 00 07 01 16 00 00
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
    
    private final void addAnnotationValueParameter(@NotNull final List<ValueParameterDescriptor> $this$addAnnotationValueParameter, final ConstructorDescriptor constructor, final int index, final JavaMethod method, final KotlinType returnType, final KotlinType varargElementType) {
        List<ValueParameterDescriptorImpl> list = (List<ValueParameterDescriptorImpl>)$this$addAnnotationValueParameter;
        final CallableDescriptor containingDeclaration = constructor;
        final ValueParameterDescriptor original = null;
        int index2 = index;
        final Annotations empty = Annotations.Companion.getEMPTY();
        final Name name = method.getName();
        KotlinType notNullable;
        final KotlinType value = notNullable = TypeUtils.makeNotNullable(returnType);
        Intrinsics.checkExpressionValueIsNotNull(value, "TypeUtils.makeNotNullable(returnType)");
        final boolean hasAnnotationParameterDefaultValue = method.getHasAnnotationParameterDefaultValue();
        final boolean isCrossinline = false;
        final boolean isNoinline = false;
        KotlinType varargElementType2;
        if (varargElementType != null) {
            final KotlinType kotlinType = value;
            final KotlinType it = varargElementType;
            final int n = 0;
            final KotlinType notNullable2 = TypeUtils.makeNotNullable(it);
            list = (List<ValueParameterDescriptorImpl>)$this$addAnnotationValueParameter;
            index2 = index;
            notNullable = kotlinType;
            varargElementType2 = notNullable2;
        }
        else {
            varargElementType2 = null;
        }
        list.add(new ValueParameterDescriptorImpl(containingDeclaration, original, index2, empty, name, notNullable, hasAnnotationParameterDefaultValue, isCrossinline, isNoinline, varargElementType2, this.getC().getComponents().getSourceElementFactory().source(method)));
    }
    
    @Nullable
    @Override
    protected ReceiverParameterDescriptor getDispatchReceiverParameter() {
        return DescriptorUtils.getDispatchReceiverParameterIfNeeded(this.getOwnerDescriptor());
    }
    
    @Nullable
    @Override
    public ClassifierDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        this.recordLookup(name, location);
        return this.nestedClasses.invoke(name);
    }
    
    @NotNull
    @Override
    public Collection<SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        this.recordLookup(name, location);
        return super.getContributedFunctions(name, location);
    }
    
    @NotNull
    @Override
    public Collection<PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        this.recordLookup(name, location);
        return super.getContributedVariables(name, location);
    }
    
    @NotNull
    @Override
    protected Set<Name> computeClassNames(@NotNull final DescriptorKindFilter kindFilter, @Nullable final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(kindFilter, "kindFilter");
        return SetsKt___SetsKt.plus((Set<? extends Name>)this.nestedClassIndex.invoke(), (Iterable<? extends Name>)this.enumEntryIndex.invoke().keySet());
    }
    
    @NotNull
    @Override
    protected Set<Name> computePropertyNames(@NotNull final DescriptorKindFilter kindFilter, @Nullable final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(kindFilter, "kindFilter");
        if (this.jClass.isAnnotationType()) {
            return this.getFunctionNames();
        }
        final LinkedHashSet result = new LinkedHashSet((Collection<? extends E>)this.getDeclaredMemberIndex().invoke().getFieldNames());
        final TypeConstructor typeConstructor = this.getOwnerDescriptor().getTypeConstructor();
        Intrinsics.checkExpressionValueIsNotNull(typeConstructor, "ownerDescriptor.typeConstructor");
        final Collection<KotlinType> supertypes = typeConstructor.getSupertypes();
        Intrinsics.checkExpressionValueIsNotNull(supertypes, "ownerDescriptor.typeConstructor.supertypes");
        final Iterable $this$flatMapTo$iv = supertypes;
        final int $i$f$flatMapTo = 0;
        for (final Object element$iv : $this$flatMapTo$iv) {
            final KotlinType supertype = (KotlinType)element$iv;
            final int n = 0;
            final Iterable list$iv = supertype.getMemberScope().getVariableNames();
            CollectionsKt__MutableCollectionsKt.addAll((Collection<? super Object>)result, (Iterable<?>)list$iv);
        }
        return result;
    }
    
    @Override
    public void recordLookup(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        UtilsKt.record(this.getC().getComponents().getLookupTracker(), location, this.getOwnerDescriptor(), name);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Lazy Java member scope for " + this.jClass.getFqName();
    }
    
    @NotNull
    @Override
    protected ClassDescriptor getOwnerDescriptor() {
        return this.ownerDescriptor;
    }
    
    public LazyJavaClassMemberScope(@NotNull final LazyJavaResolverContext c, @NotNull final ClassDescriptor ownerDescriptor, @NotNull final JavaClass jClass) {
        Intrinsics.checkParameterIsNotNull(c, "c");
        Intrinsics.checkParameterIsNotNull(ownerDescriptor, "ownerDescriptor");
        Intrinsics.checkParameterIsNotNull(jClass, "jClass");
        super(c);
        this.ownerDescriptor = ownerDescriptor;
        this.jClass = jClass;
        this.constructors = c.getStorageManager().createLazyValue((Function0<? extends List<ClassConstructorDescriptor>>)new LazyJavaClassMemberScope$constructors.LazyJavaClassMemberScope$constructors$1(this, c));
        this.nestedClassIndex = c.getStorageManager().createLazyValue((Function0<? extends Set<Name>>)new LazyJavaClassMemberScope$nestedClassIndex.LazyJavaClassMemberScope$nestedClassIndex$1(this));
        this.enumEntryIndex = c.getStorageManager().createLazyValue((Function0<? extends Map<Name, JavaField>>)new LazyJavaClassMemberScope$enumEntryIndex.LazyJavaClassMemberScope$enumEntryIndex$1(this));
        this.nestedClasses = c.getStorageManager().createMemoizedFunctionWithNullableValues((Function1<? super Name, ? extends ClassDescriptorBase>)new LazyJavaClassMemberScope$nestedClasses.LazyJavaClassMemberScope$nestedClasses$1(this, c));
    }
}

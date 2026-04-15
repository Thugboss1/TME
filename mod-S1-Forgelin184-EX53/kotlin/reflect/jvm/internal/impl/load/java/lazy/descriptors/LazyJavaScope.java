// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindExclude;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import java.util.LinkedHashSet;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaValueParameter;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolverKt;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;

public abstract class LazyJavaScope extends MemberScopeImpl
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final NotNullLazyValue<Collection<DeclarationDescriptor>> allDescriptors;
    @NotNull
    private final NotNullLazyValue<DeclaredMemberIndex> declaredMemberIndex;
    private final MemoizedFunctionToNotNull<Name, Collection<SimpleFunctionDescriptor>> functions;
    private final NotNullLazyValue functionNamesLazy$delegate;
    private final NotNullLazyValue propertyNamesLazy$delegate;
    private final NotNullLazyValue classNamesLazy$delegate;
    private final MemoizedFunctionToNotNull<Name, List<PropertyDescriptor>> properties;
    @NotNull
    private final LazyJavaResolverContext c;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LazyJavaScope.class), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LazyJavaScope.class), "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LazyJavaScope.class), "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;")) };
    }
    
    @NotNull
    protected abstract DeclarationDescriptor getOwnerDescriptor();
    
    @NotNull
    protected final NotNullLazyValue<DeclaredMemberIndex> getDeclaredMemberIndex() {
        return this.declaredMemberIndex;
    }
    
    @NotNull
    protected abstract DeclaredMemberIndex computeMemberIndex();
    
    protected abstract void computeNonDeclaredFunctions(@NotNull final Collection<SimpleFunctionDescriptor> p0, @NotNull final Name p1);
    
    @Nullable
    protected abstract ReceiverParameterDescriptor getDispatchReceiverParameter();
    
    protected boolean isVisibleAsFunction(@NotNull final JavaMethodDescriptor $this$isVisibleAsFunction) {
        Intrinsics.checkParameterIsNotNull($this$isVisibleAsFunction, "$this$isVisibleAsFunction");
        return true;
    }
    
    @NotNull
    protected abstract MethodSignatureData resolveMethodSignature(@NotNull final JavaMethod p0, @NotNull final List<? extends TypeParameterDescriptor> p1, @NotNull final KotlinType p2, @NotNull final List<? extends ValueParameterDescriptor> p3);
    
    @NotNull
    protected final JavaMethodDescriptor resolveMethodToFunctionDescriptor(@NotNull final JavaMethod method) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "method"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope.c:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    10: aload_1         /* method */
        //    11: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationOwner;
        //    14: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaAnnotationsKt.resolveAnnotations:(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationOwner;)Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    17: astore_2        /* annotations */
        //    18: aload_0         /* this */
        //    19: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope.getOwnerDescriptor:()Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    22: aload_2         /* annotations */
        //    23: aload_1         /* method */
        //    24: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //    29: aload_0         /* this */
        //    30: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope.c:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    33: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //    36: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getSourceElementFactory:()Lkotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElementFactory;
        //    39: aload_1         /* method */
        //    40: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaElement;
        //    43: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElementFactory.source:(Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaElement;)Lkotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElement;
        //    48: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //    51: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor.createJavaMethod:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;)Lkotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor;
        //    54: dup            
        //    55: ldc             "JavaMethodDescriptor.cre\u2026.source(method)\n        )"
        //    57: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    60: astore_3        /* functionDescriptorImpl */
        //    61: aload_0         /* this */
        //    62: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope.c:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    65: aload_3         /* functionDescriptorImpl */
        //    66: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    69: aload_1         /* method */
        //    70: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaTypeParameterListOwner;
        //    73: iconst_0       
        //    74: iconst_4       
        //    75: aconst_null    
        //    76: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/lazy/ContextKt.childForMethod$default:(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaTypeParameterListOwner;IILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    79: astore          c
        //    81: aload_1         /* method */
        //    82: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod.getTypeParameters:()Ljava/util/List;
        //    87: checkcast       Ljava/lang/Iterable;
        //    90: astore          $this$map$iv
        //    92: iconst_0       
        //    93: istore          $i$f$map
        //    95: aload           $this$map$iv
        //    97: astore          8
        //    99: new             Ljava/util/ArrayList;
        //   102: dup            
        //   103: aload           $this$map$iv
        //   105: bipush          10
        //   107: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   110: invokespecial   java/util/ArrayList.<init>:(I)V
        //   113: checkcast       Ljava/util/Collection;
        //   116: astore          destination$iv$iv
        //   118: iconst_0       
        //   119: istore          $i$f$mapTo
        //   121: aload           $this$mapTo$iv$iv
        //   123: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   128: astore          11
        //   130: aload           11
        //   132: invokeinterface java/util/Iterator.hasNext:()Z
        //   137: ifeq            197
        //   140: aload           11
        //   142: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   147: astore          item$iv$iv
        //   149: aload           destination$iv$iv
        //   151: aload           item$iv$iv
        //   153: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaTypeParameter;
        //   156: astore          13
        //   158: astore          15
        //   160: iconst_0       
        //   161: istore          $i$a$-map-LazyJavaScope$resolveMethodToFunctionDescriptor$methodTypeParameters$1
        //   163: aload           c
        //   165: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getTypeParameterResolver:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/TypeParameterResolver;
        //   168: aload           p
        //   170: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/lazy/TypeParameterResolver.resolveTypeParameter:(Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaTypeParameter;)Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   175: dup            
        //   176: ifnonnull       182
        //   179: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //   182: astore          16
        //   184: aload           15
        //   186: aload           16
        //   188: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   193: pop            
        //   194: goto            130
        //   197: aload           destination$iv$iv
        //   199: checkcast       Ljava/util/List;
        //   202: astore          methodTypeParameters
        //   204: aload_0         /* this */
        //   205: aload           c
        //   207: aload_3         /* functionDescriptorImpl */
        //   208: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   211: aload_1         /* method */
        //   212: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod.getValueParameters:()Ljava/util/List;
        //   217: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope.resolveValueParameters:(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$ResolvedValueParameters;
        //   220: astore          valueParameters
        //   222: aload_0         /* this */
        //   223: aload_1         /* method */
        //   224: aload           c
        //   226: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope.computeMethodReturnType:(Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   229: astore          returnType
        //   231: aload_0         /* this */
        //   232: aload_1         /* method */
        //   233: aload           methodTypeParameters
        //   235: aload           returnType
        //   237: aload           valueParameters
        //   239: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$ResolvedValueParameters.getDescriptors:()Ljava/util/List;
        //   242: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope.resolveMethodSignature:(Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod;Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/List;)Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$MethodSignatureData;
        //   245: astore          effectiveSignature
        //   247: aload_3         /* functionDescriptorImpl */
        //   248: aload           effectiveSignature
        //   250: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$MethodSignatureData.getReceiverType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   253: dup            
        //   254: ifnull          298
        //   257: astore          9
        //   259: astore          15
        //   261: iconst_0       
        //   262: istore          10
        //   264: iconst_0       
        //   265: istore          11
        //   267: aload           9
        //   269: astore          it
        //   271: iconst_0       
        //   272: istore          $i$a$-let-LazyJavaScope$resolveMethodToFunctionDescriptor$1
        //   274: aload_3         /* functionDescriptorImpl */
        //   275: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   278: aload           it
        //   280: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
        //   283: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.getEMPTY:()Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   286: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory.createExtensionReceiverParameterForCallable:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;)Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   289: astore          16
        //   291: aload           15
        //   293: aload           16
        //   295: goto            300
        //   298: pop            
        //   299: aconst_null    
        //   300: aload_0         /* this */
        //   301: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope.getDispatchReceiverParameter:()Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   304: aload           effectiveSignature
        //   306: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$MethodSignatureData.getTypeParameters:()Ljava/util/List;
        //   309: aload           effectiveSignature
        //   311: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$MethodSignatureData.getValueParameters:()Ljava/util/List;
        //   314: aload           effectiveSignature
        //   316: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$MethodSignatureData.getReturnType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   319: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/Modality.Companion:Lkotlin/reflect/jvm/internal/impl/descriptors/Modality$Companion;
        //   322: aload_1         /* method */
        //   323: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod.isAbstract:()Z
        //   328: aload_1         /* method */
        //   329: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod.isFinal:()Z
        //   334: ifne            341
        //   337: iconst_1       
        //   338: goto            342
        //   341: iconst_0       
        //   342: invokevirtual   kotlin/reflect/jvm/internal/impl/descriptors/Modality$Companion.convertFromFlags:(ZZ)Lkotlin/reflect/jvm/internal/impl/descriptors/Modality;
        //   345: aload_1         /* method */
        //   346: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod.getVisibility:()Lkotlin/reflect/jvm/internal/impl/descriptors/Visibility;
        //   351: aload           effectiveSignature
        //   353: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$MethodSignatureData.getReceiverType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   356: ifnull          379
        //   359: getstatic       kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor.ORIGINAL_VALUE_PARAMETER_FOR_EXTENSION_RECEIVER:Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor$UserDataKey;
        //   362: aload           valueParameters
        //   364: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$ResolvedValueParameters.getDescriptors:()Ljava/util/List;
        //   367: invokestatic    kotlin/collections/CollectionsKt.first:(Ljava/util/List;)Ljava/lang/Object;
        //   370: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   373: invokestatic    kotlin/collections/MapsKt.mapOf:(Lkotlin/Pair;)Ljava/util/Map;
        //   376: goto            382
        //   379: invokestatic    kotlin/collections/MapsKt.emptyMap:()Ljava/util/Map;
        //   382: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor.initialize:(Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;Ljava/util/List;Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/descriptors/Modality;Lkotlin/reflect/jvm/internal/impl/descriptors/Visibility;Ljava/util/Map;)Lkotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl;
        //   385: pop            
        //   386: aload_3         /* functionDescriptorImpl */
        //   387: aload           effectiveSignature
        //   389: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$MethodSignatureData.getHasStableParameterNames:()Z
        //   392: aload           valueParameters
        //   394: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$ResolvedValueParameters.getHasSynthesizedNames:()Z
        //   397: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor.setParameterNamesStatus:(ZZ)V
        //   400: aload           effectiveSignature
        //   402: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$MethodSignatureData.getErrors:()Ljava/util/List;
        //   405: checkcast       Ljava/util/Collection;
        //   408: astore          9
        //   410: iconst_0       
        //   411: istore          10
        //   413: aload           9
        //   415: invokeinterface java/util/Collection.isEmpty:()Z
        //   420: ifne            427
        //   423: iconst_1       
        //   424: goto            428
        //   427: iconst_0       
        //   428: ifeq            453
        //   431: aload           c
        //   433: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //   436: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getSignaturePropagator:()Lkotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator;
        //   439: aload_3         /* functionDescriptorImpl */
        //   440: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   443: aload           effectiveSignature
        //   445: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$MethodSignatureData.getErrors:()Ljava/util/List;
        //   448: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator.reportSignatureErrors:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Ljava/util/List;)V
        //   453: aload_3         /* functionDescriptorImpl */
        //   454: areturn        
        //    StackMapTable: 00 0C FF 00 82 00 0C 07 00 02 07 00 7D 00 07 00 99 07 00 83 00 00 00 00 07 00 BF 00 07 00 C5 00 00 FF 00 33 00 10 07 00 02 07 00 7D 00 07 00 99 07 00 83 00 00 00 00 07 00 BF 00 07 00 C5 00 00 00 07 00 BF 00 01 07 00 DE FF 00 0E 00 0A 07 00 02 07 00 7D 00 07 00 99 07 00 83 00 00 00 00 07 00 BF 00 00 FF 00 64 00 09 07 00 02 07 00 7D 00 07 00 99 07 00 83 00 07 00 0A 00 07 00 07 00 02 07 00 99 07 01 10 FF 00 01 00 09 07 00 02 07 00 7D 00 07 00 99 07 00 83 00 07 00 0A 00 07 00 07 00 02 07 00 99 07 01 12 FF 00 28 00 09 00 07 00 7D 00 07 00 99 07 00 83 00 07 00 0A 00 07 00 07 00 08 07 00 99 07 01 12 07 01 12 07 00 E4 07 00 E4 07 01 10 07 01 26 01 FF 00 00 00 09 00 07 00 7D 00 07 00 99 07 00 83 00 07 00 0A 00 07 00 07 00 09 07 00 99 07 01 12 07 01 12 07 00 E4 07 00 E4 07 01 10 07 01 26 01 01 FF 00 24 00 09 00 00 00 07 00 99 07 00 83 00 07 00 0A 00 07 00 07 00 08 07 00 99 07 01 12 07 01 12 07 00 E4 07 00 E4 07 01 10 07 01 1B 07 01 44 FF 00 02 00 09 00 00 00 07 00 99 07 00 83 00 07 00 0A 00 07 00 07 00 09 07 00 99 07 01 12 07 01 12 07 00 E4 07 00 E4 07 01 10 07 01 1B 07 01 44 07 01 4A FF 00 2C 00 09 00 00 00 07 00 99 07 00 83 00 00 00 07 00 07 00 00 40 01 FF 00 18 00 04 00 00 00 07 00 99 00 00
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
    protected final KotlinType computeMethodReturnType(@NotNull final JavaMethod method, @NotNull final LazyJavaResolverContext c) {
        Intrinsics.checkParameterIsNotNull(method, "method");
        Intrinsics.checkParameterIsNotNull(c, "c");
        final boolean annotationMethod = method.getContainingClass().isAnnotationType();
        final JavaTypeAttributes returnTypeAttrs = JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, annotationMethod, null, 2, null);
        return c.getTypeResolver().transformJavaType(method.getReturnType(), returnTypeAttrs);
    }
    
    @NotNull
    protected final ResolvedValueParameters resolveValueParameters(@NotNull final LazyJavaResolverContext c, @NotNull final FunctionDescriptor function, @NotNull final List<? extends JavaValueParameter> jValueParameters) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "c"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* function */
        //     8: ldc_w           "function"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_3         /* jValueParameters */
        //    15: ldc_w           "jValueParameters"
        //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    21: iconst_0       
        //    22: istore          synthesizedNames
        //    24: iconst_0       
        //    25: istore          6
        //    27: new             Ljava/util/LinkedHashSet;
        //    30: dup            
        //    31: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    34: checkcast       Ljava/util/Set;
        //    37: astore          usedNames
        //    39: aload_3         /* jValueParameters */
        //    40: checkcast       Ljava/lang/Iterable;
        //    43: invokestatic    kotlin/collections/CollectionsKt.withIndex:(Ljava/lang/Iterable;)Ljava/lang/Iterable;
        //    46: astore          $this$map$iv
        //    48: iconst_0       
        //    49: istore          $i$f$map
        //    51: aload           $this$map$iv
        //    53: astore          9
        //    55: new             Ljava/util/ArrayList;
        //    58: dup            
        //    59: aload           $this$map$iv
        //    61: bipush          10
        //    63: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    66: invokespecial   java/util/ArrayList.<init>:(I)V
        //    69: checkcast       Ljava/util/Collection;
        //    72: astore          destination$iv$iv
        //    74: iconst_0       
        //    75: istore          $i$f$mapTo
        //    77: aload           $this$mapTo$iv$iv
        //    79: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    84: astore          12
        //    86: aload           12
        //    88: invokeinterface java/util/Iterator.hasNext:()Z
        //    93: ifeq            602
        //    96: aload           12
        //    98: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   103: astore          item$iv$iv
        //   105: aload           destination$iv$iv
        //   107: aload           item$iv$iv
        //   109: checkcast       Lkotlin/collections/IndexedValue;
        //   112: astore          14
        //   114: astore          26
        //   116: iconst_0       
        //   117: istore          $i$a$-map-LazyJavaScope$resolveValueParameters$descriptors$1
        //   119: aload           $dstr$index$javaParameter
        //   121: invokevirtual   kotlin/collections/IndexedValue.component1:()I
        //   124: istore          index
        //   126: aload           $dstr$index$javaParameter
        //   128: invokevirtual   kotlin/collections/IndexedValue.component2:()Ljava/lang/Object;
        //   131: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaValueParameter;
        //   134: astore          javaParameter
        //   136: aload_1         /* c */
        //   137: aload           javaParameter
        //   139: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationOwner;
        //   142: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaAnnotationsKt.resolveAnnotations:(Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationOwner;)Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   145: astore          annotations
        //   147: getstatic       kotlin/reflect/jvm/internal/impl/load/java/components/TypeUsage.COMMON:Lkotlin/reflect/jvm/internal/impl/load/java/components/TypeUsage;
        //   150: iconst_0       
        //   151: aconst_null    
        //   152: iconst_3       
        //   153: aconst_null    
        //   154: invokestatic    kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolverKt.toAttributes$default:(Lkotlin/reflect/jvm/internal/impl/load/java/components/TypeUsage;ZLkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;ILjava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;
        //   157: astore          typeUsage
        //   159: aload           annotations
        //   161: getstatic       kotlin/reflect/jvm/internal/impl/load/java/JvmAnnotationNames.PARAMETER_NAME_FQ_NAME:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   164: dup            
        //   165: ldc_w           "JvmAnnotationNames.PARAMETER_NAME_FQ_NAME"
        //   168: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   171: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.findAnnotation:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //   176: dup            
        //   177: ifnull          219
        //   180: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.firstArgument:(Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   183: dup            
        //   184: ifnull          219
        //   187: astore          $this$safeAs$iv
        //   189: iconst_0       
        //   190: istore          $i$f$safeAs
        //   192: aload           $this$safeAs$iv
        //   194: dup            
        //   195: instanceof      Lkotlin/reflect/jvm/internal/impl/resolve/constants/StringValue;
        //   198: ifne            203
        //   201: pop            
        //   202: aconst_null    
        //   203: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/constants/StringValue;
        //   206: dup            
        //   207: ifnull          219
        //   210: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/constants/StringValue.getValue:()Ljava/lang/Object;
        //   213: checkcast       Ljava/lang/String;
        //   216: goto            221
        //   219: pop            
        //   220: aconst_null    
        //   221: astore          parameterName
        //   223: aload           javaParameter
        //   225: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaValueParameter.isVararg:()Z
        //   230: ifeq            330
        //   233: aload           javaParameter
        //   235: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaValueParameter.getType:()Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;
        //   240: dup            
        //   241: instanceof      Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaArrayType;
        //   244: ifne            249
        //   247: pop            
        //   248: aconst_null    
        //   249: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaArrayType;
        //   252: dup            
        //   253: ifnull          259
        //   256: goto            292
        //   259: pop            
        //   260: new             Ljava/lang/AssertionError;
        //   263: dup            
        //   264: new             Ljava/lang/StringBuilder;
        //   267: dup            
        //   268: invokespecial   java/lang/StringBuilder.<init>:()V
        //   271: ldc_w           "Vararg parameter should be an array: "
        //   274: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   277: aload           javaParameter
        //   279: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   282: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   285: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   288: checkcast       Ljava/lang/Throwable;
        //   291: athrow         
        //   292: astore          paramType
        //   294: aload_1         /* c */
        //   295: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getTypeResolver:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver;
        //   298: aload           paramType
        //   300: aload           typeUsage
        //   302: iconst_1       
        //   303: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver.transformArrayType:(Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaArrayType;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;Z)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   306: astore          outType
        //   308: aload           outType
        //   310: aload_1         /* c */
        //   311: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getModule:()Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
        //   314: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor.getBuiltIns:()Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //   319: aload           outType
        //   321: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getArrayElementType:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   324: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   327: goto            350
        //   330: aload_1         /* c */
        //   331: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getTypeResolver:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver;
        //   334: aload           javaParameter
        //   336: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaValueParameter.getType:()Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;
        //   341: aload           typeUsage
        //   343: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver.transformJavaType:(Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;Lkotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   346: aconst_null    
        //   347: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   350: astore          25
        //   352: aload           25
        //   354: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //   357: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   360: astore          20
        //   362: aload           25
        //   364: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //   367: checkcast       Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   370: astore          varargElementType
        //   372: aload_2         /* function */
        //   373: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   378: invokevirtual   kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
        //   381: ldc_w           "equals"
        //   384: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   387: ifeq            429
        //   390: aload_3         /* jValueParameters */
        //   391: invokeinterface java/util/List.size:()I
        //   396: iconst_1       
        //   397: if_icmpne       429
        //   400: aload_1         /* c */
        //   401: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getModule:()Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
        //   404: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor.getBuiltIns:()Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //   409: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getNullableAnyType:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   412: aload           outType
        //   414: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   417: ifeq            429
        //   420: ldc_w           "other"
        //   423: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   426: goto            532
        //   429: aload           parameterName
        //   431: ifnull          482
        //   434: aload           parameterName
        //   436: checkcast       Ljava/lang/CharSequence;
        //   439: astore          23
        //   441: iconst_0       
        //   442: istore          24
        //   444: aload           23
        //   446: invokeinterface java/lang/CharSequence.length:()I
        //   451: ifle            458
        //   454: iconst_1       
        //   455: goto            459
        //   458: iconst_0       
        //   459: ifeq            482
        //   462: aload           usedNames
        //   464: aload           parameterName
        //   466: invokeinterface java/util/Set.add:(Ljava/lang/Object;)Z
        //   471: ifeq            482
        //   474: aload           parameterName
        //   476: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   479: goto            532
        //   482: aload           javaParameter
        //   484: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaValueParameter.getName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   489: astore          javaName
        //   491: aload           javaName
        //   493: ifnonnull       499
        //   496: iconst_1       
        //   497: istore          synthesizedNames
        //   499: aload           javaName
        //   501: dup            
        //   502: ifnull          508
        //   505: goto            532
        //   508: pop            
        //   509: new             Ljava/lang/StringBuilder;
        //   512: dup            
        //   513: invokespecial   java/lang/StringBuilder.<init>:()V
        //   516: bipush          112
        //   518: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   521: iload           index
        //   523: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   526: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   529: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   532: dup            
        //   533: ldc_w           "if (function.name.asStri\u2026(\"p$index\")\n            }"
        //   536: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   539: astore          name
        //   541: new             Lkotlin/reflect/jvm/internal/impl/descriptors/impl/ValueParameterDescriptorImpl;
        //   544: dup            
        //   545: aload_2         /* function */
        //   546: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   549: aconst_null    
        //   550: iload           index
        //   552: aload           annotations
        //   554: aload           name
        //   556: aload           outType
        //   558: iconst_0       
        //   559: iconst_0       
        //   560: iconst_0       
        //   561: aload           varargElementType
        //   563: aload_1         /* c */
        //   564: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //   567: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getSourceElementFactory:()Lkotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElementFactory;
        //   570: aload           javaParameter
        //   572: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaElement;
        //   575: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElementFactory.source:(Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaElement;)Lkotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElement;
        //   580: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //   583: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/impl/ValueParameterDescriptorImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;ILkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/types/KotlinType;ZZZLkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/descriptors/SourceElement;)V
        //   586: nop            
        //   587: astore          27
        //   589: aload           26
        //   591: aload           27
        //   593: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   598: pop            
        //   599: goto            86
        //   602: aload           destination$iv$iv
        //   604: checkcast       Ljava/util/List;
        //   607: checkcast       Ljava/lang/Iterable;
        //   610: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   613: astore          descriptors
        //   615: new             Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$ResolvedValueParameters;
        //   618: dup            
        //   619: aload           descriptors
        //   621: iload           synthesizedNames
        //   623: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$ResolvedValueParameters.<init>:(Ljava/util/List;Z)V
        //   626: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;Ljava/util/List<+Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaValueParameter;>;)Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$ResolvedValueParameters;
        //    StackMapTable: 00 11 FF 00 56 00 0D 00 07 00 83 07 00 E6 07 00 E4 01 07 01 B6 00 00 00 00 07 00 BF 00 07 00 C5 00 00 FF 00 74 00 1B 00 07 00 83 07 00 E6 07 00 E4 01 07 01 B6 00 00 00 00 07 00 BF 00 07 00 C5 00 00 00 01 07 01 C5 07 00 FE 07 01 DB 00 00 00 00 00 00 07 00 BF 00 01 07 01 DD 4F 07 01 E4 41 07 01 E2 FF 00 1B 00 1B 00 07 00 83 07 00 E6 07 00 E4 01 07 01 B6 00 00 00 00 07 00 BF 00 07 00 C5 00 00 00 01 07 01 C5 07 00 FE 07 01 DB 00 00 07 01 E2 00 00 00 07 00 BF 00 01 07 01 EE FF 00 09 00 12 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 01 C5 00 01 07 01 EC FF 00 20 00 1B 00 07 00 83 07 00 E6 07 00 E4 01 07 01 B6 00 00 00 00 07 00 BF 00 07 00 C5 00 00 00 01 07 01 C5 07 00 FE 07 01 DB 00 00 07 01 E2 00 00 00 07 00 BF 00 01 07 01 EC 25 FF 00 13 00 1B 00 07 00 83 07 00 E6 07 00 E4 01 07 01 B6 00 00 00 00 07 00 BF 00 07 00 C5 00 00 00 01 07 01 C5 07 00 FE 00 00 00 07 01 E2 00 00 00 07 00 BF 00 01 07 02 1B FF 00 4E 00 1B 00 07 00 83 07 00 E6 07 00 E4 01 07 01 B6 00 00 00 00 07 00 BF 00 07 00 C5 00 00 00 01 07 01 C5 07 00 FE 00 07 01 10 07 01 10 07 01 E2 00 00 00 07 00 BF 00 00 1C 40 01 FF 00 16 00 1B 00 07 00 83 07 00 E6 07 00 E4 01 07 01 B6 00 00 00 00 07 00 BF 00 07 00 C5 00 00 00 01 07 01 C5 07 00 FE 00 07 01 10 07 01 10 00 00 00 00 07 00 BF 00 00 FF 00 10 00 1B 00 07 00 83 07 00 E6 07 00 E4 01 07 01 B6 00 00 00 00 07 00 BF 00 07 00 C5 00 00 00 01 07 01 C5 07 00 FE 00 07 01 10 07 01 10 00 07 02 21 00 00 07 00 BF 00 00 FF 00 08 00 1B 00 07 00 83 07 00 E6 07 00 E4 01 07 01 B6 00 00 00 00 07 00 BF 00 07 00 C5 00 00 00 01 07 01 C5 07 00 FE 00 07 01 10 07 01 10 00 00 00 00 07 00 BF 00 01 07 02 21 57 07 02 21 FF 00 45 00 0B 00 00 00 00 01 00 00 00 00 00 07 00 BF 00 00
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
    
    private final Set<Name> getFunctionNamesLazy() {
        return StorageKt.getValue((NotNullLazyValue<? extends Set<Name>>)this.functionNamesLazy$delegate, (Object)this, (KProperty<?>)LazyJavaScope.$$delegatedProperties[0]);
    }
    
    private final Set<Name> getPropertyNamesLazy() {
        return StorageKt.getValue((NotNullLazyValue<? extends Set<Name>>)this.propertyNamesLazy$delegate, (Object)this, (KProperty<?>)LazyJavaScope.$$delegatedProperties[1]);
    }
    
    @NotNull
    @Override
    public Set<Name> getFunctionNames() {
        return this.getFunctionNamesLazy();
    }
    
    @NotNull
    @Override
    public Set<Name> getVariableNames() {
        return this.getPropertyNamesLazy();
    }
    
    @NotNull
    @Override
    public Collection<SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        if (!this.getFunctionNames().contains(name)) {
            return (Collection)CollectionsKt__CollectionsKt.emptyList();
        }
        return this.functions.invoke(name);
    }
    
    @NotNull
    protected abstract Set<Name> computeFunctionNames(@NotNull final DescriptorKindFilter p0, @Nullable final Function1<? super Name, Boolean> p1);
    
    protected abstract void computeNonDeclaredProperties(@NotNull final Name p0, @NotNull final Collection<PropertyDescriptor> p1);
    
    @NotNull
    protected abstract Set<Name> computePropertyNames(@NotNull final DescriptorKindFilter p0, @Nullable final Function1<? super Name, Boolean> p1);
    
    private final PropertyDescriptor resolveProperty(final JavaField field) {
        final PropertyDescriptorImpl propertyDescriptor = this.createPropertyDescriptor(field);
        propertyDescriptor.initialize(null, null, null, null);
        final KotlinType propertyType = this.getPropertyType(field);
        propertyDescriptor.setType(propertyType, CollectionsKt__CollectionsKt.emptyList(), this.getDispatchReceiverParameter(), null);
        if (DescriptorUtils.shouldRecordInitializerForProperty(propertyDescriptor, propertyDescriptor.getType())) {
            propertyDescriptor.setCompileTimeInitializer(this.c.getStorageManager().createNullableLazyValue((Function0<? extends ConstantValue<?>>)new LazyJavaScope$resolveProperty.LazyJavaScope$resolveProperty$1(this, field, propertyDescriptor)));
        }
        this.c.getComponents().getJavaResolverCache().recordField(field, propertyDescriptor);
        return propertyDescriptor;
    }
    
    private final PropertyDescriptorImpl createPropertyDescriptor(final JavaField field) {
        final boolean isVar = !field.isFinal();
        final Annotations annotations = LazyJavaAnnotationsKt.resolveAnnotations(this.c, field);
        final JavaPropertyDescriptor create = JavaPropertyDescriptor.create(this.getOwnerDescriptor(), annotations, Modality.FINAL, field.getVisibility(), isVar, field.getName(), this.c.getComponents().getSourceElementFactory().source(field), this.isFinalStatic(field));
        Intrinsics.checkExpressionValueIsNotNull(create, "JavaPropertyDescriptor.c\u2026d.isFinalStatic\n        )");
        return create;
    }
    
    private final boolean isFinalStatic(@NotNull final JavaField $this$isFinalStatic) {
        return $this$isFinalStatic.isFinal() && $this$isFinalStatic.isStatic();
    }
    
    private final KotlinType getPropertyType(final JavaField field) {
        final KotlinType propertyType = this.c.getTypeResolver().transformJavaType(field.getType(), JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, null, 3, null));
        final boolean isNotNullable = (KotlinBuiltIns.isPrimitiveType(propertyType) || KotlinBuiltIns.isString(propertyType)) && this.isFinalStatic(field) && field.getHasConstantNotNullInitializer();
        if (isNotNullable) {
            final KotlinType notNullable = TypeUtils.makeNotNullable(propertyType);
            Intrinsics.checkExpressionValueIsNotNull(notNullable, "TypeUtils.makeNotNullable(propertyType)");
            return notNullable;
        }
        return propertyType;
    }
    
    @NotNull
    @Override
    public Collection<PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        if (!this.getVariableNames().contains(name)) {
            return (Collection)CollectionsKt__CollectionsKt.emptyList();
        }
        return this.properties.invoke(name);
    }
    
    @NotNull
    @Override
    public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(kindFilter, "kindFilter");
        Intrinsics.checkParameterIsNotNull(nameFilter, "nameFilter");
        return this.allDescriptors.invoke();
    }
    
    @NotNull
    protected final List<DeclarationDescriptor> computeDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkParameterIsNotNull(kindFilter, "kindFilter");
        Intrinsics.checkParameterIsNotNull(nameFilter, "nameFilter");
        final NoLookupLocation location = NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS;
        final LinkedHashSet result = new LinkedHashSet();
        if (kindFilter.acceptsKinds(DescriptorKindFilter.Companion.getCLASSIFIERS_MASK())) {
            for (final Name name : this.computeClassNames(kindFilter, nameFilter)) {
                if (nameFilter.invoke(name)) {
                    CollectionsKt.addIfNotNull(result, this.getContributedClassifier(name, location));
                }
            }
        }
        if (kindFilter.acceptsKinds(DescriptorKindFilter.Companion.getFUNCTIONS_MASK()) && !kindFilter.getExcludes().contains(DescriptorKindExclude.NonExtensions.INSTANCE)) {
            for (final Name name : this.computeFunctionNames(kindFilter, nameFilter)) {
                if (nameFilter.invoke(name)) {
                    result.addAll(this.getContributedFunctions(name, location));
                }
            }
        }
        if (kindFilter.acceptsKinds(DescriptorKindFilter.Companion.getVARIABLES_MASK()) && !kindFilter.getExcludes().contains(DescriptorKindExclude.NonExtensions.INSTANCE)) {
            for (final Name name : this.computePropertyNames(kindFilter, nameFilter)) {
                if (nameFilter.invoke(name)) {
                    result.addAll(this.getContributedVariables(name, location));
                }
            }
        }
        return CollectionsKt___CollectionsKt.toList((Iterable<? extends DeclarationDescriptor>)result);
    }
    
    @NotNull
    protected abstract Set<Name> computeClassNames(@NotNull final DescriptorKindFilter p0, @Nullable final Function1<? super Name, Boolean> p1);
    
    @NotNull
    @Override
    public String toString() {
        return "Lazy scope for " + this.getOwnerDescriptor();
    }
    
    @NotNull
    protected final LazyJavaResolverContext getC() {
        return this.c;
    }
    
    public LazyJavaScope(@NotNull final LazyJavaResolverContext c) {
        Intrinsics.checkParameterIsNotNull(c, "c");
        this.c = c;
        this.allDescriptors = (NotNullLazyValue<Collection<DeclarationDescriptor>>)this.c.getStorageManager().createRecursionTolerantLazyValue((Function0<? extends List<Object>>)new LazyJavaScope$allDescriptors.LazyJavaScope$allDescriptors$1(this), CollectionsKt__CollectionsKt.emptyList());
        this.declaredMemberIndex = this.c.getStorageManager().createLazyValue((Function0<? extends DeclaredMemberIndex>)new LazyJavaScope$declaredMemberIndex.LazyJavaScope$declaredMemberIndex$1(this));
        this.functions = this.c.getStorageManager().createMemoizedFunction((Function1<? super Name, ? extends Collection<SimpleFunctionDescriptor>>)new LazyJavaScope$functions.LazyJavaScope$functions$1(this));
        this.functionNamesLazy$delegate = this.c.getStorageManager().createLazyValue((Function0<?>)new LazyJavaScope$functionNamesLazy.LazyJavaScope$functionNamesLazy$2(this));
        this.propertyNamesLazy$delegate = this.c.getStorageManager().createLazyValue((Function0<?>)new LazyJavaScope$propertyNamesLazy.LazyJavaScope$propertyNamesLazy$2(this));
        this.classNamesLazy$delegate = this.c.getStorageManager().createLazyValue((Function0<?>)new LazyJavaScope$classNamesLazy.LazyJavaScope$classNamesLazy$2(this));
        this.properties = this.c.getStorageManager().createMemoizedFunction((Function1<? super Name, ? extends List<PropertyDescriptor>>)new LazyJavaScope$properties.LazyJavaScope$properties$1(this));
    }
    
    protected static final class MethodSignatureData
    {
        @NotNull
        private final KotlinType returnType;
        @Nullable
        private final KotlinType receiverType;
        @NotNull
        private final List<ValueParameterDescriptor> valueParameters;
        @NotNull
        private final List<TypeParameterDescriptor> typeParameters;
        private final boolean hasStableParameterNames;
        @NotNull
        private final List<String> errors;
        
        @NotNull
        public final KotlinType getReturnType() {
            return this.returnType;
        }
        
        @Nullable
        public final KotlinType getReceiverType() {
            return this.receiverType;
        }
        
        @NotNull
        public final List<ValueParameterDescriptor> getValueParameters() {
            return this.valueParameters;
        }
        
        @NotNull
        public final List<TypeParameterDescriptor> getTypeParameters() {
            return this.typeParameters;
        }
        
        public final boolean getHasStableParameterNames() {
            return this.hasStableParameterNames;
        }
        
        @NotNull
        public final List<String> getErrors() {
            return this.errors;
        }
        
        public MethodSignatureData(@NotNull final KotlinType returnType, @Nullable final KotlinType receiverType, @NotNull final List<? extends ValueParameterDescriptor> valueParameters, @NotNull final List<? extends TypeParameterDescriptor> typeParameters, final boolean hasStableParameterNames, @NotNull final List<String> errors) {
            Intrinsics.checkParameterIsNotNull(returnType, "returnType");
            Intrinsics.checkParameterIsNotNull(valueParameters, "valueParameters");
            Intrinsics.checkParameterIsNotNull(typeParameters, "typeParameters");
            Intrinsics.checkParameterIsNotNull(errors, "errors");
            this.returnType = returnType;
            this.receiverType = receiverType;
            this.valueParameters = (List<ValueParameterDescriptor>)valueParameters;
            this.typeParameters = (List<TypeParameterDescriptor>)typeParameters;
            this.hasStableParameterNames = hasStableParameterNames;
            this.errors = errors;
        }
        
        @NotNull
        @Override
        public String toString() {
            return "MethodSignatureData(returnType=" + this.returnType + ", receiverType=" + this.receiverType + ", valueParameters=" + this.valueParameters + ", typeParameters=" + this.typeParameters + ", hasStableParameterNames=" + this.hasStableParameterNames + ", errors=" + this.errors + ")";
        }
        
        @Override
        public int hashCode() {
            final KotlinType returnType = this.returnType;
            final int n = ((returnType != null) ? returnType.hashCode() : 0) * 31;
            final KotlinType receiverType = this.receiverType;
            final int n2 = (n + ((receiverType != null) ? receiverType.hashCode() : 0)) * 31;
            final List<ValueParameterDescriptor> valueParameters = this.valueParameters;
            final int n3 = (n2 + ((valueParameters != null) ? valueParameters.hashCode() : 0)) * 31;
            final List<TypeParameterDescriptor> typeParameters = this.typeParameters;
            final int n4 = (n3 + ((typeParameters != null) ? typeParameters.hashCode() : 0)) * 31;
            int hasStableParameterNames;
            if ((hasStableParameterNames = (this.hasStableParameterNames ? 1 : 0)) != 0) {
                hasStableParameterNames = 1;
            }
            final int n5 = (n4 + hasStableParameterNames) * 31;
            final List<String> errors = this.errors;
            return n5 + ((errors != null) ? errors.hashCode() : 0);
        }
        
        @Override
        public boolean equals(@Nullable final Object o) {
            if (this != o) {
                if (o instanceof MethodSignatureData) {
                    final MethodSignatureData methodSignatureData = (MethodSignatureData)o;
                    if (Intrinsics.areEqual(this.returnType, methodSignatureData.returnType) && Intrinsics.areEqual(this.receiverType, methodSignatureData.receiverType) && Intrinsics.areEqual(this.valueParameters, methodSignatureData.valueParameters) && Intrinsics.areEqual(this.typeParameters, methodSignatureData.typeParameters) && this.hasStableParameterNames == methodSignatureData.hasStableParameterNames && Intrinsics.areEqual(this.errors, methodSignatureData.errors)) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }
    }
    
    protected static final class ResolvedValueParameters
    {
        @NotNull
        private final List<ValueParameterDescriptor> descriptors;
        private final boolean hasSynthesizedNames;
        
        @NotNull
        public final List<ValueParameterDescriptor> getDescriptors() {
            return this.descriptors;
        }
        
        public final boolean getHasSynthesizedNames() {
            return this.hasSynthesizedNames;
        }
        
        public ResolvedValueParameters(@NotNull final List<? extends ValueParameterDescriptor> descriptors, final boolean hasSynthesizedNames) {
            Intrinsics.checkParameterIsNotNull(descriptors, "descriptors");
            this.descriptors = (List<ValueParameterDescriptor>)descriptors;
            this.hasSynthesizedNames = hasSynthesizedNames;
        }
    }
}

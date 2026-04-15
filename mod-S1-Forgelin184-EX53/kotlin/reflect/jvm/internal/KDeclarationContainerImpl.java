// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.components.RuntimeModuleData;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.TypeCastException;
import java.util.ArrayList;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import java.util.Collection;
import kotlin.reflect.jvm.internal.structure.ReflectClassUtilKt;
import org.jetbrains.annotations.NotNull;
import kotlin.text.Regex;
import kotlin.Metadata;
import kotlin.jvm.internal.ClassBasedDeclarationContainer;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\b\b \u0018\u0000 =2\u00020\u0001:\u0003=>?B\u0005¢\u0006\u0002\u0010\u0002J*\u0010\f\u001a\u00020\r2\u0010\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0014\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0014\u0010\u0018\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00192\u0006\u0010\u0010\u001a\u00020\u0011J\u0014\u0010\u001a\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00192\u0006\u0010\u0010\u001a\u00020\u0011J \u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u0013J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0011J\u0018\u0010\"\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010#\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0011J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020 0\u00042\u0006\u0010\u001d\u001a\u00020%H&J\u0012\u0010&\u001a\u0004\u0018\u00010\u00172\u0006\u0010'\u001a\u00020(H&J\"\u0010)\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030*0\u00042\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0004J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00170\u00042\u0006\u0010\u001d\u001a\u00020%H&J\u001a\u00100\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t012\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0014\u00102\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J$\u00103\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00104\u001a\u00020(2\u0006\u00105\u001a\u00020(H\u0002J=\u00106\u001a\u0004\u0018\u00010\u001c*\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\u001d\u001a\u00020\u00112\u0010\u00107\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t082\n\u00109\u001a\u0006\u0012\u0002\b\u00030\tH\u0002¢\u0006\u0002\u0010:J8\u00106\u001a\u0004\u0018\u00010\u001c*\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\u001d\u001a\u00020\u00112\u0010\u00107\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t012\n\u00109\u001a\u0006\u0012\u0002\b\u00030\tH\u0002J(\u0010;\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0019*\u0006\u0012\u0002\b\u00030\t2\u0010\u00107\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t01H\u0002J=\u0010<\u001a\u0004\u0018\u00010\u001c*\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\u001d\u001a\u00020\u00112\u0010\u00107\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t082\n\u00109\u001a\u0006\u0012\u0002\b\u00030\tH\u0002¢\u0006\u0002\u0010:R\u0018\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u0006\u0012\u0002\b\u00030\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006@" }, d2 = { "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "Lkotlin/jvm/internal/ClassBasedDeclarationContainer;", "()V", "constructorDescriptors", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;", "getConstructorDescriptors", "()Ljava/util/Collection;", "methodOwner", "Ljava/lang/Class;", "getMethodOwner", "()Ljava/lang/Class;", "addParametersAndMasks", "", "result", "", "desc", "", "isConstructor", "", "createProperty", "Lkotlin/reflect/jvm/internal/KPropertyImpl;", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "findConstructorBySignature", "Ljava/lang/reflect/Constructor;", "findDefaultConstructor", "findDefaultMethod", "Ljava/lang/reflect/Method;", "name", "isMember", "findFunctionDescriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "signature", "findMethodBySignature", "findPropertyDescriptor", "getFunctions", "Lkotlin/reflect/jvm/internal/impl/name/Name;", "getLocalProperty", "index", "", "getMembers", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "scope", "Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "belonginess", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;", "getProperties", "loadParameterTypes", "", "loadReturnType", "parseType", "begin", "end", "lookupMethod", "parameterTypes", "", "returnType", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Method;", "tryGetConstructor", "tryGetMethod", "Companion", "Data", "MemberBelonginess", "kotlin-reflection" })
public abstract class KDeclarationContainerImpl implements ClassBasedDeclarationContainer
{
    private static final Class<?> DEFAULT_CONSTRUCTOR_MARKER;
    @NotNull
    private static final Regex LOCAL_PROPERTY_SIGNATURE;
    public static final Companion Companion;
    
    @NotNull
    protected Class<?> getMethodOwner() {
        Class<?> clazz;
        if ((clazz = ReflectClassUtilKt.getWrapperByPrimitive(this.getJClass())) == null) {
            clazz = this.getJClass();
        }
        return clazz;
    }
    
    @NotNull
    public abstract Collection<ConstructorDescriptor> getConstructorDescriptors();
    
    @NotNull
    public abstract Collection<PropertyDescriptor> getProperties(@NotNull final Name p0);
    
    @NotNull
    public abstract Collection<FunctionDescriptor> getFunctions(@NotNull final Name p0);
    
    @Nullable
    public abstract PropertyDescriptor getLocalProperty(final int p0);
    
    @NotNull
    protected final Collection<KCallableImpl<?>> getMembers(@NotNull final MemberScope scope, @NotNull final MemberBelonginess belonginess) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "scope"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* belonginess */
        //     7: ldc             "belonginess"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: new             Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$getMembers$visitor$1;
        //    15: dup            
        //    16: aload_0         /* this */
        //    17: invokespecial   kotlin/reflect/jvm/internal/KDeclarationContainerImpl$getMembers$visitor$1.<init>:(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;)V
        //    20: astore_3        /* visitor */
        //    21: aload_1         /* scope */
        //    22: aconst_null    
        //    23: aconst_null    
        //    24: iconst_3       
        //    25: aconst_null    
        //    26: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope$DefaultImpls.getContributedDescriptors$default:(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope;Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/util/Collection;
        //    29: checkcast       Ljava/lang/Iterable;
        //    32: astore          $this$mapNotNull$iv
        //    34: iconst_0       
        //    35: istore          $i$f$mapNotNull
        //    37: aload           $this$mapNotNull$iv
        //    39: astore          6
        //    41: new             Ljava/util/ArrayList;
        //    44: dup            
        //    45: invokespecial   java/util/ArrayList.<init>:()V
        //    48: checkcast       Ljava/util/Collection;
        //    51: astore          destination$iv$iv
        //    53: iconst_0       
        //    54: istore          $i$f$mapNotNullTo
        //    56: aload           $this$mapNotNullTo$iv$iv
        //    58: astore          $this$forEach$iv$iv$iv
        //    60: iconst_0       
        //    61: istore          $i$f$forEach
        //    63: aload           $this$forEach$iv$iv$iv
        //    65: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    70: astore          11
        //    72: aload           11
        //    74: invokeinterface java/util/Iterator.hasNext:()Z
        //    79: ifeq            207
        //    82: aload           11
        //    84: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    89: astore          element$iv$iv$iv
        //    91: aload           element$iv$iv$iv
        //    93: astore          element$iv$iv
        //    95: iconst_0       
        //    96: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //    98: aload           element$iv$iv
        //   100: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   103: astore          descriptor
        //   105: iconst_0       
        //   106: istore          $i$a$-mapNotNull-KDeclarationContainerImpl$getMembers$1
        //   108: aload           descriptor
        //   110: instanceof      Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   113: ifeq            169
        //   116: aload           descriptor
        //   118: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   121: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getVisibility:()Lkotlin/reflect/jvm/internal/impl/descriptors/Visibility;
        //   126: getstatic       kotlin/reflect/jvm/internal/impl/descriptors/Visibilities.INVISIBLE_FAKE:Lkotlin/reflect/jvm/internal/impl/descriptors/Visibility;
        //   129: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   132: iconst_1       
        //   133: ixor           
        //   134: ifeq            169
        //   137: aload_2         /* belonginess */
        //   138: aload           descriptor
        //   140: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   143: invokevirtual   kotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess.accept:(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Z
        //   146: ifeq            169
        //   149: aload           descriptor
        //   151: aload_3         /* visitor */
        //   152: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptorVisitor;
        //   155: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   158: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor.accept:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptorVisitor;Ljava/lang/Object;)Ljava/lang/Object;
        //   163: checkcast       Lkotlin/reflect/jvm/internal/KCallableImpl;
        //   166: goto            170
        //   169: aconst_null    
        //   170: dup            
        //   171: ifnull          202
        //   174: astore          17
        //   176: iconst_0       
        //   177: istore          18
        //   179: iconst_0       
        //   180: istore          19
        //   182: aload           17
        //   184: astore          it$iv$iv
        //   186: iconst_0       
        //   187: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   189: aload           destination$iv$iv
        //   191: aload           it$iv$iv
        //   193: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   198: pop            
        //   199: goto            203
        //   202: pop            
        //   203: nop            
        //   204: goto            72
        //   207: nop            
        //   208: aload           destination$iv$iv
        //   210: checkcast       Ljava/util/List;
        //   213: checkcast       Ljava/lang/Iterable;
        //   216: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   219: checkcast       Ljava/util/Collection;
        //   222: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;)Ljava/util/Collection<Lkotlin/reflect/jvm/internal/KCallableImpl<*>;>;
        //    StackMapTable: 00 06 FF 00 48 00 0C 00 00 07 00 50 07 00 52 00 00 00 07 00 8A 00 00 00 07 00 90 00 00 FB 00 60 40 07 00 BB 5F 07 00 BB 00 FF 00 03 00 08 00 00 00 00 00 00 00 07 00 8A 00 00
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
    
    private final KPropertyImpl<?> createProperty(final PropertyDescriptor descriptor) {
        final ReceiverParameterDescriptor dispatchReceiverParameter = descriptor.getDispatchReceiverParameter();
        boolean b;
        int n2;
        if (dispatchReceiverParameter != null) {
            final ReceiverParameterDescriptor it = dispatchReceiverParameter;
            final int n = 0;
            n2 = ((b = true) ? 1 : 0);
        }
        else {
            n2 = ((b = false) ? 1 : 0);
        }
        final ReceiverParameterDescriptor extensionReceiverParameter = descriptor.getExtensionReceiverParameter();
        int n6;
        if (extensionReceiverParameter != null) {
            final ReceiverParameterDescriptor receiverParameterDescriptor = extensionReceiverParameter;
            final int n3 = b ? 1 : 0;
            final ReceiverParameterDescriptor it = receiverParameterDescriptor;
            final int n4 = 0;
            final int n5 = 1;
            n2 = n3;
            n6 = n5;
        }
        else {
            n6 = 0;
        }
        final int receiverCount = n2 + n6;
        if (descriptor.isVar()) {
            switch (receiverCount) {
                case 0: {
                    return new KMutableProperty0Impl<Object>(this, descriptor);
                }
                case 1: {
                    return new KMutableProperty1Impl<Object, Object>(this, descriptor);
                }
                case 2: {
                    return new KMutableProperty2Impl<Object, Object, Object>(this, descriptor);
                }
            }
        }
        else {
            switch (receiverCount) {
                case 0: {
                    return new KProperty0Impl<Object>(this, descriptor);
                }
                case 1: {
                    return new KProperty1Impl<Object, Object>(this, descriptor);
                }
                case 2: {
                    return new KProperty2Impl<Object, Object, Object>(this, descriptor);
                }
            }
        }
        throw new KotlinReflectionInternalError("Unsupported property: " + descriptor);
    }
    
    @NotNull
    public final PropertyDescriptor findPropertyDescriptor(@NotNull final String name, @NotNull final String signature) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "name"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* signature */
        //     8: ldc_w           "signature"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: getstatic       kotlin/reflect/jvm/internal/KDeclarationContainerImpl.LOCAL_PROPERTY_SIGNATURE:Lkotlin/text/Regex;
        //    17: aload_2         /* signature */
        //    18: checkcast       Ljava/lang/CharSequence;
        //    21: invokevirtual   kotlin/text/Regex.matchEntire:(Ljava/lang/CharSequence;)Lkotlin/text/MatchResult;
        //    24: astore_3        /* match */
        //    25: aload_3         /* match */
        //    26: ifnull          143
        //    29: aload_3         /* match */
        //    30: invokeinterface kotlin/text/MatchResult.getDestructured:()Lkotlin/text/MatchResult$Destructured;
        //    35: astore          5
        //    37: aload           5
        //    39: astore          6
        //    41: iconst_0       
        //    42: istore          7
        //    44: aload           6
        //    46: invokevirtual   kotlin/text/MatchResult$Destructured.getMatch:()Lkotlin/text/MatchResult;
        //    49: invokeinterface kotlin/text/MatchResult.getGroupValues:()Ljava/util/List;
        //    54: iconst_1       
        //    55: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //    60: checkcast       Ljava/lang/String;
        //    63: astore          number
        //    65: aload_0         /* this */
        //    66: aload           number
        //    68: astore          5
        //    70: astore          20
        //    72: iconst_0       
        //    73: istore          6
        //    75: aload           5
        //    77: invokestatic    java/lang/Integer.parseInt:(Ljava/lang/String;)I
        //    80: istore          21
        //    82: aload           20
        //    84: iload           21
        //    86: invokevirtual   kotlin/reflect/jvm/internal/KDeclarationContainerImpl.getLocalProperty:(I)Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //    89: dup            
        //    90: ifnull          96
        //    93: goto            142
        //    96: pop            
        //    97: new             Lkotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //   100: dup            
        //   101: new             Ljava/lang/StringBuilder;
        //   104: dup            
        //   105: invokespecial   java/lang/StringBuilder.<init>:()V
        //   108: ldc_w           "Local property #"
        //   111: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   114: aload           number
        //   116: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   119: ldc_w           " not found in "
        //   122: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   125: aload_0         /* this */
        //   126: invokevirtual   kotlin/reflect/jvm/internal/KDeclarationContainerImpl.getJClass:()Ljava/lang/Class;
        //   129: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   132: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   135: invokespecial   kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   138: checkcast       Ljava/lang/Throwable;
        //   141: athrow         
        //   142: areturn        
        //   143: aload_0         /* this */
        //   144: aload_1         /* name */
        //   145: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   148: dup            
        //   149: ldc_w           "Name.identifier(name)"
        //   152: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   155: invokevirtual   kotlin/reflect/jvm/internal/KDeclarationContainerImpl.getProperties:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection;
        //   158: checkcast       Ljava/lang/Iterable;
        //   161: astore          $this$filter$iv
        //   163: iconst_0       
        //   164: istore          $i$f$filter
        //   166: aload           $this$filter$iv
        //   168: astore          7
        //   170: new             Ljava/util/ArrayList;
        //   173: dup            
        //   174: invokespecial   java/util/ArrayList.<init>:()V
        //   177: checkcast       Ljava/util/Collection;
        //   180: astore          destination$iv$iv
        //   182: iconst_0       
        //   183: istore          $i$f$filterTo
        //   185: aload           $this$filterTo$iv$iv
        //   187: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   192: astore          10
        //   194: aload           10
        //   196: invokeinterface java/util/Iterator.hasNext:()Z
        //   201: ifeq            254
        //   204: aload           10
        //   206: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   211: astore          element$iv$iv
        //   213: aload           element$iv$iv
        //   215: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   218: astore          descriptor
        //   220: iconst_0       
        //   221: istore          $i$a$-filter-KDeclarationContainerImpl$findPropertyDescriptor$properties$1
        //   223: getstatic       kotlin/reflect/jvm/internal/RuntimeTypeMapper.INSTANCE:Lkotlin/reflect/jvm/internal/RuntimeTypeMapper;
        //   226: aload           descriptor
        //   228: invokevirtual   kotlin/reflect/jvm/internal/RuntimeTypeMapper.mapPropertySignature:(Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;)Lkotlin/reflect/jvm/internal/JvmPropertySignature;
        //   231: invokevirtual   kotlin/reflect/jvm/internal/JvmPropertySignature.asString:()Ljava/lang/String;
        //   234: aload_2         /* signature */
        //   235: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   238: ifeq            194
        //   241: aload           destination$iv$iv
        //   243: aload           element$iv$iv
        //   245: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   250: pop            
        //   251: goto            194
        //   254: aload           destination$iv$iv
        //   256: checkcast       Ljava/util/List;
        //   259: astore          properties
        //   261: aload           properties
        //   263: invokeinterface java/util/List.isEmpty:()Z
        //   268: ifeq            322
        //   271: new             Lkotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //   274: dup            
        //   275: new             Ljava/lang/StringBuilder;
        //   278: dup            
        //   279: invokespecial   java/lang/StringBuilder.<init>:()V
        //   282: ldc_w           "Property '"
        //   285: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   288: aload_1         /* name */
        //   289: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   292: ldc_w           "' (JVM signature: "
        //   295: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   298: aload_2         /* signature */
        //   299: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   302: ldc_w           ") not resolved in "
        //   305: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   308: aload_0         /* this */
        //   309: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   312: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   315: invokespecial   kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   318: checkcast       Ljava/lang/Throwable;
        //   321: athrow         
        //   322: aload           properties
        //   324: invokeinterface java/util/List.size:()I
        //   329: iconst_1       
        //   330: if_icmpeq       711
        //   333: aload           properties
        //   335: checkcast       Ljava/lang/Iterable;
        //   338: astore          $this$groupBy$iv
        //   340: iconst_0       
        //   341: istore          $i$f$groupBy
        //   343: aload           $this$groupBy$iv
        //   345: astore          8
        //   347: new             Ljava/util/LinkedHashMap;
        //   350: dup            
        //   351: invokespecial   java/util/LinkedHashMap.<init>:()V
        //   354: checkcast       Ljava/util/Map;
        //   357: astore          destination$iv$iv
        //   359: iconst_0       
        //   360: istore          $i$f$groupByTo
        //   362: aload           $this$groupByTo$iv$iv
        //   364: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   369: astore          11
        //   371: aload           11
        //   373: invokeinterface java/util/Iterator.hasNext:()Z
        //   378: ifeq            482
        //   381: aload           11
        //   383: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   388: astore          element$iv$iv
        //   390: aload           element$iv$iv
        //   392: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   395: astore          it
        //   397: iconst_0       
        //   398: istore          $i$a$-groupBy-KDeclarationContainerImpl$findPropertyDescriptor$mostVisibleProperties$1
        //   400: aload           it
        //   402: invokeinterface kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor.getVisibility:()Lkotlin/reflect/jvm/internal/impl/descriptors/Visibility;
        //   407: astore          key$iv$iv
        //   409: aload           destination$iv$iv
        //   411: astore          $this$getOrPut$iv$iv$iv
        //   413: iconst_0       
        //   414: istore          $i$f$getOrPut
        //   416: aload           $this$getOrPut$iv$iv$iv
        //   418: aload           key$iv$iv
        //   420: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   425: astore          value$iv$iv$iv
        //   427: aload           value$iv$iv$iv
        //   429: ifnonnull       461
        //   432: iconst_0       
        //   433: istore          $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv
        //   435: new             Ljava/util/ArrayList;
        //   438: dup            
        //   439: invokespecial   java/util/ArrayList.<init>:()V
        //   442: astore          answer$iv$iv$iv
        //   444: aload           $this$getOrPut$iv$iv$iv
        //   446: aload           key$iv$iv
        //   448: aload           answer$iv$iv$iv
        //   450: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   455: pop            
        //   456: aload           answer$iv$iv$iv
        //   458: goto            463
        //   461: aload           value$iv$iv$iv
        //   463: nop            
        //   464: checkcast       Ljava/util/List;
        //   467: astore          list$iv$iv
        //   469: aload           list$iv$iv
        //   471: aload           element$iv$iv
        //   473: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   478: pop            
        //   479: goto            371
        //   482: aload           destination$iv$iv
        //   484: nop            
        //   485: getstatic       kotlin/reflect/jvm/internal/KDeclarationContainerImpl$findPropertyDescriptor$mostVisibleProperties$2.INSTANCE:Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$findPropertyDescriptor$mostVisibleProperties$2;
        //   488: checkcast       Ljava/util/Comparator;
        //   491: invokestatic    kotlin/collections/MapsKt.toSortedMap:(Ljava/util/Map;Ljava/util/Comparator;)Ljava/util/SortedMap;
        //   494: invokeinterface java/util/SortedMap.values:()Ljava/util/Collection;
        //   499: dup            
        //   500: ldc_w           "properties\n             \u2026                }).values"
        //   503: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   506: checkcast       Ljava/lang/Iterable;
        //   509: invokestatic    kotlin/collections/CollectionsKt.last:(Ljava/lang/Iterable;)Ljava/lang/Object;
        //   512: checkcast       Ljava/util/List;
        //   515: astore          mostVisibleProperties
        //   517: aload           mostVisibleProperties
        //   519: invokeinterface java/util/List.size:()I
        //   524: iconst_1       
        //   525: if_icmpne       544
        //   528: aload           mostVisibleProperties
        //   530: dup            
        //   531: ldc_w           "mostVisibleProperties"
        //   534: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   537: invokestatic    kotlin/collections/CollectionsKt.first:(Ljava/util/List;)Ljava/lang/Object;
        //   540: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   543: areturn        
        //   544: aload_0         /* this */
        //   545: aload_1         /* name */
        //   546: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   549: dup            
        //   550: ldc_w           "Name.identifier(name)"
        //   553: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   556: invokevirtual   kotlin/reflect/jvm/internal/KDeclarationContainerImpl.getProperties:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection;
        //   559: checkcast       Ljava/lang/Iterable;
        //   562: ldc_w           "\n"
        //   565: checkcast       Ljava/lang/CharSequence;
        //   568: aconst_null    
        //   569: aconst_null    
        //   570: iconst_0       
        //   571: aconst_null    
        //   572: getstatic       kotlin/reflect/jvm/internal/KDeclarationContainerImpl$findPropertyDescriptor$allMembers$1.INSTANCE:Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$findPropertyDescriptor$allMembers$1;
        //   575: checkcast       Lkotlin/jvm/functions/Function1;
        //   578: bipush          30
        //   580: aconst_null    
        //   581: invokestatic    kotlin/collections/CollectionsKt.joinToString$default:(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
        //   584: astore          allMembers
        //   586: new             Ljava/lang/StringBuilder;
        //   589: dup            
        //   590: invokespecial   java/lang/StringBuilder.<init>:()V
        //   593: ldc_w           "Property '"
        //   596: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   599: aload_1         /* name */
        //   600: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   603: ldc_w           "' (JVM signature: "
        //   606: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   609: aload_2         /* signature */
        //   610: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   613: ldc_w           ") not resolved in "
        //   616: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   619: aload_0         /* this */
        //   620: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   623: bipush          58
        //   625: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   628: aload           allMembers
        //   630: checkcast       Ljava/lang/CharSequence;
        //   633: astore          7
        //   635: astore          22
        //   637: iconst_0       
        //   638: istore          8
        //   640: aload           7
        //   642: invokeinterface java/lang/CharSequence.length:()I
        //   647: ifne            654
        //   650: iconst_1       
        //   651: goto            655
        //   654: iconst_0       
        //   655: istore          23
        //   657: aload           22
        //   659: iload           23
        //   661: ifeq            670
        //   664: ldc_w           " no members found"
        //   667: goto            690
        //   670: new             Ljava/lang/StringBuilder;
        //   673: dup            
        //   674: invokespecial   java/lang/StringBuilder.<init>:()V
        //   677: bipush          10
        //   679: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   682: aload           allMembers
        //   684: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   687: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   690: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   693: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   696: astore          24
        //   698: new             Lkotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //   701: dup            
        //   702: aload           24
        //   704: invokespecial   kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   707: checkcast       Ljava/lang/Throwable;
        //   710: athrow         
        //   711: aload           properties
        //   713: invokestatic    kotlin/collections/CollectionsKt.single:(Ljava/util/List;)Ljava/lang/Object;
        //   716: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   719: areturn        
        //    StackMapTable: 00 10 FF 00 60 00 05 07 00 02 00 00 00 07 01 3F 00 01 07 00 DE FF 00 2D 00 00 00 01 07 00 DE FE 00 00 07 00 02 07 01 3F 07 01 3F FF 00 32 00 0B 07 00 02 07 01 3F 07 01 3F 00 00 00 00 00 07 00 8A 00 07 00 90 00 00 F9 00 3B FF 00 43 00 05 07 00 02 07 01 3F 07 01 3F 00 07 00 C1 00 00 FF 00 30 00 0C 07 00 02 07 01 3F 07 01 3F 00 00 00 00 00 00 07 01 78 00 07 00 90 00 00 FF 00 59 00 13 07 00 02 07 01 3F 07 01 3F 00 00 00 00 00 00 07 01 78 00 07 00 90 07 00 04 00 00 00 00 00 07 00 04 00 00 FF 00 01 00 0D 07 00 02 07 01 3F 07 01 3F 00 00 00 00 00 00 07 01 78 00 07 00 90 07 00 04 00 01 07 00 04 F8 00 12 FF 00 3D 00 03 07 00 02 07 01 3F 07 01 3F 00 00 FF 00 6D 00 17 00 00 00 00 00 00 07 01 3F 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 01 04 00 00 40 01 FF 00 0E 00 07 00 00 00 00 00 00 07 01 3F 00 01 07 01 04 FF 00 13 00 00 00 02 07 01 04 07 01 3F FF 00 14 00 05 00 00 00 00 07 00 C1 00 00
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
    public final FunctionDescriptor findFunctionDescriptor(@NotNull final String name, @NotNull final String signature) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "name"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* signature */
        //     8: ldc_w           "signature"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_1         /* name */
        //    15: ldc_w           "<init>"
        //    18: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    21: ifeq            40
        //    24: aload_0         /* this */
        //    25: invokevirtual   kotlin/reflect/jvm/internal/KDeclarationContainerImpl.getConstructorDescriptors:()Ljava/util/Collection;
        //    28: checkcast       Ljava/lang/Iterable;
        //    31: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //    34: checkcast       Ljava/util/Collection;
        //    37: goto            55
        //    40: aload_0         /* this */
        //    41: aload_1         /* name */
        //    42: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //    45: dup            
        //    46: ldc_w           "Name.identifier(name)"
        //    49: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    52: invokevirtual   kotlin/reflect/jvm/internal/KDeclarationContainerImpl.getFunctions:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection;
        //    55: astore_3        /* members */
        //    56: aload_3         /* members */
        //    57: checkcast       Ljava/lang/Iterable;
        //    60: astore          $this$filter$iv
        //    62: iconst_0       
        //    63: istore          $i$f$filter
        //    65: aload           $this$filter$iv
        //    67: astore          7
        //    69: new             Ljava/util/ArrayList;
        //    72: dup            
        //    73: invokespecial   java/util/ArrayList.<init>:()V
        //    76: checkcast       Ljava/util/Collection;
        //    79: astore          destination$iv$iv
        //    81: iconst_0       
        //    82: istore          $i$f$filterTo
        //    84: aload           $this$filterTo$iv$iv
        //    86: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    91: astore          10
        //    93: aload           10
        //    95: invokeinterface java/util/Iterator.hasNext:()Z
        //   100: ifeq            153
        //   103: aload           10
        //   105: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   110: astore          element$iv$iv
        //   112: aload           element$iv$iv
        //   114: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   117: astore          descriptor
        //   119: iconst_0       
        //   120: istore          $i$a$-filter-KDeclarationContainerImpl$findFunctionDescriptor$functions$1
        //   122: getstatic       kotlin/reflect/jvm/internal/RuntimeTypeMapper.INSTANCE:Lkotlin/reflect/jvm/internal/RuntimeTypeMapper;
        //   125: aload           descriptor
        //   127: invokevirtual   kotlin/reflect/jvm/internal/RuntimeTypeMapper.mapSignature:(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lkotlin/reflect/jvm/internal/JvmFunctionSignature;
        //   130: invokevirtual   kotlin/reflect/jvm/internal/JvmFunctionSignature.asString:()Ljava/lang/String;
        //   133: aload_2         /* signature */
        //   134: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   137: ifeq            93
        //   140: aload           destination$iv$iv
        //   142: aload           element$iv$iv
        //   144: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   149: pop            
        //   150: goto            93
        //   153: aload           destination$iv$iv
        //   155: checkcast       Ljava/util/List;
        //   158: astore          functions
        //   160: aload           functions
        //   162: invokeinterface java/util/List.size:()I
        //   167: iconst_1       
        //   168: if_icmpeq       324
        //   171: aload_3         /* members */
        //   172: checkcast       Ljava/lang/Iterable;
        //   175: ldc_w           "\n"
        //   178: checkcast       Ljava/lang/CharSequence;
        //   181: aconst_null    
        //   182: aconst_null    
        //   183: iconst_0       
        //   184: aconst_null    
        //   185: getstatic       kotlin/reflect/jvm/internal/KDeclarationContainerImpl$findFunctionDescriptor$allMembers$1.INSTANCE:Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$findFunctionDescriptor$allMembers$1;
        //   188: checkcast       Lkotlin/jvm/functions/Function1;
        //   191: bipush          30
        //   193: aconst_null    
        //   194: invokestatic    kotlin/collections/CollectionsKt.joinToString$default:(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
        //   197: astore          allMembers
        //   199: new             Ljava/lang/StringBuilder;
        //   202: dup            
        //   203: invokespecial   java/lang/StringBuilder.<init>:()V
        //   206: ldc_w           "Function '"
        //   209: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   212: aload_1         /* name */
        //   213: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   216: ldc_w           "' (JVM signature: "
        //   219: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   222: aload_2         /* signature */
        //   223: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   226: ldc_w           ") not resolved in "
        //   229: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   232: aload_0         /* this */
        //   233: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   236: bipush          58
        //   238: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   241: aload           allMembers
        //   243: checkcast       Ljava/lang/CharSequence;
        //   246: astore          6
        //   248: astore          16
        //   250: iconst_0       
        //   251: istore          7
        //   253: aload           6
        //   255: invokeinterface java/lang/CharSequence.length:()I
        //   260: ifne            267
        //   263: iconst_1       
        //   264: goto            268
        //   267: iconst_0       
        //   268: istore          17
        //   270: aload           16
        //   272: iload           17
        //   274: ifeq            283
        //   277: ldc_w           " no members found"
        //   280: goto            303
        //   283: new             Ljava/lang/StringBuilder;
        //   286: dup            
        //   287: invokespecial   java/lang/StringBuilder.<init>:()V
        //   290: bipush          10
        //   292: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   295: aload           allMembers
        //   297: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   300: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   303: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   306: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   309: astore          18
        //   311: new             Lkotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //   314: dup            
        //   315: aload           18
        //   317: invokespecial   kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   320: checkcast       Ljava/lang/Throwable;
        //   323: athrow         
        //   324: aload           functions
        //   326: invokestatic    kotlin/collections/CollectionsKt.single:(Ljava/util/List;)Ljava/lang/Object;
        //   329: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   332: areturn        
        //    StackMapTable: 00 09 28 4E 07 00 8A FF 00 25 00 0B 07 00 02 07 01 3F 07 01 3F 07 00 8A 00 00 00 00 07 00 8A 00 07 00 90 00 00 F9 00 3B FF 00 71 00 11 00 00 00 00 00 07 01 3F 00 00 00 00 00 00 00 00 00 00 07 01 04 00 00 40 01 FF 00 0E 00 06 00 00 00 00 00 07 01 3F 00 01 07 01 04 FF 00 13 00 00 00 02 07 01 04 07 01 3F FF 00 14 00 05 00 00 00 00 07 00 C1 00 00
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
    
    private final Method lookupMethod(@NotNull final Class<?> $this$lookupMethod, final String name, final List<? extends Class<?>> parameterTypes, final Class<?> returnType) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_1         /* $this$lookupMethod */
        //     2: aload_2         /* name */
        //     3: aload_3         /* parameterTypes */
        //     4: checkcast       Ljava/util/Collection;
        //     7: astore          5
        //     9: astore          12
        //    11: astore          11
        //    13: astore          10
        //    15: iconst_0       
        //    16: istore          $i$f$toTypedArray
        //    18: aload           $this$toTypedArray$iv
        //    20: astore          thisCollection$iv
        //    22: aload           thisCollection$iv
        //    24: iconst_0       
        //    25: anewarray       Ljava/lang/Class;
        //    28: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //    33: dup            
        //    34: ifnonnull       48
        //    37: new             Lkotlin/TypeCastException;
        //    40: dup            
        //    41: ldc_w           "null cannot be cast to non-null type kotlin.Array<T>"
        //    44: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //    47: athrow         
        //    48: astore          13
        //    50: aload           10
        //    52: aload           11
        //    54: aload           12
        //    56: aload           13
        //    58: checkcast       [Ljava/lang/Class;
        //    61: aload           returnType
        //    63: invokespecial   kotlin/reflect/jvm/internal/KDeclarationContainerImpl.lookupMethod:(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Method;
        //    66: dup            
        //    67: ifnull          88
        //    70: astore          5
        //    72: iconst_0       
        //    73: istore          6
        //    75: iconst_0       
        //    76: istore          7
        //    78: aload           5
        //    80: astore          it
        //    82: iconst_0       
        //    83: istore          $i$a$-let-KDeclarationContainerImpl$lookupMethod$1
        //    85: aload           it
        //    87: areturn        
        //    88: pop            
        //    89: aload_1         /* $this$lookupMethod */
        //    90: invokevirtual   java/lang/Class.isInterface:()Z
        //    93: ifeq            186
        //    96: aload_0         /* this */
        //    97: ldc             Ljava/lang/Object;.class
        //    99: aload_2         /* name */
        //   100: aload_3         /* parameterTypes */
        //   101: checkcast       Ljava/util/Collection;
        //   104: astore          5
        //   106: astore          12
        //   108: astore          11
        //   110: astore          10
        //   112: iconst_0       
        //   113: istore          $i$f$toTypedArray
        //   115: aload           $this$toTypedArray$iv
        //   117: astore          thisCollection$iv
        //   119: aload           thisCollection$iv
        //   121: iconst_0       
        //   122: anewarray       Ljava/lang/Class;
        //   125: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   130: dup            
        //   131: ifnonnull       145
        //   134: new             Lkotlin/TypeCastException;
        //   137: dup            
        //   138: ldc_w           "null cannot be cast to non-null type kotlin.Array<T>"
        //   141: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   144: athrow         
        //   145: astore          13
        //   147: aload           10
        //   149: aload           11
        //   151: aload           12
        //   153: aload           13
        //   155: checkcast       [Ljava/lang/Class;
        //   158: aload           returnType
        //   160: invokespecial   kotlin/reflect/jvm/internal/KDeclarationContainerImpl.lookupMethod:(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Method;
        //   163: dup            
        //   164: ifnull          185
        //   167: astore          5
        //   169: iconst_0       
        //   170: istore          6
        //   172: iconst_0       
        //   173: istore          7
        //   175: aload           5
        //   177: astore          it
        //   179: iconst_0       
        //   180: istore          $i$a$-let-KDeclarationContainerImpl$lookupMethod$2
        //   182: aload           it
        //   184: areturn        
        //   185: pop            
        //   186: aconst_null    
        //   187: areturn        
        //    Signature:
        //  (Ljava/lang/Class<*>;Ljava/lang/String;Ljava/util/List<+Ljava/lang/Class<*>;>;Ljava/lang/Class<*>;)Ljava/lang/reflect/Method;
        //    StackMapTable: 00 05 FF 00 30 00 0D 07 00 02 07 00 6B 07 01 3F 07 00 C1 07 00 6B 00 00 00 00 00 07 00 02 07 00 6B 07 01 3F 00 01 07 01 EF FF 00 27 00 05 07 00 02 07 00 6B 07 01 3F 07 00 C1 07 00 6B 00 01 07 01 F5 FF 00 38 00 0D 00 00 00 00 07 00 6B 00 00 00 00 00 07 00 02 07 00 6B 07 01 3F 00 01 07 01 EF FF 00 27 00 00 00 01 07 01 F5 00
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
    
    private final Method lookupMethod(@NotNull final Class<?> $this$lookupMethod, final String name, final Class<?>[] parameterTypes, final Class<?> returnType) {
        final Method tryGetMethod = this.tryGetMethod($this$lookupMethod, name, parameterTypes, returnType);
        if (tryGetMethod != null) {
            final Method it = tryGetMethod;
            final int n = 0;
            return it;
        }
        final Class superclass = $this$lookupMethod.getSuperclass();
        if (superclass != null) {
            final Method lookupMethod = this.lookupMethod(superclass, name, parameterTypes, returnType);
            if (lookupMethod != null) {
                final Method it = lookupMethod;
                final int n2 = 0;
                return it;
            }
        }
        for (final Class clazz : $this$lookupMethod.getInterfaces()) {
            final Class superInterface = clazz;
            Intrinsics.checkExpressionValueIsNotNull(clazz, "superInterface");
            final Method lookupMethod2 = this.lookupMethod(clazz, name, parameterTypes, returnType);
            if (lookupMethod2 != null) {
                final Method it2 = lookupMethod2;
                final int n3 = 0;
                return it2;
            }
        }
        return null;
    }
    
    private final Method tryGetMethod(@NotNull final Class<?> $this$tryGetMethod, final String name, final Class<?>[] parameterTypes, final Class<?> returnType) {
        Object o2;
        try {
            final Method declaredMethod;
            final Method result = declaredMethod = $this$tryGetMethod.getDeclaredMethod(name, (Class[])Arrays.copyOf(parameterTypes, parameterTypes.length));
            Intrinsics.checkExpressionValueIsNotNull(declaredMethod, "result");
            Object o = null;
            Label_0173: {
                if (Intrinsics.areEqual(declaredMethod.getReturnType(), returnType)) {
                    o = result;
                }
                else {
                    final Method[] declaredMethods = $this$tryGetMethod.getDeclaredMethods();
                    Intrinsics.checkExpressionValueIsNotNull(declaredMethods, "declaredMethods");
                    final Object[] $this$firstOrNull$iv = declaredMethods;
                    final int $i$f$firstOrNull = 0;
                    for (final Method method : $this$firstOrNull$iv) {
                        final Object element$iv = method;
                        final int n = 0;
                        final Method value = method;
                        Intrinsics.checkExpressionValueIsNotNull(value, "method");
                        boolean b = false;
                        Label_0158: {
                            if (Intrinsics.areEqual(value.getName(), name) && Intrinsics.areEqual(method.getReturnType(), returnType)) {
                                final Class<?>[] parameterTypes2 = method.getParameterTypes();
                                if (parameterTypes2 == null) {
                                    Intrinsics.throwNpe();
                                }
                                if (Arrays.equals(parameterTypes2, parameterTypes)) {
                                    b = true;
                                    break Label_0158;
                                }
                            }
                            b = false;
                        }
                        if (b) {
                            o = element$iv;
                            break Label_0173;
                        }
                    }
                    o = null;
                }
            }
            o2 = o;
        }
        catch (final NoSuchMethodException e) {
            o2 = null;
        }
        return (Method)o2;
    }
    
    private final Constructor<?> tryGetConstructor(@NotNull final Class<?> $this$tryGetConstructor, final List<? extends Class<?>> parameterTypes) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_1         /* $this$tryGetConstructor */
        //     2: aload_2         /* parameterTypes */
        //     3: checkcast       Ljava/util/Collection;
        //     6: astore_3       
        //     7: astore          6
        //     9: iconst_0       
        //    10: istore          $i$f$toTypedArray
        //    12: aload_3         /* $this$toTypedArray$iv */
        //    13: astore          thisCollection$iv
        //    15: aload           thisCollection$iv
        //    17: iconst_0       
        //    18: anewarray       Ljava/lang/Class;
        //    21: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //    26: dup            
        //    27: ifnonnull       41
        //    30: new             Lkotlin/TypeCastException;
        //    33: dup            
        //    34: ldc_w           "null cannot be cast to non-null type kotlin.Array<T>"
        //    37: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //    40: athrow         
        //    41: astore          7
        //    43: aload           6
        //    45: aload           7
        //    47: checkcast       [Ljava/lang/Class;
        //    50: dup            
        //    51: arraylength    
        //    52: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
        //    55: checkcast       [Ljava/lang/Class;
        //    58: invokevirtual   java/lang/Class.getDeclaredConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //    61: astore_3       
        //    62: goto            69
        //    65: astore          e
        //    67: aconst_null    
        //    68: astore_3       
        //    69: aload_3        
        //    70: areturn        
        //    Signature:
        //  (Ljava/lang/Class<*>;Ljava/util/List<+Ljava/lang/Class<*>;>;)Ljava/lang/reflect/Constructor<*>;
        //    StackMapTable: 00 03 FF 00 29 00 07 00 00 00 00 00 00 07 00 6B 00 01 07 01 EF FF 00 17 00 00 00 01 07 02 10 FF 00 03 00 04 00 00 00 07 02 43 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  0      62     65     69     Ljava/lang/NoSuchMethodException;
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
    
    @Nullable
    public final Method findMethodBySignature(@NotNull final String name, @NotNull final String desc) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(desc, "desc");
        if (Intrinsics.areEqual(name, "<init>")) {
            return null;
        }
        return this.lookupMethod(this.getMethodOwner(), name, this.loadParameterTypes(desc), this.loadReturnType(desc));
    }
    
    @Nullable
    public final Method findDefaultMethod(@NotNull final String name, @NotNull final String desc, final boolean isMember) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(desc, "desc");
        if (Intrinsics.areEqual(name, "<init>")) {
            return null;
        }
        final ArrayList parameterTypes = new ArrayList();
        if (isMember) {
            parameterTypes.add(this.getJClass());
        }
        this.addParametersAndMasks(parameterTypes, desc, false);
        return this.lookupMethod(this.getMethodOwner(), name + "$default", parameterTypes, this.loadReturnType(desc));
    }
    
    @Nullable
    public final Constructor<?> findConstructorBySignature(@NotNull final String desc) {
        Intrinsics.checkParameterIsNotNull(desc, "desc");
        return this.tryGetConstructor(this.getJClass(), this.loadParameterTypes(desc));
    }
    
    @Nullable
    public final Constructor<?> findDefaultConstructor(@NotNull final String desc) {
        Intrinsics.checkParameterIsNotNull(desc, "desc");
        final Class<?> jClass = this.getJClass();
        final ArrayList list = new ArrayList();
        final Class<?> clazz = jClass;
        final ArrayList list2 = list;
        final Class<?> $this$tryGetConstructor = clazz;
        final ArrayList parameterTypes = list2;
        final int n = 0;
        this.addParametersAndMasks(parameterTypes, desc, true);
        return this.tryGetConstructor($this$tryGetConstructor, list2);
    }
    
    private final void addParametersAndMasks(final List<Class<?>> result, final String desc, final boolean isConstructor) {
        final List valueParameters = this.loadParameterTypes(desc);
        result.addAll(valueParameters);
        for (int n = (valueParameters.size() + 32 - 1) / 32, i = 0; i < n; ++i) {
            final int it = i;
            final int n2 = 0;
            final Class<Integer> type = Integer.TYPE;
            Intrinsics.checkExpressionValueIsNotNull(type, "Integer.TYPE");
            result.add(type);
        }
        final Class<?> value = isConstructor ? KDeclarationContainerImpl.DEFAULT_CONSTRUCTOR_MARKER : Object.class;
        Intrinsics.checkExpressionValueIsNotNull(value, "if (isConstructor) DEFAU\u2026RKER else Any::class.java");
        result.add(value);
    }
    
    private final List<Class<?>> loadParameterTypes(final String desc) {
        final ArrayList result = new ArrayList();
        int end;
        for (int begin = 1; desc.charAt(begin) != ')'; begin = end) {
            for (end = begin; desc.charAt(end) == '['; ++end) {}
            final char char1 = desc.charAt(end);
            if (StringsKt__StringsKt.contains$default("VZCBSIFJD", char1, false, 2, null)) {
                ++end;
            }
            else {
                if (char1 != 'L') {
                    throw new KotlinReflectionInternalError("Unknown type prefix in the method signature: " + desc);
                }
                end = StringsKt__StringsKt.indexOf$default(desc, ';', begin, false, 4, null) + 1;
            }
            result.add(this.parseType(desc, begin, end));
        }
        return result;
    }
    
    private final Class<?> parseType(final String desc, final int begin, final int end) {
        Class<?> clazz = null;
        switch (desc.charAt(begin)) {
            case 'L': {
                final ClassLoader safeClassLoader = ReflectClassUtilKt.getSafeClassLoader(this.getJClass());
                final int n = begin + 1;
                final int n2 = end - 1;
                final ClassLoader classLoader = safeClassLoader;
                if (desc == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                final String substring = desc.substring(n, n2);
                Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.Strin\u2026ing(startIndex, endIndex)");
                Intrinsics.checkExpressionValueIsNotNull(clazz = classLoader.loadClass(StringsKt__StringsJVMKt.replace$default(substring, '/', '.', false, 4, null)), "jClass.safeClassLoader.l\u2026d - 1).replace('/', '.'))");
                break;
            }
            case '[': {
                clazz = ReflectClassUtilKt.createArrayType(this.parseType(desc, begin + 1, end));
                break;
            }
            case 'V': {
                Intrinsics.checkExpressionValueIsNotNull(clazz = Void.TYPE, "Void.TYPE");
                break;
            }
            case 'Z': {
                clazz = Boolean.TYPE;
                break;
            }
            case 'C': {
                clazz = Character.TYPE;
                break;
            }
            case 'B': {
                clazz = Byte.TYPE;
                break;
            }
            case 'S': {
                clazz = Short.TYPE;
                break;
            }
            case 'I': {
                clazz = Integer.TYPE;
                break;
            }
            case 'F': {
                clazz = Float.TYPE;
                break;
            }
            case 'J': {
                clazz = Long.TYPE;
                break;
            }
            case 'D': {
                clazz = Double.TYPE;
                break;
            }
            default: {
                throw new KotlinReflectionInternalError("Unknown type prefix in the method signature: " + desc);
            }
        }
        return clazz;
    }
    
    private final Class<?> loadReturnType(final String desc) {
        return this.parseType(desc, StringsKt__StringsKt.indexOf$default(desc, ')', 0, false, 6, null) + 1, desc.length());
    }
    
    static {
        Companion = new Companion(null);
        DEFAULT_CONSTRUCTOR_MARKER = Class.forName("kotlin.jvm.internal.DefaultConstructorMarker");
        LOCAL_PROPERTY_SIGNATURE = new Regex("<v#(\\d+)>");
    }
    
    public static final /* synthetic */ Regex access$getLOCAL_PROPERTY_SIGNATURE$cp() {
        return KDeclarationContainerImpl.LOCAL_PROPERTY_SIGNATURE;
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b¦\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t" }, d2 = { "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$Data;", "", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;)V", "moduleData", "Lkotlin/reflect/jvm/internal/components/RuntimeModuleData;", "getModuleData", "()Lkotlin/reflect/jvm/internal/components/RuntimeModuleData;", "moduleData$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "kotlin-reflection" })
    public abstract class Data
    {
        static final /* synthetic */ KProperty[] $$delegatedProperties;
        @NotNull
        private final ReflectProperties.LazySoftVal moduleData$delegate;
        
        static {
            $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Data.class), "moduleData", "getModuleData()Lkotlin/reflect/jvm/internal/components/RuntimeModuleData;")) };
        }
        
        @NotNull
        public final RuntimeModuleData getModuleData() {
            return (RuntimeModuleData)this.moduleData$delegate.getValue(this, Data.$$delegatedProperties[0]);
        }
        
        public Data() {
            this.moduleData$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)new KDeclarationContainerImpl$Data$moduleData.KDeclarationContainerImpl$Data$moduleData$2(this));
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0084\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t" }, d2 = { "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;", "", "(Ljava/lang/String;I)V", "accept", "", "member", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "DECLARED", "INHERITED", "kotlin-reflection" })
    protected enum MemberBelonginess
    {
        DECLARED, 
        INHERITED;
        
        public final boolean accept(@NotNull final CallableMemberDescriptor member) {
            Intrinsics.checkParameterIsNotNull(member, "member");
            final CallableMemberDescriptor.Kind kind = member.getKind();
            Intrinsics.checkExpressionValueIsNotNull(kind, "member.kind");
            return kind.isReal() == (this == MemberBelonginess.DECLARED);
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u0012\u0012\u0002\b\u0003 \u0005*\b\u0012\u0002\b\u0003\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n" }, d2 = { "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$Companion;", "", "()V", "DEFAULT_CONSTRUCTOR_MARKER", "Ljava/lang/Class;", "kotlin.jvm.PlatformType", "LOCAL_PROPERTY_SIGNATURE", "Lkotlin/text/Regex;", "getLOCAL_PROPERTY_SIGNATURE$kotlin_reflection", "()Lkotlin/text/Regex;", "kotlin-reflection" })
    public static final class Companion
    {
        @NotNull
        public final Regex getLOCAL_PROPERTY_SIGNATURE$kotlin_reflection() {
            return KDeclarationContainerImpl.access$getLOCAL_PROPERTY_SIGNATURE$cp();
        }
        
        private Companion() {
        }
    }
}

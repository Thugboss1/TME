// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Map;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;

public abstract class DeserializedMemberScope extends MemberScopeImpl
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final Map<Name, byte[]> functionProtosBytes;
    private final Map<Name, byte[]> propertyProtosBytes;
    private final Map<Name, byte[]> typeAliasBytes;
    private final MemoizedFunctionToNotNull<Name, Collection<SimpleFunctionDescriptor>> functions;
    private final MemoizedFunctionToNotNull<Name, Collection<PropertyDescriptor>> properties;
    private final MemoizedFunctionToNullable<Name, TypeAliasDescriptor> typeAliasByName;
    private final NotNullLazyValue functionNamesLazy$delegate;
    private final NotNullLazyValue variableNamesLazy$delegate;
    @NotNull
    private final NotNullLazyValue classNames$delegate;
    @NotNull
    private final DeserializationContext c;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DeserializedMemberScope.class), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DeserializedMemberScope.class), "variableNamesLazy", "getVariableNamesLazy()Ljava/util/Set;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DeserializedMemberScope.class), "classNames", "getClassNames$deserialization()Ljava/util/Set;")) };
    }
    
    private final Map<Name, byte[]> packToByteArray(@NotNull final Map<Name, ? extends Collection<? extends AbstractMessageLite>> $this$packToByteArray) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_2        /* $this$mapValues$iv */
        //     2: iconst_0       
        //     3: istore_3        /* $i$f$mapValues */
        //     4: aload_2         /* $this$mapValues$iv */
        //     5: astore          4
        //     7: new             Ljava/util/LinkedHashMap;
        //    10: dup            
        //    11: aload_2         /* $this$mapValues$iv */
        //    12: invokeinterface java/util/Map.size:()I
        //    17: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //    20: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //    23: checkcast       Ljava/util/Map;
        //    26: astore          destination$iv$iv
        //    28: iconst_0       
        //    29: istore          $i$f$mapValuesTo
        //    31: aload           $this$mapValuesTo$iv$iv
        //    33: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //    38: checkcast       Ljava/lang/Iterable;
        //    41: astore          $this$associateByTo$iv$iv$iv
        //    43: iconst_0       
        //    44: istore          $i$f$associateByTo
        //    46: aload           $this$associateByTo$iv$iv$iv
        //    48: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    53: astore          9
        //    55: aload           9
        //    57: invokeinterface java/util/Iterator.hasNext:()Z
        //    62: ifeq            264
        //    65: aload           9
        //    67: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    72: astore          element$iv$iv$iv
        //    74: aload           destination$iv$iv
        //    76: aload           element$iv$iv$iv
        //    78: checkcast       Ljava/util/Map$Entry;
        //    81: astore          11
        //    83: astore          12
        //    85: iconst_0       
        //    86: istore          $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv
        //    88: aload           it$iv$iv
        //    90: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //    95: astore          14
        //    97: aload           12
        //    99: aload           14
        //   101: aload           element$iv$iv$iv
        //   103: checkcast       Ljava/util/Map$Entry;
        //   106: astore          15
        //   108: astore          30
        //   110: astore          29
        //   112: iconst_0       
        //   113: istore          $i$a$-mapValues-DeserializedMemberScope$packToByteArray$1
        //   115: new             Ljava/io/ByteArrayOutputStream;
        //   118: dup            
        //   119: invokespecial   java/io/ByteArrayOutputStream.<init>:()V
        //   122: astore          byteArrayOutputStream
        //   124: aload           entry
        //   126: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   131: checkcast       Ljava/lang/Iterable;
        //   134: astore          $this$map$iv
        //   136: iconst_0       
        //   137: istore          $i$f$map
        //   139: aload           $this$map$iv
        //   141: astore          20
        //   143: new             Ljava/util/ArrayList;
        //   146: dup            
        //   147: aload           $this$map$iv
        //   149: bipush          10
        //   151: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   154: invokespecial   java/util/ArrayList.<init>:(I)V
        //   157: checkcast       Ljava/util/Collection;
        //   160: astore          destination$iv$iv
        //   162: iconst_0       
        //   163: istore          $i$f$mapTo
        //   165: aload           $this$mapTo$iv$iv
        //   167: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   172: astore          23
        //   174: aload           23
        //   176: invokeinterface java/util/Iterator.hasNext:()Z
        //   181: ifeq            235
        //   184: aload           23
        //   186: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   191: astore          item$iv$iv
        //   193: aload           destination$iv$iv
        //   195: aload           item$iv$iv
        //   197: checkcast       Lkotlin/reflect/jvm/internal/impl/protobuf/AbstractMessageLite;
        //   200: astore          25
        //   202: astore          26
        //   204: iconst_0       
        //   205: istore          $i$a$-map-DeserializedMemberScope$packToByteArray$1$1
        //   207: aload           proto
        //   209: aload           byteArrayOutputStream
        //   211: checkcast       Ljava/io/OutputStream;
        //   214: invokevirtual   kotlin/reflect/jvm/internal/impl/protobuf/AbstractMessageLite.writeDelimitedTo:(Ljava/io/OutputStream;)V
        //   217: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   220: astore          28
        //   222: aload           26
        //   224: aload           28
        //   226: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   231: pop            
        //   232: goto            174
        //   235: aload           destination$iv$iv
        //   237: checkcast       Ljava/util/List;
        //   240: pop            
        //   241: aload           byteArrayOutputStream
        //   243: invokevirtual   java/io/ByteArrayOutputStream.toByteArray:()[B
        //   246: nop            
        //   247: astore          31
        //   249: aload           29
        //   251: aload           30
        //   253: aload           31
        //   255: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   260: pop            
        //   261: goto            55
        //   264: aload           destination$iv$iv
        //   266: nop            
        //   267: nop            
        //   268: areturn        
        //    Signature:
        //  (Ljava/util/Map<Lkotlin/reflect/jvm/internal/impl/name/Name;+Ljava/util/Collection<+Lkotlin/reflect/jvm/internal/impl/protobuf/AbstractMessageLite;>;>;)Ljava/util/Map<Lkotlin/reflect/jvm/internal/impl/name/Name;[B>;
        //    StackMapTable: 00 04 FF 00 37 00 0A 00 00 00 00 00 07 00 4F 00 00 00 07 00 68 00 00 FF 00 76 00 1F 00 00 00 00 00 07 00 4F 00 00 00 07 00 68 00 00 00 00 00 00 00 07 00 77 00 00 00 07 00 87 00 07 00 68 00 00 00 00 00 07 00 4F 07 00 89 00 00 FF 00 3C 00 1F 00 00 00 00 00 07 00 4F 00 00 00 07 00 68 00 00 00 00 00 00 00 07 00 77 00 00 00 07 00 87 00 00 00 00 00 00 00 07 00 4F 07 00 89 00 00 FF 00 1C 00 06 00 00 00 00 00 07 00 4F 00 00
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
        return StorageKt.getValue((NotNullLazyValue<? extends Set<Name>>)this.functionNamesLazy$delegate, (Object)this, (KProperty<?>)DeserializedMemberScope.$$delegatedProperties[0]);
    }
    
    private final Set<Name> getVariableNamesLazy() {
        return StorageKt.getValue((NotNullLazyValue<? extends Set<Name>>)this.variableNamesLazy$delegate, (Object)this, (KProperty<?>)DeserializedMemberScope.$$delegatedProperties[1]);
    }
    
    private final Set<Name> getTypeAliasNames() {
        return this.typeAliasBytes.keySet();
    }
    
    @NotNull
    public final Set<Name> getClassNames$deserialization() {
        return StorageKt.getValue((NotNullLazyValue<? extends Set<Name>>)this.classNames$delegate, (Object)this, (KProperty<?>)DeserializedMemberScope.$$delegatedProperties[2]);
    }
    
    @NotNull
    @Override
    public Set<Name> getFunctionNames() {
        return this.getFunctionNamesLazy();
    }
    
    @NotNull
    @Override
    public Set<Name> getVariableNames() {
        return this.getVariableNamesLazy();
    }
    
    private final Collection<SimpleFunctionDescriptor> computeFunctions(final Name name) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_2       
        //     2: aload_0         /* this */
        //     3: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.functionProtosBytes:Ljava/util/Map;
        //     6: astore_3       
        //     7: getstatic       kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.PARSER:Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
        //    10: dup            
        //    11: ldc             "ProtoBuf.Function.PARSER"
        //    13: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    16: astore          parser$iv
        //    18: iconst_0       
        //    19: istore          $i$f$computeDescriptors
        //    21: aload_2         /* this_$iv */
        //    22: astore          6
        //    24: aload_3         /* bytesByName$iv */
        //    25: aload_1         /* name */
        //    26: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    31: checkcast       [B
        //    34: dup            
        //    35: ifnull          96
        //    38: astore          7
        //    40: iconst_0       
        //    41: istore          8
        //    43: iconst_0       
        //    44: istore          9
        //    46: aload           7
        //    48: astore          it$iv
        //    50: iconst_0       
        //    51: istore          $i$a$-let-DeserializedMemberScope$computeDescriptors$1$iv
        //    53: new             Ljava/io/ByteArrayInputStream;
        //    56: dup            
        //    57: aload           it$iv
        //    59: invokespecial   java/io/ByteArrayInputStream.<init>:([B)V
        //    62: astore          inputStream$iv
        //    64: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$computeDescriptors$$inlined$let$lambda$1;
        //    67: dup            
        //    68: aload           inputStream$iv
        //    70: aload_2         /* this_$iv */
        //    71: aload           parser$iv
        //    73: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$computeDescriptors$$inlined$let$lambda$1.<init>:(Ljava/io/ByteArrayInputStream;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;)V
        //    76: checkcast       Lkotlin/jvm/functions/Function0;
        //    79: invokestatic    kotlin/sequences/SequencesKt.generateSequence:(Lkotlin/jvm/functions/Function0;)Lkotlin/sequences/Sequence;
        //    82: invokestatic    kotlin/sequences/SequencesKt.toList:(Lkotlin/sequences/Sequence;)Ljava/util/List;
        //    85: nop            
        //    86: dup            
        //    87: ifnull          96
        //    90: checkcast       Ljava/util/Collection;
        //    93: goto            103
        //    96: pop            
        //    97: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   100: checkcast       Ljava/util/Collection;
        //   103: astore          protos$iv$iv
        //   105: iconst_0       
        //   106: istore          $i$f$computeDescriptors
        //   108: aload           protos$iv$iv
        //   110: checkcast       Ljava/lang/Iterable;
        //   113: astore          9
        //   115: iconst_0       
        //   116: istore          10
        //   118: new             Ljava/util/ArrayList;
        //   121: dup            
        //   122: invokespecial   java/util/ArrayList.<init>:()V
        //   125: checkcast       Ljava/util/Collection;
        //   128: astore          destination$iv$iv$iv
        //   130: iconst_0       
        //   131: istore          $i$f$mapTo
        //   133: aload           $this$mapTo$iv$iv$iv
        //   135: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   140: astore          12
        //   142: aload           12
        //   144: invokeinterface java/util/Iterator.hasNext:()Z
        //   149: ifeq            209
        //   152: aload           12
        //   154: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   159: astore          item$iv$iv$iv
        //   161: aload           destination$iv$iv$iv
        //   163: aload           item$iv$iv$iv
        //   165: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;
        //   168: astore          14
        //   170: astore          17
        //   172: iconst_0       
        //   173: istore          $i$a$-computeDescriptors-DeserializedMemberScope$computeFunctions$1
        //   175: aload_0         /* this */
        //   176: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   179: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getMemberDeserializer:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer;
        //   182: aload           it
        //   184: dup            
        //   185: ldc_w           "it"
        //   188: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   191: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.loadFunction:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;)Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   194: astore          18
        //   196: aload           17
        //   198: aload           18
        //   200: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   205: pop            
        //   206: goto            142
        //   209: aload           destination$iv$iv$iv
        //   211: checkcast       Ljava/util/ArrayList;
        //   214: astore          descriptors$iv$iv
        //   216: aload           descriptors$iv$iv
        //   218: checkcast       Ljava/util/Collection;
        //   221: astore          it
        //   223: iconst_0       
        //   224: istore          $i$a$-computeDescriptors-DeserializedMemberScope$computeFunctions$2
        //   226: aload_0         /* this */
        //   227: aload_1         /* name */
        //   228: aload           it
        //   230: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.computeNonDeclaredFunctions:(Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/Collection;)V
        //   233: aload           descriptors$iv$iv
        //   235: invokestatic    kotlin/reflect/jvm/internal/impl/utils/CollectionsKt.compact:(Ljava/util/ArrayList;)Ljava/util/List;
        //   238: checkcast       Ljava/util/Collection;
        //   241: nop            
        //   242: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;
        //    StackMapTable: 00 04 F7 00 60 07 00 89 46 07 00 87 FF 00 26 00 0D 07 00 02 07 01 14 00 00 00 00 00 00 00 00 07 00 87 00 07 00 68 00 00 F9 00 42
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
    
    protected void computeNonDeclaredFunctions(@NotNull final Name name, @NotNull final Collection<SimpleFunctionDescriptor> functions) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(functions, "functions");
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
    
    private final Collection<PropertyDescriptor> computeProperties(final Name name) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_2       
        //     2: aload_0         /* this */
        //     3: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.propertyProtosBytes:Ljava/util/Map;
        //     6: astore_3       
        //     7: getstatic       kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.PARSER:Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;
        //    10: dup            
        //    11: ldc_w           "ProtoBuf.Property.PARSER"
        //    14: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    17: astore          parser$iv
        //    19: iconst_0       
        //    20: istore          $i$f$computeDescriptors
        //    22: aload_2         /* this_$iv */
        //    23: astore          6
        //    25: aload_3         /* bytesByName$iv */
        //    26: aload_1         /* name */
        //    27: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    32: checkcast       [B
        //    35: dup            
        //    36: ifnull          97
        //    39: astore          7
        //    41: iconst_0       
        //    42: istore          8
        //    44: iconst_0       
        //    45: istore          9
        //    47: aload           7
        //    49: astore          it$iv
        //    51: iconst_0       
        //    52: istore          $i$a$-let-DeserializedMemberScope$computeDescriptors$1$iv
        //    54: new             Ljava/io/ByteArrayInputStream;
        //    57: dup            
        //    58: aload           it$iv
        //    60: invokespecial   java/io/ByteArrayInputStream.<init>:([B)V
        //    63: astore          inputStream$iv
        //    65: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$computeDescriptors$$inlined$let$lambda$3;
        //    68: dup            
        //    69: aload           inputStream$iv
        //    71: aload_2         /* this_$iv */
        //    72: aload           parser$iv
        //    74: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$computeDescriptors$$inlined$let$lambda$3.<init>:(Ljava/io/ByteArrayInputStream;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;Lkotlin/reflect/jvm/internal/impl/protobuf/Parser;)V
        //    77: checkcast       Lkotlin/jvm/functions/Function0;
        //    80: invokestatic    kotlin/sequences/SequencesKt.generateSequence:(Lkotlin/jvm/functions/Function0;)Lkotlin/sequences/Sequence;
        //    83: invokestatic    kotlin/sequences/SequencesKt.toList:(Lkotlin/sequences/Sequence;)Ljava/util/List;
        //    86: nop            
        //    87: dup            
        //    88: ifnull          97
        //    91: checkcast       Ljava/util/Collection;
        //    94: goto            104
        //    97: pop            
        //    98: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   101: checkcast       Ljava/util/Collection;
        //   104: astore          protos$iv$iv
        //   106: iconst_0       
        //   107: istore          $i$f$computeDescriptors
        //   109: aload           protos$iv$iv
        //   111: checkcast       Ljava/lang/Iterable;
        //   114: astore          9
        //   116: iconst_0       
        //   117: istore          10
        //   119: new             Ljava/util/ArrayList;
        //   122: dup            
        //   123: invokespecial   java/util/ArrayList.<init>:()V
        //   126: checkcast       Ljava/util/Collection;
        //   129: astore          destination$iv$iv$iv
        //   131: iconst_0       
        //   132: istore          $i$f$mapTo
        //   134: aload           $this$mapTo$iv$iv$iv
        //   136: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   141: astore          12
        //   143: aload           12
        //   145: invokeinterface java/util/Iterator.hasNext:()Z
        //   150: ifeq            210
        //   153: aload           12
        //   155: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   160: astore          item$iv$iv$iv
        //   162: aload           destination$iv$iv$iv
        //   164: aload           item$iv$iv$iv
        //   166: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;
        //   169: astore          14
        //   171: astore          17
        //   173: iconst_0       
        //   174: istore          $i$a$-computeDescriptors-DeserializedMemberScope$computeProperties$1
        //   176: aload_0         /* this */
        //   177: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   180: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getMemberDeserializer:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer;
        //   183: aload           it
        //   185: dup            
        //   186: ldc_w           "it"
        //   189: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   192: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer.loadProperty:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;)Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   195: astore          18
        //   197: aload           17
        //   199: aload           18
        //   201: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   206: pop            
        //   207: goto            143
        //   210: aload           destination$iv$iv$iv
        //   212: checkcast       Ljava/util/ArrayList;
        //   215: astore          descriptors$iv$iv
        //   217: aload           descriptors$iv$iv
        //   219: checkcast       Ljava/util/Collection;
        //   222: astore          it
        //   224: iconst_0       
        //   225: istore          $i$a$-computeDescriptors-DeserializedMemberScope$computeProperties$2
        //   227: aload_0         /* this */
        //   228: aload_1         /* name */
        //   229: aload           it
        //   231: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.computeNonDeclaredProperties:(Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/Collection;)V
        //   234: aload           descriptors$iv$iv
        //   236: invokestatic    kotlin/reflect/jvm/internal/impl/utils/CollectionsKt.compact:(Ljava/util/ArrayList;)Ljava/util/List;
        //   239: checkcast       Ljava/util/Collection;
        //   242: nop            
        //   243: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;>;
        //    StackMapTable: 00 04 F7 00 61 07 00 89 46 07 00 87 FF 00 26 00 0D 07 00 02 07 01 14 00 00 00 00 00 00 00 00 07 00 87 00 07 00 68 00 00 F9 00 42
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
    
    protected void computeNonDeclaredProperties(@NotNull final Name name, @NotNull final Collection<PropertyDescriptor> descriptors) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(descriptors, "descriptors");
    }
    
    private final TypeAliasDescriptor createTypeAlias(final Name name) {
        final byte[] array = this.typeAliasBytes.get(name);
        if (array == null) {
            return null;
        }
        final byte[] byteArray = array;
        final ProtoBuf.TypeAlias delimited = ProtoBuf.TypeAlias.parseDelimitedFrom(new ByteArrayInputStream(byteArray), this.c.getComponents().getExtensionRegistryLite());
        if (delimited != null) {
            final ProtoBuf.TypeAlias proto = delimited;
            return this.c.getMemberDeserializer().loadTypeAlias(proto);
        }
        return null;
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
    protected final Collection<DeclarationDescriptor> computeDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(kindFilter, "kindFilter");
        Intrinsics.checkParameterIsNotNull(nameFilter, "nameFilter");
        Intrinsics.checkParameterIsNotNull(location, "location");
        final ArrayList result = new ArrayList(0);
        if (kindFilter.acceptsKinds(DescriptorKindFilter.Companion.getSINGLETON_CLASSIFIERS_MASK())) {
            this.addEnumEntryDescriptors(result, nameFilter);
        }
        this.addFunctionsAndProperties(result, kindFilter, nameFilter, location);
        if (kindFilter.acceptsKinds(DescriptorKindFilter.Companion.getCLASSIFIERS_MASK())) {
            for (final Name className : this.getClassNames$deserialization()) {
                if (nameFilter.invoke(className)) {
                    CollectionsKt.addIfNotNull(result, this.deserializeClass(className));
                }
            }
        }
        if (kindFilter.acceptsKinds(DescriptorKindFilter.Companion.getTYPE_ALIASES_MASK())) {
            for (final Name typeAliasName : this.getTypeAliasNames()) {
                if (nameFilter.invoke(typeAliasName)) {
                    CollectionsKt.addIfNotNull(result, this.typeAliasByName.invoke(typeAliasName));
                }
            }
        }
        return (Collection)CollectionsKt.compact((ArrayList<Object>)result);
    }
    
    private final void addFunctionsAndProperties(final Collection<DeclarationDescriptor> result, final DescriptorKindFilter kindFilter, final Function1<? super Name, Boolean> nameFilter, final LookupLocation location) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //     4: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.getVARIABLES_MASK:()I
        //     7: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.acceptsKinds:(I)Z
        //    10: ifeq            151
        //    13: aload_0         /* this */
        //    14: astore          5
        //    16: aload_0         /* this */
        //    17: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getVariableNames:()Ljava/util/Set;
        //    20: checkcast       Ljava/util/Collection;
        //    23: astore          names$iv
        //    25: iconst_0       
        //    26: istore          $i$f$addMembers
        //    28: new             Ljava/util/ArrayList;
        //    31: dup            
        //    32: invokespecial   java/util/ArrayList.<init>:()V
        //    35: astore          subResult$iv
        //    37: aload           names$iv
        //    39: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
        //    44: astore          9
        //    46: aload           9
        //    48: invokeinterface java/util/Iterator.hasNext:()Z
        //    53: ifeq            117
        //    56: aload           9
        //    58: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    63: checkcast       Lkotlin/reflect/jvm/internal/impl/name/Name;
        //    66: astore          name$iv
        //    68: aload_3         /* nameFilter */
        //    69: aload           name$iv
        //    71: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    76: checkcast       Ljava/lang/Boolean;
        //    79: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    82: ifeq            114
        //    85: aload           subResult$iv
        //    87: aload           name$iv
        //    89: astore          11
        //    91: astore          13
        //    93: iconst_0       
        //    94: istore          $i$a$-addMembers-DeserializedMemberScope$addFunctionsAndProperties$1
        //    96: aload_0         /* this */
        //    97: aload           it
        //    99: aload           location
        //   101: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getContributedVariables:(Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //   104: astore          14
        //   106: aload           13
        //   108: aload           14
        //   110: invokevirtual   java/util/ArrayList.addAll:(Ljava/util/Collection;)Z
        //   113: pop            
        //   114: goto            46
        //   117: aload           subResult$iv
        //   119: checkcast       Ljava/util/List;
        //   122: getstatic       kotlin/reflect/jvm/internal/impl/resolve/MemberComparator$NameAndTypeMemberComparator.INSTANCE:Lkotlin/reflect/jvm/internal/impl/resolve/MemberComparator$NameAndTypeMemberComparator;
        //   125: dup            
        //   126: ldc_w           "MemberComparator.NameAnd\u2026MemberComparator.INSTANCE"
        //   129: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   132: checkcast       Ljava/util/Comparator;
        //   135: invokestatic    kotlin/collections/CollectionsKt.sortWith:(Ljava/util/List;Ljava/util/Comparator;)V
        //   138: aload_1         /* result */
        //   139: aload           subResult$iv
        //   141: checkcast       Ljava/util/Collection;
        //   144: invokeinterface java/util/Collection.addAll:(Ljava/util/Collection;)Z
        //   149: pop            
        //   150: nop            
        //   151: aload_2         /* kindFilter */
        //   152: getstatic       kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //   155: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.getFUNCTIONS_MASK:()I
        //   158: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.acceptsKinds:(I)Z
        //   161: ifeq            302
        //   164: aload_0         /* this */
        //   165: astore          5
        //   167: aload_0         /* this */
        //   168: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getFunctionNames:()Ljava/util/Set;
        //   171: checkcast       Ljava/util/Collection;
        //   174: astore          names$iv
        //   176: iconst_0       
        //   177: istore          $i$f$addMembers
        //   179: new             Ljava/util/ArrayList;
        //   182: dup            
        //   183: invokespecial   java/util/ArrayList.<init>:()V
        //   186: astore          subResult$iv
        //   188: aload           names$iv
        //   190: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
        //   195: astore          9
        //   197: aload           9
        //   199: invokeinterface java/util/Iterator.hasNext:()Z
        //   204: ifeq            268
        //   207: aload           9
        //   209: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   214: checkcast       Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   217: astore          name$iv
        //   219: aload_3         /* nameFilter */
        //   220: aload           name$iv
        //   222: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   227: checkcast       Ljava/lang/Boolean;
        //   230: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   233: ifeq            265
        //   236: aload           subResult$iv
        //   238: aload           name$iv
        //   240: astore          11
        //   242: astore          13
        //   244: iconst_0       
        //   245: istore          $i$a$-addMembers-DeserializedMemberScope$addFunctionsAndProperties$2
        //   247: aload_0         /* this */
        //   248: aload           it
        //   250: aload           location
        //   252: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.getContributedFunctions:(Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //   255: astore          14
        //   257: aload           13
        //   259: aload           14
        //   261: invokevirtual   java/util/ArrayList.addAll:(Ljava/util/Collection;)Z
        //   264: pop            
        //   265: goto            197
        //   268: aload           subResult$iv
        //   270: checkcast       Ljava/util/List;
        //   273: getstatic       kotlin/reflect/jvm/internal/impl/resolve/MemberComparator$NameAndTypeMemberComparator.INSTANCE:Lkotlin/reflect/jvm/internal/impl/resolve/MemberComparator$NameAndTypeMemberComparator;
        //   276: dup            
        //   277: ldc_w           "MemberComparator.NameAnd\u2026MemberComparator.INSTANCE"
        //   280: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   283: checkcast       Ljava/util/Comparator;
        //   286: invokestatic    kotlin/collections/CollectionsKt.sortWith:(Ljava/util/List;Ljava/util/Comparator;)V
        //   289: aload_1         /* result */
        //   290: aload           subResult$iv
        //   292: checkcast       Ljava/util/Collection;
        //   295: invokeinterface java/util/Collection.addAll:(Ljava/util/Collection;)Z
        //   300: pop            
        //   301: nop            
        //   302: return         
        //    Signature:
        //  (Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;>;Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lkotlin/jvm/functions/Function1<-Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/lang/Boolean;>;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)V
        //    StackMapTable: 00 08 FF 00 2E 00 0A 07 00 02 07 00 87 07 01 96 07 01 B3 07 01 D6 00 00 00 07 00 7E 07 00 68 00 00 FB 00 43 FA 00 02 FF 00 21 00 05 07 00 02 07 00 87 07 01 96 07 01 B3 07 01 D6 00 00 FF 00 2D 00 0A 07 00 02 07 00 87 00 07 01 B3 07 01 D6 00 00 00 07 00 7E 07 00 68 00 00 FB 00 43 FF 00 02 00 09 00 07 00 87 00 00 00 00 00 00 07 00 7E 00 00 FF 00 21 00 00 00 00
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
    @Override
    public ClassifierDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(location, "location");
        return this.hasClass(name) ? this.deserializeClass(name) : (this.getTypeAliasNames().contains(name) ? this.typeAliasByName.invoke(name) : null);
    }
    
    private final ClassDescriptor deserializeClass(final Name name) {
        return this.c.getComponents().deserializeClass(this.createClassId(name));
    }
    
    protected boolean hasClass(@NotNull final Name name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        return this.getClassNames$deserialization().contains(name);
    }
    
    @NotNull
    protected abstract ClassId createClassId(@NotNull final Name p0);
    
    @NotNull
    protected abstract Set<Name> getNonDeclaredFunctionNames();
    
    @NotNull
    protected abstract Set<Name> getNonDeclaredVariableNames();
    
    protected abstract void addEnumEntryDescriptors(@NotNull final Collection<DeclarationDescriptor> p0, @NotNull final Function1<? super Name, Boolean> p1);
    
    @NotNull
    protected final DeserializationContext getC() {
        return this.c;
    }
    
    protected DeserializedMemberScope(@NotNull final DeserializationContext c, @NotNull final Collection<ProtoBuf.Function> functionList, @NotNull final Collection<ProtoBuf.Property> propertyList, @NotNull final Collection<ProtoBuf.TypeAlias> typeAliasList, @NotNull final Function0<? extends Collection<Name>> classNames) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "c"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* functionList */
        //     8: ldc_w           "functionList"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_3         /* propertyList */
        //    15: ldc_w           "propertyList"
        //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    21: aload           typeAliasList
        //    23: ldc_w           "typeAliasList"
        //    26: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    29: aload           classNames
        //    31: ldc             "classNames"
        //    33: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    36: aload_0         /* this */
        //    37: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScopeImpl.<init>:()V
        //    40: aload_0         /* this */
        //    41: aload_1         /* c */
        //    42: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //    45: aload_0         /* this */
        //    46: aload_0         /* this */
        //    47: aload_0         /* this */
        //    48: aload_2         /* functionList */
        //    49: astore          7
        //    51: astore          6
        //    53: astore          26
        //    55: astore          25
        //    57: iconst_0       
        //    58: istore          $i$f$groupByName
        //    60: aload           $this$groupByName$iv
        //    62: checkcast       Ljava/lang/Iterable;
        //    65: astore          $this$groupBy$iv$iv
        //    67: iconst_0       
        //    68: istore          $i$f$groupBy
        //    70: aload           $this$groupBy$iv$iv
        //    72: astore          11
        //    74: new             Ljava/util/LinkedHashMap;
        //    77: dup            
        //    78: invokespecial   java/util/LinkedHashMap.<init>:()V
        //    81: checkcast       Ljava/util/Map;
        //    84: astore          destination$iv$iv$iv
        //    86: iconst_0       
        //    87: istore          $i$f$groupByTo
        //    89: aload           $this$groupByTo$iv$iv$iv
        //    91: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    96: astore          14
        //    98: aload           14
        //   100: invokeinterface java/util/Iterator.hasNext:()Z
        //   105: ifeq            236
        //   108: aload           14
        //   110: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   115: astore          element$iv$iv$iv
        //   117: aload           element$iv$iv$iv
        //   119: checkcast       Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
        //   122: astore          it$iv
        //   124: iconst_0       
        //   125: istore          $i$a$-groupBy-DeserializedMemberScope$groupByName$1$iv
        //   127: aload           this_$iv
        //   129: invokestatic    kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.access$getC$p:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;)Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   132: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   135: aload           it$iv
        //   137: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;
        //   140: astore          18
        //   142: astore          27
        //   144: iconst_0       
        //   145: istore          $i$a$-groupByName-DeserializedMemberScope$functionProtosBytes$1
        //   147: aload           it
        //   149: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.getName:()I
        //   152: istore          28
        //   154: aload           27
        //   156: iload           28
        //   158: invokestatic    kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   161: astore          key$iv$iv$iv
        //   163: aload           destination$iv$iv$iv
        //   165: astore          $this$getOrPut$iv$iv$iv$iv
        //   167: iconst_0       
        //   168: istore          $i$f$getOrPut
        //   170: aload           $this$getOrPut$iv$iv$iv$iv
        //   172: aload           key$iv$iv$iv
        //   174: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   179: astore          value$iv$iv$iv$iv
        //   181: aload           value$iv$iv$iv$iv
        //   183: ifnonnull       215
        //   186: iconst_0       
        //   187: istore          $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv$iv
        //   189: new             Ljava/util/ArrayList;
        //   192: dup            
        //   193: invokespecial   java/util/ArrayList.<init>:()V
        //   196: astore          answer$iv$iv$iv$iv
        //   198: aload           $this$getOrPut$iv$iv$iv$iv
        //   200: aload           key$iv$iv$iv
        //   202: aload           answer$iv$iv$iv$iv
        //   204: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   209: pop            
        //   210: aload           answer$iv$iv$iv$iv
        //   212: goto            217
        //   215: aload           value$iv$iv$iv$iv
        //   217: nop            
        //   218: checkcast       Ljava/util/List;
        //   221: astore          list$iv$iv$iv
        //   223: aload           list$iv$iv$iv
        //   225: aload           element$iv$iv$iv
        //   227: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   232: pop            
        //   233: goto            98
        //   236: aload           destination$iv$iv$iv
        //   238: nop            
        //   239: nop            
        //   240: astore          27
        //   242: aload           25
        //   244: aload           26
        //   246: aload           27
        //   248: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.packToByteArray:(Ljava/util/Map;)Ljava/util/Map;
        //   251: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.functionProtosBytes:Ljava/util/Map;
        //   254: aload_0         /* this */
        //   255: aload_0         /* this */
        //   256: aload_0         /* this */
        //   257: aload_3         /* propertyList */
        //   258: astore          7
        //   260: astore          6
        //   262: astore          26
        //   264: astore          25
        //   266: iconst_0       
        //   267: istore          $i$f$groupByName
        //   269: aload           $this$groupByName$iv
        //   271: checkcast       Ljava/lang/Iterable;
        //   274: astore          $this$groupBy$iv$iv
        //   276: iconst_0       
        //   277: istore          $i$f$groupBy
        //   279: aload           $this$groupBy$iv$iv
        //   281: astore          11
        //   283: new             Ljava/util/LinkedHashMap;
        //   286: dup            
        //   287: invokespecial   java/util/LinkedHashMap.<init>:()V
        //   290: checkcast       Ljava/util/Map;
        //   293: astore          destination$iv$iv$iv
        //   295: iconst_0       
        //   296: istore          $i$f$groupByTo
        //   298: aload           $this$groupByTo$iv$iv$iv
        //   300: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   305: astore          14
        //   307: aload           14
        //   309: invokeinterface java/util/Iterator.hasNext:()Z
        //   314: ifeq            445
        //   317: aload           14
        //   319: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   324: astore          element$iv$iv$iv
        //   326: aload           element$iv$iv$iv
        //   328: checkcast       Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
        //   331: astore          it$iv
        //   333: iconst_0       
        //   334: istore          $i$a$-groupBy-DeserializedMemberScope$groupByName$1$iv
        //   336: aload           this_$iv
        //   338: invokestatic    kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.access$getC$p:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;)Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   341: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   344: aload           it$iv
        //   346: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;
        //   349: astore          18
        //   351: astore          27
        //   353: iconst_0       
        //   354: istore          $i$a$-groupByName-DeserializedMemberScope$propertyProtosBytes$1
        //   356: aload           it
        //   358: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getName:()I
        //   361: istore          28
        //   363: aload           27
        //   365: iload           28
        //   367: invokestatic    kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   370: astore          key$iv$iv$iv
        //   372: aload           destination$iv$iv$iv
        //   374: astore          $this$getOrPut$iv$iv$iv$iv
        //   376: iconst_0       
        //   377: istore          $i$f$getOrPut
        //   379: aload           $this$getOrPut$iv$iv$iv$iv
        //   381: aload           key$iv$iv$iv
        //   383: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   388: astore          value$iv$iv$iv$iv
        //   390: aload           value$iv$iv$iv$iv
        //   392: ifnonnull       424
        //   395: iconst_0       
        //   396: istore          $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv$iv
        //   398: new             Ljava/util/ArrayList;
        //   401: dup            
        //   402: invokespecial   java/util/ArrayList.<init>:()V
        //   405: astore          answer$iv$iv$iv$iv
        //   407: aload           $this$getOrPut$iv$iv$iv$iv
        //   409: aload           key$iv$iv$iv
        //   411: aload           answer$iv$iv$iv$iv
        //   413: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   418: pop            
        //   419: aload           answer$iv$iv$iv$iv
        //   421: goto            426
        //   424: aload           value$iv$iv$iv$iv
        //   426: nop            
        //   427: checkcast       Ljava/util/List;
        //   430: astore          list$iv$iv$iv
        //   432: aload           list$iv$iv$iv
        //   434: aload           element$iv$iv$iv
        //   436: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   441: pop            
        //   442: goto            307
        //   445: aload           destination$iv$iv$iv
        //   447: nop            
        //   448: nop            
        //   449: astore          27
        //   451: aload           25
        //   453: aload           26
        //   455: aload           27
        //   457: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.packToByteArray:(Ljava/util/Map;)Ljava/util/Map;
        //   460: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.propertyProtosBytes:Ljava/util/Map;
        //   463: aload_0         /* this */
        //   464: aload_0         /* this */
        //   465: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   468: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getComponents:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
        //   471: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents.getConfiguration:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationConfiguration;
        //   474: invokeinterface kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationConfiguration.getTypeAliasesAllowed:()Z
        //   479: ifeq            691
        //   482: aload_0         /* this */
        //   483: aload_0         /* this */
        //   484: aload           typeAliasList
        //   486: astore          7
        //   488: astore          6
        //   490: astore          26
        //   492: astore          25
        //   494: iconst_0       
        //   495: istore          $i$f$groupByName
        //   497: aload           $this$groupByName$iv
        //   499: checkcast       Ljava/lang/Iterable;
        //   502: astore          $this$groupBy$iv$iv
        //   504: iconst_0       
        //   505: istore          $i$f$groupBy
        //   507: aload           $this$groupBy$iv$iv
        //   509: astore          11
        //   511: new             Ljava/util/LinkedHashMap;
        //   514: dup            
        //   515: invokespecial   java/util/LinkedHashMap.<init>:()V
        //   518: checkcast       Ljava/util/Map;
        //   521: astore          destination$iv$iv$iv
        //   523: iconst_0       
        //   524: istore          $i$f$groupByTo
        //   526: aload           $this$groupByTo$iv$iv$iv
        //   528: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   533: astore          14
        //   535: aload           14
        //   537: invokeinterface java/util/Iterator.hasNext:()Z
        //   542: ifeq            673
        //   545: aload           14
        //   547: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   552: astore          element$iv$iv$iv
        //   554: aload           element$iv$iv$iv
        //   556: checkcast       Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
        //   559: astore          it$iv
        //   561: iconst_0       
        //   562: istore          $i$a$-groupBy-DeserializedMemberScope$groupByName$1$iv
        //   564: aload           this_$iv
        //   566: invokestatic    kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.access$getC$p:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;)Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   569: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   572: aload           it$iv
        //   574: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias;
        //   577: astore          18
        //   579: astore          27
        //   581: iconst_0       
        //   582: istore          $i$a$-groupByName-DeserializedMemberScope$typeAliasBytes$1
        //   584: aload           it
        //   586: invokevirtual   kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias.getName:()I
        //   589: istore          28
        //   591: aload           27
        //   593: iload           28
        //   595: invokestatic    kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   598: astore          key$iv$iv$iv
        //   600: aload           destination$iv$iv$iv
        //   602: astore          $this$getOrPut$iv$iv$iv$iv
        //   604: iconst_0       
        //   605: istore          $i$f$getOrPut
        //   607: aload           $this$getOrPut$iv$iv$iv$iv
        //   609: aload           key$iv$iv$iv
        //   611: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   616: astore          value$iv$iv$iv$iv
        //   618: aload           value$iv$iv$iv$iv
        //   620: ifnonnull       652
        //   623: iconst_0       
        //   624: istore          $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv$iv
        //   626: new             Ljava/util/ArrayList;
        //   629: dup            
        //   630: invokespecial   java/util/ArrayList.<init>:()V
        //   633: astore          answer$iv$iv$iv$iv
        //   635: aload           $this$getOrPut$iv$iv$iv$iv
        //   637: aload           key$iv$iv$iv
        //   639: aload           answer$iv$iv$iv$iv
        //   641: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   646: pop            
        //   647: aload           answer$iv$iv$iv$iv
        //   649: goto            654
        //   652: aload           value$iv$iv$iv$iv
        //   654: nop            
        //   655: checkcast       Ljava/util/List;
        //   658: astore          list$iv$iv$iv
        //   660: aload           list$iv$iv$iv
        //   662: aload           element$iv$iv$iv
        //   664: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   669: pop            
        //   670: goto            535
        //   673: aload           destination$iv$iv$iv
        //   675: nop            
        //   676: nop            
        //   677: astore          27
        //   679: aload           25
        //   681: aload           26
        //   683: aload           27
        //   685: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.packToByteArray:(Ljava/util/Map;)Ljava/util/Map;
        //   688: goto            694
        //   691: invokestatic    kotlin/collections/MapsKt.emptyMap:()Ljava/util/Map;
        //   694: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.typeAliasBytes:Ljava/util/Map;
        //   697: aload_0         /* this */
        //   698: aload_0         /* this */
        //   699: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   702: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //   705: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$functions$1;
        //   708: dup            
        //   709: aload_0         /* this */
        //   710: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$functions$1.<init>:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;)V
        //   713: checkcast       Lkotlin/jvm/functions/Function1;
        //   716: invokeinterface kotlin/reflect/jvm/internal/impl/storage/StorageManager.createMemoizedFunction:(Lkotlin/jvm/functions/Function1;)Lkotlin/reflect/jvm/internal/impl/storage/MemoizedFunctionToNotNull;
        //   721: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.functions:Lkotlin/reflect/jvm/internal/impl/storage/MemoizedFunctionToNotNull;
        //   724: aload_0         /* this */
        //   725: aload_0         /* this */
        //   726: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   729: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //   732: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$properties$1;
        //   735: dup            
        //   736: aload_0         /* this */
        //   737: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$properties$1.<init>:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;)V
        //   740: checkcast       Lkotlin/jvm/functions/Function1;
        //   743: invokeinterface kotlin/reflect/jvm/internal/impl/storage/StorageManager.createMemoizedFunction:(Lkotlin/jvm/functions/Function1;)Lkotlin/reflect/jvm/internal/impl/storage/MemoizedFunctionToNotNull;
        //   748: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.properties:Lkotlin/reflect/jvm/internal/impl/storage/MemoizedFunctionToNotNull;
        //   751: aload_0         /* this */
        //   752: aload_0         /* this */
        //   753: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   756: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //   759: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$typeAliasByName$1;
        //   762: dup            
        //   763: aload_0         /* this */
        //   764: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$typeAliasByName$1.<init>:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;)V
        //   767: checkcast       Lkotlin/jvm/functions/Function1;
        //   770: invokeinterface kotlin/reflect/jvm/internal/impl/storage/StorageManager.createMemoizedFunctionWithNullableValues:(Lkotlin/jvm/functions/Function1;)Lkotlin/reflect/jvm/internal/impl/storage/MemoizedFunctionToNullable;
        //   775: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.typeAliasByName:Lkotlin/reflect/jvm/internal/impl/storage/MemoizedFunctionToNullable;
        //   778: aload_0         /* this */
        //   779: aload_0         /* this */
        //   780: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   783: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //   786: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$functionNamesLazy$2;
        //   789: dup            
        //   790: aload_0         /* this */
        //   791: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$functionNamesLazy$2.<init>:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;)V
        //   794: checkcast       Lkotlin/jvm/functions/Function0;
        //   797: invokeinterface kotlin/reflect/jvm/internal/impl/storage/StorageManager.createLazyValue:(Lkotlin/jvm/functions/Function0;)Lkotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
        //   802: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.functionNamesLazy$delegate:Lkotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
        //   805: aload_0         /* this */
        //   806: aload_0         /* this */
        //   807: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   810: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //   813: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$variableNamesLazy$2;
        //   816: dup            
        //   817: aload_0         /* this */
        //   818: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$variableNamesLazy$2.<init>:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope;)V
        //   821: checkcast       Lkotlin/jvm/functions/Function0;
        //   824: invokeinterface kotlin/reflect/jvm/internal/impl/storage/StorageManager.createLazyValue:(Lkotlin/jvm/functions/Function0;)Lkotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
        //   829: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.variableNamesLazy$delegate:Lkotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
        //   832: aload_0         /* this */
        //   833: aload_0         /* this */
        //   834: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   837: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getStorageManager:()Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //   840: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$classNames$2;
        //   843: dup            
        //   844: aload           classNames
        //   846: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope$classNames$2.<init>:(Lkotlin/jvm/functions/Function0;)V
        //   849: checkcast       Lkotlin/jvm/functions/Function0;
        //   852: invokeinterface kotlin/reflect/jvm/internal/impl/storage/StorageManager.createLazyValue:(Lkotlin/jvm/functions/Function0;)Lkotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
        //   857: putfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberScope.classNames$delegate:Lkotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
        //   860: return         
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;>;Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;>;Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeAlias;>;Lkotlin/jvm/functions/Function0<+Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/name/Name;>;>;)V
        //    StackMapTable: 00 0E FF 00 62 00 1B 07 00 02 00 00 07 00 87 07 00 87 07 01 03 07 00 02 00 00 00 00 00 07 00 4F 00 07 00 68 00 00 00 00 00 00 00 00 00 00 07 00 02 07 00 02 00 00 FF 00 74 00 1B 07 00 02 00 00 07 00 87 07 00 87 07 01 03 07 00 02 00 00 00 00 00 07 00 4F 00 07 00 68 07 00 89 00 00 00 00 00 00 00 07 00 89 00 07 00 02 07 00 02 00 00 FF 00 01 00 1B 07 00 02 00 00 07 00 87 07 00 87 07 01 03 07 00 02 00 00 00 00 00 07 00 4F 00 07 00 68 07 00 89 00 00 00 00 00 00 00 00 00 07 00 02 07 00 02 00 01 07 00 89 FF 00 12 00 1B 07 00 02 00 00 07 00 87 07 00 87 07 01 03 00 00 00 00 00 00 07 00 4F 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 07 00 02 00 00 FF 00 46 00 1B 07 00 02 00 00 00 07 00 87 07 01 03 07 00 02 00 00 00 00 00 07 00 4F 00 07 00 68 00 00 00 00 00 00 00 00 00 00 07 00 02 07 00 02 00 00 FF 00 74 00 1B 07 00 02 00 00 00 07 00 87 07 01 03 07 00 02 00 00 00 00 00 07 00 4F 00 07 00 68 07 00 89 00 00 00 00 00 00 00 07 00 89 00 07 00 02 07 00 02 00 00 FF 00 01 00 1B 07 00 02 00 00 00 07 00 87 07 01 03 07 00 02 00 00 00 00 00 07 00 4F 00 07 00 68 07 00 89 00 00 00 00 00 00 00 00 00 07 00 02 07 00 02 00 01 07 00 89 FF 00 12 00 1B 07 00 02 00 00 00 07 00 87 07 01 03 00 00 00 00 00 00 07 00 4F 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 07 00 02 00 00 FF 00 59 00 1B 07 00 02 00 00 00 00 07 01 03 07 00 02 00 00 00 00 00 07 00 4F 00 07 00 68 00 00 00 00 00 00 00 00 00 00 07 00 02 07 00 02 00 00 FF 00 74 00 1B 07 00 02 00 00 00 00 07 01 03 07 00 02 00 00 00 00 00 07 00 4F 00 07 00 68 07 00 89 00 00 00 00 00 00 00 07 00 89 00 07 00 02 07 00 02 00 00 FF 00 01 00 1B 07 00 02 00 00 00 00 07 01 03 07 00 02 00 00 00 00 00 07 00 4F 00 07 00 68 07 00 89 00 00 00 00 00 00 00 00 00 07 00 02 07 00 02 00 01 07 00 89 FF 00 12 00 1B 07 00 02 00 00 00 00 07 01 03 00 00 00 00 00 00 07 00 4F 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 07 00 02 00 00 FF 00 11 00 06 07 00 02 00 00 00 00 07 01 03 00 01 07 00 02 FF 00 02 00 06 07 00 02 00 00 00 00 07 01 03 00 02 07 00 02 07 00 4F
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
}

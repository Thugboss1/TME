// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoEnumFlags;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractLazyTypeParameterDescriptor;

public final class DeserializedTypeParameterDescriptor extends AbstractLazyTypeParameterDescriptor
{
    @NotNull
    private final DeserializedAnnotations annotations;
    private final DeserializationContext c;
    @NotNull
    private final ProtoBuf.TypeParameter proto;
    
    @NotNull
    @Override
    public DeserializedAnnotations getAnnotations() {
        return this.annotations;
    }
    
    @NotNull
    @Override
    protected List<KotlinType> resolveUpperBounds() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedTypeParameterDescriptor.proto:Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter;
        //     4: aload_0         /* this */
        //     5: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedTypeParameterDescriptor.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //     8: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeTable:()Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //    11: invokestatic    kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.upperBounds:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter;Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Ljava/util/List;
        //    14: astore_1        /* upperBounds */
        //    15: aload_1         /* upperBounds */
        //    16: invokeinterface java/util/List.isEmpty:()Z
        //    21: ifeq            38
        //    24: aload_0         /* this */
        //    25: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    28: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getBuiltIns:(Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lkotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //    31: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getDefaultBound:()Lkotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    34: invokestatic    kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //    37: areturn        
        //    38: aload_1         /* upperBounds */
        //    39: checkcast       Ljava/lang/Iterable;
        //    42: astore_2       
        //    43: aload_0         /* this */
        //    44: getfield        kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedTypeParameterDescriptor.c:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //    47: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getTypeDeserializer:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer;
        //    50: astore_3       
        //    51: iconst_0       
        //    52: istore          $i$f$map
        //    54: aload_2         /* $this$map$iv */
        //    55: astore          5
        //    57: new             Ljava/util/ArrayList;
        //    60: dup            
        //    61: aload_2         /* $this$map$iv */
        //    62: bipush          10
        //    64: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    67: invokespecial   java/util/ArrayList.<init>:(I)V
        //    70: checkcast       Ljava/util/Collection;
        //    73: astore          destination$iv$iv
        //    75: iconst_0       
        //    76: istore          $i$f$mapTo
        //    78: aload           $this$mapTo$iv$iv
        //    80: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    85: astore          8
        //    87: aload           8
        //    89: invokeinterface java/util/Iterator.hasNext:()Z
        //    94: ifeq            141
        //    97: aload           8
        //    99: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   104: astore          item$iv$iv
        //   106: aload           destination$iv$iv
        //   108: aload           item$iv$iv
        //   110: checkcast       Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   113: astore          10
        //   115: astore          12
        //   117: iconst_0       
        //   118: istore          $i$a$-unknown-DeserializedTypeParameterDescriptor$resolveUpperBounds$1
        //   120: aload_3        
        //   121: aload           p1
        //   123: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/TypeDeserializer.type:(Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   126: astore          13
        //   128: aload           12
        //   130: aload           13
        //   132: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   137: pop            
        //   138: goto            87
        //   141: aload           destination$iv$iv
        //   143: checkcast       Ljava/util/List;
        //   146: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lkotlin/reflect/jvm/internal/impl/types/KotlinType;>;
        //    StackMapTable: 00 03 FC 00 26 07 00 2D FF 00 30 00 09 00 00 00 07 00 5D 00 00 07 00 57 00 07 00 5F 00 00 FF 00 35 00 07 00 00 00 00 00 00 07 00 57 00 00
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
    protected Void reportSupertypeLoopError(@NotNull final KotlinType type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        throw new IllegalStateException("There should be no cycles for deserialized type parameters, but found for: " + this);
    }
    
    @NotNull
    public final ProtoBuf.TypeParameter getProto() {
        return this.proto;
    }
    
    public DeserializedTypeParameterDescriptor(@NotNull final DeserializationContext c, @NotNull final ProtoBuf.TypeParameter proto, final int index) {
        Intrinsics.checkParameterIsNotNull(c, "c");
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        final StorageManager storageManager = c.getStorageManager();
        final DeclarationDescriptor containingDeclaration = c.getContainingDeclaration();
        final Name name = NameResolverUtilKt.getName(c.getNameResolver(), proto.getName());
        final ProtoEnumFlags instance = ProtoEnumFlags.INSTANCE;
        final ProtoBuf.TypeParameter.Variance variance = proto.getVariance();
        Intrinsics.checkExpressionValueIsNotNull(variance, "proto.variance");
        super(storageManager, containingDeclaration, name, instance.variance(variance), proto.getReified(), index, SourceElement.NO_SOURCE, SupertypeLoopChecker.EMPTY.INSTANCE);
        this.c = c;
        this.proto = proto;
        this.annotations = new DeserializedAnnotations(this.c.getStorageManager(), (Function0<? extends List<? extends AnnotationDescriptor>>)new DeserializedTypeParameterDescriptor$annotations.DeserializedTypeParameterDescriptor$annotations$1(this));
    }
}

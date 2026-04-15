// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public interface AnnotationAndConstantLoader<A, C>
{
    @NotNull
    List<A> loadClassAnnotations(@NotNull final ProtoContainer.Class p0);
    
    @NotNull
    List<A> loadCallableAnnotations(@NotNull final ProtoContainer p0, @NotNull final MessageLite p1, @NotNull final AnnotatedCallableKind p2);
    
    @NotNull
    List<A> loadPropertyBackingFieldAnnotations(@NotNull final ProtoContainer p0, @NotNull final ProtoBuf.Property p1);
    
    @NotNull
    List<A> loadPropertyDelegateFieldAnnotations(@NotNull final ProtoContainer p0, @NotNull final ProtoBuf.Property p1);
    
    @NotNull
    List<A> loadEnumEntryAnnotations(@NotNull final ProtoContainer p0, @NotNull final ProtoBuf.EnumEntry p1);
    
    @NotNull
    List<A> loadValueParameterAnnotations(@NotNull final ProtoContainer p0, @NotNull final MessageLite p1, @NotNull final AnnotatedCallableKind p2, final int p3, @NotNull final ProtoBuf.ValueParameter p4);
    
    @NotNull
    List<A> loadExtensionReceiverParameterAnnotations(@NotNull final ProtoContainer p0, @NotNull final MessageLite p1, @NotNull final AnnotatedCallableKind p2);
    
    @NotNull
    List<A> loadTypeAnnotations(@NotNull final ProtoBuf.Type p0, @NotNull final NameResolver p1);
    
    @NotNull
    List<A> loadTypeParameterAnnotations(@NotNull final ProtoBuf.TypeParameter p0, @NotNull final NameResolver p1);
    
    @Nullable
    C loadPropertyConstant(@NotNull final ProtoContainer p0, @NotNull final ProtoBuf.Property p1, @NotNull final KotlinType p2);
}

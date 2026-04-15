// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.protobuf.Internal;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;

public abstract class ProtoContainer
{
    @NotNull
    private final NameResolver nameResolver;
    @NotNull
    private final TypeTable typeTable;
    @Nullable
    private final SourceElement source;
    
    @NotNull
    public abstract FqName debugFqName();
    
    @NotNull
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + ": " + this.debugFqName();
    }
    
    @NotNull
    public final NameResolver getNameResolver() {
        return this.nameResolver;
    }
    
    @NotNull
    public final TypeTable getTypeTable() {
        return this.typeTable;
    }
    
    @Nullable
    public final SourceElement getSource() {
        return this.source;
    }
    
    private ProtoContainer(final NameResolver nameResolver, final TypeTable typeTable, final SourceElement source) {
        this.nameResolver = nameResolver;
        this.typeTable = typeTable;
        this.source = source;
    }
    
    public static final class Class extends ProtoContainer
    {
        @NotNull
        private final ClassId classId;
        @NotNull
        private final ProtoBuf.Class.Kind kind;
        private final boolean isInner;
        @NotNull
        private final ProtoBuf.Class classProto;
        @Nullable
        private final Class outerClass;
        
        @NotNull
        public final ClassId getClassId() {
            return this.classId;
        }
        
        @NotNull
        public final ProtoBuf.Class.Kind getKind() {
            return this.kind;
        }
        
        public final boolean isInner() {
            return this.isInner;
        }
        
        @NotNull
        @Override
        public FqName debugFqName() {
            final FqName singleFqName = this.classId.asSingleFqName();
            Intrinsics.checkExpressionValueIsNotNull(singleFqName, "classId.asSingleFqName()");
            return singleFqName;
        }
        
        @NotNull
        public final ProtoBuf.Class getClassProto() {
            return this.classProto;
        }
        
        @Nullable
        public final Class getOuterClass() {
            return this.outerClass;
        }
        
        public Class(@NotNull final ProtoBuf.Class classProto, @NotNull final NameResolver nameResolver, @NotNull final TypeTable typeTable, @Nullable final SourceElement source, @Nullable final Class outerClass) {
            Intrinsics.checkParameterIsNotNull(classProto, "classProto");
            Intrinsics.checkParameterIsNotNull(nameResolver, "nameResolver");
            Intrinsics.checkParameterIsNotNull(typeTable, "typeTable");
            super(nameResolver, typeTable, source, null);
            this.classProto = classProto;
            this.outerClass = outerClass;
            this.classId = NameResolverUtilKt.getClassId(nameResolver, this.classProto.getFqName());
            Internal.EnumLite class1;
            if ((class1 = Flags.CLASS_KIND.get(this.classProto.getFlags())) == null) {
                class1 = ProtoBuf.Class.Kind.CLASS;
            }
            this.kind = (ProtoBuf.Class.Kind)class1;
            final Boolean value = Flags.IS_INNER.get(this.classProto.getFlags());
            Intrinsics.checkExpressionValueIsNotNull(value, "Flags.IS_INNER.get(classProto.flags)");
            this.isInner = value;
        }
    }
    
    public static final class Package extends ProtoContainer
    {
        @NotNull
        private final FqName fqName;
        
        @NotNull
        @Override
        public FqName debugFqName() {
            return this.fqName;
        }
        
        public Package(@NotNull final FqName fqName, @NotNull final NameResolver nameResolver, @NotNull final TypeTable typeTable, @Nullable final SourceElement source) {
            Intrinsics.checkParameterIsNotNull(fqName, "fqName");
            Intrinsics.checkParameterIsNotNull(nameResolver, "nameResolver");
            Intrinsics.checkParameterIsNotNull(typeTable, "typeTable");
            super(nameResolver, typeTable, source, null);
            this.fqName = fqName;
        }
    }
}

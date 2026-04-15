// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;

public final class ClassData
{
    @NotNull
    private final NameResolver nameResolver;
    @NotNull
    private final ProtoBuf.Class classProto;
    @NotNull
    private final BinaryVersion metadataVersion;
    @NotNull
    private final SourceElement sourceElement;
    
    public ClassData(@NotNull final NameResolver nameResolver, @NotNull final ProtoBuf.Class classProto, @NotNull final BinaryVersion metadataVersion, @NotNull final SourceElement sourceElement) {
        Intrinsics.checkParameterIsNotNull(nameResolver, "nameResolver");
        Intrinsics.checkParameterIsNotNull(classProto, "classProto");
        Intrinsics.checkParameterIsNotNull(metadataVersion, "metadataVersion");
        Intrinsics.checkParameterIsNotNull(sourceElement, "sourceElement");
        this.nameResolver = nameResolver;
        this.classProto = classProto;
        this.metadataVersion = metadataVersion;
        this.sourceElement = sourceElement;
    }
    
    @NotNull
    public final NameResolver component1() {
        return this.nameResolver;
    }
    
    @NotNull
    public final ProtoBuf.Class component2() {
        return this.classProto;
    }
    
    @NotNull
    public final BinaryVersion component3() {
        return this.metadataVersion;
    }
    
    @NotNull
    public final SourceElement component4() {
        return this.sourceElement;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "ClassData(nameResolver=" + this.nameResolver + ", classProto=" + this.classProto + ", metadataVersion=" + this.metadataVersion + ", sourceElement=" + this.sourceElement + ")";
    }
    
    @Override
    public int hashCode() {
        final NameResolver nameResolver = this.nameResolver;
        final int n = ((nameResolver != null) ? nameResolver.hashCode() : 0) * 31;
        final ProtoBuf.Class classProto = this.classProto;
        final int n2 = (n + ((classProto != null) ? classProto.hashCode() : 0)) * 31;
        final BinaryVersion metadataVersion = this.metadataVersion;
        final int n3 = (n2 + ((metadataVersion != null) ? metadataVersion.hashCode() : 0)) * 31;
        final SourceElement sourceElement = this.sourceElement;
        return n3 + ((sourceElement != null) ? sourceElement.hashCode() : 0);
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (this != o) {
            if (o instanceof ClassData) {
                final ClassData classData = (ClassData)o;
                if (Intrinsics.areEqual(this.nameResolver, classData.nameResolver) && Intrinsics.areEqual(this.classProto, classData.classProto) && Intrinsics.areEqual(this.metadataVersion, classData.metadataVersion) && Intrinsics.areEqual(this.sourceElement, classData.sourceElement)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
}

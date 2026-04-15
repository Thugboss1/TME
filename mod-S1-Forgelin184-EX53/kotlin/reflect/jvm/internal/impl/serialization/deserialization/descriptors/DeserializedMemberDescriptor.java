// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirement;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;

public interface DeserializedMemberDescriptor extends MemberDescriptor, DescriptorWithContainerSource
{
    @NotNull
    MessageLite getProto();
    
    @NotNull
    NameResolver getNameResolver();
    
    @NotNull
    TypeTable getTypeTable();
    
    @NotNull
    VersionRequirementTable getVersionRequirementTable();
    
    @NotNull
    List<VersionRequirement> getVersionRequirements();
    
    public static final class DefaultImpls
    {
        @NotNull
        public static List<VersionRequirement> getVersionRequirements(final DeserializedMemberDescriptor $this) {
            return VersionRequirement.Companion.create($this.getProto(), $this.getNameResolver(), $this.getVersionRequirementTable());
        }
    }
    
    public enum CoroutinesCompatibilityMode
    {
        COMPATIBLE, 
        NEEDS_WRAPPER, 
        INCOMPATIBLE;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirement;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

public interface DeserializedCallableMemberDescriptor extends CallableMemberDescriptor, DeserializedMemberDescriptor
{
    public static final class DefaultImpls
    {
        @NotNull
        public static List<VersionRequirement> getVersionRequirements(final DeserializedCallableMemberDescriptor $this) {
            return DeserializedMemberDescriptor.DefaultImpls.getVersionRequirements($this);
        }
    }
}

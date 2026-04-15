// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import kotlin.jvm.JvmStatic;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

public final class MemberSignature
{
    @NotNull
    private final String signature;
    public static final Companion Companion;
    
    @NotNull
    public final String getSignature$descriptors_jvm() {
        return this.signature;
    }
    
    private MemberSignature(final String signature) {
        this.signature = signature;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "MemberSignature(signature=" + this.signature + ")";
    }
    
    @Override
    public int hashCode() {
        final String signature = this.signature;
        return (signature != null) ? signature.hashCode() : 0;
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        return this == o || (o instanceof MemberSignature && Intrinsics.areEqual(this.signature, ((MemberSignature)o).signature));
    }
    
    public static final class Companion
    {
        @JvmStatic
        @NotNull
        public final MemberSignature fromMethod(@NotNull final NameResolver nameResolver, @NotNull final JvmProtoBuf.JvmMethodSignature signature) {
            Intrinsics.checkParameterIsNotNull(nameResolver, "nameResolver");
            Intrinsics.checkParameterIsNotNull(signature, "signature");
            return this.fromMethodNameAndDesc(nameResolver.getString(signature.getName()), nameResolver.getString(signature.getDesc()));
        }
        
        @JvmStatic
        @NotNull
        public final MemberSignature fromMethodNameAndDesc(@NotNull final String name, @NotNull final String desc) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            Intrinsics.checkParameterIsNotNull(desc, "desc");
            return new MemberSignature(name + desc, null);
        }
        
        @JvmStatic
        @NotNull
        public final MemberSignature fromFieldNameAndDesc(@NotNull final String name, @NotNull final String desc) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            Intrinsics.checkParameterIsNotNull(desc, "desc");
            return new MemberSignature(name + '#' + desc, null);
        }
        
        @JvmStatic
        @NotNull
        public final MemberSignature fromJvmMemberSignature(@NotNull final JvmMemberSignature signature) {
            Intrinsics.checkParameterIsNotNull(signature, "signature");
            MemberSignature memberSignature;
            if (signature instanceof JvmMemberSignature.Method) {
                memberSignature = this.fromMethodNameAndDesc(signature.getName(), signature.getDesc());
            }
            else {
                if (!(signature instanceof JvmMemberSignature.Field)) {
                    throw new NoWhenBranchMatchedException();
                }
                memberSignature = this.fromFieldNameAndDesc(signature.getName(), signature.getDesc());
            }
            return memberSignature;
        }
        
        @JvmStatic
        @NotNull
        public final MemberSignature fromMethodSignatureAndParameterIndex(@NotNull final MemberSignature signature, final int index) {
            Intrinsics.checkParameterIsNotNull(signature, "signature");
            return new MemberSignature(signature.getSignature$descriptors_jvm() + '@' + index, null);
        }
        
        private Companion() {
        }
    }
}

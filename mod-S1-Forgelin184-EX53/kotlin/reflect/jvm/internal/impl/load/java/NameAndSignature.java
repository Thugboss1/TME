// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.Name;

final class NameAndSignature
{
    @NotNull
    private final Name name;
    @NotNull
    private final String signature;
    
    @NotNull
    public final Name getName() {
        return this.name;
    }
    
    @NotNull
    public final String getSignature() {
        return this.signature;
    }
    
    public NameAndSignature(@NotNull final Name name, @NotNull final String signature) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(signature, "signature");
        this.name = name;
        this.signature = signature;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "NameAndSignature(name=" + this.name + ", signature=" + this.signature + ")";
    }
    
    @Override
    public int hashCode() {
        final Name name = this.name;
        final int n = ((name != null) ? name.hashCode() : 0) * 31;
        final String signature = this.signature;
        return n + ((signature != null) ? signature.hashCode() : 0);
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (this != o) {
            if (o instanceof NameAndSignature) {
                final NameAndSignature nameAndSignature = (NameAndSignature)o;
                if (Intrinsics.areEqual(this.name, nameAndSignature.name) && Intrinsics.areEqual(this.signature, nameAndSignature.signature)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
}

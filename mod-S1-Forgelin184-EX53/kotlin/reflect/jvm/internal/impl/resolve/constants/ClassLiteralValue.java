// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.constants;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

public final class ClassLiteralValue
{
    @NotNull
    private final ClassId classId;
    private final int arrayNestedness;
    
    @NotNull
    @Override
    public String toString() {
        final StringBuilder $this$buildString;
        final StringBuilder sb = $this$buildString = new StringBuilder();
        final int n = 0;
        for (int arrayNestedness = this.arrayNestedness, i = 0; i < arrayNestedness; ++i) {
            final int it = i;
            final int n2 = 0;
            $this$buildString.append("kotlin/Array<");
        }
        $this$buildString.append(this.classId);
        for (int arrayNestedness2 = this.arrayNestedness, j = 0; j < arrayNestedness2; ++j) {
            final int it = j;
            final int n3 = 0;
            $this$buildString.append(">");
        }
        final String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
    
    @NotNull
    public final ClassId getClassId() {
        return this.classId;
    }
    
    public final int getArrayNestedness() {
        return this.arrayNestedness;
    }
    
    public ClassLiteralValue(@NotNull final ClassId classId, final int arrayNestedness) {
        Intrinsics.checkParameterIsNotNull(classId, "classId");
        this.classId = classId;
        this.arrayNestedness = arrayNestedness;
    }
    
    @NotNull
    public final ClassId component1() {
        return this.classId;
    }
    
    public final int component2() {
        return this.arrayNestedness;
    }
    
    @Override
    public int hashCode() {
        final ClassId classId = this.classId;
        return ((classId != null) ? classId.hashCode() : 0) * 31 + this.arrayNestedness;
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (this != o) {
            if (o instanceof ClassLiteralValue) {
                final ClassLiteralValue classLiteralValue = (ClassLiteralValue)o;
                if (Intrinsics.areEqual(this.classId, classLiteralValue.classId) && this.arrayNestedness == classLiteralValue.arrayNestedness) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
}

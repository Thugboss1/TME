// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class JvmDescriptorTypeWriter<T>
{
    private int jvmCurrentTypeArrayLevel;
    @Nullable
    private T jvmCurrentType;
    private final JvmTypeFactory<T> jvmTypeFactory;
    
    public void writeArrayType() {
        if (this.jvmCurrentType == null) {
            ++this.jvmCurrentTypeArrayLevel;
            final int jvmCurrentTypeArrayLevel = this.jvmCurrentTypeArrayLevel;
        }
    }
    
    public void writeArrayEnd() {
    }
    
    public void writeClass(@NotNull final T objectType) {
        Intrinsics.checkParameterIsNotNull(objectType, "objectType");
        this.writeJvmTypeAsIs(objectType);
    }
    
    protected final void writeJvmTypeAsIs(@NotNull final T type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        if (this.jvmCurrentType == null) {
            this.jvmCurrentType = ((this.jvmCurrentTypeArrayLevel > 0) ? this.jvmTypeFactory.createFromString(StringsKt__StringsJVMKt.repeat("[", this.jvmCurrentTypeArrayLevel) + this.jvmTypeFactory.toString(type)) : type);
        }
    }
    
    public void writeTypeVariable(@NotNull final Name name, @NotNull final T type) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(type, "type");
        this.writeJvmTypeAsIs(type);
    }
}

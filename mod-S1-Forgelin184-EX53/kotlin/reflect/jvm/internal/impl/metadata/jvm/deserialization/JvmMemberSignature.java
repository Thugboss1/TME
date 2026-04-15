// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public abstract class JvmMemberSignature
{
    @NotNull
    public abstract String getName();
    
    @NotNull
    public abstract String getDesc();
    
    @NotNull
    @Override
    public final String toString() {
        return this.asString();
    }
    
    @NotNull
    public abstract String asString();
    
    private JvmMemberSignature() {
    }
    
    public static final class Method extends JvmMemberSignature
    {
        @NotNull
        private final String name;
        @NotNull
        private final String desc;
        
        @NotNull
        @Override
        public String asString() {
            return this.getName() + this.getDesc();
        }
        
        @NotNull
        @Override
        public String getName() {
            return this.name;
        }
        
        @NotNull
        @Override
        public String getDesc() {
            return this.desc;
        }
        
        public Method(@NotNull final String name, @NotNull final String desc) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            Intrinsics.checkParameterIsNotNull(desc, "desc");
            super(null);
            this.name = name;
            this.desc = desc;
        }
        
        @Override
        public int hashCode() {
            final String name = this.getName();
            final int n = ((name != null) ? name.hashCode() : 0) * 31;
            final String desc = this.getDesc();
            return n + ((desc != null) ? desc.hashCode() : 0);
        }
        
        @Override
        public boolean equals(@Nullable final Object o) {
            if (this != o) {
                if (o instanceof Method) {
                    final Method method = (Method)o;
                    if (Intrinsics.areEqual(this.getName(), method.getName()) && Intrinsics.areEqual(this.getDesc(), method.getDesc())) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }
    }
    
    public static final class Field extends JvmMemberSignature
    {
        @NotNull
        private final String name;
        @NotNull
        private final String desc;
        
        @NotNull
        @Override
        public String asString() {
            return this.getName() + ':' + this.getDesc();
        }
        
        @NotNull
        @Override
        public String getName() {
            return this.name;
        }
        
        @NotNull
        @Override
        public String getDesc() {
            return this.desc;
        }
        
        public Field(@NotNull final String name, @NotNull final String desc) {
            Intrinsics.checkParameterIsNotNull(name, "name");
            Intrinsics.checkParameterIsNotNull(desc, "desc");
            super(null);
            this.name = name;
            this.desc = desc;
        }
        
        @NotNull
        public final String component1() {
            return this.getName();
        }
        
        @NotNull
        public final String component2() {
            return this.getDesc();
        }
        
        @Override
        public int hashCode() {
            final String name = this.getName();
            final int n = ((name != null) ? name.hashCode() : 0) * 31;
            final String desc = this.getDesc();
            return n + ((desc != null) ? desc.hashCode() : 0);
        }
        
        @Override
        public boolean equals(@Nullable final Object o) {
            if (this != o) {
                if (o instanceof Field) {
                    final Field field = (Field)o;
                    if (Intrinsics.areEqual(this.getName(), field.getName()) && Intrinsics.areEqual(this.getDesc(), field.getDesc())) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }
    }
}

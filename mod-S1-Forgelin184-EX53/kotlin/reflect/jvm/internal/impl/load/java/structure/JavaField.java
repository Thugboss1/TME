// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.structure;

import org.jetbrains.annotations.NotNull;

public interface JavaField extends JavaMember
{
    boolean isEnumEntry();
    
    @NotNull
    JavaType getType();
    
    boolean getHasConstantNotNullInitializer();
}

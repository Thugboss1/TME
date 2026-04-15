// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.structure;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;

public interface JavaModifierListOwner extends JavaElement
{
    boolean isAbstract();
    
    boolean isStatic();
    
    boolean isFinal();
    
    @NotNull
    Visibility getVisibility();
}

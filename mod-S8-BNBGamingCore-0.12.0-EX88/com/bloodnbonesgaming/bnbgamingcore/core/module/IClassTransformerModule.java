// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.core.module;

import com.bloodnbonesgaming.bnbgamingcore.core.util.ASMAdditionRegistry;
import net.minecraft.launchwrapper.IClassTransformer;

public interface IClassTransformerModule extends IClassTransformer
{
    String[] getClassesToTransform();
    
    String getModuleName();
    
    boolean canBeDisabled();
    
    void registerAdditions(final ASMAdditionRegistry p0);
}

// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.resources;

import net.minecraft.util.ResourceLocation;

public interface ITextureResourceLocation
{
    void loadTexture();
    
    ResourceLocation getResourceLocation();
    
    boolean isReady();
    
    int getHeight();
    
    int getWidth();
}

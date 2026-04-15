// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.integration.jei;

import net.minecraft.client.Minecraft;

public interface IRecipeRenderer
{
    int getWidth();
    
    int getHeight();
    
    String getTitle();
    
    void render(final Minecraft p0, final int p1, final int p2, final int p3, final int p4);
    
    boolean handleClick(final Minecraft p0, final int p1, final int p2, final int p3);
}

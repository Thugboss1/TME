// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.integration;

import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;

public interface IRecipeRenderer
{
    int getWidth();
    
    int getHeight();
    
    String getTitle();
    
    void render(final Minecraft p0, final int p1, final int p2, final int p3, final int p4);
    
    void renderOverlay(final Minecraft p0, final int p1, final int p2);
    
    boolean handleRecipeClick(final Minecraft p0, final int p1, final int p2, final boolean p3);
    
    @Nullable
    Object getIngredientUnderMouse(final int p0, final int p1);
}

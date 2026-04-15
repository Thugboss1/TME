// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.api;

import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public interface ITouchAction
{
    boolean enableTouch(final ItemStack p0);
    
    boolean runTouchAction(final World p0, final ICardReader p1, final ItemStack p2);
    
    void renderImage(final TextureManager p0, final ICardReader p1);
}

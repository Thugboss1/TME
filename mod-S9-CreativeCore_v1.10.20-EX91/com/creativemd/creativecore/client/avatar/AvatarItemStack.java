// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.client.avatar;

import com.creativemd.creativecore.common.gui.GuiRenderHelper;
import net.minecraft.item.ItemStack;

public class AvatarItemStack extends Avatar
{
    public ItemStack stack;
    
    public AvatarItemStack(final ItemStack stack) {
        this.stack = stack;
    }
    
    @Override
    public void handleRendering(final GuiRenderHelper helper, final int width, final int height) {
        helper.drawItemStack(this.stack, 0, 0, width, height);
    }
}

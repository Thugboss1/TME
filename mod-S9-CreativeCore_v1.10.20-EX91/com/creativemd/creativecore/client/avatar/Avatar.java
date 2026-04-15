// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.client.avatar;

import com.creativemd.creativecore.common.gui.GuiRenderHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public abstract class Avatar
{
    public abstract void handleRendering(final GuiRenderHelper p0, final int p1, final int p2);
}

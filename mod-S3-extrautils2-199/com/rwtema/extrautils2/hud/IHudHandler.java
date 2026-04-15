// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.hud;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraftforge.client.GuiIngameForge;

public interface IHudHandler
{
    @SideOnly(Side.CLIENT)
    void render(final GuiIngameForge p0, final ScaledResolution p1, final float p2);
}

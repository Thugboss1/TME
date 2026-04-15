// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;

public interface IHUDRenderable
{
    @SideOnly(Side.CLIENT)
    void renderHUDPlz(final Minecraft p0, final ScaledResolution p1);
}

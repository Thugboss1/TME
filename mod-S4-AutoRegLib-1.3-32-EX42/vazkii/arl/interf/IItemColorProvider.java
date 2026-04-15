// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.interf;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IItemColor;

public interface IItemColorProvider
{
    @SideOnly(Side.CLIENT)
    IItemColor getItemColor();
}

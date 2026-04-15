// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IItemColor;

public interface IColoredItem
{
    @SideOnly(Side.CLIENT)
    IItemColor getItemColor();
}

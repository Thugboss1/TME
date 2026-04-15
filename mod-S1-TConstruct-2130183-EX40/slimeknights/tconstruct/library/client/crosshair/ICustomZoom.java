// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.client.crosshair;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public interface ICustomZoom
{
    float getZoomLevel(final ItemStack p0, final EntityPlayer p1);
}

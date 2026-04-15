// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.client.crosshair;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public interface ICustomCrosshairUser
{
    @SideOnly(Side.CLIENT)
    ICrosshair getCrosshair(final ItemStack p0, final EntityPlayer p1);
    
    @SideOnly(Side.CLIENT)
    float getCrosshairState(final ItemStack p0, final EntityPlayer p1);
}

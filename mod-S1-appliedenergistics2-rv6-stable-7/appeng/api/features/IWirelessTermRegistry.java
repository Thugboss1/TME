// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.features;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public interface IWirelessTermRegistry
{
    void registerWirelessHandler(final IWirelessTermHandler p0);
    
    boolean isWirelessTerminal(final ItemStack p0);
    
    IWirelessTermHandler getWirelessTerminalHandler(final ItemStack p0);
    
    void openWirelessTerminalGui(final ItemStack p0, final World p1, final EntityPlayer p2);
}

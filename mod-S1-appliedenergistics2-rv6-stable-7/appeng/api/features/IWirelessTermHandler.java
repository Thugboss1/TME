// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.features;

import appeng.api.util.IConfigManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public interface IWirelessTermHandler extends INetworkEncodable
{
    boolean canHandle(final ItemStack p0);
    
    boolean usePower(final EntityPlayer p0, final double p1, final ItemStack p2);
    
    boolean hasPower(final EntityPlayer p0, final double p1, final ItemStack p2);
    
    IConfigManager getConfigManager(final ItemStack p0);
}

// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.features;

import net.minecraft.item.ItemStack;

public interface INetworkEncodable
{
    String getEncryptionKey(final ItemStack p0);
    
    void setEncryptionKey(final ItemStack p0, final String p1, final String p2);
}

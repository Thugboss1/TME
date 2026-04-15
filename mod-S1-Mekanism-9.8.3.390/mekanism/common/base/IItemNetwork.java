// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import io.netty.buffer.ByteBuf;
import net.minecraft.item.ItemStack;

public interface IItemNetwork
{
    void handlePacketData(final ItemStack p0, final ByteBuf p1);
}

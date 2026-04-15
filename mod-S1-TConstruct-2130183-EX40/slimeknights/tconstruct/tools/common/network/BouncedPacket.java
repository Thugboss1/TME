// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.inventory.EntityEquipmentSlot;
import slimeknights.tconstruct.gadgets.item.ItemSlimeBoots;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.client.network.NetHandlerPlayClient;
import slimeknights.mantle.network.AbstractPacketThreadsafe;

public class BouncedPacket extends AbstractPacketThreadsafe
{
    public void handleClientSafe(final NetHandlerPlayClient netHandler) {
        throw new UnsupportedOperationException("Serverside only");
    }
    
    public void handleServerSafe(final NetHandlerPlayServer netHandler) {
        if (netHandler.field_147369_b.func_184582_a(EntityEquipmentSlot.FEET).func_77973_b() instanceof ItemSlimeBoots) {
            netHandler.field_147369_b.field_70143_R = 0.0f;
        }
    }
    
    public void fromBytes(final ByteBuf buf) {
    }
    
    public void toBytes(final ByteBuf buf) {
    }
}

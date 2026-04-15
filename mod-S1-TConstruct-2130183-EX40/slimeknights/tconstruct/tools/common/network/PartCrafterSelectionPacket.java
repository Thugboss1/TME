// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.common.network;

import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.inventory.Container;
import slimeknights.tconstruct.tools.common.inventory.ContainerPartBuilder;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.item.ItemStack;
import slimeknights.mantle.network.AbstractPacketThreadsafe;

public class PartCrafterSelectionPacket extends AbstractPacketThreadsafe
{
    public ItemStack pattern;
    
    public PartCrafterSelectionPacket() {
    }
    
    public PartCrafterSelectionPacket(final ItemStack pattern) {
        this.pattern = pattern;
    }
    
    public void handleClientSafe(final NetHandlerPlayClient netHandler) {
        throw new UnsupportedOperationException("Serverside only");
    }
    
    public void handleServerSafe(final NetHandlerPlayServer netHandler) {
        final Container container = netHandler.field_147369_b.field_71070_bA;
        if (container instanceof ContainerPartBuilder) {
            ((ContainerPartBuilder)container).setPattern(this.pattern);
        }
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.pattern = ByteBufUtils.readItemStack(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        ByteBufUtils.writeItemStack(buf, this.pattern);
    }
}

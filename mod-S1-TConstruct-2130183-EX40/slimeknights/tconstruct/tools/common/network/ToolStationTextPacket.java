// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.common.network;

import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import java.util.Iterator;
import net.minecraft.world.WorldServer;
import slimeknights.mantle.network.AbstractPacket;
import slimeknights.tconstruct.common.TinkerNetwork;
import net.minecraft.entity.player.EntityPlayerMP;
import slimeknights.mantle.inventory.BaseContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.inventory.Container;
import slimeknights.tconstruct.tools.common.inventory.ContainerToolStation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import slimeknights.mantle.network.AbstractPacketThreadsafe;

public class ToolStationTextPacket extends AbstractPacketThreadsafe
{
    public String text;
    
    public ToolStationTextPacket() {
    }
    
    public ToolStationTextPacket(final String text) {
        this.text = text;
    }
    
    public void handleClientSafe(final NetHandlerPlayClient netHandler) {
        final Container container = Minecraft.func_71410_x().field_71439_g.field_71070_bA;
        if (container instanceof ContainerToolStation) {
            ((ContainerToolStation)container).setToolName(this.text);
        }
    }
    
    public void handleServerSafe(final NetHandlerPlayServer netHandler) {
        final Container container = netHandler.field_147369_b.field_71070_bA;
        if (container instanceof ContainerToolStation) {
            ((ContainerToolStation)container).setToolName(this.text);
            final WorldServer server = netHandler.field_147369_b.func_71121_q();
            for (final EntityPlayer player : server.field_73010_i) {
                if (player.field_71070_bA instanceof ContainerToolStation && ((ContainerToolStation)container).sameGui((BaseContainer)player.field_71070_bA)) {
                    TinkerNetwork.sendTo((AbstractPacket)this, (EntityPlayerMP)player);
                }
            }
        }
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.text = ByteBufUtils.readUTF8String(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, this.text);
    }
}

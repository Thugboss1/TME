// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.common.network;

import net.minecraft.item.Item;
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
import slimeknights.tconstruct.tools.common.client.GuiToolStation;
import slimeknights.tconstruct.tools.common.inventory.ContainerToolStation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import slimeknights.tconstruct.library.tools.ToolCore;
import slimeknights.mantle.network.AbstractPacketThreadsafe;

public class ToolStationSelectionPacket extends AbstractPacketThreadsafe
{
    public ToolCore tool;
    public int activeSlots;
    
    public ToolStationSelectionPacket() {
    }
    
    public ToolStationSelectionPacket(final ToolCore tool, final int activeSlots) {
        this.tool = tool;
        this.activeSlots = activeSlots;
    }
    
    public void handleClientSafe(final NetHandlerPlayClient netHandler) {
        final Container container = Minecraft.func_71410_x().field_71439_g.field_71070_bA;
        if (container instanceof ContainerToolStation) {
            ((ContainerToolStation)container).setToolSelection(this.tool, this.activeSlots);
            if (Minecraft.func_71410_x().field_71462_r instanceof GuiToolStation) {
                ((GuiToolStation)Minecraft.func_71410_x().field_71462_r).onToolSelectionPacket(this);
            }
        }
    }
    
    public void handleServerSafe(final NetHandlerPlayServer netHandler) {
        final Container container = netHandler.field_147369_b.field_71070_bA;
        if (container instanceof ContainerToolStation) {
            ((ContainerToolStation)container).setToolSelection(this.tool, this.activeSlots);
            final WorldServer server = netHandler.field_147369_b.func_71121_q();
            for (final EntityPlayer player : server.field_73010_i) {
                if (player == netHandler.field_147369_b) {
                    continue;
                }
                if (!(player.field_71070_bA instanceof ContainerToolStation) || !((BaseContainer)container).sameGui((BaseContainer)player.field_71070_bA)) {
                    continue;
                }
                ((ContainerToolStation)player.field_71070_bA).setToolSelection(this.tool, this.activeSlots);
                TinkerNetwork.sendTo((AbstractPacket)this, (EntityPlayerMP)player);
            }
        }
    }
    
    public void fromBytes(final ByteBuf buf) {
        final int id = buf.readShort();
        if (id > -1) {
            final Item item = Item.func_150899_d(id);
            if (item instanceof ToolCore) {
                this.tool = (ToolCore)item;
            }
        }
        this.activeSlots = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        if (this.tool == null) {
            buf.writeShort(-1);
        }
        else {
            buf.writeShort(Item.func_150891_b((Item)this.tool));
        }
        buf.writeInt(this.activeSlots);
    }
}

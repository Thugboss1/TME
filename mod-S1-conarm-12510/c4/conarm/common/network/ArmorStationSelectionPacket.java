// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.network;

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
import c4.conarm.client.gui.GuiArmorStation;
import c4.conarm.common.inventory.ContainerArmorStation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import c4.conarm.lib.armor.ArmorCore;
import slimeknights.mantle.network.AbstractPacketThreadsafe;

public class ArmorStationSelectionPacket extends AbstractPacketThreadsafe
{
    public ArmorCore armor;
    public int activeSlots;
    
    public ArmorStationSelectionPacket() {
    }
    
    public ArmorStationSelectionPacket(final ArmorCore armor, final int activeSlots) {
        this.armor = armor;
        this.activeSlots = activeSlots;
    }
    
    public void handleClientSafe(final NetHandlerPlayClient netHandler) {
        final Container container = Minecraft.func_71410_x().field_71439_g.field_71070_bA;
        if (container instanceof ContainerArmorStation) {
            ((ContainerArmorStation)container).setArmorSelection(this.armor, this.activeSlots);
            if (Minecraft.func_71410_x().field_71462_r instanceof GuiArmorStation) {
                ((GuiArmorStation)Minecraft.func_71410_x().field_71462_r).onArmorSelectionPacket(this);
            }
        }
    }
    
    public void handleServerSafe(final NetHandlerPlayServer netHandler) {
        final Container container = netHandler.field_147369_b.field_71070_bA;
        if (container instanceof ContainerArmorStation) {
            ((ContainerArmorStation)container).setArmorSelection(this.armor, this.activeSlots);
            final WorldServer server = netHandler.field_147369_b.func_71121_q();
            for (final EntityPlayer player : server.field_73010_i) {
                if (player == netHandler.field_147369_b) {
                    continue;
                }
                if (!(player.field_71070_bA instanceof ContainerArmorStation)) {
                    continue;
                }
                if (!((BaseContainer)container).sameGui((BaseContainer)player.field_71070_bA)) {
                    continue;
                }
                ((ContainerArmorStation)player.field_71070_bA).setArmorSelection(this.armor, this.activeSlots);
                TinkerNetwork.sendTo((AbstractPacket)this, (EntityPlayerMP)player);
            }
        }
    }
    
    public void fromBytes(final ByteBuf buf) {
        final int id = buf.readShort();
        if (id > -1) {
            final Item item = Item.func_150899_d(id);
            if (item instanceof ArmorCore) {
                this.armor = (ArmorCore)item;
            }
        }
        this.activeSlots = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        if (this.armor == null) {
            buf.writeShort(-1);
        }
        else {
            buf.writeShort(Item.func_150891_b((Item)this.armor));
        }
        buf.writeInt(this.activeSlots);
    }
}

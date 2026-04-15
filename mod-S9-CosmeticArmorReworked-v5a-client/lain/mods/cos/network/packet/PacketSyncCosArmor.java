// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos.network.packet;

import java.io.IOException;
import net.minecraft.network.PacketBuffer;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import lain.mods.cos.inventory.InventoryCosArmor;
import net.minecraftforge.fml.client.FMLClientHandler;
import lain.mods.cos.CosmeticArmorReworked;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import java.util.UUID;
import lain.mods.cos.network.NetworkPacket;

public class PacketSyncCosArmor extends NetworkPacket
{
    UUID uuid;
    int slot;
    boolean isSkinArmor;
    ItemStack itemCosArmor;
    
    public PacketSyncCosArmor() {
    }
    
    public PacketSyncCosArmor(final EntityPlayer player, final int slot) {
        this.uuid = player.func_110124_au();
        this.slot = slot;
        this.isSkinArmor = CosmeticArmorReworked.invMan.getCosArmorInventory(this.uuid).isSkinArmor(slot);
        this.itemCosArmor = CosmeticArmorReworked.invMan.getCosArmorInventory(this.uuid).func_70301_a(slot);
    }
    
    @Override
    public void handlePacketClient() {
        FMLClientHandler.instance().getClient().func_152344_a(() -> {
            final InventoryCosArmor inv = CosmeticArmorReworked.invMan.getCosArmorInventoryClient(this.uuid);
            inv.func_70299_a(this.slot, this.itemCosArmor);
            inv.setSkinArmor(this.slot, this.isSkinArmor);
        });
    }
    
    @Override
    public void handlePacketServer(final EntityPlayerMP player) {
    }
    
    @Override
    public void readFromBuffer(final ByteBuf buf) {
        final PacketBuffer pb = new PacketBuffer(buf);
        this.uuid = new UUID(pb.readLong(), pb.readLong());
        this.slot = pb.readByte();
        this.isSkinArmor = pb.readBoolean();
        try {
            this.itemCosArmor = pb.func_150791_c();
        }
        catch (final IOException ex) {}
    }
    
    @Override
    public void writeToBuffer(final ByteBuf buf) {
        final PacketBuffer pb = new PacketBuffer(buf);
        pb.writeLong(this.uuid.getMostSignificantBits());
        pb.writeLong(this.uuid.getLeastSignificantBits());
        pb.writeByte(this.slot);
        pb.writeBoolean(this.isSkinArmor);
        pb.func_150788_a(this.itemCosArmor);
    }
}

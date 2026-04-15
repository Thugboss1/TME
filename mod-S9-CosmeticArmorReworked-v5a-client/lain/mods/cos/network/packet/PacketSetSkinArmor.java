// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos.network.packet;

import net.minecraft.network.PacketBuffer;
import io.netty.buffer.ByteBuf;
import lain.mods.cos.inventory.InventoryCosArmor;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import lain.mods.cos.CosmeticArmorReworked;
import net.minecraft.entity.player.EntityPlayer;
import lain.mods.cos.network.NetworkPacket;

public class PacketSetSkinArmor extends NetworkPacket
{
    int slot;
    boolean isSkinArmor;
    
    public PacketSetSkinArmor() {
    }
    
    public PacketSetSkinArmor(final EntityPlayer player, final int slot) {
        this.slot = slot;
        this.isSkinArmor = CosmeticArmorReworked.invMan.getCosArmorInventoryClient(player.func_110124_au()).isSkinArmor(slot);
    }
    
    @Override
    public void handlePacketClient() {
    }
    
    @Override
    public void handlePacketServer(final EntityPlayerMP player) {
        FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
            final InventoryCosArmor inv = CosmeticArmorReworked.invMan.getCosArmorInventory(player.func_110124_au());
            inv.setSkinArmor(this.slot, this.isSkinArmor);
        });
    }
    
    @Override
    public void readFromBuffer(final ByteBuf buf) {
        final PacketBuffer pb = new PacketBuffer(buf);
        this.slot = pb.readByte();
        this.isSkinArmor = pb.readBoolean();
    }
    
    @Override
    public void writeToBuffer(final ByteBuf buf) {
        final PacketBuffer pb = new PacketBuffer(buf);
        pb.writeByte(this.slot);
        pb.writeBoolean(this.isSkinArmor);
    }
}

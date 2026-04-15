// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.network.packets;

import mezz.jei.startup.ProxyCommon;
import mezz.jei.JustEnoughItems;
import mezz.jei.util.CommandUtilServer;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.PacketBuffer;
import mezz.jei.network.PacketIdServer;
import mezz.jei.network.IPacketId;

public class PacketRequestCheatPermission extends PacketJei
{
    @Override
    public IPacketId getPacketId() {
        return PacketIdServer.CHEAT_PERMISSION_REQUEST;
    }
    
    @Override
    public void writePacketData(final PacketBuffer buf) {
    }
    
    public static void readPacketData(final PacketBuffer buf, final EntityPlayer player) {
        if (player instanceof EntityPlayerMP) {
            final EntityPlayerMP sender = (EntityPlayerMP)player;
            final boolean hasPermission = CommandUtilServer.hasPermission(sender, new ItemStack(Items.field_151156_bN, 64));
            final PacketCheatPermission packetCheatPermission = new PacketCheatPermission(hasPermission);
            final ProxyCommon proxy = JustEnoughItems.getProxy();
            proxy.sendPacketToClient(packetCheatPermission, sender);
        }
    }
}

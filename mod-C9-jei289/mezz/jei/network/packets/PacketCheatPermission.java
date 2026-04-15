// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.network.packets;

import mezz.jei.util.CommandUtilServer;
import net.minecraft.util.text.TextFormatting;
import mezz.jei.config.Config;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.PacketBuffer;
import mezz.jei.network.PacketIdClient;
import mezz.jei.network.IPacketId;

public class PacketCheatPermission extends PacketJei
{
    private final boolean hasPermission;
    
    public PacketCheatPermission(final boolean hasPermission) {
        this.hasPermission = hasPermission;
    }
    
    @Override
    public IPacketId getPacketId() {
        return PacketIdClient.CHEAT_PERMISSION;
    }
    
    @Override
    public void writePacketData(final PacketBuffer buf) {
        buf.writeBoolean(this.hasPermission);
    }
    
    public static void readPacketData(final PacketBuffer buf, final EntityPlayer player) {
        final boolean hasPermission = buf.readBoolean();
        if (!hasPermission && Config.isCheatItemsEnabled()) {
            CommandUtilServer.writeChatMessage(player, "jei.chat.error.no.cheat.permission.1", TextFormatting.RED);
            CommandUtilServer.writeChatMessage(player, "jei.chat.error.no.cheat.permission.2", TextFormatting.RED);
            Config.setCheatItemsEnabled(false);
            player.func_71053_j();
        }
    }
}

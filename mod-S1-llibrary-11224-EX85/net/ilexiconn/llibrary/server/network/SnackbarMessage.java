// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.network;

import net.ilexiconn.llibrary.server.snackbar.SnackbarPosition;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.ilexiconn.llibrary.LLibrary;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import net.ilexiconn.llibrary.server.snackbar.Snackbar;

public class SnackbarMessage extends AbstractMessage<SnackbarMessage>
{
    private Snackbar snackbar;
    
    public SnackbarMessage() {
    }
    
    public SnackbarMessage(final Snackbar snackbar) {
        this.snackbar = snackbar;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onClientReceived(final Minecraft client, final SnackbarMessage message, final EntityPlayer player, final MessageContext messageContext) {
        LLibrary.PROXY.showSnackbar(message.snackbar);
    }
    
    @Override
    public void onServerReceived(final MinecraftServer server, final SnackbarMessage message, final EntityPlayer player, final MessageContext messageContext) {
    }
    
    public void fromBytes(final ByteBuf byteBuf) {
        final Snackbar snackbar = Snackbar.create(ByteBufUtils.readUTF8String(byteBuf));
        snackbar.setDuration(byteBuf.readInt());
        snackbar.setColor(byteBuf.readInt());
        snackbar.setPosition(SnackbarPosition.values()[byteBuf.readInt()]);
    }
    
    public void toBytes(final ByteBuf byteBuf) {
        ByteBufUtils.writeUTF8String(byteBuf, this.snackbar.getMessage());
        byteBuf.writeInt(this.snackbar.getDuration());
        byteBuf.writeInt(this.snackbar.getColor());
        byteBuf.writeInt(this.snackbar.getPosition().ordinal());
    }
}

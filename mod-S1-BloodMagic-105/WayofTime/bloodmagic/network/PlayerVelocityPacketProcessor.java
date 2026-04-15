// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.network;

import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.network.PacketBuffer;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PlayerVelocityPacketProcessor implements IMessage, IMessageHandler<PlayerVelocityPacketProcessor, IMessage>
{
    private double motionX;
    private double motionY;
    private double motionZ;
    
    public PlayerVelocityPacketProcessor() {
    }
    
    public PlayerVelocityPacketProcessor(final double motionX, final double motionY, final double motionZ) {
        this.motionX = motionX;
        this.motionY = motionY;
        this.motionZ = motionZ;
    }
    
    public void fromBytes(final ByteBuf buffer) {
        final PacketBuffer buff = new PacketBuffer(buffer);
        this.motionX = buff.readDouble();
        this.motionY = buff.readDouble();
        this.motionZ = buff.readDouble();
    }
    
    public void toBytes(final ByteBuf buffer) {
        final PacketBuffer buff = new PacketBuffer(buffer);
        buff.writeDouble(this.motionX);
        buff.writeDouble(this.motionY);
        buff.writeDouble(this.motionZ);
    }
    
    public IMessage onMessage(final PlayerVelocityPacketProcessor message, final MessageContext ctx) {
        if (ctx.side == Side.CLIENT) {
            message.onMessageFromServer();
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public void onMessageFromServer() {
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        player.field_70159_w = this.motionX;
        player.field_70181_x = this.motionY;
        player.field_70179_y = this.motionZ;
    }
}

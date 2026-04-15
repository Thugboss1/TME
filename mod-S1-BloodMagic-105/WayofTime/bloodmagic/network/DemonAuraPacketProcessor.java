// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.network;

import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.proxy.ClientProxy;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import net.minecraft.network.PacketBuffer;
import io.netty.buffer.ByteBuf;
import WayofTime.bloodmagic.soul.DemonWillHolder;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class DemonAuraPacketProcessor implements IMessage, IMessageHandler<DemonAuraPacketProcessor, IMessage>
{
    public DemonWillHolder currentWill;
    
    public DemonAuraPacketProcessor() {
        this.currentWill = new DemonWillHolder();
    }
    
    public DemonAuraPacketProcessor(final DemonWillHolder holder) {
        this.currentWill = new DemonWillHolder();
        this.currentWill = holder;
    }
    
    public void fromBytes(final ByteBuf buffer) {
        final PacketBuffer buff = new PacketBuffer(buffer);
        for (final EnumDemonWillType type : EnumDemonWillType.values()) {
            this.currentWill.willMap.put(type, buff.readDouble());
        }
    }
    
    public void toBytes(final ByteBuf buffer) {
        final PacketBuffer buff = new PacketBuffer(buffer);
        for (final EnumDemonWillType type : EnumDemonWillType.values()) {
            if (this.currentWill.willMap.containsKey(type)) {
                buff.writeDouble((double)this.currentWill.willMap.get(type));
            }
            else {
                buff.writeDouble(0.0);
            }
        }
    }
    
    public IMessage onMessage(final DemonAuraPacketProcessor message, final MessageContext ctx) {
        if (ctx.side == Side.CLIENT) {
            message.onMessageFromServer();
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public void onMessageFromServer() {
        ClientProxy.currentAura = this.currentWill;
    }
}

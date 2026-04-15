// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.network;

import flaxbeard.immersivepetroleum.client.ClientProxy;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import java.util.HashMap;
import flaxbeard.immersivepetroleum.api.crafting.PumpjackHandler;
import java.util.Map;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageReservoirListSync implements IMessage
{
    Map<PumpjackHandler.ReservoirType, Integer> map;
    
    public MessageReservoirListSync(final HashMap<PumpjackHandler.ReservoirType, Integer> map) {
        this.map = new HashMap<PumpjackHandler.ReservoirType, Integer>();
        this.map = map;
    }
    
    public MessageReservoirListSync() {
        this.map = new HashMap<PumpjackHandler.ReservoirType, Integer>();
    }
    
    public void fromBytes(final ByteBuf buf) {
        for (int size = buf.readInt(), i = 0; i < size; ++i) {
            final NBTTagCompound tag = ByteBufUtils.readTag(buf);
            final PumpjackHandler.ReservoirType mix = PumpjackHandler.ReservoirType.readFromNBT(tag);
            if (mix != null) {
                this.map.put(mix, tag.func_74762_e("weight"));
            }
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.map.size());
        for (final Map.Entry<PumpjackHandler.ReservoirType, Integer> e : this.map.entrySet()) {
            final NBTTagCompound tag = e.getKey().writeToNBT();
            tag.func_74768_a("weight", (int)e.getValue());
            ByteBufUtils.writeTag(buf, tag);
        }
    }
    
    public static class Handler implements IMessageHandler<MessageReservoirListSync, IMessage>
    {
        public IMessage onMessage(final MessageReservoirListSync message, final MessageContext ctx) {
            Minecraft.func_71410_x().func_152344_a(() -> this.onMessageMain(message));
            return null;
        }
        
        private void onMessageMain(final MessageReservoirListSync message) {
            PumpjackHandler.reservoirList.clear();
            for (final PumpjackHandler.ReservoirType min : message.map.keySet()) {
                PumpjackHandler.reservoirList.put(min, message.map.get(min));
            }
            ClientProxy.handleReservoirManual();
        }
    }
}

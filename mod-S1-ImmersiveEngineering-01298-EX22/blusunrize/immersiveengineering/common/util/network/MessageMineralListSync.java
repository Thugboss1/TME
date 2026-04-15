// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.network;

import blusunrize.immersiveengineering.client.ClientProxy;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import blusunrize.immersiveengineering.api.tool.ExcavatorHandler;
import java.util.HashMap;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageMineralListSync implements IMessage
{
    HashMap<ExcavatorHandler.MineralMix, Integer> map;
    
    public MessageMineralListSync(final HashMap<ExcavatorHandler.MineralMix, Integer> map) {
        this.map = new HashMap<ExcavatorHandler.MineralMix, Integer>();
        this.map = map;
    }
    
    public MessageMineralListSync() {
        this.map = new HashMap<ExcavatorHandler.MineralMix, Integer>();
    }
    
    public void fromBytes(final ByteBuf buf) {
        for (int size = buf.readInt(), i = 0; i < size; ++i) {
            final NBTTagCompound tag = ByteBufUtils.readTag(buf);
            final ExcavatorHandler.MineralMix mix = ExcavatorHandler.MineralMix.readFromNBT(tag);
            if (mix != null) {
                this.map.put(mix, tag.func_74762_e("weight"));
            }
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.map.size());
        for (final Map.Entry<ExcavatorHandler.MineralMix, Integer> e : this.map.entrySet()) {
            final NBTTagCompound tag = e.getKey().writeToNBT();
            tag.func_74768_a("weight", (int)e.getValue());
            ByteBufUtils.writeTag(buf, tag);
        }
    }
    
    public static class Handler implements IMessageHandler<MessageMineralListSync, IMessage>
    {
        public IMessage onMessage(final MessageMineralListSync message, final MessageContext ctx) {
            Minecraft.func_71410_x().func_152344_a(() -> this.onMessageMain(message));
            return null;
        }
        
        private void onMessageMain(final MessageMineralListSync message) {
            ExcavatorHandler.mineralList.clear();
            for (final ExcavatorHandler.MineralMix min : message.map.keySet()) {
                ExcavatorHandler.mineralList.put(min, message.map.get(min));
            }
            ClientProxy.handleMineralManual();
        }
    }
}

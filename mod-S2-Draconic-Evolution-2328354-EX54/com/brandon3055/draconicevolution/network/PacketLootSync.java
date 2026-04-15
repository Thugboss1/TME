// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.network;

import net.minecraft.entity.Entity;
import com.brandon3055.draconicevolution.entity.EntityLootCore;
import com.brandon3055.brandonscore.BrandonsCore;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import com.brandon3055.brandonscore.network.MessageHandlerWrapper;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import java.util.HashMap;
import io.netty.buffer.ByteBuf;
import net.minecraft.item.ItemStack;
import java.util.Map;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketLootSync implements IMessage
{
    private int entityID;
    private Map<ItemStack, Integer> map;
    
    public PacketLootSync() {
    }
    
    public PacketLootSync(final int entityID, final Map<ItemStack, Integer> map) {
        this.entityID = entityID;
        this.map = map;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.entityID = buf.readInt();
        this.map = new HashMap<ItemStack, Integer>();
        for (int count = buf.readInt(), i = 0; i < count; ++i) {
            final ItemStack stack = ByteBufUtils.readItemStack(buf);
            this.map.put(stack, buf.readInt());
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.entityID);
        buf.writeInt(this.map.size());
        for (final ItemStack stack : this.map.keySet()) {
            final NBTTagCompound tag = new NBTTagCompound();
            stack.func_77955_b(tag);
            ByteBufUtils.writeItemStack(buf, stack);
            buf.writeInt((int)this.map.get(stack));
        }
    }
    
    public static class Handler extends MessageHandlerWrapper<PacketLootSync, IMessage>
    {
        public IMessage handleMessage(final PacketLootSync message, final MessageContext ctx) {
            final Entity entity = BrandonsCore.proxy.getClientWorld().func_73045_a(message.entityID);
            if (entity instanceof EntityLootCore) {
                ((EntityLootCore)entity).displayMap = message.map;
            }
            return null;
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.network;

import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.api.itemconfig.ToolConfigHelper;
import com.brandon3055.draconicevolution.api.itemconfig.IConfigurableItem;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.handlers.HandHelper;
import com.brandon3055.draconicevolution.DraconicEvolution;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import com.brandon3055.brandonscore.network.MessageHandlerWrapper;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketSimpleBoolean implements IMessage
{
    public static final byte ID_TOOL_CONFIG = 0;
    public static final byte ID_TOOL_PROFILE_CHANGE = 1;
    byte id;
    boolean value;
    
    public PacketSimpleBoolean() {
        this.id = 0;
        this.value = false;
    }
    
    public PacketSimpleBoolean(final byte id, final boolean state) {
        this.id = 0;
        this.value = false;
        this.id = id;
        this.value = state;
    }
    
    public void fromBytes(final ByteBuf bytes) {
        this.id = bytes.readByte();
        this.value = bytes.readBoolean();
    }
    
    public void toBytes(final ByteBuf bytes) {
        bytes.writeByte((int)this.id);
        bytes.writeBoolean(this.value);
    }
    
    public static class Handler extends MessageHandlerWrapper<PacketSimpleBoolean, IMessage>
    {
        public IMessage handleMessage(final PacketSimpleBoolean message, final MessageContext ctx) {
            switch (message.id) {
                case 0: {
                    ctx.getServerHandler().field_147369_b.openGui((Object)DraconicEvolution.instance, 12, ctx.getServerHandler().field_147369_b.field_70170_p, (int)ctx.getServerHandler().field_147369_b.field_70165_t, (int)ctx.getServerHandler().field_147369_b.field_70163_u, (int)ctx.getServerHandler().field_147369_b.field_70161_v);
                    break;
                }
                case 1: {
                    final ItemStack stack = HandHelper.getMainFirst((EntityPlayer)ctx.getServerHandler().field_147369_b);
                    if (!stack.func_190926_b() && stack.func_77973_b() instanceof IConfigurableItem) {
                        ToolConfigHelper.incrementProfile(stack);
                        break;
                    }
                    break;
                }
            }
            return null;
        }
    }
}

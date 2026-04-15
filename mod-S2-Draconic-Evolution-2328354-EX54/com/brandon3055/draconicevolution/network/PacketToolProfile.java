// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.network;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.draconicevolution.api.itemconfig.ToolConfigHelper;
import com.brandon3055.draconicevolution.api.itemconfig.IConfigurableItem;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import com.brandon3055.brandonscore.network.MessageHandlerWrapper;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import com.brandon3055.brandonscore.inventory.PlayerSlot;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketToolProfile implements IMessage
{
    private PlayerSlot slot;
    public String name;
    
    public PacketToolProfile() {
        this.name = "";
    }
    
    public PacketToolProfile(final PlayerSlot slot, final String name) {
        this.name = "";
        this.slot = slot;
        this.name = name;
    }
    
    public void fromBytes(final ByteBuf bytes) {
        this.slot = PlayerSlot.fromBuff(bytes);
        this.name = ByteBufUtils.readUTF8String(bytes);
    }
    
    public void toBytes(final ByteBuf bytes) {
        this.slot.toBuff(bytes);
        ByteBufUtils.writeUTF8String(bytes, this.name);
    }
    
    public static class Handler extends MessageHandlerWrapper<PacketToolProfile, IMessage>
    {
        public IMessage handleMessage(final PacketToolProfile message, final MessageContext ctx) {
            final EntityPlayer player = (EntityPlayer)ctx.getServerHandler().field_147369_b;
            final ItemStack stack = message.slot.getStackInSlot(player);
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof IConfigurableItem) {
                ToolConfigHelper.setProfileName(stack, ToolConfigHelper.getProfile(stack), message.name);
            }
            return null;
        }
    }
}

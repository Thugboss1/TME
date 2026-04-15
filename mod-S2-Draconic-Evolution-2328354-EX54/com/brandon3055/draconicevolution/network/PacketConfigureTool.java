// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.network;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.draconicevolution.api.itemconfig.ToolConfigHelper;
import com.brandon3055.draconicevolution.api.itemconfig.IItemConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.ItemConfigFieldRegistry;
import com.brandon3055.draconicevolution.api.itemconfig.IConfigurableItem;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import com.brandon3055.brandonscore.network.MessageHandlerWrapper;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import com.brandon3055.brandonscore.inventory.PlayerSlot;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketConfigureTool implements IMessage
{
    public PlayerSlot slot;
    public String field;
    public int button;
    public int data;
    
    public PacketConfigureTool() {
    }
    
    public PacketConfigureTool(final PlayerSlot slot, final String field, final int button, final int data) {
        this.slot = slot;
        this.field = field;
        this.button = button;
        this.data = data;
    }
    
    public void toBytes(final ByteBuf buf) {
        this.slot.toBuff(buf);
        ByteBufUtils.writeUTF8String(buf, this.field);
        buf.writeByte(this.button);
        buf.writeShort(this.data);
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.slot = PlayerSlot.fromBuff(buf);
        this.field = ByteBufUtils.readUTF8String(buf);
        this.button = buf.readByte();
        this.data = buf.readShort();
    }
    
    public static class Handler extends MessageHandlerWrapper<PacketConfigureTool, IMessage>
    {
        public IMessage handleMessage(final PacketConfigureTool message, final MessageContext ctx) {
            final EntityPlayer player = (EntityPlayer)ctx.getServerHandler().field_147369_b;
            final ItemStack stack = message.slot.getStackInSlot(player);
            if (!(stack.func_77973_b() instanceof IConfigurableItem)) {
                return null;
            }
            final IConfigurableItem item = (IConfigurableItem)stack.func_77973_b();
            final IItemConfigField field = item.getFields(stack, new ItemConfigFieldRegistry()).getField(message.field);
            if (field != null) {
                field.handleButton(IItemConfigField.EnumButton.getButton(message.button), message.data, player, message.slot);
                field.writeToNBT(ToolConfigHelper.getFieldStorage(stack));
                item.onFieldChanged(stack, field);
            }
            return null;
        }
    }
}

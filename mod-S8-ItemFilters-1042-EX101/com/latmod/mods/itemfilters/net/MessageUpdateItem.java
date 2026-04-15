// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.net;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import com.latmod.mods.itemfilters.api.ItemFiltersAPI;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.common.util.INBTSerializable;
import com.latmod.mods.itemfilters.api.IItemFilter;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumHand;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageUpdateItem implements IMessage
{
    private EnumHand hand;
    private NBTTagCompound nbt;
    
    public MessageUpdateItem() {
    }
    
    public MessageUpdateItem(final EnumHand h, final IItemFilter filter) {
        this.hand = h;
        if (filter instanceof INBTSerializable) {
            final NBTBase nbt1 = ((INBTSerializable)filter).serializeNBT();
            if (nbt1 != null) {
                (this.nbt = new NBTTagCompound()).func_74782_a("x", nbt1);
            }
        }
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.hand = (buf.readBoolean() ? EnumHand.OFF_HAND : EnumHand.MAIN_HAND);
        this.nbt = ByteBufUtils.readTag(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeBoolean(this.hand != EnumHand.MAIN_HAND);
        ByteBufUtils.writeTag(buf, this.nbt);
    }
    
    public void send() {
        ItemFiltersNetHandler.NET.sendToServer((IMessage)this);
    }
    
    public static class Handler implements IMessageHandler<MessageUpdateItem, IMessage>
    {
        @Nullable
        public IMessage onMessage(final MessageUpdateItem message, final MessageContext ctx) {
            if (message.nbt != null) {
                final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
                player.field_71133_b.func_152344_a(() -> {
                    final ItemStack stack = player.func_184586_b(message.hand);
                    final IItemFilter filter = ItemFiltersAPI.getFilter(stack);
                    if (filter instanceof INBTSerializable) {
                        ((INBTSerializable)filter).deserializeNBT(message.nbt.func_74781_a("x"));
                    }
                    return;
                });
            }
            return null;
        }
    }
}

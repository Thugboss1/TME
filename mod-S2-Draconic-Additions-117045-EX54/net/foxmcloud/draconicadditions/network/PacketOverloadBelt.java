// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.network;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import net.foxmcloud.draconicadditions.items.baubles.OverloadBelt;
import baubles.api.BaubleType;
import net.minecraft.entity.player.EntityPlayer;
import baubles.api.BaublesApi;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketOverloadBelt implements IMessage
{
    public void toBytes(final ByteBuf buf) {
    }
    
    public void fromBytes(final ByteBuf buf) {
    }
    
    public static class Handler implements IMessageHandler<PacketOverloadBelt, IMessage>
    {
        public IMessage onMessage(final PacketOverloadBelt message, final MessageContext ctx) {
            final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
            player.func_71121_q().func_152344_a(() -> {
                final ItemStack belt = BaublesApi.getBaublesHandler((EntityPlayer)player).getStackInSlot(BaubleType.BELT.getValidSlots()[0]).func_77946_l();
                if (belt.func_77973_b() instanceof OverloadBelt) {
                    final NBTTagCompound beltNBT = belt.func_77978_p();
                    if (beltNBT.func_74767_n("Active")) {
                        beltNBT.func_74757_a("Active", false);
                    }
                    else {
                        beltNBT.func_74757_a("Active", true);
                    }
                    BaublesApi.getBaublesHandler((EntityPlayer)player).setStackInSlot(BaubleType.BELT.getValidSlots()[0], belt);
                }
                return;
            });
            return null;
        }
    }
}

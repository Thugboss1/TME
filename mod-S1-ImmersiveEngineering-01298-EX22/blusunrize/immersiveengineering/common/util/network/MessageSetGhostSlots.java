// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.network;

import java.util.Iterator;
import net.minecraft.inventory.Container;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.player.EntityPlayerMP;
import blusunrize.immersiveengineering.common.util.IELogger;
import blusunrize.immersiveengineering.common.gui.IESlot;
import net.minecraft.inventory.Slot;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import io.netty.buffer.ByteBuf;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageSetGhostSlots implements IMessage
{
    private Int2ObjectMap<ItemStack> stacksToSet;
    
    public MessageSetGhostSlots(final Int2ObjectMap<ItemStack> stacksToSet) {
        this.stacksToSet = stacksToSet;
    }
    
    public MessageSetGhostSlots() {
    }
    
    public void fromBytes(final ByteBuf buf) {
        final int size = buf.readInt();
        this.stacksToSet = (Int2ObjectMap<ItemStack>)new Int2ObjectOpenHashMap(size);
        for (int i = 0; i < size; ++i) {
            final int slot = buf.readInt();
            final NBTTagCompound nbt = ByteBufUtils.readTag(buf);
            assert nbt != null;
            final ItemStack stack = new ItemStack(nbt);
            this.stacksToSet.put(slot, (Object)stack);
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.stacksToSet.size());
        for (final Int2ObjectMap.Entry<ItemStack> e : this.stacksToSet.int2ObjectEntrySet()) {
            buf.writeInt(e.getIntKey());
            final NBTTagCompound nbt = new NBTTagCompound();
            ((ItemStack)e.getValue()).func_77955_b(nbt);
            ByteBufUtils.writeTag(buf, nbt);
        }
    }
    
    public static class Handler implements IMessageHandler<MessageSetGhostSlots, IMessage>
    {
        public IMessage onMessage(final MessageSetGhostSlots msg, final MessageContext ctx) {
            final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
            final WorldServer world = player.func_71121_q();
            world.func_152344_a(() -> {
                final Container container = player.field_71070_bA;
                if (container != null) {
                    msg.stacksToSet.int2ObjectEntrySet().iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final Int2ObjectMap.Entry e = (Int2ObjectMap.Entry)iterator.next();
                        final int slot = e.getIntKey();
                        if (slot >= 0 && slot < container.field_75151_b.size()) {
                            final Slot target = container.field_75151_b.get(slot);
                            if (!(target instanceof IESlot.Ghost)) {
                                IELogger.error((Object)("Player " + player.func_145748_c_() + " tried to set the contents of a non-ghost slot.This is either a bug in IE or an attempt at cheating."));
                            }
                            else {
                                container.func_75141_a(slot, (ItemStack)e.getValue());
                            }
                        }
                    }
                }
                return;
            });
            return null;
        }
    }
}

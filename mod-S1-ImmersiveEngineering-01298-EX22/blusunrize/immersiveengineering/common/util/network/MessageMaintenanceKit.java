// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.network;

import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import blusunrize.immersiveengineering.api.tool.IConfigurableTool;
import net.minecraft.inventory.Slot;
import blusunrize.immersiveengineering.common.gui.ContainerMaintenanceKit;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageMaintenanceKit implements IMessage
{
    EntityEquipmentSlot slot;
    NBTTagCompound nbt;
    
    public MessageMaintenanceKit(final EntityEquipmentSlot slot, final NBTTagCompound nbt) {
        this.slot = slot;
        this.nbt = nbt;
    }
    
    public MessageMaintenanceKit() {
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.slot = EntityEquipmentSlot.func_188451_a(ByteBufUtils.readUTF8String(buf));
        this.nbt = ByteBufUtils.readTag(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, this.slot.func_188450_d());
        ByteBufUtils.writeTag(buf, this.nbt);
    }
    
    public static class Handler implements IMessageHandler<MessageMaintenanceKit, IMessage>
    {
        public IMessage onMessage(final MessageMaintenanceKit message, final MessageContext ctx) {
            final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
            player.func_71121_q().func_152344_a(() -> {
                if (player.field_71070_bA instanceof ContainerMaintenanceKit) {
                    final ItemStack tool = ((ContainerMaintenanceKit)player.field_71070_bA).field_75151_b.get(0).func_75211_c();
                    if (!tool.func_190926_b() && tool.func_77973_b() instanceof IConfigurableTool) {
                        message.nbt.func_150296_c().iterator();
                        final Iterator iterator;
                        while (iterator.hasNext()) {
                            final String key = iterator.next();
                            if (key.startsWith("b_")) {
                                ((IConfigurableTool)tool.func_77973_b()).applyConfigOption(tool, key.substring(2), message.nbt.func_74767_n(key));
                            }
                            else if (key.startsWith("f_")) {
                                ((IConfigurableTool)tool.func_77973_b()).applyConfigOption(tool, key.substring(2), message.nbt.func_74760_g(key));
                            }
                            else {
                                continue;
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

// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.network;

import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.relauncher.Side;
import com.zuxelus.energycontrol.EnergyControl;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanel;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import com.zuxelus.energycontrol.api.ItemStackHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketCard implements IMessage, IMessageHandler<PacketCard, IMessage>
{
    private NBTTagCompound tag;
    private int x;
    private int y;
    private int z;
    private int slot;
    private String className;
    
    public PacketCard() {
    }
    
    public PacketCard(final ItemStack stack, final BlockPos pos, final int slot) {
        this.tag = ItemStackHelper.getTagCompound(stack);
        this.x = pos.func_177958_n();
        this.y = pos.func_177956_o();
        this.z = pos.func_177952_p();
        this.slot = slot;
        this.className = stack.func_77973_b().getClass().getName();
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.x = buf.readInt();
        this.y = buf.readInt();
        this.z = buf.readInt();
        this.slot = buf.readInt();
        this.className = ByteBufUtils.readUTF8String(buf);
        this.tag = ByteBufUtils.readTag(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.x);
        buf.writeInt(this.y);
        buf.writeInt(this.z);
        buf.writeInt(this.slot);
        ByteBufUtils.writeUTF8String(buf, this.className);
        ByteBufUtils.writeTag(buf, this.tag);
    }
    
    public IMessage onMessage(final PacketCard message, final MessageContext ctx) {
        TileEntity te = null;
        final BlockPos blockPos = new BlockPos(message.x, message.y, message.z);
        if (ctx.side.isServer()) {
            te = ctx.getServerHandler().field_147369_b.field_70170_p.func_175625_s(blockPos);
        }
        if (ctx.side.isClient() && FMLClientHandler.instance().getClient().field_71441_e != null) {
            te = FMLClientHandler.instance().getClient().field_71441_e.func_175625_s(blockPos);
        }
        if (!(te instanceof TileEntityInfoPanel)) {
            return null;
        }
        final TileEntityInfoPanel panel = (TileEntityInfoPanel)te;
        final ItemStack stack = panel.func_70301_a(message.slot);
        if (!ItemCardMain.isCard(stack)) {
            return null;
        }
        if (!stack.func_77973_b().getClass().getName().equals(message.className)) {
            EnergyControl.logger.warn("Class mismatch: '{}' != '{}'", (Object)message.className, (Object)stack.func_77973_b().getClass().getName());
            return null;
        }
        stack.func_77982_d(message.tag);
        if (ctx.side == Side.CLIENT) {
            panel.resetCardData();
        }
        return null;
    }
}

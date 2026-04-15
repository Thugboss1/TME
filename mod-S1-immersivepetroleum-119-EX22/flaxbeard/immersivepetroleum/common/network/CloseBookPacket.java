// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.network;

import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class CloseBookPacket implements IMessage
{
    public String name;
    
    public CloseBookPacket() {
    }
    
    public CloseBookPacket(final String name) {
        this.name = name;
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeByte((int)((this.name != null) ? 1 : 0));
        if (this.name != null) {
            ByteBufUtils.writeUTF8String(buf, this.name);
        }
    }
    
    public void fromBytes(final ByteBuf buf) {
        final boolean isStrNull = buf.readByte() == 0;
        if (!isStrNull) {
            this.name = ByteBufUtils.readUTF8String(buf);
        }
        else {
            this.name = null;
        }
    }
    
    public static class Handler implements IMessageHandler<CloseBookPacket, IMessage>
    {
        public IMessage onMessage(final CloseBookPacket message, final MessageContext ctx) {
            final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
            DimensionManager.getWorld(player.field_70170_p.field_73011_w.getDimension()).func_152344_a((Runnable)new DoSync((EntityPlayer)player, message.name));
            return null;
        }
    }
    
    private static class DoSync implements Runnable
    {
        private EntityPlayer p;
        private String name;
        
        public DoSync(final EntityPlayer p, final String string) {
            this.p = p;
            this.name = string;
        }
        
        @Override
        public void run() {
            if (this.p != null) {
                final ItemStack mainItem = this.p.func_184614_ca();
                final ItemStack offItem = this.p.func_184592_cb();
                final boolean main = !mainItem.func_190926_b() && mainItem.func_77973_b() == IEContent.itemTool && mainItem.func_77952_i() == 3;
                final boolean off = !offItem.func_190926_b() && offItem.func_77973_b() == IEContent.itemTool && offItem.func_77952_i() == 3;
                final ItemStack target = main ? mainItem : offItem;
                if (main || off) {
                    if (this.name == null && ItemNBTHelper.hasKey(target, "lastMultiblock")) {
                        ItemNBTHelper.remove(target, "lastMultiblock");
                    }
                    else if (this.name != null) {
                        ItemNBTHelper.setString(target, "lastMultiblock", this.name);
                    }
                }
            }
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.network;

import net.minecraft.item.ItemStack;
import flaxbeard.immersivepetroleum.common.items.ItemProjector;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import flaxbeard.immersivepetroleum.common.IPContent;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class RotateSchematicPacket implements IMessage
{
    public int rotate;
    public boolean flip;
    
    public RotateSchematicPacket() {
    }
    
    public RotateSchematicPacket(final int rotate, final boolean flip) {
        this.rotate = rotate;
        this.flip = flip;
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeByte(this.rotate);
        buf.writeBoolean(this.flip);
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.rotate = buf.readByte();
        this.flip = buf.readBoolean();
    }
    
    public static class Handler implements IMessageHandler<RotateSchematicPacket, IMessage>
    {
        public IMessage onMessage(final RotateSchematicPacket message, final MessageContext ctx) {
            final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
            DimensionManager.getWorld(player.field_70170_p.field_73011_w.getDimension()).func_152344_a((Runnable)new DoSync((EntityPlayer)player, message.rotate, message.flip));
            return null;
        }
    }
    
    private static class DoSync implements Runnable
    {
        private EntityPlayer p;
        private boolean flip;
        private int rotate;
        
        public DoSync(final EntityPlayer p, final int rotate, final boolean flip) {
            this.p = p;
            this.rotate = rotate;
            this.flip = flip;
        }
        
        @Override
        public void run() {
            if (this.p != null) {
                final ItemStack mainItem = this.p.func_184614_ca();
                final ItemStack secondItem = this.p.func_184592_cb();
                final boolean main = !mainItem.func_190926_b() && mainItem.func_77973_b() == IPContent.itemProjector && ItemNBTHelper.hasKey(mainItem, "multiblock");
                final boolean off = !secondItem.func_190926_b() && secondItem.func_77973_b() == IPContent.itemProjector && ItemNBTHelper.hasKey(secondItem, "multiblock");
                final ItemStack target = main ? mainItem : secondItem;
                if (main || off) {
                    ItemProjector.setFlipped(target, this.flip);
                    ItemProjector.setRotate(target, this.rotate);
                }
            }
        }
    }
}

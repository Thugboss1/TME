// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.network;

import net.minecraftforge.fluids.FluidStack;
import net.minecraft.entity.Entity;
import flaxbeard.immersivepetroleum.common.entity.EntitySpeedboat;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class ConsumeBoatFuelPacket implements IMessage
{
    public int amount;
    
    public ConsumeBoatFuelPacket() {
    }
    
    public ConsumeBoatFuelPacket(final int amount) {
        this.amount = amount;
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.amount);
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.amount = buf.readInt();
    }
    
    public static class Handler implements IMessageHandler<ConsumeBoatFuelPacket, IMessage>
    {
        public IMessage onMessage(final ConsumeBoatFuelPacket message, final MessageContext ctx) {
            final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
            DimensionManager.getWorld(player.field_70170_p.field_73011_w.getDimension()).func_152344_a((Runnable)new DoSync((EntityPlayer)player, message.amount));
            return null;
        }
    }
    
    private static class DoSync implements Runnable
    {
        private EntityPlayer p;
        private int amount;
        
        public DoSync(final EntityPlayer p, final int amount) {
            this.p = p;
            this.amount = amount;
        }
        
        @Override
        public void run() {
            if (this.p != null) {
                final Entity entity = this.p.func_184187_bx();
                if (entity instanceof EntitySpeedboat) {
                    final EntitySpeedboat boat = (EntitySpeedboat)entity;
                    final FluidStack fluid = boat.getContainedFluid();
                    if (fluid != null) {
                        fluid.amount = Math.max(0, fluid.amount - this.amount);
                    }
                    boat.setContainedFluid(fluid);
                }
            }
        }
    }
}

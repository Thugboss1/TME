// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.smeltery.network;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.math.BlockPos;
import slimeknights.mantle.network.AbstractPacketThreadsafe;

public class FluidUpdatePacket extends AbstractPacketThreadsafe
{
    public BlockPos pos;
    public FluidStack fluid;
    
    public FluidUpdatePacket() {
    }
    
    public FluidUpdatePacket(final BlockPos pos, final FluidStack fluid) {
        this.pos = pos;
        this.fluid = fluid;
    }
    
    public void handleClientSafe(final NetHandlerPlayClient netHandler) {
        final TileEntity te = Minecraft.func_71410_x().field_71441_e.func_175625_s(this.pos);
        if (te instanceof IFluidPacketReceiver) {
            ((IFluidPacketReceiver)te).updateFluidTo(this.fluid);
        }
    }
    
    public void handleServerSafe(final NetHandlerPlayServer netHandler) {
        throw new UnsupportedOperationException("Serverside only");
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.pos = this.readPos(buf);
        final NBTTagCompound tag = ByteBufUtils.readTag(buf);
        this.fluid = FluidStack.loadFluidStackFromNBT(tag);
    }
    
    public void toBytes(final ByteBuf buf) {
        this.writePos(this.pos, buf);
        final NBTTagCompound tag = new NBTTagCompound();
        if (this.fluid != null) {
            this.fluid.writeToNBT(tag);
        }
        ByteBufUtils.writeTag(buf, tag);
    }
    
    public interface IFluidPacketReceiver
    {
        void updateFluidTo(final FluidStack p0);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.network;

import net.minecraft.tileentity.TileEntity;
import knightminer.ceramics.library.tank.IFluidUpdateReciever;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.math.BlockPos;

public class FluidUpdatePacket extends PacketBase
{
    private BlockPos pos;
    private FluidStack fluid;
    
    public FluidUpdatePacket() {
    }
    
    public FluidUpdatePacket(final BlockPos pos, final FluidStack fluid) {
        this.pos = pos;
        this.fluid = fluid;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.pos = PacketBase.readPos(buf);
        final NBTTagCompound tag = ByteBufUtils.readTag(buf);
        this.fluid = FluidStack.loadFluidStackFromNBT(tag);
    }
    
    public void toBytes(final ByteBuf buf) {
        PacketBase.writePos(this.pos, buf);
        final NBTTagCompound tag = new NBTTagCompound();
        if (this.fluid != null) {
            this.fluid.writeToNBT(tag);
        }
        ByteBufUtils.writeTag(buf, tag);
    }
    
    @Override
    public void handleClient(final NetHandlerPlayClient handler) {
        final TileEntity te = Minecraft.func_71410_x().field_71441_e.func_175625_s(this.pos);
        if (te instanceof IFluidUpdateReciever) {
            ((IFluidUpdateReciever)te).updateFluidTo(this.fluid);
        }
    }
}

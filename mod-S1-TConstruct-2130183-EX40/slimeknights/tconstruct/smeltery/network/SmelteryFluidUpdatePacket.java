// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.smeltery.network;

import java.util.Iterator;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import java.util.ArrayList;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.tileentity.TileEntity;
import slimeknights.tconstruct.library.smeltery.ISmelteryTankHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import slimeknights.mantle.network.AbstractPacketThreadsafe;

public class SmelteryFluidUpdatePacket extends AbstractPacketThreadsafe
{
    public BlockPos pos;
    public List<FluidStack> liquids;
    
    public SmelteryFluidUpdatePacket() {
    }
    
    public SmelteryFluidUpdatePacket(final BlockPos pos, final List<FluidStack> liquids) {
        this.pos = pos;
        this.liquids = liquids;
    }
    
    public void handleClientSafe(final NetHandlerPlayClient netHandler) {
        final TileEntity te = Minecraft.func_71410_x().field_71441_e.func_175625_s(this.pos);
        if (te instanceof ISmelteryTankHandler) {
            final ISmelteryTankHandler handler = (ISmelteryTankHandler)te;
            handler.updateFluidsFromPacket(this.liquids);
        }
    }
    
    public void handleServerSafe(final NetHandlerPlayServer netHandler) {
        throw new UnsupportedOperationException("Clientside only");
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.pos = this.readPos(buf);
        final int size = buf.readInt();
        this.liquids = new ArrayList<FluidStack>(size);
        for (int i = 0; i < size; ++i) {
            final NBTTagCompound fluidTag = ByteBufUtils.readTag(buf);
            final FluidStack liquid = FluidStack.loadFluidStackFromNBT(fluidTag);
            this.liquids.add(liquid);
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        this.writePos(this.pos, buf);
        buf.writeInt(this.liquids.size());
        for (final FluidStack liquid : this.liquids) {
            final NBTTagCompound fluidTag = new NBTTagCompound();
            liquid.writeToNBT(fluidTag);
            ByteBufUtils.writeTag(buf, fluidTag);
        }
    }
}

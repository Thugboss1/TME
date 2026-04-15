// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.smeltery.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fluids.FluidStack;
import slimeknights.tconstruct.library.smeltery.ISmelteryTankHandler;
import slimeknights.mantle.inventory.BaseContainer;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.client.network.NetHandlerPlayClient;
import slimeknights.mantle.network.AbstractPacketThreadsafe;

public class SmelteryFluidClicked extends AbstractPacketThreadsafe
{
    public int index;
    
    public SmelteryFluidClicked() {
    }
    
    public SmelteryFluidClicked(final int index) {
        this.index = index;
    }
    
    public void handleClientSafe(final NetHandlerPlayClient netHandler) {
        throw new UnsupportedOperationException("Serverside only");
    }
    
    public void handleServerSafe(final NetHandlerPlayServer netHandler) {
        if (netHandler.field_147369_b.field_71070_bA instanceof BaseContainer) {
            final TileEntity te = ((BaseContainer)netHandler.field_147369_b.field_71070_bA).getTile();
            if (te instanceof ISmelteryTankHandler) {
                final ISmelteryTankHandler smeltery = (ISmelteryTankHandler)te;
                smeltery.getTank().moveFluidToBottom(this.index);
                smeltery.onTankChanged(smeltery.getTank().getFluids(), null);
            }
        }
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.index = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.index);
    }
}

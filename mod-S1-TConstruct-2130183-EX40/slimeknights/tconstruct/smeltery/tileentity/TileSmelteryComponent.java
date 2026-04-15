// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.smeltery.tileentity;

import net.minecraft.tileentity.TileEntity;
import slimeknights.tconstruct.library.smeltery.ISmelteryTankHandler;
import javax.annotation.Nonnull;
import net.minecraft.network.NetworkManager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import slimeknights.mantle.multiblock.MultiServantLogic;

public class TileSmelteryComponent extends MultiServantLogic
{
    public SPacketUpdateTileEntity func_189518_D_() {
        final NBTTagCompound tag = new NBTTagCompound();
        this.func_189515_b(tag);
        return new SPacketUpdateTileEntity(this.func_174877_v(), this.func_145832_p(), tag);
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        super.onDataPacket(net, pkt);
        this.func_145839_a(pkt.func_148857_g());
    }
    
    @Nonnull
    public NBTTagCompound func_189517_E_() {
        return this.func_189515_b(new NBTTagCompound());
    }
    
    public void handleUpdateTag(@Nonnull final NBTTagCompound tag) {
        this.func_145839_a(tag);
    }
    
    protected ISmelteryTankHandler getSmelteryTankHandler() {
        if (this.getHasMaster()) {
            final TileEntity te = this.func_145831_w().func_175625_s(this.getMasterPosition());
            if (te instanceof ISmelteryTankHandler) {
                return (ISmelteryTankHandler)te;
            }
        }
        return null;
    }
}

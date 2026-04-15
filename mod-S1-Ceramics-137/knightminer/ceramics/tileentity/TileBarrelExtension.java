// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.tileentity;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.tileentity.TileEntity;
import knightminer.ceramics.network.PacketBase;
import knightminer.ceramics.network.CeramicsNetwork;
import knightminer.ceramics.network.ExtensionMasterUpdatePacket;
import net.minecraft.util.math.BlockPos;

public class TileBarrelExtension extends TileBarrelBase
{
    private BlockPos masterPos;
    public static final String TAG_MASTER = "masterPos";
    
    public void setMaster(final BlockPos pos) {
        if (pos != this.masterPos || (pos != null && !pos.equals((Object)this.masterPos))) {
            this.masterPos = pos;
            if (!this.field_145850_b.field_72995_K) {
                this.field_145850_b.func_175685_c(this.field_174879_c, this.func_145838_q(), false);
                CeramicsNetwork.sendToAllAround(this.field_145850_b, this.field_174879_c, new ExtensionMasterUpdatePacket(this.field_174879_c, pos));
            }
        }
    }
    
    public BlockPos getMasterPos() {
        return this.masterPos;
    }
    
    public TileBarrel getMaster() {
        if (this.masterPos == null) {
            return null;
        }
        final TileEntity te = this.field_145850_b.func_175625_s(this.masterPos);
        if (te instanceof TileBarrel) {
            return (TileBarrel)te;
        }
        return null;
    }
    
    @Override
    public void checkBarrelStructure() {
        final TileBarrel master = this.getMaster();
        if (master != null) {
            master.checkBarrelStructure();
        }
    }
    
    public void clearMaster() {
        if (!this.field_145850_b.field_72995_K && this.masterPos != null) {
            this.setMaster(null);
            final TileEntity above = this.field_145850_b.func_175625_s(this.field_174879_c.func_177984_a());
            if (above instanceof TileBarrelExtension) {
                ((TileBarrelExtension)above).clearMaster();
            }
        }
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            final TileBarrel master = this.getMaster();
            if (master != null) {
                return master.hasCapability((Capability<?>)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, facing);
            }
        }
        return super.hasCapability((Capability)capability, facing);
    }
    
    @Nonnull
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            final TileBarrel master = this.getMaster();
            if (master != null) {
                return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast(master.getCapability((net.minecraftforge.common.capabilities.Capability<Object>)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, facing));
            }
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    @Nonnull
    public NBTTagCompound func_189515_b(NBTTagCompound tags) {
        tags = super.func_189515_b(tags);
        if (this.masterPos != null) {
            final NBTTagCompound top = new NBTTagCompound();
            top.func_74768_a("x", this.masterPos.func_177958_n());
            top.func_74768_a("y", this.masterPos.func_177956_o());
            top.func_74768_a("z", this.masterPos.func_177952_p());
            tags.func_74782_a("masterPos", (NBTBase)top);
        }
        return tags;
    }
    
    public void func_145839_a(final NBTTagCompound tags) {
        super.func_145839_a(tags);
        final NBTTagCompound top = tags.func_74775_l("masterPos");
        if (top != null && top.func_74764_b("x") && top.func_74764_b("y") && top.func_74764_b("z")) {
            this.masterPos = new BlockPos(top.func_74762_e("x"), top.func_74762_e("y"), top.func_74762_e("z"));
        }
    }
}

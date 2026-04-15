// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.tileentity;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Block;
import knightminer.ceramics.network.PacketBase;
import knightminer.ceramics.network.CeramicsNetwork;
import knightminer.ceramics.network.BarrelSizeChangedPacket;
import knightminer.ceramics.blocks.BlockBarrel;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import knightminer.ceramics.library.tank.BarrelTank;
import knightminer.ceramics.library.tank.IFastMarkDirty;
import knightminer.ceramics.library.tank.IFluidUpdateReciever;

public class TileBarrel extends TileBarrelBase implements IFluidUpdateReciever, IFastMarkDirty
{
    private static final int BASE_CAPACITY = 4000;
    public int height;
    private BarrelTank tank;
    private int baseCapacity;
    private int capacity;
    private int lastStrength;
    public static final String TAG_TANK = "tank";
    public static final String TAG_HEIGHT = "height";
    @Deprecated
    public static final String TAG_TOP = "topPos";
    @Deprecated
    public static final String TAG_CAPACITY = "capacity";
    public static final String TAG_BASE_CAPACITY = "baseCapacity";
    
    public TileBarrel() {
        this(4000);
    }
    
    public TileBarrel(final int baseCapacity) {
        this.tank = new BarrelTank(baseCapacity, this);
        this.capacity = baseCapacity;
        this.baseCapacity = baseCapacity;
        this.lastStrength = -1;
        this.height = 0;
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
    
    @Nonnull
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)this.tank);
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public BarrelTank getTank() {
        return this.tank;
    }
    
    @Override
    public void checkBarrelStructure() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        final Block teBlock = this.func_145838_q();
        if (!(teBlock instanceof BlockBarrel)) {
            return;
        }
        BlockBarrel barrel;
        BlockPos topPos;
        TileEntity te;
        for (barrel = (BlockBarrel)teBlock, topPos = this.field_174879_c.func_177984_a(); barrel.isValidExtension(this.field_145850_b.func_180495_p(topPos)); topPos = topPos.func_177984_a()) {
            te = this.field_145850_b.func_175625_s(topPos);
            if (te instanceof TileBarrelExtension) {
                ((TileBarrelExtension)te).setMaster(this.field_174879_c);
            }
        }
        this.height = topPos.func_177977_b().func_177956_o() - this.field_174879_c.func_177956_o();
        final int newCapacity = this.baseCapacity * (this.height + 1);
        if (newCapacity != this.capacity) {
            this.capacity = newCapacity;
            this.tank.setCapacity(newCapacity);
            this.onTankContentsChanged();
            CeramicsNetwork.sendToAllAround(this.field_145850_b, this.field_174879_c, new BarrelSizeChangedPacket(this.field_174879_c, this.capacity, this.height));
        }
    }
    
    public int comparatorStrength() {
        return 15 * this.tank.getFluidAmount() / this.tank.getCapacity();
    }
    
    public void onTankContentsChanged() {
        final int newStrength = this.comparatorStrength();
        if (newStrength != this.lastStrength) {
            this.lastStrength = newStrength;
            this.field_145850_b.func_175685_c(this.field_174879_c, this.func_145838_q(), false);
        }
    }
    
    public boolean hasFastRenderer() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        int y = this.field_174879_c.func_177956_o();
        y += this.height + 1;
        return new AxisAlignedBB((double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), (double)(this.field_174879_c.func_177958_n() + 1), (double)y, (double)(this.field_174879_c.func_177952_p() + 1));
    }
    
    @Override
    public void updateFluidTo(final FluidStack fluid) {
        final int oldAmount = this.tank.getFluidAmount();
        this.tank.setFluid(fluid);
        final BarrelTank tank = this.tank;
        tank.renderOffset += this.tank.getFluidAmount() - oldAmount;
    }
    
    @SideOnly(Side.CLIENT)
    public void updateSize(final int capacity, final int height) {
        this.capacity = capacity;
        this.tank.setCapacity(capacity);
        this.height = height;
    }
    
    @Nonnull
    public NBTTagCompound func_189515_b(NBTTagCompound tags) {
        tags = super.func_189515_b(tags);
        tags.func_74782_a("tank", (NBTBase)this.tank.writeToNBT(new NBTTagCompound()));
        tags.func_74768_a("height", this.height);
        tags.func_74768_a("baseCapacity", this.baseCapacity);
        return tags;
    }
    
    public void func_145839_a(final NBTTagCompound tags) {
        super.func_145839_a(tags);
        final NBTTagCompound tankTag = tags.func_74775_l("tank");
        if (tankTag != null) {
            this.tank.readFromNBT(tankTag);
        }
        if (tags.func_74764_b("height")) {
            this.height = tags.func_74762_e("height");
        }
        else {
            final NBTTagCompound top = tags.func_74775_l("topPos");
            if (top != null && top.func_74764_b("y")) {
                final int y = top.func_74762_e("y");
                this.height = y - this.field_174879_c.func_177956_o();
            }
        }
        if (tags.func_74764_b("baseCapacity")) {
            this.baseCapacity = tags.func_74762_e("baseCapacity");
        }
        this.capacity = this.baseCapacity * (this.height + 1);
        this.tank.setCapacity(this.capacity);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraftforge.items.IItemHandlerModifiable;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.itemhandler.EmptyHandlerModifiable;
import com.rwtema.extrautils2.itemhandler.IItemHandlerModifiableCompat;
import net.minecraftforge.items.IItemHandler;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.templates.EmptyFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.fluids.FluidRef;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import com.rwtema.extrautils2.utils.datastructures.ItemRef;
import com.rwtema.extrautils2.network.NetworkHandler;
import com.rwtema.extrautils2.network.XUPacketServerToClient;
import net.minecraft.world.World;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.util.math.Vec3i;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;

public class TileProxy extends XUTile
{
    public NBTSerializable.NBTObject<Vec3i, NBTTagIntArray> block_offset;
    ProxyFluid[] fluidProxies;
    ProxyItem[] itemProxies;
    
    public TileProxy() {
        this.block_offset = this.registerNBT("block", new NBTSerializable.NBTObject<Vec3i, NBTTagIntArray>((Vec3i)BlockPos.field_177992_a) {
            @Override
            protected NBTTagIntArray serialize(final Vec3i value) {
                return new NBTTagIntArray(new int[] { value.func_177958_n(), value.func_177956_o(), value.func_177952_p() });
            }
            
            @Override
            protected Vec3i deserialize(final NBTTagIntArray nbtTagIntArray) {
                final int[] ints = nbtTagIntArray.func_150302_c();
                return new Vec3i(ints[0], ints[1], ints[2]);
            }
        });
        this.fluidProxies = null;
        this.itemProxies = null;
    }
    
    public void onLoad() {
        this.refreshProxies();
    }
    
    public void refreshProxies() {
        final Vec3i value = this.block_offset.value;
        if (value.func_177958_n() == 0 && value.func_177956_o() == 0 && value.func_177952_p() == 0) {
            this.fluidProxies = null;
            this.itemProxies = null;
        }
        else {
            this.fluidProxies = new ProxyFluid[7];
            this.itemProxies = new ProxyItem[7];
        }
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nonnull final EnumFacing facing) {
        return (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && this.fluidProxies != null) || (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY && this.itemProxies != null);
    }
    
    @Nonnull
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nonnull final EnumFacing facing) {
        final int i = XUTile.getSafeOrdinal(facing);
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            if (this.fluidProxies == null) {
                return null;
            }
            ProxyFluid fluidProxy = this.fluidProxies[i];
            if (fluidProxy == null) {
                fluidProxy = new ProxyFluid(this, this.field_174879_c.func_177971_a((Vec3i)this.block_offset.value), facing);
                this.fluidProxies[i] = fluidProxy;
            }
            return (T)fluidProxy;
        }
        else {
            if (capability != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
                return null;
            }
            if (this.itemProxies == null) {
                return null;
            }
            ProxyItem itemProxy = this.itemProxies[i];
            if (itemProxy == null) {
                itemProxy = new ProxyItem(this, this.field_174879_c.func_177971_a((Vec3i)this.block_offset.value), facing);
                this.itemProxies[i] = itemProxy;
            }
            return (T)itemProxy;
        }
    }
    
    @NetworkHandler.XUPacket
    public static class PacketProxyFlow extends XUPacketServerToClient
    {
        BlockPos start;
        BlockPos end;
        EnumFacing end_side;
        Object obj;
        
        @Override
        public void writeData() throws Exception {
            this.writeBlockPos(this.start);
            this.writeBlockPos(this.end);
            this.writeByte(XUTile.getSafeOrdinal(this.end_side));
            if (this.obj instanceof ItemRef) {
                this.writeByte(0);
                ((ItemRef)this.obj).write(this);
            }
            else if (this.obj instanceof FluidRef) {
                this.writeByte(1);
                ((FluidRef)this.obj).write(this);
            }
            throw new RuntimeException("Invalid Object " + this.obj);
        }
        
        @Override
        public void readData(final EntityPlayer player) {
            this.start = this.readBlockPos();
            this.end = this.readBlockPos();
            this.end_side = XUTile.getSafeFacing(this.readByte());
            final byte b = this.readByte();
            if (b == 0) {
                this.obj = ItemRef.read(this);
            }
            else {
                if (b != 1) {
                    throw new RuntimeException("Invalid Object Type " + b);
                }
                this.obj = FluidRef.read(this);
            }
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public Runnable doStuffClient() {
            return new Runnable() {
                @Override
                public void run() {
                }
            };
        }
    }
    
    public abstract static class WrapperBase<C>
    {
        boolean lock;
        @Nonnull
        BlockPos pos;
        @Nonnull
        EnumFacing side;
        @Nonnull
        TileProxy proxy;
        
        public WrapperBase(@Nonnull final TileProxy proxy, @Nonnull final BlockPos pos, @Nonnull final EnumFacing side) {
            this.lock = false;
            this.pos = pos;
            this.side = side;
            this.proxy = proxy;
        }
        
        protected void sendParticle(final Object obj) {
        }
        
        protected C getCap() {
            final TileEntity tile = this.proxy.field_145850_b.func_175625_s(this.pos);
            if (tile == null || tile.getClass() == TileProxy.class) {
                return this.emptyCap();
            }
            final Capability<C> capability = this.getCapInstance();
            if (!tile.hasCapability((Capability)capability, this.side)) {
                return this.emptyCap();
            }
            final C t = (C)tile.getCapability((Capability)capability, this.side);
            if (t == null) {
                return this.emptyCap();
            }
            return t;
        }
        
        protected abstract Capability<C> getCapInstance();
        
        protected abstract C emptyCap();
        
        public boolean acquireLock() {
            return !this.lock && (this.lock = true);
        }
        
        public void releaseLock() {
            this.lock = false;
        }
    }
    
    public static class ProxyFluid extends WrapperBase<IFluidHandler> implements IFluidHandler
    {
        public ProxyFluid(@Nonnull final TileProxy proxy, @Nonnull final BlockPos pos, @Nonnull final EnumFacing side) {
            super(proxy, pos, side);
        }
        
        @Override
        protected Capability<IFluidHandler> getCapInstance() {
            return (Capability<IFluidHandler>)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY;
        }
        
        @Override
        protected IFluidHandler emptyCap() {
            return (IFluidHandler)EmptyFluidHandler.INSTANCE;
        }
        
        public IFluidTankProperties[] getTankProperties() {
            if (!this.acquireLock()) {
                return EmptyFluidHandler.EMPTY_TANK_PROPERTIES_ARRAY;
            }
            final IFluidHandler cap = this.getCap();
            final IFluidTankProperties[] tankProperties = cap.getTankProperties();
            this.releaseLock();
            return tankProperties;
        }
        
        public int fill(final FluidStack resource, final boolean doFill) {
            if (!this.acquireLock()) {
                return 0;
            }
            final IFluidHandler cap = this.getCap();
            final int fill = cap.fill(resource, doFill);
            this.releaseLock();
            return fill;
        }
        
        @Nullable
        public FluidStack drain(final FluidStack resource, final boolean doDrain) {
            if (!this.acquireLock()) {
                return null;
            }
            final IFluidHandler cap = this.getCap();
            final FluidStack drain = cap.drain(resource, doDrain);
            this.releaseLock();
            return drain;
        }
        
        @Nullable
        public FluidStack drain(final int maxDrain, final boolean doDrain) {
            if (!this.acquireLock()) {
                return null;
            }
            final IFluidHandler cap = this.getCap();
            final FluidStack drain = cap.drain(maxDrain, doDrain);
            this.releaseLock();
            return drain;
        }
    }
    
    public static class ProxyItem extends WrapperBase<IItemHandler> implements IItemHandlerModifiableCompat
    {
        public ProxyItem(@Nonnull final TileProxy proxy, @Nonnull final BlockPos pos, @Nonnull final EnumFacing side) {
            super(proxy, pos, side);
        }
        
        @Override
        protected Capability<IItemHandler> getCapInstance() {
            return (Capability<IItemHandler>)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY;
        }
        
        @Override
        protected IItemHandler emptyCap() {
            return (IItemHandler)EmptyHandlerModifiable.INSTANCE;
        }
        
        @Override
        public void setStackInSlot(final int slot, @ItemStackNonNull final ItemStack stack) {
            if (!this.acquireLock()) {
                return;
            }
            final IItemHandler cap = this.getCap();
            if (cap instanceof IItemHandlerModifiable) {
                ((IItemHandlerModifiable)cap).setStackInSlot(slot, stack);
            }
            this.releaseLock();
        }
        
        public int getSlots() {
            if (!this.acquireLock()) {
                return 0;
            }
            final IItemHandler cap = this.getCap();
            final int slots = cap.getSlots();
            this.releaseLock();
            return slots;
        }
        
        @ItemStackNonNull
        public ItemStack getStackInSlot(final int slot) {
            if (!this.acquireLock()) {
                return StackHelper.empty();
            }
            final IItemHandler cap = this.getCap();
            final ItemStack stack = cap.getStackInSlot(slot);
            this.releaseLock();
            return stack;
        }
        
        @ItemStackNonNull
        public ItemStack insertItem(final int slot, @ItemStackNonNull final ItemStack stack, final boolean simulate) {
            if (StackHelper.isNull(stack) || !this.acquireLock()) {
                return stack;
            }
            final IItemHandler cap = this.getCap();
            final ItemStack insert = cap.insertItem(slot, stack, simulate);
            this.releaseLock();
            return insert;
        }
        
        @ItemStackNonNull
        public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
            if (amount == 0 || !this.acquireLock()) {
                return StackHelper.empty();
            }
            final IItemHandler cap = this.getCap();
            final ItemStack extract = cap.extractItem(slot, amount, simulate);
            this.releaseLock();
            return extract;
        }
    }
}

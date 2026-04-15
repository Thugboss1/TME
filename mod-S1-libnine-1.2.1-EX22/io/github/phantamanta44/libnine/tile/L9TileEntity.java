// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.tile;

import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import io.github.phantamanta44.libnine.util.data.ByteUtils;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import io.github.phantamanta44.libnine.LibNine;
import io.github.phantamanta44.libnine.capability.provider.NoopCapabilities;
import javax.annotation.Nullable;
import io.github.phantamanta44.libnine.util.world.WorldBlockPos;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import io.github.phantamanta44.libnine.util.LazyConstant;
import io.github.phantamanta44.libnine.util.data.serialization.DataSerialization;
import io.github.phantamanta44.libnine.util.data.ISerializable;
import net.minecraft.tileentity.TileEntity;

public class L9TileEntity extends TileEntity implements ISerializable
{
    private final DataSerialization serializer;
    private final LazyConstant<ICapabilityProvider> capabilityBroker;
    @Nullable
    private WorldBlockPos worldPos;
    private boolean requiresSync;
    
    public L9TileEntity() {
        this.serializer = new DataSerialization(this);
        this.capabilityBroker = new LazyConstant<ICapabilityProvider>(this::initCapabilities);
        this.worldPos = null;
        this.requiresSync = false;
    }
    
    protected ICapabilityProvider initCapabilities() {
        return (ICapabilityProvider)new NoopCapabilities();
    }
    
    protected void markRequiresSync() {
        this.requiresSync = true;
    }
    
    public WorldBlockPos getWorldPos() {
        return (this.worldPos == null) ? (this.worldPos = new WorldBlockPos(this.field_145850_b, this.field_174879_c)) : this.worldPos;
    }
    
    protected void setDirty() {
        if (this.field_145850_b != null) {
            this.func_70296_d();
            if (!this.field_145850_b.field_72995_K) {
                LibNine.PROXY.getTileEntityDispatcher().queueTileUpdate(this);
            }
        }
    }
    
    public void func_174878_a(final BlockPos pos) {
        super.func_174878_a(pos);
        if (this.field_145850_b != null) {
            this.worldPos = new WorldBlockPos(this.field_145850_b, pos);
        }
    }
    
    public void func_145834_a(final World world) {
        super.func_145834_a(world);
        if (this.field_174879_c != null) {
            this.worldPos = new WorldBlockPos(world, this.field_174879_c);
        }
    }
    
    public void dispatchTileUpdate() {
        if (this.requiresSync) {
            LibNine.PROXY.dispatchTileUpdate(this);
        }
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return this.capabilityBroker.get().hasCapability((Capability)capability, facing) || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        final T aspect = (T)this.capabilityBroker.get().getCapability((Capability)capability, facing);
        return (T)((aspect != null) ? aspect : super.getCapability((Capability)capability, facing));
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.worldPos = new WorldBlockPos(this.field_145850_b, this.field_174879_c);
        this.serializer.deserializeNBT(compound);
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        super.func_189515_b(compound);
        this.serializer.serializeNBT(compound);
        return compound;
    }
    
    public void deserNBT(final NBTTagCompound nbt) {
        this.func_145839_a(nbt);
    }
    
    public void serNBT(final NBTTagCompound tag) {
        this.func_189515_b(tag);
    }
    
    public void serBytes(final ByteUtils.Writer data) {
        this.serializer.serializeBytes(data, true);
    }
    
    public void deserBytes(final ByteUtils.Reader data) {
        this.serializer.deserializeBytes(data, true);
    }
    
    public void onTileSyncPacket(final ByteUtils.Reader data) {
        this.deserBytes(data);
    }
    
    @Nullable
    public SPacketUpdateTileEntity func_189518_D_() {
        return this.requiresSync ? new SPacketUpdateTileEntity(this.field_174879_c, 0, this.func_189517_E_()) : null;
    }
    
    public NBTTagCompound func_189517_E_() {
        return this.serializeNBT();
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.func_145839_a(pkt.func_148857_g());
    }
}

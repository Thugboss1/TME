// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib.datamanager;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import codechicken.lib.data.MCDataInput;
import com.brandon3055.brandonscore.utils.DataUtils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.IContainerListener;
import java.util.List;
import codechicken.lib.packet.PacketCustom;
import java.util.Iterator;
import codechicken.lib.data.MCDataOutput;
import java.util.HashMap;
import java.util.Map;
import java.util.LinkedList;
import net.minecraft.tileentity.TileEntity;

public class TileDataManager<T extends TileEntity & IDataManagerProvider> implements IDataManager
{
    protected LinkedList<IManagedData> managedDataList;
    protected Map<IManagedData, TileDataOptions> dataOptions;
    public final T tile;
    
    public TileDataManager(final T tile) {
        this.managedDataList = new LinkedList<IManagedData>();
        this.dataOptions = new HashMap<IManagedData, TileDataOptions>();
        this.tile = tile;
    }
    
    public <M extends IManagedData> TileDataOptions<M> register(final String name, final M managedData) {
        managedData.setName(name);
        managedData.setIndex(this.managedDataList.size());
        this.managedDataList.add(managedData);
        final TileDataOptions<M> ops = new TileDataOptions<M>(managedData);
        this.dataOptions.put(managedData, ops);
        return ops;
    }
    
    @Override
    public void detectAndSendChanges() {
        if (this.tile.func_145831_w().field_72995_K) {
            return;
        }
        for (final IManagedData data : this.managedDataList) {
            if (this.dataOptions.get(data).syncViaTile && data.detectChanges()) {
                final PacketCustom syncPacket = this.createSyncPacket();
                syncPacket.writeByte((int)(byte)data.getIndex());
                data.toBytes((MCDataOutput)syncPacket);
                syncPacket.sendToChunk((TileEntity)this.tile);
            }
        }
    }
    
    public void detectAndSendChangesToListeners(final List<IContainerListener> listeners) {
        if (this.tile.func_145831_w().field_72995_K) {
            return;
        }
        for (final IManagedData data : this.managedDataList) {
            if (this.dataOptions.get(data).syncViaContainer && data.detectChanges()) {
                final PacketCustom syncPacket = this.createSyncPacket();
                syncPacket.writeByte((int)(byte)data.getIndex());
                data.toBytes((MCDataOutput)syncPacket);
                syncPacket.sendToChunk((TileEntity)this.tile);
                DataUtils.forEachMatch(listeners, p -> p instanceof EntityPlayerMP, p -> syncPacket.sendToPlayer((EntityPlayer)p));
            }
        }
    }
    
    public void forceContainerSync(final List<IContainerListener> listeners) {
        if (this.tile.func_145831_w().field_72995_K) {
            return;
        }
        for (final IManagedData data : this.managedDataList) {
            if (this.dataOptions.get(data).syncViaContainer) {
                final PacketCustom syncPacket = this.createSyncPacket();
                syncPacket.writeByte((int)(byte)data.getIndex());
                data.toBytes((MCDataOutput)syncPacket);
                DataUtils.forEachMatch(listeners, p -> p instanceof EntityPlayerMP, p -> syncPacket.sendToPlayer((EntityPlayer)p));
            }
        }
    }
    
    public void forceSync() {
        if (this.tile.func_145831_w().field_72995_K) {
            return;
        }
        for (final IManagedData data : this.managedDataList) {
            if (this.dataOptions.get(data).syncViaTile) {
                final PacketCustom syncPacket = this.createSyncPacket();
                syncPacket.writeByte((int)(byte)data.getIndex());
                data.toBytes((MCDataOutput)syncPacket);
                syncPacket.sendToChunk((TileEntity)this.tile);
            }
        }
    }
    
    public void forcePlayerSync(final EntityPlayerMP player) {
        if (this.tile.func_145831_w().field_72995_K) {
            return;
        }
        for (final IManagedData data : this.managedDataList) {
            if (this.dataOptions.get(data).syncViaContainer) {
                final PacketCustom syncPacket = this.createSyncPacket();
                syncPacket.writeByte((int)(byte)data.getIndex());
                data.toBytes((MCDataOutput)syncPacket);
                syncPacket.sendToPlayer((EntityPlayer)player);
            }
        }
    }
    
    public void forceSync(final IManagedData data) {
        if (this.tile.func_145831_w().field_72995_K) {
            return;
        }
        final PacketCustom syncPacket = this.createSyncPacket();
        syncPacket.writeByte((int)(byte)data.getIndex());
        data.toBytes((MCDataOutput)syncPacket);
        syncPacket.sendToChunk((TileEntity)this.tile);
    }
    
    @Override
    public PacketCustom createSyncPacket() {
        final PacketCustom packet = new PacketCustom((Object)"BCPCChannel", 1);
        packet.writePos(this.tile.func_174877_v());
        return packet;
    }
    
    @Override
    public void receiveSyncData(final MCDataInput input) {
        final int index = input.readByte() & 0xFF;
        final IManagedData data = this.getDataByIndex(index);
        if (data != null) {
            data.fromBytes(input);
            if (this.dataOptions.get(data).triggerUpdate) {
                final IBlockState state = this.tile.func_145831_w().func_180495_p(this.tile.func_174877_v());
                this.tile.func_145831_w().func_184138_a(this.tile.func_174877_v(), state, state, 3);
            }
        }
    }
    
    @Override
    public IManagedData getDataByName(final String name) {
        return DataUtils.firstMatch(this.managedDataList, data -> data.getName().equals(name));
    }
    
    @Override
    public IManagedData getDataByIndex(final int index) {
        return DataUtils.firstMatch(this.managedDataList, data -> data.getIndex() == index);
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound compound) {
        final NBTTagCompound dataTag = new NBTTagCompound();
        DataUtils.forEachMatch(this.managedDataList, p -> this.dataOptions.get(p).saveToNBT, p -> p.toNBT(dataTag));
        compound.func_74782_a("BCManagedData", (NBTBase)dataTag);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound compound) {
        if (compound.func_150297_b("BCManagedData", 10)) {
            final NBTTagCompound dataTag = compound.func_74775_l("BCManagedData");
            DataUtils.forEachMatch(this.managedDataList, p -> this.dataOptions.get(p).saveToNBT, p -> p.fromNBT(dataTag));
        }
    }
    
    public void writeSyncNBT(final NBTTagCompound compound) {
        final NBTTagCompound dataTag = new NBTTagCompound();
        DataUtils.forEachMatch(this.managedDataList, p -> this.dataOptions.get(p).syncViaTile, p -> p.toNBT(dataTag));
        compound.func_74782_a("BCManagedData", (NBTBase)dataTag);
    }
    
    public void readSyncNBT(final NBTTagCompound compound) {
        if (compound.func_150297_b("BCManagedData", 10)) {
            final NBTTagCompound dataTag = compound.func_74775_l("BCManagedData");
            DataUtils.forEachMatch(this.managedDataList, p -> this.dataOptions.get(p).syncViaTile, p -> p.fromNBT(dataTag));
        }
    }
    
    public void writeToStackNBT(final NBTTagCompound compound) {
        final NBTTagCompound dataTag = new NBTTagCompound();
        DataUtils.forEachMatch(this.managedDataList, p -> this.dataOptions.get(p).saveToItem, p -> p.toNBT(dataTag));
        if (!dataTag.func_82582_d()) {
            compound.func_74782_a("BCManagedData", (NBTBase)dataTag);
        }
    }
    
    public void readFromStackNBT(final NBTTagCompound compound) {
        if (compound.func_150297_b("BCManagedData", 10)) {
            final NBTTagCompound dataTag = compound.func_74775_l("BCManagedData");
            DataUtils.forEachMatch(this.managedDataList, p -> this.dataOptions.get(p).saveToItem, p -> p.fromNBT(dataTag));
        }
    }
}

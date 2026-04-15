// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.component.multiblock;

import net.minecraft.nbt.NBTBase;
import io.github.phantamanta44.libnine.util.nbt.NBTUtils;
import net.minecraft.nbt.NBTTagCompound;
import io.github.phantamanta44.libnine.util.data.ByteUtils;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;

public class MultiBlockComponent<T extends IMultiBlockUnit<T>> extends MultiBlockConnectable<T>
{
    @Nullable
    private BlockPos corePos;
    @Nullable
    private MultiBlockCore<T> cachedCore;
    private final List<Runnable> connectionStatusCallbacks;
    
    public MultiBlockComponent(final T component, final MultiBlockType<T> type) {
        super(component, type);
        this.corePos = null;
        this.cachedCore = null;
        this.connectionStatusCallbacks = new ArrayList<Runnable>();
    }
    
    @Nullable
    @Override
    public MultiBlockCore<T> getCore() {
        if (this.cachedCore != null) {
            this.corePos = null;
            return this.cachedCore;
        }
        if (this.corePos != null) {
            this.cachedCore = (MultiBlockCore)this.getAtPos(this.corePos);
            this.corePos = null;
        }
        return this.cachedCore;
    }
    
    @Override
    public void setCore(@Nullable final MultiBlockCore<T> core) {
        this.cachedCore = core;
        this.postConnectionStatusChange();
    }
    
    public boolean isConnected() {
        return this.getCore() != null;
    }
    
    public void onConnectionStatusChange(final Runnable callback) {
        this.connectionStatusCallbacks.add(callback);
    }
    
    private void postConnectionStatusChange() {
        this.connectionStatusCallbacks.forEach(Runnable::run);
    }
    
    @Override
    public void disconnect() {
        final MultiBlockCore<T> core = this.getCore();
        if (core != null) {
            core.disconnect();
        }
    }
    
    @Override
    public void serBytes(final ByteUtils.Writer data) {
        super.serBytes(data);
        final MultiBlockCore<T> core = this.getCore();
        if (core != null) {
            data.writeBool(true).writeBlockPos(core.getUnit().getWorldPos().getPos());
        }
        else {
            data.writeBool(false);
        }
    }
    
    @Override
    public void deserBytes(final ByteUtils.Reader data) {
        super.deserBytes(data);
        this.cachedCore = null;
        if (data.readBool()) {
            this.corePos = data.readBlockPos();
        }
    }
    
    @Override
    public void serNBT(final NBTTagCompound tag) {
        super.serNBT(tag);
        final MultiBlockCore<T> core = this.getCore();
        if (core != null) {
            tag.func_74782_a("CorePos", (NBTBase)NBTUtils.serializeBlockPos(core.getUnit().getWorldPos().getPos()));
        }
    }
    
    @Override
    public void deserNBT(final NBTTagCompound tag) {
        super.deserNBT(tag);
        this.cachedCore = null;
        if (tag.func_74764_b("CorePos")) {
            this.corePos = NBTUtils.deserializeBlockPos(tag.func_74775_l("CorePos"));
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.block;

import net.minecraft.block.state.IBlockState;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import java.util.Iterator;
import com.jaquadro.minecraft.chameleon.Chameleon;
import java.util.ArrayList;
import com.jaquadro.minecraft.chameleon.block.tiledata.TileDataShim;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

public class ChamTileEntity extends TileEntity
{
    private NBTTagCompound failureSnapshot;
    private List<TileDataShim> fixedShims;
    private List<TileDataShim> portableShims;
    
    public boolean hasDataPacket() {
        return true;
    }
    
    public boolean dataPacketRequiresRenderUpdate() {
        return false;
    }
    
    public void injectData(final TileDataShim shim) {
        if (this.fixedShims == null) {
            this.fixedShims = new ArrayList<TileDataShim>();
        }
        this.fixedShims.add(shim);
    }
    
    public void injectPortableData(final TileDataShim shim) {
        if (this.portableShims == null) {
            this.portableShims = new ArrayList<TileDataShim>();
        }
        this.portableShims.add(shim);
    }
    
    public final void func_145839_a(final NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.failureSnapshot = null;
        try {
            this.readFromFixedNBT(tag);
            this.readFromPortableNBT(tag);
        }
        catch (final Throwable t) {
            this.trapLoadFailure(t, tag);
        }
    }
    
    public final NBTTagCompound func_189515_b(NBTTagCompound tag) {
        super.func_189515_b(tag);
        if (this.failureSnapshot != null) {
            this.restoreLoadFailure(tag);
            return tag;
        }
        try {
            tag = this.writeToFixedNBT(tag);
            tag = this.writeToPortableNBT(tag);
        }
        catch (final Throwable t) {
            Chameleon.log.error("Tile Save Failure.", t);
        }
        return tag;
    }
    
    public void readFromPortableNBT(final NBTTagCompound tag) {
        if (this.portableShims != null) {
            for (final TileDataShim shim : this.portableShims) {
                shim.readFromNBT(tag);
            }
        }
    }
    
    public NBTTagCompound writeToPortableNBT(NBTTagCompound tag) {
        if (this.portableShims != null) {
            for (final TileDataShim shim : this.portableShims) {
                tag = shim.writeToNBT(tag);
            }
        }
        return tag;
    }
    
    protected void readFromFixedNBT(final NBTTagCompound tag) {
        if (this.fixedShims != null) {
            for (final TileDataShim shim : this.fixedShims) {
                shim.readFromNBT(tag);
            }
        }
    }
    
    protected NBTTagCompound writeToFixedNBT(NBTTagCompound tag) {
        if (this.fixedShims != null) {
            for (final TileDataShim shim : this.fixedShims) {
                tag = shim.writeToNBT(tag);
            }
        }
        return tag;
    }
    
    private void trapLoadFailure(final Throwable t, final NBTTagCompound tag) {
        this.failureSnapshot = tag.func_74737_b();
        Chameleon.log.error("Tile Load Failure.", t);
    }
    
    private void restoreLoadFailure(final NBTTagCompound tag) {
        for (final String key : this.failureSnapshot.func_150296_c()) {
            if (!tag.func_74764_b(key)) {
                tag.func_74782_a(key, this.failureSnapshot.func_74781_a(key).func_74737_b());
            }
        }
    }
    
    protected boolean loadDidFail() {
        return this.failureSnapshot != null;
    }
    
    public final NBTTagCompound func_189517_E_() {
        final NBTTagCompound tag = new NBTTagCompound();
        this.func_189515_b(tag);
        return tag;
    }
    
    public final SPacketUpdateTileEntity func_189518_D_() {
        return this.hasDataPacket() ? new SPacketUpdateTileEntity(this.func_174877_v(), this.func_145832_p(), this.func_189517_E_()) : null;
    }
    
    public final void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        if (pkt != null && pkt.func_148857_g() != null) {
            this.func_145839_a(pkt.func_148857_g());
        }
        if (this.dataPacketRequiresRenderUpdate() && this.func_145831_w().field_72995_K) {
            final IBlockState state = this.func_145831_w().func_180495_p(this.func_174877_v());
            this.func_145831_w().func_184138_a(this.func_174877_v(), state, state, 3);
        }
    }
    
    public void markBlockForUpdate() {
        if (this.func_145831_w() != null && !this.func_145831_w().field_72995_K) {
            final IBlockState state = this.func_145831_w().func_180495_p(this.field_174879_c);
            this.func_145831_w().func_184138_a(this.field_174879_c, state, state, 3);
        }
    }
    
    public void markBlockForUpdateClient() {
        if (this.func_145831_w() != null && this.func_145831_w().field_72995_K) {
            final IBlockState state = this.func_145831_w().func_180495_p(this.field_174879_c);
            this.func_145831_w().func_184138_a(this.field_174879_c, state, state, 3);
        }
    }
    
    public void markBlockForRenderUpdate() {
        if (this.func_145831_w() == null) {
            return;
        }
        if (this.func_145831_w().field_72995_K) {
            this.func_145831_w().func_175704_b(this.field_174879_c, this.field_174879_c);
        }
        else {
            final IBlockState state = this.func_145831_w().func_180495_p(this.field_174879_c);
            this.func_145831_w().func_184138_a(this.field_174879_c, state, state, 2);
        }
    }
}

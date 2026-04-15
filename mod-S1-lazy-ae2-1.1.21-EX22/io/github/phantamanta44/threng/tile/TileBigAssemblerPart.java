// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.tile;

import io.github.phantamanta44.libnine.util.data.ByteUtils;
import io.github.phantamanta44.libnine.component.multiblock.MultiBlockConnectable;
import io.github.phantamanta44.libnine.component.multiblock.MultiBlockType;
import io.github.phantamanta44.libnine.component.multiblock.IMultiBlockUnit;
import io.github.phantamanta44.threng.multiblock.ThrEngMultiBlocks;
import io.github.phantamanta44.libnine.util.TriBool;
import io.github.phantamanta44.libnine.util.data.serialization.AutoSerialize;
import io.github.phantamanta44.libnine.component.multiblock.MultiBlockComponent;
import io.github.phantamanta44.libnine.tile.RegisterTile;
import io.github.phantamanta44.threng.tile.base.IBigAssemblerUnit;
import io.github.phantamanta44.libnine.tile.L9TileEntity;

@RegisterTile("threng")
public class TileBigAssemblerPart extends L9TileEntity implements IBigAssemblerUnit
{
    @AutoSerialize
    protected final MultiBlockComponent<IBigAssemblerUnit> multiBlock;
    private TriBool clientCachedCxnStatus;
    
    public TileBigAssemblerPart() {
        this.multiBlock = (MultiBlockComponent<IBigAssemblerUnit>)new MultiBlockComponent((IMultiBlockUnit)this, (MultiBlockType)ThrEngMultiBlocks.BIG_ASSEMBLER);
        this.clientCachedCxnStatus = TriBool.NONE;
        this.markRequiresSync();
        this.multiBlock.onConnectionStatusChange(this::setDirty);
    }
    
    public MultiBlockType<IBigAssemblerUnit> getMultiBlockType() {
        return ThrEngMultiBlocks.BIG_ASSEMBLER;
    }
    
    public MultiBlockConnectable<IBigAssemblerUnit> getMultiBlockConnection() {
        return (MultiBlockConnectable<IBigAssemblerUnit>)this.multiBlock;
    }
    
    public boolean isActive() {
        return this.multiBlock.isConnected();
    }
    
    public void deserBytes(final ByteUtils.Reader data) {
        super.deserBytes(data);
        final TriBool cxnStatus = TriBool.wrap(this.multiBlock.isConnected());
        if (this.clientCachedCxnStatus != cxnStatus) {
            this.clientCachedCxnStatus = cxnStatus;
            this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
        }
    }
}

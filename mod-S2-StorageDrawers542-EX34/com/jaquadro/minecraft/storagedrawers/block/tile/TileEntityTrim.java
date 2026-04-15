// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block.tile;

import com.jaquadro.minecraft.chameleon.block.tiledata.TileDataShim;
import com.jaquadro.minecraft.storagedrawers.block.tile.tiledata.MaterialData;
import com.jaquadro.minecraft.chameleon.block.ChamTileEntity;

public class TileEntityTrim extends ChamTileEntity
{
    private MaterialData materialData;
    
    public TileEntityTrim() {
        this.injectPortableData((TileDataShim)(this.materialData = new MaterialData()));
    }
    
    public MaterialData material() {
        return this.materialData;
    }
    
    public boolean dataPacketRequiresRenderUpdate() {
        return true;
    }
}

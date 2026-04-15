// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.multipart;

import mcmultipart.api.container.IPartInfo;
import net.minecraft.tileentity.TileEntity;
import mcmultipart.api.multipart.IMultipartTile;

public class MultipartTile implements IMultipartTile
{
    private TileEntity owner;
    private String id;
    private IPartInfo partInfo;
    
    public MultipartTile(final TileEntity tile, final String s) {
        this.owner = tile;
        this.id = s;
    }
    
    public void setPartInfo(final IPartInfo info) {
        this.partInfo = info;
    }
    
    public TileEntity getTileEntity() {
        return this.owner;
    }
    
    public String getID() {
        return this.id;
    }
    
    public IPartInfo getInfo() {
        return this.partInfo;
    }
}

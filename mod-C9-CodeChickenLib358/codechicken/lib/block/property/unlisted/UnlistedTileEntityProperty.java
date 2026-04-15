// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.block.property.unlisted;

import net.minecraft.tileentity.TileEntity;

public class UnlistedTileEntityProperty extends UnlistedPropertyBase<TileEntity>
{
    public UnlistedTileEntityProperty(final String name) {
        super(name);
    }
    
    public Class<TileEntity> getType() {
        return TileEntity.class;
    }
    
    public String valueToString(final TileEntity value) {
        return value.toString();
    }
}

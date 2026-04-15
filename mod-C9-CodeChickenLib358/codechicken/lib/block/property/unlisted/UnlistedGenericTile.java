// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.block.property.unlisted;

import net.minecraft.tileentity.TileEntity;

public class UnlistedGenericTile<T extends TileEntity> extends UnlistedPropertyBase<T>
{
    private final Class<T> tileClass;
    
    public UnlistedGenericTile(final String name, final Class<T> tileClass) {
        super(name);
        this.tileClass = tileClass;
    }
    
    public Class<T> getType() {
        return this.tileClass;
    }
    
    public String valueToString(final T value) {
        return value.toString();
    }
}

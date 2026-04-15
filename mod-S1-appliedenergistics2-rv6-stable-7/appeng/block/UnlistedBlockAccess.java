// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block;

import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.property.IUnlistedProperty;

public final class UnlistedBlockAccess implements IUnlistedProperty<IBlockAccess>
{
    public String getName() {
        return "ba";
    }
    
    public boolean isValid(final IBlockAccess value) {
        return true;
    }
    
    public Class<IBlockAccess> getType() {
        return IBlockAccess.class;
    }
    
    public String valueToString(final IBlockAccess value) {
        return null;
    }
}

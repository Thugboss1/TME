// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.blocks.properties;

import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.property.IUnlistedProperty;

public final class UnlistedBlockAccess implements IUnlistedProperty<IBlockAccess>
{
    public static final UnlistedBlockAccess BLOCKACCESS;
    
    public String getName() {
        return "blockaccess";
    }
    
    public boolean isValid(final IBlockAccess value) {
        return true;
    }
    
    public Class<IBlockAccess> getType() {
        return IBlockAccess.class;
    }
    
    public String valueToString(final IBlockAccess value) {
        return value.toString();
    }
    
    static {
        BLOCKACCESS = new UnlistedBlockAccess();
    }
}

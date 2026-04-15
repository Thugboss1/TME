// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.property.IUnlistedProperty;

public class UnlistedDirection implements IUnlistedProperty<EnumFacing>
{
    private final String name;
    
    public UnlistedDirection(final String name) {
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    public boolean isValid(final EnumFacing value) {
        return value != null;
    }
    
    public Class<EnumFacing> getType() {
        return EnumFacing.class;
    }
    
    public String valueToString(final EnumFacing value) {
        return value.func_176610_l();
    }
}

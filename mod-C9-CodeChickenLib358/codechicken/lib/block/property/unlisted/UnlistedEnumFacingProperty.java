// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.block.property.unlisted;

import net.minecraft.util.EnumFacing;

public class UnlistedEnumFacingProperty extends UnlistedPropertyBase<EnumFacing>
{
    public UnlistedEnumFacingProperty(final String name) {
        super(name);
    }
    
    public Class<EnumFacing> getType() {
        return EnumFacing.class;
    }
    
    public String valueToString(final EnumFacing value) {
        return value.toString();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.spatial;

import net.minecraftforge.common.property.IUnlistedProperty;

public class SpatialPylonStateProperty implements IUnlistedProperty<Integer>
{
    public String getName() {
        return "spatial_state";
    }
    
    public boolean isValid(final Integer value) {
        final int val = value;
        return (val & 0xFFFFFFC0) == 0x0;
    }
    
    public Class<Integer> getType() {
        return Integer.class;
    }
    
    public String valueToString(final Integer value) {
        return value.toString();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package appeng.decorative.solid;

import net.minecraftforge.common.property.IUnlistedProperty;

public class UnlistedGlassStateProperty implements IUnlistedProperty<GlassState>
{
    public String getName() {
        return "glass_state";
    }
    
    public boolean isValid(final GlassState value) {
        return true;
    }
    
    public Class<GlassState> getType() {
        return GlassState.class;
    }
    
    public String valueToString(final GlassState value) {
        return null;
    }
}

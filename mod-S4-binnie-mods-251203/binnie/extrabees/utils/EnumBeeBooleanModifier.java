// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.utils;

import binnie.core.util.I18N;
import binnie.core.ModId;

public enum EnumBeeBooleanModifier
{
    SEALED, 
    SELF_LIGHTED, 
    SUNLIGHT_STIMULATED, 
    HELLISH;
    
    public String getName() {
        return I18N.localise(ModId.EXTRA_BEES, "beebooleanmodifier." + this.name().toLowerCase(), new Object[0]);
    }
}

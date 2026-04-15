// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.utils;

import binnie.core.util.I18N;
import binnie.core.ModId;

public enum EnumBeeModifier
{
    TERRITORY, 
    MUTATION, 
    LIFESPAN, 
    PRODUCTION, 
    FLOWERING, 
    GENETIC_DECAY;
    
    public String getName() {
        return I18N.localise(ModId.EXTRA_BEES, "beemodifier." + this.name().toLowerCase(), new Object[0]);
    }
}

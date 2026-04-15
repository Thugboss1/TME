// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.potions;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.potions.IPotionType")
@ZenRegister
public interface IPotionType
{
    Object getInternal();
    
    @ZenGetter("effects")
    IPotionEffect[] getPotionEffects();
}

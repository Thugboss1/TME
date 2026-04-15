// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.entity;

import crafttweaker.api.potions.IPotionEffect;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.entity.IEntityArrowTipped")
@ZenRegister
public interface IEntityArrowTipped extends IEntityArrow
{
    @ZenMethod
    void setPotionEffect(final IItemStack p0);
    
    @ZenMethod
    void addPotionEffect(final IPotionEffect p0);
}

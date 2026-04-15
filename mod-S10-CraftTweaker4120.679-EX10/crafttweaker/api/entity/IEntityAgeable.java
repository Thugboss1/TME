// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.entity;

import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.Optional;
import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.entity.IEntityAgeable")
@ZenRegister
public interface IEntityAgeable extends IEntityCreature
{
    @ZenGetter("growingAge")
    int getGrowingAge();
    
    @ZenSetter("growingAge")
    void setGrowingAge(final int p0);
    
    @ZenMethod
    void ageUp(final int p0, @Optional final boolean p1);
    
    @ZenMethod
    void addGrowth(final int p0);
    
    @ZenSetter("scaleForAge")
    void setScaleForAge(final boolean p0);
}

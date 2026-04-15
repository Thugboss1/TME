// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.entity;

import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.entity.IEntityXp")
@ZenRegister
public interface IEntityXp extends IEntity
{
    @ZenGetter("xp")
    float getXp();
    
    @ZenSetter("xp")
    void setXp(final int p0);
}

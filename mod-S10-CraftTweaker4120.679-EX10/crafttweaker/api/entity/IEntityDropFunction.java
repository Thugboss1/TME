// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.entity;

import crafttweaker.api.item.IItemStack;
import crafttweaker.api.damage.IDamageSource;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.entity.IEntityDropFunction")
@ZenRegister
public interface IEntityDropFunction
{
    IItemStack handle(final IEntity p0, final IDamageSource p1);
}

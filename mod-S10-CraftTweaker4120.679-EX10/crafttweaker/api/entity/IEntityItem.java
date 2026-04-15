// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.entity;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.entity.IEntityItem")
@ZenRegister
public interface IEntityItem extends IEntity
{
    @ZenGetter("item")
    IItemStack getItem();
}

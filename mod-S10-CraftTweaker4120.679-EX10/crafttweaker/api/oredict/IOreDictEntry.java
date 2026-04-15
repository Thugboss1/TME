// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.oredict;

import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.api.item.IIngredient;

@ZenClass("crafttweaker.oredict.IOreDictEntry")
@ZenRegister
public interface IOreDictEntry extends IIngredient
{
    @ZenGetter("name")
    String getName();
    
    @ZenGetter("empty")
    boolean isEmpty();
    
    @ZenGetter("firstItem")
    IItemStack getFirstItem();
    
    @ZenMethod
    void add(final IItemStack... p0);
    
    @ZenMethod
    void addItems(final IItemStack[] p0);
    
    @ZenMethod
    void addAll(final IOreDictEntry... p0);
    
    @ZenMethod
    void remove(final IItemStack... p0);
    
    @ZenMethod
    void removeItems(final IItemStack[] p0);
    
    @ZenOperator(OperatorType.CONTAINS)
    boolean contains(final IItemStack p0);
    
    @ZenMethod
    void mirror(final IOreDictEntry p0);
}

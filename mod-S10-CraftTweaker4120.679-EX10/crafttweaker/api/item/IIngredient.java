// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.item;

import crafttweaker.api.player.IPlayer;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import crafttweaker.api.liquid.ILiquidStack;
import java.util.List;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.item.IIngredient")
@ZenRegister
public interface IIngredient
{
    @ZenGetter("mark")
    String getMark();
    
    @ZenGetter("amount")
    int getAmount();
    
    @ZenGetter("items")
    List<IItemStack> getItems();
    
    @ZenGetter("itemArray")
    IItemStack[] getItemArray();
    
    @ZenGetter("liquids")
    List<ILiquidStack> getLiquids();
    
    @ZenOperator(OperatorType.MUL)
    @ZenMethod
    IIngredient amount(final int p0);
    
    @ZenOperator(OperatorType.OR)
    @ZenMethod
    IIngredient or(final IIngredient p0);
    
    @ZenMethod
    IIngredient transformNew(final IItemTransformerNew p0);
    
    @ZenMethod
    IIngredient only(final IItemCondition p0);
    
    @ZenMethod
    IIngredient marked(final String p0);
    
    @ZenMethod
    boolean matches(final IItemStack p0);
    
    @ZenMethod
    boolean matchesExact(final IItemStack p0);
    
    @ZenMethod
    boolean matches(final ILiquidStack p0);
    
    @ZenOperator(OperatorType.CONTAINS)
    boolean contains(final IIngredient p0);
    
    @ZenMethod
    IItemStack applyTransform(final IItemStack p0, final IPlayer p1);
    
    @ZenMethod
    IItemStack applyNewTransform(final IItemStack p0);
    
    @ZenGetter("hasNewTransformers")
    boolean hasNewTransformers();
    
    @ZenGetter("hasTransformations")
    boolean hasTransformers();
    
    @ZenMethod
    IIngredient transform(final IItemTransformer p0);
    
    Object getInternal();
    
    @ZenGetter("commandString")
    String toCommandString();
}

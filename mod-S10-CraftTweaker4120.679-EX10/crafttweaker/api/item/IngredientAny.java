// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.item;

import crafttweaker.api.player.IPlayer;
import crafttweaker.util.ArrayUtil;
import crafttweaker.api.liquid.ILiquidStack;
import java.util.List;

public class IngredientAny implements IIngredient
{
    public static final IngredientAny INSTANCE;
    public static Object INTERNAL_ANY;
    
    private IngredientAny() {
    }
    
    @Override
    public String getMark() {
        return null;
    }
    
    @Override
    public int getAmount() {
        return -1;
    }
    
    @Override
    public List<IItemStack> getItems() {
        return null;
    }
    
    @Override
    public IItemStack[] getItemArray() {
        return new IItemStack[0];
    }
    
    @Override
    public List<ILiquidStack> getLiquids() {
        return null;
    }
    
    @Override
    public IIngredient amount(final int amount) {
        return new IngredientStack(this, amount);
    }
    
    @Override
    public IIngredient transformNew(final IItemTransformerNew transformer) {
        return new IngredientAnyAdvanced(null, ArrayUtil.EMPTY_CONDITIONS, new IItemTransformerNew[] { transformer }, ArrayUtil.EMPTY_TRANSFORMERS_NEW);
    }
    
    @Override
    public IIngredient only(final IItemCondition condition) {
        return new IngredientAnyAdvanced(null, new IItemCondition[] { condition }, ArrayUtil.EMPTY_TRANSFORMERS, ArrayUtil.EMPTY_TRANSFORMERS_NEW);
    }
    
    @Override
    public IIngredient marked(final String mark) {
        return new IngredientAnyAdvanced(mark, ArrayUtil.EMPTY_CONDITIONS, ArrayUtil.EMPTY_TRANSFORMERS, ArrayUtil.EMPTY_TRANSFORMERS_NEW);
    }
    
    @Override
    public IIngredient or(final IIngredient ingredient) {
        return this;
    }
    
    @Override
    public boolean matches(final IItemStack item) {
        return true;
    }
    
    @Override
    public boolean matchesExact(final IItemStack item) {
        return true;
    }
    
    @Override
    public boolean matches(final ILiquidStack liquid) {
        return true;
    }
    
    @Override
    public boolean contains(final IIngredient ingredient) {
        return true;
    }
    
    @Override
    public IItemStack applyTransform(final IItemStack item, final IPlayer byPlayer) {
        return item;
    }
    
    @Override
    public IItemStack applyNewTransform(final IItemStack item) {
        return item;
    }
    
    @Override
    public boolean hasNewTransformers() {
        return false;
    }
    
    @Override
    public boolean hasTransformers() {
        return false;
    }
    
    @Override
    public IIngredient transform(final IItemTransformer transformer) {
        return new IngredientAnyAdvanced(null, ArrayUtil.EMPTY_CONDITIONS, ArrayUtil.EMPTY_TRANSFORMERS, new IItemTransformer[] { transformer });
    }
    
    @Override
    public Object getInternal() {
        return IngredientAny.INTERNAL_ANY;
    }
    
    @Override
    public String toString() {
        return "<*>";
    }
    
    @Override
    public String toCommandString() {
        return this.toString();
    }
    
    static {
        INSTANCE = new IngredientAny();
        IngredientAny.INTERNAL_ANY = null;
    }
}

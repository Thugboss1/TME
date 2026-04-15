// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.item;

import crafttweaker.api.player.IPlayer;
import java.util.Iterator;
import crafttweaker.util.ArrayUtil;
import crafttweaker.api.liquid.ILiquidStack;
import java.util.Collections;
import java.util.List;

public class IngredientAnyAdvanced implements IIngredient
{
    private final String mark;
    private final IItemCondition[] conditions;
    private final IItemTransformerNew[] transformerNews;
    private final IItemTransformer[] transformers;
    
    public IngredientAnyAdvanced(final String mark, final IItemCondition[] conditions, final IItemTransformerNew[] transformerNews, final IItemTransformer[] transformers) {
        this.mark = mark;
        this.conditions = conditions;
        this.transformerNews = transformerNews;
        this.transformers = transformers;
    }
    
    @Override
    public String getMark() {
        return this.mark;
    }
    
    @Override
    public int getAmount() {
        return 1;
    }
    
    @Override
    public List<IItemStack> getItems() {
        return Collections.emptyList();
    }
    
    @Override
    public IItemStack[] getItemArray() {
        return new IItemStack[0];
    }
    
    @Override
    public List<ILiquidStack> getLiquids() {
        return Collections.emptyList();
    }
    
    @Override
    public IIngredient amount(final int amount) {
        return new IngredientStack(this, amount);
    }
    
    @Override
    public IIngredient transformNew(final IItemTransformerNew transformer) {
        return new IngredientAnyAdvanced(this.mark, this.conditions, ArrayUtil.append(this.transformerNews, transformer), this.transformers);
    }
    
    @Override
    public IIngredient only(final IItemCondition condition) {
        return new IngredientAnyAdvanced(this.mark, ArrayUtil.append(this.conditions, condition), this.transformerNews, this.transformers);
    }
    
    @Override
    public IIngredient marked(final String mark) {
        return new IngredientAnyAdvanced(mark, this.conditions, this.transformerNews, this.transformers);
    }
    
    @Override
    public IIngredient or(final IIngredient ingredient) {
        return new IngredientOr(this, ingredient);
    }
    
    @Override
    public boolean matches(final IItemStack item) {
        for (final IItemCondition condition : this.conditions) {
            if (!condition.matches(item)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean matchesExact(final IItemStack item) {
        for (final IItemCondition condition : this.conditions) {
            if (!condition.matches(item)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean matches(final ILiquidStack liquid) {
        return true;
    }
    
    @Override
    public boolean contains(final IIngredient ingredient) {
        if (ingredient == null) {
            return this.matches((IItemStack)null);
        }
        final List<IItemStack> items = ingredient.getItems();
        for (final IItemStack item : items) {
            if (!this.matches(item)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public IItemStack applyTransform(IItemStack item, final IPlayer byPlayer) {
        for (final IItemTransformer transform : this.transformers) {
            item = transform.transform(item, byPlayer);
        }
        return item;
    }
    
    @Override
    public IItemStack applyNewTransform(IItemStack item) {
        for (final IItemTransformerNew transform : this.transformerNews) {
            item = transform.transform(item);
        }
        return item;
    }
    
    @Override
    public boolean hasNewTransformers() {
        return this.transformerNews.length > 0;
    }
    
    @Override
    public boolean hasTransformers() {
        return this.transformers.length > 0;
    }
    
    @Override
    public IIngredient transform(final IItemTransformer transformer) {
        return new IngredientAnyAdvanced(this.mark, this.conditions, this.transformerNews, stanhebben.zenscript.util.ArrayUtil.add(this.transformers, transformer));
    }
    
    @Override
    public Object getInternal() {
        return IngredientAny.INTERNAL_ANY;
    }
    
    @Override
    public String toCommandString() {
        return "<*>";
    }
}

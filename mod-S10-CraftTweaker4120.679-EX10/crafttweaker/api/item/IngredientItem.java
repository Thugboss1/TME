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

public class IngredientItem implements IIngredient
{
    private final IItemStack item;
    private final String mark;
    private final IItemCondition[] conditions;
    private final IItemTransformerNew[] transformerNews;
    private final List<IItemStack> items;
    private final IItemTransformer[] transformers;
    
    public IngredientItem(final IItemStack item, final String mark, final IItemCondition[] conditions, final IItemTransformerNew[] transformerNews, final IItemTransformer[] transformers) {
        this.item = item;
        this.mark = mark;
        this.conditions = conditions;
        this.transformerNews = transformerNews;
        this.items = Collections.singletonList(item);
        this.transformers = transformers;
    }
    
    @Override
    public String getMark() {
        return this.mark;
    }
    
    @Override
    public int getAmount() {
        return this.item.getAmount();
    }
    
    @Override
    public List<IItemStack> getItems() {
        return this.items;
    }
    
    @Override
    public IItemStack[] getItemArray() {
        return this.items.toArray(new IItemStack[0]);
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
        return new IngredientItem(this.item, this.mark, this.conditions, ArrayUtil.append(this.transformerNews, transformer), this.transformers);
    }
    
    @Override
    public IIngredient only(final IItemCondition condition) {
        return new IngredientItem(this.item, this.mark, ArrayUtil.append(this.conditions, condition), this.transformerNews, this.transformers);
    }
    
    @Override
    public IIngredient marked(final String mark) {
        return new IngredientItem(this.item, mark, this.conditions, this.transformerNews, this.transformers);
    }
    
    @Override
    public IIngredient or(final IIngredient ingredient) {
        return new IngredientOr(this, ingredient);
    }
    
    @Override
    public boolean matches(final IItemStack item) {
        if (!this.item.matches(item)) {
            return false;
        }
        for (final IItemCondition condition : this.conditions) {
            if (!condition.matches(item)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean matchesExact(final IItemStack item) {
        if (!this.item.matchesExact(item)) {
            return false;
        }
        for (final IItemCondition condition : this.conditions) {
            if (!condition.matches(item)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean matches(final ILiquidStack liquid) {
        return false;
    }
    
    @Override
    public boolean contains(final IIngredient ingredient) {
        final List<IItemStack> iitems = ingredient.getItems();
        for (final IItemStack iitem : iitems) {
            if (!this.matches(iitem)) {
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
        return new IngredientItem(this.item, this.mark, this.conditions, this.transformerNews, stanhebben.zenscript.util.ArrayUtil.add(this.transformers, transformer));
    }
    
    @Override
    public Object getInternal() {
        return this.item.getInternal();
    }
    
    @Override
    public String toString() {
        return "(Ingredient) " + this.item.toString();
    }
    
    @Override
    public String toCommandString() {
        return this.item.toCommandString();
    }
}

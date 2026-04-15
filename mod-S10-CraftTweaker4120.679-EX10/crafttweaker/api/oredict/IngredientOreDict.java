// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.oredict;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.item.IngredientOr;
import crafttweaker.util.ArrayUtil;
import crafttweaker.api.item.IngredientStack;
import java.util.Collections;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.api.item.IItemStack;
import java.util.List;
import crafttweaker.api.item.IItemTransformer;
import crafttweaker.api.item.IItemTransformerNew;
import crafttweaker.api.item.IItemCondition;
import crafttweaker.api.item.IIngredient;

public class IngredientOreDict implements IIngredient
{
    private final IOreDictEntry entry;
    private final String mark;
    private final IItemCondition[] conditions;
    private final IItemTransformerNew[] transformerNews;
    private final IItemTransformer[] transformers;
    
    public IngredientOreDict(final IOreDictEntry entry, final String mark, final IItemCondition[] conditions, final IItemTransformerNew[] transformerNews, final IItemTransformer[] transformers) {
        this.entry = entry;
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
        return this.entry.getItems();
    }
    
    @Override
    public IItemStack[] getItemArray() {
        final List<IItemStack> items = this.getItems();
        return items.toArray(new IItemStack[0]);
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
        return new IngredientOreDict(this.entry, this.mark, this.conditions, ArrayUtil.append(this.transformerNews, transformer), this.transformers);
    }
    
    @Override
    public IIngredient only(final IItemCondition condition) {
        return new IngredientOreDict(this.entry, this.mark, ArrayUtil.append(this.conditions, condition), this.transformerNews, this.transformers);
    }
    
    @Override
    public IIngredient marked(final String mark) {
        return new IngredientOreDict(this.entry, mark, this.conditions, this.transformerNews, this.transformers);
    }
    
    @Override
    public IIngredient or(final IIngredient ingredient) {
        return new IngredientOr(this, ingredient);
    }
    
    @Override
    public boolean matches(final IItemStack item) {
        if (!this.entry.matches(item)) {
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
        if (!this.entry.matchesExact(item)) {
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
        return this.entry.contains(ingredient);
    }
    
    @Override
    public IItemStack applyTransform(IItemStack item, final IPlayer byPlayer) {
        for (final IItemTransformer transformer : this.transformers) {
            item = transformer.transform(item, byPlayer);
        }
        return item;
    }
    
    @Override
    public IItemStack applyNewTransform(IItemStack item) {
        for (final IItemTransformerNew transformer : this.transformerNews) {
            item = transformer.transform(item);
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
        return new IngredientOreDict(this.entry, this.mark, this.conditions, this.transformerNews, stanhebben.zenscript.util.ArrayUtil.add(this.transformers, transformer));
    }
    
    @Override
    public Object getInternal() {
        return this.entry.getInternal();
    }
    
    @Override
    public String toCommandString() {
        return this.entry.toCommandString();
    }
}

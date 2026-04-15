// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.item;

import java.util.StringJoiner;
import crafttweaker.api.player.IPlayer;
import java.util.Iterator;
import crafttweaker.api.liquid.ILiquidStack;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import crafttweaker.util.ArrayUtil;

public class IngredientOr implements IIngredient
{
    private final IIngredient[] elements;
    private final String mark;
    private final IItemCondition[] conditions;
    private final IItemTransformerNew[] transformerNews;
    private final IItemTransformer[] transformer;
    
    public IngredientOr(final IIngredient[] elements) {
        this.elements = elements;
        this.mark = null;
        this.conditions = ArrayUtil.EMPTY_CONDITIONS;
        this.transformerNews = ArrayUtil.EMPTY_TRANSFORMERS;
        this.transformer = ArrayUtil.EMPTY_TRANSFORMERS_NEW;
    }
    
    public IngredientOr(final IIngredient a, final IIngredient b) {
        this(new IIngredient[] { a, b });
    }
    
    private IngredientOr(final IIngredient[] elements, final String mark, final IItemCondition[] conditions, final IItemTransformerNew[] transformerNews, final IItemTransformer[] transformers) {
        this.elements = elements;
        this.mark = mark;
        this.conditions = conditions;
        this.transformerNews = transformerNews;
        this.transformer = transformers;
    }
    
    @Override
    public String getMark() {
        return this.mark;
    }
    
    @Override
    public int getAmount() {
        return this.elements[0].getAmount();
    }
    
    @Override
    public List<IItemStack> getItems() {
        final List<IItemStack> result = new ArrayList<IItemStack>();
        for (final IIngredient element : this.elements) {
            if (element != null) {
                result.addAll(element.getItems());
            }
            else if (result.contains(null)) {
                result.add(null);
            }
        }
        return result;
    }
    
    @Override
    public IItemStack[] getItemArray() {
        final List<IItemStack> items = this.getItems();
        return items.toArray(new IItemStack[0]);
    }
    
    @Override
    public List<ILiquidStack> getLiquids() {
        final List<ILiquidStack> result = new ArrayList<ILiquidStack>();
        for (final IIngredient element : this.elements) {
            if (element != null) {
                result.addAll(element.getLiquids());
            }
        }
        return result;
    }
    
    @Override
    public IIngredient amount(final int amount) {
        final IIngredient[] result = new IIngredient[this.elements.length];
        for (int i = 0; i < this.elements.length; ++i) {
            if (this.elements[i] != null) {
                result[i] = this.elements[i].amount(amount);
            }
        }
        return new IngredientOr(result);
    }
    
    @Override
    public IIngredient transformNew(final IItemTransformerNew transformer) {
        return new IngredientOr(this.elements, this.mark, this.conditions, ArrayUtil.append(this.transformerNews, transformer), this.transformer);
    }
    
    @Override
    public IIngredient only(final IItemCondition condition) {
        return new IngredientOr(this.elements, this.mark, ArrayUtil.append(this.conditions, condition), this.transformerNews, this.transformer);
    }
    
    @Override
    public IIngredient marked(final String mark) {
        return new IngredientOr(this.elements, mark, this.conditions, this.transformerNews, this.transformer);
    }
    
    @Override
    public IIngredient or(final IIngredient ingredient) {
        return new IngredientOr(ArrayUtil.append(this.elements, ingredient));
    }
    
    @Override
    public boolean matches(final IItemStack item) {
        for (final IIngredient ingredient : this.elements) {
            if (ingredient == null) {
                if (item == null) {
                    return true;
                }
            }
            else if (ingredient.matches(item)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean matchesExact(final IItemStack item) {
        for (final IIngredient ingredient : this.elements) {
            if (ingredient == null) {
                if (item == null) {
                    return true;
                }
            }
            else if (ingredient.matchesExact(item)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean matches(final ILiquidStack liquid) {
        for (final IIngredient ingredient : this.elements) {
            if (ingredient == null) {
                if (liquid == null) {
                    return true;
                }
            }
            else if (ingredient.matches(liquid)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean contains(final IIngredient ingredient) {
        if (ingredient == null) {
            return this.matches((IItemStack)null) || this.matches((ILiquidStack)null);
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
        for (final IItemTransformer transformer : this.transformer) {
            item = transformer.transform(item, byPlayer);
        }
        return item;
    }
    
    @Override
    public IItemStack applyNewTransform(IItemStack item) {
        boolean changed = false;
        for (final IIngredient element : this.elements) {
            if (element != null) {
                if (element.matches(item) && element.hasNewTransformers()) {
                    item = element.applyNewTransform(item);
                    changed = true;
                }
            }
        }
        if (this.transformerNews.length == 0 && !changed) {
            return ItemStackUnknown.INSTANCE;
        }
        for (final IItemTransformerNew transformer : this.transformerNews) {
            item = transformer.transform(item);
        }
        return item;
    }
    
    @Override
    public boolean hasNewTransformers() {
        for (final IIngredient element : this.elements) {
            if (element != null && element.hasNewTransformers()) {
                return true;
            }
        }
        return this.transformerNews.length > 0;
    }
    
    @Override
    public boolean hasTransformers() {
        return this.transformer.length != 0;
    }
    
    @Override
    public IIngredient transform(final IItemTransformer transformer) {
        return new IngredientOr(this.elements, this.mark, this.conditions, this.transformerNews, ArrayUtil.append(this.transformer, transformer));
    }
    
    @Override
    public Object getInternal() {
        return this.elements;
    }
    
    @Override
    public String toCommandString() {
        if (this.elements.length == 0) {
            return "ERROR";
        }
        final StringJoiner joiner = new StringJoiner(" | ");
        for (final IIngredient element : this.elements) {
            joiner.add((element == null) ? "null" : element.toCommandString());
        }
        return joiner.toString();
    }
    
    @Override
    public String toString() {
        return this.toCommandString();
    }
}

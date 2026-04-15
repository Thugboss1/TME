// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.item;

import java.util.Iterator;
import java.util.StringJoiner;
import crafttweaker.api.player.IPlayer;
import java.util.Collections;
import crafttweaker.api.liquid.ILiquidStack;
import java.util.List;

public class IngredientStack implements IIngredient
{
    private final IIngredient ingredient;
    private final int amount;
    
    public IngredientStack(final IIngredient ingredient, final int amount) {
        this.ingredient = ingredient;
        this.amount = amount;
    }
    
    @Override
    public String getMark() {
        return this.ingredient.getMark();
    }
    
    @Override
    public int getAmount() {
        return this.amount;
    }
    
    @Override
    public List<IItemStack> getItems() {
        return this.ingredient.getItems();
    }
    
    @Override
    public IItemStack[] getItemArray() {
        final IItemStack[] stacks = this.ingredient.getItemArray();
        for (int i = 0; i < stacks.length; ++i) {
            stacks[i] = stacks[i].withAmount(this.getAmount());
        }
        return stacks;
    }
    
    @Override
    public List<ILiquidStack> getLiquids() {
        return Collections.emptyList();
    }
    
    @Override
    public IIngredient amount(final int amount) {
        return new IngredientStack(this.ingredient, amount);
    }
    
    @Override
    public IIngredient transformNew(final IItemTransformerNew transformer) {
        return new IngredientStack(this.ingredient.transformNew(transformer), this.amount);
    }
    
    @Override
    public IIngredient only(final IItemCondition condition) {
        return new IngredientStack(this.ingredient.only(condition), this.amount);
    }
    
    @Override
    public IIngredient marked(final String mark) {
        return new IngredientStack(this.ingredient.marked(mark), this.amount);
    }
    
    @Override
    public IIngredient or(final IIngredient ingredient) {
        return new IngredientOr(this, ingredient);
    }
    
    @Override
    public boolean matches(final IItemStack item) {
        return item != null && item.getAmount() >= this.getAmount() && this.ingredient.matches(item);
    }
    
    @Override
    public boolean matchesExact(final IItemStack item) {
        return item != null && item.getAmount() >= this.getAmount() && this.ingredient.matchesExact(item);
    }
    
    @Override
    public boolean matches(final ILiquidStack liquid) {
        return false;
    }
    
    @Override
    public boolean contains(final IIngredient ingredient) {
        return this.ingredient.contains(ingredient);
    }
    
    @Override
    public IItemStack applyTransform(final IItemStack item, final IPlayer byPlayer) {
        return this.ingredient.applyTransform(item, byPlayer);
    }
    
    @Override
    public IItemStack applyNewTransform(final IItemStack item) {
        return this.ingredient.applyNewTransform(item);
    }
    
    @Override
    public Object getInternal() {
        return this.ingredient;
    }
    
    @Override
    public String toCommandString() {
        return this.ingredient.toCommandString() + " * " + this.amount;
    }
    
    @Override
    public boolean hasNewTransformers() {
        return this.ingredient.hasNewTransformers();
    }
    
    @Override
    public boolean hasTransformers() {
        return this.ingredient.hasTransformers();
    }
    
    @Override
    public IIngredient transform(final IItemTransformer transformer) {
        return new IngredientStack(this.ingredient.transform(transformer), this.amount);
    }
    
    @Override
    public String toString() {
        final StringJoiner stringJoiner = new StringJoiner(",", "(Ingredients) ", "");
        for (final IItemStack item : this.ingredient.getItems()) {
            stringJoiner.add(item.getName());
        }
        return stringJoiner.toString();
    }
}

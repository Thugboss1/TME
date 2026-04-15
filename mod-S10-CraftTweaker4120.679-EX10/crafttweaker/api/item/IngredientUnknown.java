// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.item;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.liquid.ILiquidStack;
import java.util.Collections;
import java.util.List;

public class IngredientUnknown implements IIngredient
{
    public static final IngredientUnknown INSTANCE;
    private final int size;
    
    public IngredientUnknown(final int size) {
        this.size = size;
    }
    
    @Override
    public String getMark() {
        return null;
    }
    
    @Override
    public int getAmount() {
        return this.size;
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
        return new IngredientUnknown(amount);
    }
    
    @Override
    public IIngredient or(final IIngredient ingredient) {
        return ingredient;
    }
    
    @Override
    public IIngredient transformNew(final IItemTransformerNew transformer) {
        return this;
    }
    
    @Override
    public IIngredient only(final IItemCondition condition) {
        return this;
    }
    
    @Override
    public IIngredient marked(final String mark) {
        return this;
    }
    
    @Override
    public boolean matches(final IItemStack item) {
        return false;
    }
    
    @Override
    public boolean matchesExact(final IItemStack item) {
        return false;
    }
    
    @Override
    public boolean matches(final ILiquidStack liquid) {
        return false;
    }
    
    @Override
    public boolean contains(final IIngredient ingredient) {
        return false;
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
        return this;
    }
    
    @Override
    public Object getInternal() {
        return null;
    }
    
    @Override
    public String toCommandString() {
        return "Error: UnknownIngredient";
    }
    
    static {
        INSTANCE = new IngredientUnknown(1);
    }
}

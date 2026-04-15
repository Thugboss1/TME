// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.crafttweaker.gas;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.item.IItemCondition;
import crafttweaker.api.item.IItemTransformer;
import crafttweaker.api.item.IItemTransformerNew;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.api.item.IItemStack;
import java.util.List;
import mekanism.api.gas.GasStack;

public class CraftTweakerGasStack implements IGasStack
{
    private final GasStack stack;
    
    public CraftTweakerGasStack(final GasStack stack) {
        this.stack = stack;
    }
    
    @Override
    public IGasDefinition getDefinition() {
        return new CraftTweakerGasDefinition(this.stack.getGas());
    }
    
    @Override
    public String getName() {
        return this.stack.getGas().getName();
    }
    
    @Override
    public String getDisplayName() {
        return this.stack.getGas().getLocalizedName();
    }
    
    public String getMark() {
        return null;
    }
    
    public int getAmount() {
        return this.stack.amount;
    }
    
    public List<IItemStack> getItems() {
        return null;
    }
    
    public IItemStack[] getItemArray() {
        return new IItemStack[0];
    }
    
    public List<ILiquidStack> getLiquids() {
        return null;
    }
    
    public IIngredient amount(final int amount) {
        return (IIngredient)this.withAmount(amount);
    }
    
    public IIngredient or(final IIngredient iIngredient) {
        return null;
    }
    
    public IIngredient transformNew(final IItemTransformerNew transformer) {
        return null;
    }
    
    public IIngredient transform(final IItemTransformer iItemTransformer) {
        return null;
    }
    
    public IIngredient only(final IItemCondition iItemCondition) {
        return null;
    }
    
    public IIngredient marked(final String s) {
        return null;
    }
    
    public boolean matches(final IItemStack iItemStack) {
        return false;
    }
    
    public boolean matchesExact(final IItemStack iItemStack) {
        return false;
    }
    
    public boolean matches(final ILiquidStack iLiquidStack) {
        return false;
    }
    
    public boolean contains(final IIngredient iIngredient) {
        return false;
    }
    
    public IItemStack applyTransform(final IItemStack iItemStack, final IPlayer iPlayer) {
        return null;
    }
    
    public IItemStack applyNewTransform(final IItemStack item) {
        return null;
    }
    
    public boolean hasNewTransformers() {
        return false;
    }
    
    public boolean hasTransformers() {
        return false;
    }
    
    @Override
    public IGasStack withAmount(final int amount) {
        return new CraftTweakerGasStack(new GasStack(this.stack.getGas(), amount));
    }
    
    public Object getInternal() {
        return this.stack;
    }
    
    public String toCommandString() {
        return (this.stack.amount > 1) ? String.format("<gas:%s> * %s", this.stack.getGas().getName(), this.stack.amount) : String.format("<gas:%s>", this.stack.getGas().getName());
    }
    
    @Override
    public String toString() {
        return this.toCommandString();
    }
}

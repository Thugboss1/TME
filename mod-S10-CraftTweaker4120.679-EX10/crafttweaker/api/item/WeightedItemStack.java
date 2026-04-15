// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.item;

import stanhebben.zenscript.annotations.ZenGetter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.item.WeightedItemStack")
@ZenRegister
public final class WeightedItemStack implements IWeightedIngredient
{
    private final IItemStack stack;
    private final float p;
    
    public WeightedItemStack(final IItemStack stack, final float p) {
        this.stack = stack;
        this.p = p;
    }
    
    public static List<IItemStack> pickRandomDrops(final Random random, final WeightedItemStack[] items) {
        final ArrayList<IItemStack> result = new ArrayList<IItemStack>();
        for (final WeightedItemStack item : items) {
            if (random.nextFloat() <= item.getChance()) {
                result.add(item.getStack());
            }
        }
        return result;
    }
    
    @ZenGetter("ingredient")
    @Override
    public IIngredient getIngredient() {
        return this.stack;
    }
    
    @ZenGetter("stack")
    public IItemStack getStack() {
        return this.stack;
    }
    
    @ZenGetter("chance")
    @Override
    public float getChance() {
        return this.p;
    }
    
    @ZenGetter("percent")
    @Override
    public float getPercent() {
        return this.p * 100.0f;
    }
    
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 29 * hash + ((this.stack != null) ? this.stack.hashCode() : 0);
        hash = 29 * hash + Float.floatToIntBits(this.p);
        return hash;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        final WeightedItemStack other = (WeightedItemStack)obj;
        return (this.stack == other.stack || (this.stack != null && this.stack.equals(other.stack))) && Float.floatToIntBits(this.p) == Float.floatToIntBits(other.p);
    }
}

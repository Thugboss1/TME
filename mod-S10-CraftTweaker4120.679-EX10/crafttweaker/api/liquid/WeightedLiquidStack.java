// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.liquid;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.item.IIngredient;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.api.item.IWeightedIngredient;

@ZenClass("crafttweaker.item.WeightedLiquidStack")
@ZenRegister
public final class WeightedLiquidStack implements IWeightedIngredient
{
    private final ILiquidStack stack;
    private final float p;
    
    public WeightedLiquidStack(final ILiquidStack stack, final float p) {
        this.stack = stack;
        this.p = p;
    }
    
    public static List<ILiquidStack> pickRandomDrops(final Random random, final WeightedLiquidStack[] items) {
        final ArrayList<ILiquidStack> result = new ArrayList<ILiquidStack>();
        for (final WeightedLiquidStack item : items) {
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
    public ILiquidStack getStack() {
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
        int hash = 17;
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
        final WeightedLiquidStack other = (WeightedLiquidStack)obj;
        return (this.stack == other.stack || (this.stack != null && this.stack.equals(other.stack))) && Float.floatToIntBits(this.p) == Float.floatToIntBits(other.p);
    }
}

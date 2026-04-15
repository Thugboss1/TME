// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.oredict;

import crafttweaker.api.item.IIngredient;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.api.item.IWeightedIngredient;

@ZenClass("crafttweaker.oredict.WeightedOreDictEntry")
@ZenRegister
public class WeightedOreDictEntry implements IWeightedIngredient
{
    private final IOreDictEntry entry;
    private final float p;
    
    public WeightedOreDictEntry(final IOreDictEntry entry, final float p) {
        this.entry = entry;
        this.p = p;
    }
    
    @ZenGetter("entry")
    public IOreDictEntry getEntry() {
        return this.entry;
    }
    
    @ZenGetter("ingredient")
    @Override
    public IIngredient getIngredient() {
        return this.entry;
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
        hash = 29 * hash + ((this.entry != null) ? this.entry.hashCode() : 0);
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
        final WeightedOreDictEntry other = (WeightedOreDictEntry)obj;
        return (this.entry == other.entry || (this.entry != null && this.entry.equals(other.entry))) && Float.floatToIntBits(this.p) == Float.floatToIntBits(other.p);
    }
}

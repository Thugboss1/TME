// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.vanilla;

import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.item.WeightedItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("vanilla.LootEntry")
@ZenRegister
public class LootEntry
{
    private final WeightedItemStack item;
    private final int minAmount;
    private final int maxAmount;
    
    public LootEntry(final WeightedItemStack item, final int minAmount, final int maxAmount) {
        this.item = item;
        this.minAmount = minAmount;
        this.maxAmount = maxAmount;
    }
    
    @ZenGetter("item")
    public WeightedItemStack getItem() {
        return this.item;
    }
    
    @ZenGetter("minAmount")
    public int getMinAmount() {
        return this.minAmount;
    }
    
    @ZenGetter("maxAmount")
    public int getMaxAmount() {
        return this.maxAmount;
    }
    
    @Override
    public String toString() {
        final StringBuilder message = new StringBuilder();
        message.append(this.getItem().getStack());
        message.append(" (weight ");
        message.append((int)this.getItem().getChance());
        if (this.getMinAmount() != 0 || this.getMaxAmount() != 1) {
            message.append(", ");
            message.append(this.getMinAmount());
            message.append("-");
            message.append(this.getMaxAmount());
        }
        message.append(")");
        return message.toString();
    }
}

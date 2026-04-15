// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.config;

import appeng.api.definitions.IItemDefinition;
import java.util.HashMap;
import net.minecraft.item.ItemStack;
import java.util.Map;

public enum Upgrades
{
    CAPACITY(0), 
    REDSTONE(0), 
    CRAFTING(0), 
    FUZZY(1), 
    SPEED(1), 
    INVERTER(1);
    
    private final int tier;
    private final Map<ItemStack, Integer> supportedMax;
    
    private Upgrades(final int tier) {
        this.supportedMax = new HashMap<ItemStack, Integer>();
        this.tier = tier;
    }
    
    public Map<ItemStack, Integer> getSupported() {
        return this.supportedMax;
    }
    
    public void registerItem(final IItemDefinition item, final int maxSupported) {
        item.maybeStack(1).ifPresent(is -> this.registerItem(is, maxSupported));
    }
    
    public void registerItem(final ItemStack stack, final int maxSupported) {
        if (stack != null) {
            this.supportedMax.put(stack, maxSupported);
        }
    }
    
    public int getTier() {
        return this.tier;
    }
}

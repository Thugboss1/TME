// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.recipe.component;

import io.github.phantamanta44.libnine.util.IDisplayableMatcher;
import net.minecraft.item.ItemStack;
import io.github.phantamanta44.libnine.util.tuple.IPair;
import io.github.phantamanta44.libnine.recipe.input.IRcpIn;

public class ItemEnergyInput implements IRcpIn<IPair<ItemStack, Integer>>
{
    protected final IDisplayableMatcher<ItemStack> itemMatcher;
    protected final int energy;
    
    public ItemEnergyInput(final IDisplayableMatcher<ItemStack> itemMatcher, final int energy) {
        this.itemMatcher = itemMatcher;
        this.energy = energy;
    }
    
    public IDisplayableMatcher<ItemStack> getMatcher() {
        return this.itemMatcher;
    }
    
    public int getEnergy() {
        return this.energy;
    }
    
    public boolean matches(final IPair<ItemStack, Integer> input) {
        return this.itemMatcher.test(input.getA());
    }
    
    public IPair<ItemStack, Integer> consume(final IPair<ItemStack, Integer> input) {
        final ItemStack stack = ((ItemStack)input.getA()).func_77946_l();
        if (stack.func_190916_E() == 1) {
            return (IPair<ItemStack, Integer>)IPair.of((Object)ItemStack.field_190927_a, (Object)((int)input.getB() - this.energy));
        }
        stack.func_190918_g(1);
        return (IPair<ItemStack, Integer>)IPair.of((Object)stack, (Object)((int)input.getB() - this.energy));
    }
}

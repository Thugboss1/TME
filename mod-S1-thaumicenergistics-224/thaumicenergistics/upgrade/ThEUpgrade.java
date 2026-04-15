// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.upgrade;

import java.util.stream.Stream;
import thaumicenergistics.util.ForgeUtil;
import java.util.HashMap;
import net.minecraft.item.ItemStack;
import java.util.Map;
import appeng.api.definitions.IItemDefinition;
import thaumicenergistics.api.IThEUpgrade;

public class ThEUpgrade implements IThEUpgrade
{
    private IItemDefinition definition;
    private Map<ItemStack, Integer> supported;
    
    public ThEUpgrade(final IItemDefinition definition) {
        this.definition = definition;
        this.supported = new HashMap<ItemStack, Integer>();
    }
    
    @Override
    public void registerItem(final IItemDefinition item, final int max) {
        item.maybeStack(1).ifPresent(stack -> this.registerItem(stack, max));
    }
    
    @Override
    public void registerItem(final ItemStack item, final int max) {
        if (item == null) {
            return;
        }
        this.getSupported().put(item, max);
    }
    
    @Override
    public IItemDefinition getDefinition() {
        return this.definition;
    }
    
    @Override
    public Map<ItemStack, Integer> getSupported() {
        return this.supported;
    }
    
    @Override
    public int getSupported(final ItemStack upgradeStack) {
        final Stream<ItemStack> stream = this.getSupported().keySet().stream().filter(stack -> ForgeUtil.areItemStacksEqual(stack, upgradeStack));
        return this.getSupported().getOrDefault(stream.findFirst().orElse(ItemStack.field_190927_a), 0);
    }
    
    @Override
    public boolean isSupported(final ItemStack stack) {
        return this.supported.containsKey(stack);
    }
}

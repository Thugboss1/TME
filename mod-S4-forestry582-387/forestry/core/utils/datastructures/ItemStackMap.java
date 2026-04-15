// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils.datastructures;

import java.util.Iterator;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.Item;
import forestry.core.utils.ItemStackUtil;
import net.minecraft.item.ItemStack;

public class ItemStackMap<T> extends StackMap<ItemStack, T>
{
    private static final long serialVersionUID = -8511966739130702305L;
    
    @Override
    protected boolean areEqual(final ItemStack a, final Object b) {
        if (b instanceof ItemStack) {
            final ItemStack b2 = (ItemStack)b;
            return ItemStackUtil.isCraftingEquivalent(b2, a);
        }
        if (b instanceof Item) {
            return a.func_77973_b() == b;
        }
        if (b instanceof String) {
            for (final ItemStack stack : OreDictionary.getOres((String)b)) {
                if (this.areEqual(a, stack)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    protected boolean isValidKey(final Object key) {
        return key instanceof ItemStack || key instanceof Item || key instanceof String;
    }
    
    @Override
    protected ItemStack getStack(final Object key) {
        if (key instanceof ItemStack) {
            return (ItemStack)key;
        }
        return ItemStack.field_190927_a;
    }
}

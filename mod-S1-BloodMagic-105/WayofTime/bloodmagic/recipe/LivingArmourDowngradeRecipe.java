// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.recipe;

import net.minecraftforge.items.IItemHandler;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.Collection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourDowngradeRecipe
{
    protected LivingArmourUpgrade upgrade;
    protected ItemStack keyStack;
    protected List<Object> input;
    
    public LivingArmourDowngradeRecipe(final LivingArmourUpgrade upgrade, final ItemStack keyStack, final Object... recipe) {
        this.upgrade = null;
        this.keyStack = ItemStack.field_190927_a;
        this.input = new ArrayList<Object>();
        this.upgrade = upgrade;
        this.keyStack = keyStack;
        for (final Object in : recipe) {
            if (in instanceof ItemStack) {
                this.input.add(((ItemStack)in).func_77946_l());
            }
            else if (in instanceof Item) {
                this.input.add(new ItemStack((Item)in));
            }
            else if (in instanceof Block) {
                this.input.add(new ItemStack((Block)in));
            }
            else {
                if (!(in instanceof String)) {
                    final StringBuilder ret = new StringBuilder("Invalid living armour downgrade recipe: ");
                    for (final Object tmp : recipe) {
                        ret.append(tmp).append(", ");
                    }
                    ret.append(upgrade.toString());
                    throw new RuntimeException(ret.toString());
                }
                this.input.add(OreDictionary.getOres((String)in));
            }
        }
    }
    
    public int getRecipeSize() {
        return this.input.size();
    }
    
    public LivingArmourUpgrade getRecipeOutput() {
        return this.upgrade;
    }
    
    public boolean matches(final ItemStack key, final List<ItemStack> checkedList, final World world, final BlockPos pos) {
        if (!OreDictionary.itemMatches(this.keyStack, key, false)) {
            return false;
        }
        final ArrayList<Object> required = new ArrayList<Object>(this.input);
        for (final ItemStack slot : checkedList) {
            if (slot != null) {
                boolean inRecipe = false;
                for (final Object aRequired : required) {
                    boolean match = false;
                    final Object next = aRequired;
                    if (next instanceof ItemStack) {
                        match = OreDictionary.itemMatches((ItemStack)next, slot, false);
                    }
                    else if (next instanceof List) {
                        for (Iterator<ItemStack> itr = ((List)next).iterator(); itr.hasNext() && !match; match = OreDictionary.itemMatches((ItemStack)itr.next(), slot, false)) {}
                    }
                    if (match) {
                        inRecipe = true;
                        required.remove(next);
                        break;
                    }
                }
                if (!inRecipe) {
                    return false;
                }
                continue;
            }
        }
        return required.isEmpty();
    }
    
    public List<Object> getInput() {
        return (List<Object>)ImmutableList.copyOf((Collection)this.input);
    }
    
    public ItemStack getKey() {
        return this.keyStack;
    }
    
    public void consumeInventory(final IItemHandler inv) {
        for (int i = 0; i < inv.getSlots(); ++i) {
            final ItemStack stack = inv.getStackInSlot(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b().hasContainerItem(stack)) {
                    inv.extractItem(i, stack.func_190916_E(), false);
                    inv.insertItem(i, stack.func_77973_b().getContainerItem(stack), false);
                }
                else {
                    inv.extractItem(i, 1, false);
                }
            }
        }
    }
    
    protected ItemStack getContainerItem(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack copyStack = stack.func_77946_l();
        if (copyStack.func_77973_b().hasContainerItem(stack)) {
            return copyStack.func_77973_b().getContainerItem(copyStack);
        }
        copyStack.func_190918_g(1);
        if (copyStack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        return copyStack;
    }
}

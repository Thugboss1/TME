// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage;

import net.minecraft.item.Item;
import net.minecraftforge.oredict.OreDictionary;
import forestry.core.utils.ItemStackUtil;
import net.minecraft.item.ItemStack;
import java.util.HashSet;
import java.util.Set;
import forestry.api.storage.IBackpackFilterConfigurable;

public class BackpackFilter implements IBackpackFilterConfigurable
{
    private final Set<String> acceptedItemStacks;
    private final Set<String> rejectedItemStacks;
    private final Set<Integer> validOreIds;
    
    public BackpackFilter() {
        this.acceptedItemStacks = new HashSet<String>();
        this.rejectedItemStacks = new HashSet<String>();
        this.validOreIds = new HashSet<Integer>();
    }
    
    @Override
    public void acceptItem(final ItemStack validItem) {
        final String itemStackString = ItemStackUtil.getStringForItemStack(validItem);
        if (itemStackString != null) {
            this.acceptedItemStacks.add(itemStackString);
        }
    }
    
    @Override
    public void acceptOreDictName(final String oreDictName) {
        if (OreDictionary.doesOreNameExist(oreDictName)) {
            final int oreId = OreDictionary.getOreID(oreDictName);
            this.validOreIds.add(oreId);
        }
    }
    
    @Override
    public void rejectOreDictName(final String oreDictName) {
        if (OreDictionary.doesOreNameExist(oreDictName)) {
            final int oreId = OreDictionary.getOreID(oreDictName);
            this.validOreIds.remove(oreId);
        }
    }
    
    @Override
    public void rejectItem(final ItemStack invalidItem) {
        final String itemStackString = ItemStackUtil.getStringForItemStack(invalidItem);
        if (itemStackString != null) {
            this.rejectedItemStacks.add(itemStackString);
        }
    }
    
    @Override
    public void clear() {
        this.acceptedItemStacks.clear();
        this.rejectedItemStacks.clear();
        this.validOreIds.clear();
    }
    
    @Override
    public boolean test(final ItemStack itemStack) {
        if (itemStack.func_190926_b()) {
            return false;
        }
        final Item item = itemStack.func_77973_b();
        final String itemStackStringWild = ItemStackUtil.getItemNameFromRegistryAsString(item);
        if (this.rejectedItemStacks.contains(itemStackStringWild)) {
            return false;
        }
        if (this.acceptedItemStacks.contains(itemStackStringWild)) {
            return true;
        }
        final int meta = itemStack.func_77960_j();
        if (meta != 32767) {
            final String itemStackString = itemStackStringWild + ':' + meta;
            if (this.rejectedItemStacks.contains(itemStackString)) {
                return false;
            }
            if (this.acceptedItemStacks.contains(itemStackString)) {
                return true;
            }
        }
        final int[] oreIDs;
        final int[] oreIds = oreIDs = OreDictionary.getOreIDs(itemStack);
        for (final int oreId : oreIDs) {
            if (this.validOreIds.contains(oreId)) {
                this.acceptedItemStacks.add(itemStackStringWild);
                return true;
            }
        }
        return false;
    }
    
    public Set<Integer> getValidOreIds() {
        return this.validOreIds;
    }
    
    public Set<String> getAcceptedItemStacks() {
        return this.acceptedItemStacks;
    }
    
    public Set<String> getRejectedItemStacks() {
        return this.rejectedItemStacks;
    }
}

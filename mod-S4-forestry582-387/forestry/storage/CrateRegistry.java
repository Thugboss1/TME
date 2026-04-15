// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage;

import java.util.Collection;
import net.minecraft.block.Block;
import java.util.Iterator;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.Item;
import forestry.core.proxy.Proxies;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import forestry.core.utils.MigrationHelper;
import forestry.storage.items.ItemCrated;
import forestry.core.utils.ItemStackUtil;
import forestry.core.utils.Log;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import forestry.api.storage.ICrateRegistry;

public class CrateRegistry implements ICrateRegistry
{
    private static void registerCrate(final ItemStack stack, @Nullable final String oreDictName) {
        if (stack.func_190926_b()) {
            Log.error("Tried to make a crate without an item", new Object[0]);
            return;
        }
        String crateName;
        if (oreDictName != null) {
            crateName = "crated." + oreDictName;
        }
        else {
            final String stringForItemStack = ItemStackUtil.getStringForItemStack(stack);
            if (stringForItemStack == null) {
                Log.error("Could not get string name for itemStack {}", stack);
                return;
            }
            final String itemName = stringForItemStack.replace(':', '.');
            crateName = "crated." + itemName;
        }
        final ItemCrated crate = new ItemCrated(stack, oreDictName);
        crate.func_77655_b(crateName);
        crate.setRegistryName(crateName);
        MigrationHelper.addItemName(crateName);
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)crate);
        Proxies.common.registerItem(crate);
        ModuleCrates.registerCrate(crate);
    }
    
    @Override
    public void registerCrate(final String oreDictName) {
        if (ModuleCrates.cratesRejectedOreDict.contains(oreDictName)) {
            return;
        }
        if (OreDictionary.doesOreNameExist(oreDictName)) {
            for (final ItemStack stack : OreDictionary.getOres(oreDictName)) {
                if (stack != null) {
                    registerCrate(stack, oreDictName);
                    break;
                }
            }
        }
    }
    
    @Override
    public void registerCrate(final Block block) {
        registerCrate(new ItemStack(block), null);
    }
    
    @Override
    public void registerCrate(final Item item) {
        registerCrate(new ItemStack(item), null);
    }
    
    @Override
    public void registerCrate(final ItemStack stack) {
        final Collection<ItemStack> testStacks = ModuleCrates.cratesRejectedItem.get((Object)stack.func_77973_b());
        for (final ItemStack testStack : testStacks) {
            if (ItemStackUtil.areItemStacksEqualIgnoreCount(stack, testStack)) {
                return;
            }
        }
        registerCrate(stack, null);
    }
    
    @Override
    public void blacklistCrate(final ItemStack stack) {
        ModuleCrates.cratesRejectedItem.put((Object)stack.func_77973_b(), (Object)stack);
    }
}

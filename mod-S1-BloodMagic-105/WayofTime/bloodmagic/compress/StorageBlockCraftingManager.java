// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compress;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import java.util.Iterator;
import net.minecraft.item.Item;
import WayofTime.bloodmagic.util.BMLog;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.world.World;
import java.util.Set;
import net.minecraft.item.crafting.IRecipe;
import java.util.HashSet;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.InventoryCrafting;

public class StorageBlockCraftingManager
{
    private static final StorageBlockCraftingManager instance;
    private static InventoryCrafting[] inventoryCrafting;
    static ItemStack reversibleCheck;
    private HashSet<IRecipe> recipes;
    private Set<ItemStack> blacklist;
    
    public StorageBlockCraftingManager() {
        this.recipes = new HashSet<IRecipe>();
        this.blacklist = new HashSet<ItemStack>();
    }
    
    public static boolean isResultStackReversible(final ItemStack stack, final World world) {
        if (stack.func_190926_b()) {
            return false;
        }
        StorageBlockCraftingManager.inventoryCrafting[2].func_70299_a(0, stack);
        final ItemStack returnStack = getNNRecipeOutput(StorageBlockCraftingManager.inventoryCrafting[2], world);
        return !returnStack.func_190926_b() && CompressionRegistry.areItemStacksEqual(StorageBlockCraftingManager.reversibleCheck, returnStack);
    }
    
    public static ItemStack getRecipe(final ItemStack stack, final World world, final int gridSize) {
        final StorageBlockCraftingManager craftingManagerSB = getInstance();
        if (craftingManagerSB.blacklist.contains(stack)) {
            return ItemStack.field_190927_a;
        }
        final InventoryCrafting inventory = StorageBlockCraftingManager.inventoryCrafting[3 - gridSize];
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            inventory.func_70299_a(i, stack);
        }
        final ItemStack notEmptyRecipe = craftingManagerSB.findMatchingRecipe(inventory, world);
        if (!notEmptyRecipe.func_190926_b()) {
            return notEmptyRecipe;
        }
        final ItemStack result = getNNRecipeOutput(inventory, world);
        if (isResultStackReversible(result, world)) {
            craftingManagerSB.addRecipe(CraftingManager.func_192413_b(inventory, world));
            return result;
        }
        craftingManagerSB.blacklist.add(stack);
        return ItemStack.field_190927_a;
    }
    
    public static ItemStack getNNRecipeOutput(final InventoryCrafting inventory, final World world) {
        final IRecipe checkForNull = CraftingManager.func_192413_b(inventory, world);
        if (checkForNull != null) {
            return checkForNull.func_77571_b();
        }
        return ItemStack.field_190927_a;
    }
    
    public static ItemStack get22Recipe(final ItemStack stack, final World world) {
        return getRecipe(stack, world, 2);
    }
    
    public static ItemStack get33Recipe(final ItemStack stack, final World world) {
        return getRecipe(stack, world, 3);
    }
    
    public void addRecipe(final IRecipe recipe) {
        this.recipes.add(recipe);
    }
    
    public void addStorageBlockRecipes() {
        BMLog.DEBUG.info("Total number of compression recipes: " + this.recipes.size(), new Object[0]);
    }
    
    public ItemStack findMatchingRecipe(final InventoryCrafting craftingInventory, final World world) {
        return this.findMatchingRecipe(craftingInventory, world, this.recipes);
    }
    
    private ItemStack findMatchingRecipe(final InventoryCrafting craftingInventory, final World world, final HashSet<IRecipe> list) {
        int i = 0;
        ItemStack itemstack = ItemStack.field_190927_a;
        ItemStack itemstack2 = ItemStack.field_190927_a;
        for (int j = 0; j < craftingInventory.func_70302_i_(); ++j) {
            final ItemStack itemstack3 = craftingInventory.func_70301_a(j);
            if (!itemstack3.func_190926_b()) {
                if (i == 0) {
                    itemstack = itemstack3;
                }
                if (i == 1) {
                    itemstack2 = itemstack3;
                }
                ++i;
            }
        }
        if (i == 2 && itemstack.func_77973_b() == itemstack2.func_77973_b() && itemstack.func_190916_E() == 1 && itemstack2.func_190916_E() == 1 && itemstack.func_77973_b().isRepairable()) {
            final Item item = itemstack.func_77973_b();
            final int j2 = item.getMaxDamage(itemstack) - itemstack.func_77952_i();
            final int k = item.getMaxDamage(itemstack) - itemstack2.func_77952_i();
            final int l = j2 + k + item.getMaxDamage(itemstack) * 5 / 100;
            int i2 = item.getMaxDamage(itemstack) - l;
            if (i2 < 0) {
                i2 = 0;
            }
            return new ItemStack(itemstack.func_77973_b(), 1, i2);
        }
        for (final IRecipe iRecipe : list) {
            if (iRecipe.func_77569_a(craftingInventory, world)) {
                return iRecipe.func_77572_b(craftingInventory);
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public static StorageBlockCraftingManager getInstance() {
        return StorageBlockCraftingManager.instance;
    }
    
    static {
        instance = new StorageBlockCraftingManager();
        StorageBlockCraftingManager.inventoryCrafting = new InventoryCrafting[] { new InventoryCrafting((Container)new Container() {
                public boolean func_75145_c(final EntityPlayer player) {
                    return false;
                }
            }, 3, 3), new InventoryCrafting((Container)new Container() {
                public boolean func_75145_c(final EntityPlayer player) {
                    return false;
                }
            }, 2, 2), new InventoryCrafting((Container)new Container() {
                public boolean func_75145_c(final EntityPlayer player) {
                    return false;
                }
            }, 1, 1) };
    }
}

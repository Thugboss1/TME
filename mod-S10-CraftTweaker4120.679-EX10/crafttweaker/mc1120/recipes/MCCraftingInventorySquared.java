// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.recipes;

import crafttweaker.api.item.IItemStack;
import java.util.Iterator;
import net.minecraft.inventory.Container;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.inventory.SlotCrafting;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.InventoryCrafting;
import crafttweaker.api.player.IPlayer;
import net.minecraft.inventory.IInventory;
import crafttweaker.api.recipes.ICraftingInventory;

public class MCCraftingInventorySquared implements ICraftingInventory
{
    private final IInventory inventory;
    private final IPlayer player;
    private final int height;
    private final int width;
    
    protected MCCraftingInventorySquared(final IInventory inventory) {
        this(inventory, null);
    }
    
    public MCCraftingInventorySquared(final IInventory inventory, final IPlayer player) {
        this.inventory = inventory;
        final int n = (int)Math.sqrt(inventory.func_70302_i_());
        this.width = n;
        this.height = n;
        this.player = ((player == null) ? getPlayerFromInventory(inventory) : player);
    }
    
    private static IPlayer getPlayerFromInventory(final IInventory inventory) {
        if (inventory instanceof InventoryCrafting) {
            final InventoryCrafting inventoryCrafting = (InventoryCrafting)inventory;
            final Container eventHandler = inventoryCrafting.field_70465_c;
            if (eventHandler != null) {
                for (final Slot slot : eventHandler.field_75151_b) {
                    if (slot instanceof SlotCrafting) {
                        return CraftTweakerMC.getIPlayer(((SlotCrafting)slot).field_75238_b);
                    }
                }
            }
        }
        return null;
    }
    
    public static MCCraftingInventorySquared get(final IInventory inventory) {
        return new MCCraftingInventorySquared(inventory);
    }
    
    @Override
    public IPlayer getPlayer() {
        return this.player;
    }
    
    @Override
    public int getSize() {
        return this.inventory.func_70302_i_();
    }
    
    @Override
    public int getWidth() {
        return this.width;
    }
    
    @Override
    public int getHeight() {
        return this.height;
    }
    
    @Override
    public int getStackCount() {
        int count = 0;
        for (int slot = 0; slot < this.getSize(); ++slot) {
            if (!this.inventory.func_70301_a(slot).func_190926_b()) {
                ++count;
            }
        }
        return count;
    }
    
    @Override
    public IItemStack getStack(final int i) {
        return CraftTweakerMC.getIItemStack(this.inventory.func_70301_a(i));
    }
    
    @Override
    public IItemStack getStack(final int row, final int column) {
        return this.getStack(column + row * this.getWidth());
    }
    
    @Override
    public void setStack(final int row, final int column, final IItemStack stack) {
        this.setStack(column + row * this.getWidth(), stack);
    }
    
    @Override
    public void setStack(final int i, final IItemStack stack) {
        this.inventory.func_70299_a(i, CraftTweakerMC.getItemStack(stack));
    }
    
    @Override
    public IItemStack[][] getItems() {
        final IItemStack[][] output = new IItemStack[this.getHeight()][this.getWidth()];
        final IItemStack[] oneDimensional = this.getItemArray();
        for (int row = 0; row < this.getHeight(); ++row) {
            for (int column = 0; column < this.getWidth(); ++column) {
                output[row][column] = oneDimensional[row * this.getWidth() + column];
            }
        }
        return output;
    }
    
    @Override
    public IItemStack[] getItemArray() {
        final IItemStack[] output = new IItemStack[this.getSize()];
        for (int slot = 0; slot < this.getSize(); ++slot) {
            output[slot] = CraftTweakerMC.getIItemStack(this.inventory.func_70301_a(slot));
        }
        return output;
    }
    
    @Override
    public Object getInternal() {
        return this.inventory;
    }
}

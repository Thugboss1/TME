// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.recipes;

import crafttweaker.mc1120.player.MCPlayer;
import net.minecraft.inventory.Slot;
import java.util.List;
import net.minecraft.inventory.Container;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.inventory.SlotCrafting;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import crafttweaker.api.item.IItemStack;
import net.minecraft.entity.player.EntityPlayer;
import crafttweaker.api.player.IPlayer;
import net.minecraft.inventory.IInventory;
import crafttweaker.api.recipes.ICraftingInventory;

@Deprecated
public class MCCraftingInventory implements ICraftingInventory
{
    private final IInventory inventory;
    private final IPlayer player;
    private final EntityPlayer playerOrig;
    private int width;
    private int height;
    private IItemStack[] stacks;
    private ItemStack[] original;
    private int stackCount;
    
    private MCCraftingInventory(final InventoryCrafting inventory) {
        this.inventory = (IInventory)inventory;
        final int n = (int)Math.sqrt(inventory.func_70302_i_());
        this.height = n;
        this.width = n;
        this.stacks = new IItemStack[this.width * this.height];
        this.original = new ItemStack[this.stacks.length];
        this.stackCount = 0;
        this.update();
        final Container container = inventory.field_70465_c;
        if (container != null) {
            final List<Slot> slots = container.field_75151_b;
            if (!slots.isEmpty() && slots.get(0) instanceof SlotCrafting) {
                final SlotCrafting slotCrafting = (SlotCrafting)slots.get(0);
                this.playerOrig = slotCrafting.field_75238_b;
                this.player = CraftTweakerMC.getIPlayer(this.playerOrig);
            }
            else {
                this.playerOrig = null;
                this.player = null;
            }
        }
        else {
            this.playerOrig = null;
            this.player = null;
        }
    }
    
    public MCCraftingInventory(final IInventory inventory, final EntityPlayer player) {
        this.inventory = inventory;
        final int n = (int)Math.sqrt(inventory.func_70302_i_());
        this.height = n;
        this.width = n;
        this.stacks = new IItemStack[this.width * this.height];
        this.original = new ItemStack[this.stacks.length];
        this.stackCount = 0;
        this.update();
        this.playerOrig = player;
        this.player = ((player == null) ? null : new MCPlayer(player));
    }
    
    public static MCCraftingInventory get(final InventoryCrafting inventory) {
        return new MCCraftingInventory(inventory);
    }
    
    public static MCCraftingInventory get(final IInventory inventory, final EntityPlayer player) {
        return new MCCraftingInventory(inventory, player);
    }
    
    private void update() {
        if (this.inventory.func_70302_i_() != this.original.length) {
            final int n = (int)Math.sqrt(this.inventory.func_70302_i_());
            this.height = n;
            this.width = n;
            this.stacks = new IItemStack[this.inventory.func_70302_i_()];
            this.original = new ItemStack[this.stacks.length];
            this.stackCount = 0;
        }
        for (int i = 0; i < this.inventory.func_70302_i_(); ++i) {
            if (this.changed(i)) {
                this.original[i] = this.inventory.func_70301_a(i);
                if (!this.inventory.func_70301_a(i).func_190926_b()) {
                    if (this.stacks[i] == null) {
                        ++this.stackCount;
                    }
                    this.stacks[i] = CraftTweakerMC.getIItemStack(this.original[i]);
                }
                else {
                    if (this.stacks[i] != null) {
                        --this.stackCount;
                    }
                    this.stacks[i] = null;
                }
            }
        }
    }
    
    @Override
    public IPlayer getPlayer() {
        return this.player;
    }
    
    @Override
    public int getSize() {
        return this.width * this.height;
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
        return this.stackCount;
    }
    
    @Override
    public IItemStack getStack(final int i) {
        return this.stacks[i];
    }
    
    @Override
    public IItemStack getStack(final int row, final int column) {
        return this.stacks[row * this.width + column];
    }
    
    @Override
    public void setStack(final int row, final int column, final IItemStack stack) {
        final int ix = row * this.width + column;
        if (stack != this.stacks[ix]) {
            if (stack == null) {
                --this.stackCount;
                this.inventory.func_70299_a(ix, ItemStack.field_190927_a);
            }
            else {
                this.inventory.func_70299_a(ix, CraftTweakerMC.getItemStack(stack));
                if (this.stacks[ix] == null) {
                    ++this.stackCount;
                }
            }
            this.stacks[ix] = stack;
        }
    }
    
    @Override
    public void setStack(final int i, final IItemStack stack) {
        if (stack != this.stacks[i]) {
            if (stack == null) {
                --this.stackCount;
                this.inventory.func_70299_a(i, ItemStack.field_190927_a);
            }
            else {
                this.inventory.func_70299_a(i, CraftTweakerMC.getItemStack(stack));
                if (this.stacks[i] == null) {
                    ++this.stackCount;
                }
            }
            this.stacks[i] = stack;
        }
    }
    
    @Override
    public IItemStack[][] getItems() {
        return new IItemStack[0][];
    }
    
    @Override
    public IItemStack[] getItemArray() {
        return new IItemStack[0];
    }
    
    @Override
    public Object getInternal() {
        return this.inventory;
    }
    
    private boolean changed(final int i) {
        return this.original[i] != this.inventory.func_70301_a(i) || (!this.original[i].func_190926_b() && this.stacks[i].getAmount() != this.original[i].func_190916_E());
    }
}

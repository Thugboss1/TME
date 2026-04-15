// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.magic;

import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.init.Items;
import com.buuz135.industrial.utils.WorkUtils;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import com.buuz135.industrial.tile.CustomColoredItemHandler;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.items.ItemStackHandler;
import com.buuz135.industrial.tile.CustomElectricMachine;

public class EnchantmentRefinerTile extends CustomElectricMachine
{
    private ItemStackHandler input;
    private ItemStackHandler outputNoEnch;
    private ItemStackHandler outputEnch;
    
    public EnchantmentRefinerTile() {
        super(EnchantmentRefinerTile.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.initInputInv();
        this.initOutputInv();
    }
    
    private void initInputInv() {
        this.input = new ItemStackHandler(3) {
            protected void onContentsChanged(final int slot) {
                EnchantmentRefinerTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.input, EnumDyeColor.GREEN, "Input items", 54, 25, 1, 3) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return true;
            }
            
            public boolean canExtractItem(final int slot) {
                return false;
            }
        });
        this.addInventoryToStorage(this.input, "ench_ref_in");
    }
    
    private void initOutputInv() {
        this.outputEnch = new ItemStackHandler(4) {
            protected void onContentsChanged(final int slot) {
                EnchantmentRefinerTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.outputEnch, EnumDyeColor.PURPLE, "Enchanted Items", 86, 25, 4, 1) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return false;
            }
            
            public boolean canExtractItem(final int slot) {
                return true;
            }
        });
        this.addInventoryToStorage(this.outputEnch, "ench_ref_out_yes");
        this.outputNoEnch = new ItemStackHandler(4) {
            protected void onContentsChanged(final int slot) {
                EnchantmentRefinerTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.outputNoEnch, EnumDyeColor.YELLOW, "No enchanted Items", 86, 61, 4, 1) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return false;
            }
            
            public boolean canExtractItem(final int slot) {
                return true;
            }
        });
        this.addInventoryToStorage(this.outputNoEnch, "ench_ref_out_no");
    }
    
    public ItemStack getFirstItem() {
        for (int i = 0; i < this.input.getSlots(); ++i) {
            if (!this.input.getStackInSlot(i).func_190926_b()) {
                return this.input.getStackInSlot(i);
            }
        }
        return ItemStack.field_190927_a;
    }
    
    protected float performWork() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return 0.0f;
        }
        final ItemStack stack = this.getFirstItem();
        if (stack.func_190926_b()) {
            return 0.0f;
        }
        final ItemStack out = stack.func_77946_l();
        final IItemHandler handler = (IItemHandler)((stack.func_77948_v() || stack.func_77973_b().equals(Items.field_151134_bR)) ? this.outputEnch : this.outputNoEnch);
        if (ItemHandlerHelper.insertItem(handler, out, true).func_190926_b()) {
            ItemHandlerHelper.insertItem(handler, out, false);
            stack.func_190920_e(0);
            return 1.0f;
        }
        return 0.0f;
    }
}

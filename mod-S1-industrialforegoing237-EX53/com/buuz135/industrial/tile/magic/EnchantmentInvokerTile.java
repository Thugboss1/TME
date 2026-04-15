// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.magic;

import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraftforge.items.ItemHandlerHelper;
import com.buuz135.industrial.utils.WorkUtils;
import net.minecraftforge.fluids.Fluid;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import com.buuz135.industrial.proxy.FluidsRegistry;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import com.buuz135.industrial.tile.CustomColoredItemHandler;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.fluids.IFluidTank;
import com.buuz135.industrial.tile.CustomElectricMachine;

public class EnchantmentInvokerTile extends CustomElectricMachine
{
    private IFluidTank essenceTank;
    private ItemStackHandler input;
    private ItemStackHandler output;
    
    public EnchantmentInvokerTile() {
        super(EnchantmentInvokerTile.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.input = new ItemStackHandler(3) {
            protected void onContentsChanged(final int slot) {
                EnchantmentInvokerTile.this.func_70296_d();
            }
            
            public int getSlotLimit(final int slot) {
                return 1;
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.input, EnumDyeColor.BLUE, "Input items", 49, 25, 1, 3) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return stack.func_77973_b().getItemEnchantability(stack) > 0 && (stack.func_77973_b().equals(Items.field_151122_aG) || stack.func_77956_u());
            }
            
            public boolean canExtractItem(final int slot) {
                return super.canExtractItem(slot);
            }
        });
        this.addInventoryToStorage(this.input, "input");
        this.essenceTank = this.addFluidTank((Fluid)FluidsRegistry.ESSENCE, 32000, EnumDyeColor.LIME, "Experience tank", new BoundingRectangle(72, 25, 18, 54));
        this.output = new ItemStackHandler(9) {
            protected void onContentsChanged(final int slot) {
                EnchantmentInvokerTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.output, EnumDyeColor.ORANGE, "Output items", 113, 25, 3, 3) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return false;
            }
            
            public boolean canExtractItem(final int slot) {
                return true;
            }
        });
        this.addInventoryToStorage(this.output, "output");
    }
    
    protected float performWork() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return 0.0f;
        }
        final ItemStack stack = this.getFirstItem();
        if (this.essenceTank.getFluidAmount() >= 3000 && !stack.func_190926_b() && ItemHandlerHelper.insertItem((IItemHandler)this.output, stack, true).func_190926_b()) {
            this.essenceTank.drain(3000, true);
            ItemHandlerHelper.insertItem((IItemHandler)this.output, EnchantmentHelper.func_77504_a(this.field_145850_b.field_73012_v, stack.func_77946_l(), 30, true), false);
            stack.func_190920_e(0);
            return 1.0f;
        }
        return 0.0f;
    }
    
    private ItemStack getFirstItem() {
        for (int i = 0; i < this.input.getSlots(); ++i) {
            if (!this.input.getStackInSlot(i).func_190926_b()) {
                return this.input.getStackInSlot(i);
            }
        }
        return ItemStack.field_190927_a;
    }
}

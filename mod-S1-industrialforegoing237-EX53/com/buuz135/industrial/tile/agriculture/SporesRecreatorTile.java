// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.agriculture;

import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import com.buuz135.industrial.tile.CustomColoredItemHandler;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.fluids.IFluidTank;
import com.buuz135.industrial.tile.CustomElectricMachine;

public class SporesRecreatorTile extends CustomElectricMachine
{
    private IFluidTank waterTank;
    private ItemStackHandler input;
    private ItemStackHandler output;
    
    public SporesRecreatorTile() {
        super(SporesRecreatorTile.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.waterTank = this.addFluidTank(FluidRegistry.WATER, 8000, EnumDyeColor.BLUE, "Water tank", new BoundingRectangle(49, 25, 18, 54));
        this.input = new ItemStackHandler(3) {
            protected void onContentsChanged(final int slot) {
                SporesRecreatorTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.input, EnumDyeColor.RED, "Input items", 90, 25, 1, 3) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                final Block block = Block.func_149634_a(stack.func_77973_b());
                return block.equals(Blocks.field_150338_P) || block.equals(Blocks.field_150337_Q);
            }
            
            public boolean canExtractItem(final int slot) {
                return false;
            }
        });
        this.addInventoryToStorage(this.input, "input");
        this.output = new ItemStackHandler(9) {
            protected void onContentsChanged(final int slot) {
                SporesRecreatorTile.this.func_70296_d();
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
        final ItemStack stack = this.getFirstItem();
        if (!stack.func_190926_b() && this.waterTank.getFluidAmount() >= 500 && ItemHandlerHelper.insertItem((IItemHandler)this.output, stack.func_77946_l(), true).func_190926_b()) {
            final ItemStack out = stack.func_77946_l();
            out.func_190920_e(2);
            ItemHandlerHelper.insertItem((IItemHandler)this.output, out, false);
            this.waterTank.drain(500, true);
            stack.func_190920_e(stack.func_190916_E() - 1);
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

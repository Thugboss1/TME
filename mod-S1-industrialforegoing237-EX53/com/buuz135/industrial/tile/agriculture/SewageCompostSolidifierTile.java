// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.agriculture;

import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.Item;
import com.buuz135.industrial.proxy.ItemRegistry;
import com.buuz135.industrial.utils.WorkUtils;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import com.buuz135.industrial.tile.CustomColoredItemHandler;
import net.minecraftforge.fluids.Fluid;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.minecraft.item.EnumDyeColor;
import com.buuz135.industrial.proxy.FluidsRegistry;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.fluids.IFluidTank;
import com.buuz135.industrial.tile.CustomElectricMachine;

public class SewageCompostSolidifierTile extends CustomElectricMachine
{
    private IFluidTank sewage;
    private ItemStackHandler outFertilizer;
    
    public SewageCompostSolidifierTile() {
        super(SewageCompostSolidifierTile.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.sewage = this.addFluidTank((Fluid)FluidsRegistry.SEWAGE, 8000, EnumDyeColor.BROWN, "Sewage tank", new BoundingRectangle(50, 25, 18, 54));
        this.outFertilizer = new ItemStackHandler(12) {
            protected void onContentsChanged(final int slot) {
                SewageCompostSolidifierTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.outFertilizer, EnumDyeColor.ORANGE, "Output Items", 93, 25, 4, 3) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return false;
            }
            
            public boolean canExtractItem(final int slot) {
                return true;
            }
        });
        this.addInventoryToStorage(this.outFertilizer, "outFertilizer");
    }
    
    protected float performWork() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return 0.0f;
        }
        final ItemStack stack = new ItemStack((Item)ItemRegistry.fertilizer, 1);
        if (this.sewage.getFluid() != null && this.sewage.drain(2000, false).amount == 2000 && ItemHandlerHelper.insertItem((IItemHandler)this.outFertilizer, stack, true).func_190926_b()) {
            this.sewage.drain(2000, true);
            ItemHandlerHelper.insertItem((IItemHandler)this.outFertilizer, stack, false);
            return 1.0f;
        }
        return 0.0f;
    }
}

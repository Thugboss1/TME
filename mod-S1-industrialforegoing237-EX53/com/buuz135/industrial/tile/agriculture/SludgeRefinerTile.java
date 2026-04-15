// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.agriculture;

import java.util.List;
import net.minecraft.util.WeightedRandom;
import com.buuz135.industrial.proxy.BlockRegistry;
import com.buuz135.industrial.utils.ItemStackWeightedItem;
import net.minecraftforge.items.ItemHandlerHelper;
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

public class SludgeRefinerTile extends CustomElectricMachine
{
    private IFluidTank tank;
    private ItemStackHandler outItems;
    
    public SludgeRefinerTile() {
        super(SludgeRefinerTile.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.tank = this.addFluidTank((Fluid)FluidsRegistry.SLUDGE, 8000, EnumDyeColor.BLACK, "Sludge tank", new BoundingRectangle(50, 25, 18, 54));
        this.outItems = new ItemStackHandler(12) {
            protected void onContentsChanged(final int slot) {
                SludgeRefinerTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.outItems, EnumDyeColor.BROWN, "Output items", 93, 25, 4, 3) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return false;
            }
            
            public boolean canExtractItem(final int slot) {
                return true;
            }
        });
        this.addInventoryToStorage(this.outItems, "outItems");
    }
    
    protected float performWork() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return 0.0f;
        }
        if (this.tank.getFluid() != null && this.tank.getFluidAmount() >= 1000) {
            final ItemStackWeightedItem itemStack = this.getRandomItem();
            if (ItemHandlerHelper.insertItem((IItemHandler)this.outItems, itemStack.getStack(), true).func_190926_b()) {
                this.tank.drain(1000, true);
                ItemHandlerHelper.insertItem((IItemHandler)this.outItems, itemStack.getStack().func_77946_l(), false);
                return 1.0f;
            }
        }
        return 0.0f;
    }
    
    public ItemStackWeightedItem getRandomItem() {
        return (ItemStackWeightedItem)WeightedRandom.func_76271_a(this.field_145850_b.field_73012_v, (List)BlockRegistry.sludgeRefinerBlock.getItems());
    }
}

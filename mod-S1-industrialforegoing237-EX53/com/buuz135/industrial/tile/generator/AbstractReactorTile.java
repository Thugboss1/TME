// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.generator;

import net.minecraftforge.fluids.Fluid;
import com.buuz135.industrial.api.recipe.IReactorEntry;
import com.buuz135.industrial.utils.ItemStackUtils;
import java.util.Iterator;
import java.util.ArrayList;
import net.minecraftforge.fluids.FluidStack;
import com.buuz135.industrial.utils.WorkUtils;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;
import net.ndrei.teslacorelib.gui.LockedInventoryTogglePiece;
import com.buuz135.industrial.proxy.client.infopiece.BioreactorEfficiencyInfoPiece;
import net.ndrei.teslacorelib.gui.IGuiContainerPiece;
import java.util.List;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.ndrei.teslacorelib.inventory.ColoredItemHandler;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.fluids.IFluidTank;
import net.ndrei.teslacorelib.inventory.LockableItemHandler;
import com.buuz135.industrial.tile.CustomElectricMachine;

public abstract class AbstractReactorTile extends CustomElectricMachine
{
    private LockableItemHandler input;
    private IFluidTank tank;
    
    public AbstractReactorTile(final int i) {
        super(i);
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.tank = this.addFluidTank(this.getProducedFluid(), 8000, EnumDyeColor.PURPLE, "output tank", new BoundingRectangle(48, 25, 18, 54));
        this.input = new LockableItemHandler(9) {
            protected void onContentsChanged(final int slot) {
                AbstractReactorTile.this.func_70296_d();
            }
            
            public int getSlotLimit(final int slot) {
                return 16;
            }
        };
        this.addInventory((IItemHandler)new ColoredItemHandler(this.input, EnumDyeColor.BLUE, "Input items", new BoundingRectangle(90, 25, 54, 54)) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return super.canInsertItem(slot, stack) && AbstractReactorTile.this.canInsert(slot, (ItemStackHandler)AbstractReactorTile.this.input, stack);
            }
            
            public boolean canExtractItem(final int slot) {
                return false;
            }
        });
        this.addInventoryToStorage((ItemStackHandler)this.input, "input");
    }
    
    @Override
    public List<IGuiContainerPiece> getGuiContainerPieces(final BasicTeslaGuiContainer container) {
        final List<IGuiContainerPiece> pieces = super.getGuiContainerPieces((BasicTeslaGuiContainer<?>)container);
        pieces.add((IGuiContainerPiece)new BioreactorEfficiencyInfoPiece(this, 149, 25));
        pieces.add(1, (IGuiContainerPiece)new LockedInventoryTogglePiece(135, 83, (SidedTileEntity)this, EnumDyeColor.BLUE));
        return pieces;
    }
    
    protected float performWork() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return 0.0f;
        }
        if (this.getEfficiency() < 0.0f) {
            return 0.0f;
        }
        final FluidStack stack = new FluidStack(this.getProducedFluid(), this.getProducedAmountItem() * this.getItemAmount());
        if (this.tank.getFluid() == null || stack.amount + this.tank.getFluidAmount() <= this.tank.getCapacity()) {
            this.tank.fill(stack, true);
            final List<ItemStack> used = new ArrayList<ItemStack>();
            for (int i = 0; i < this.input.getSlots(); ++i) {
                final int finalI = i;
                if (!this.input.getStackInSlot(i).func_190926_b() && used.stream().noneMatch(stack1 -> stack1.func_77969_a(this.input.getStackInSlot(finalI)))) {
                    used.add(this.input.getStackInSlot(i).func_77946_l());
                    this.input.getStackInSlot(i).func_190920_e(this.input.getStackInSlot(i).func_190916_E() - 1);
                }
            }
            return 1.0f;
        }
        return 0.0f;
    }
    
    private boolean canInsert(final int slot, final ItemStackHandler handler, final ItemStack stack) {
        if (this.getReactorsEntries().stream().noneMatch(entry -> entry.doesStackMatch(stack))) {
            return false;
        }
        if (handler.getStackInSlot(slot).func_77969_a(stack)) {
            return true;
        }
        for (int i = 0; i < handler.getSlots(); ++i) {
            if (stack.func_77969_a(handler.getStackInSlot(i))) {
                return false;
            }
        }
        return true;
    }
    
    public int getItemAmount() {
        final List<ItemStack> stacks = new ArrayList<ItemStack>();
        for (int i = 0; i < this.input.getSlots(); ++i) {
            if (!this.input.getStackInSlot(i).func_190926_b()) {
                boolean isItNew = true;
                for (final ItemStack stack : stacks) {
                    if (stack.func_77969_a(this.input.getStackInSlot(i))) {
                        isItNew = false;
                        break;
                    }
                }
                if (isItNew) {
                    stacks.add(this.input.getStackInSlot(i));
                }
            }
        }
        return stacks.size();
    }
    
    public float getEfficiency() {
        return (this.getItemAmount() - 1) / 8.0f;
    }
    
    public int getProducedAmountItem() {
        final float eff = this.getEfficiency();
        if (eff < 0.0f) {
            return 0;
        }
        final int base = this.amountProduced();
        return (int)(this.getEfficiency() * base + base);
    }
    
    protected boolean acceptsFluidItem(final ItemStack stack) {
        return ItemStackUtils.acceptsFluidItem(stack);
    }
    
    protected void processFluidItems(final ItemStackHandler fluidItems) {
        ItemStackUtils.fillItemFromTank(fluidItems, this.tank);
    }
    
    public abstract List<IReactorEntry> getReactorsEntries();
    
    public abstract Fluid getProducedFluid();
    
    public abstract int amountProduced();
}

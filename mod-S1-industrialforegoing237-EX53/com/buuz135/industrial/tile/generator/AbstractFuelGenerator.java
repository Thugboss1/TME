// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.generator;

import com.buuz135.industrial.proxy.client.infopiece.PetrifiedFuelInfoPiece;
import net.minecraft.tileentity.TileEntityFurnace;
import com.buuz135.industrial.utils.WorkUtils;
import net.ndrei.teslacorelib.containers.FilteredSlot;
import net.minecraft.inventory.Slot;
import net.ndrei.teslacorelib.containers.BasicTeslaContainer;
import net.ndrei.teslacorelib.gui.TiledRenderedGuiPiece;
import net.ndrei.teslacorelib.gui.IGuiContainerPiece;
import java.util.List;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import net.minecraftforge.items.IItemHandler;
import net.ndrei.teslacorelib.inventory.ColoredItemHandler;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.ItemStackHandler;
import com.buuz135.industrial.tile.CustomGeneratorMachine;

public abstract class AbstractFuelGenerator extends CustomGeneratorMachine
{
    private ItemStackHandler inStackHandler;
    private ItemStack current;
    private int burnTime;
    
    public AbstractFuelGenerator(final int hash) {
        super(hash);
        this.current = ItemStack.field_190927_a;
        this.burnTime = 0;
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.inStackHandler = new ItemStackHandler(3) {
            protected void onContentsChanged(final int slot) {
                AbstractFuelGenerator.this.func_70296_d();
            }
        };
        super.addInventory((IItemHandler)new ColoredItemHandler(this.inStackHandler, EnumDyeColor.GREEN, "Fuel input", new BoundingRectangle(61, 25, 18, 54)) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return AbstractFuelGenerator.this.acceptsItemStack(stack);
            }
            
            public boolean canExtractItem(final int slot) {
                return false;
            }
            
            public List<IGuiContainerPiece> getGuiContainerPieces(final BasicTeslaGuiContainer container) {
                final List<IGuiContainerPiece> pieces = super.getGuiContainerPieces(container);
                final BoundingRectangle box = this.getBoundingBox();
                pieces.add((IGuiContainerPiece)new TiledRenderedGuiPiece(box.getLeft(), box.getTop(), 18, 18, 1, 3, BasicTeslaGuiContainer.Companion.getMACHINE_BACKGROUND(), 108, 225, EnumDyeColor.GREEN));
                return pieces;
            }
            
            public List<Slot> getSlots(final BasicTeslaContainer container) {
                final List<Slot> slots = super.getSlots(container);
                final BoundingRectangle boundingRectangle = this.getBoundingBox();
                for (int y = 0; y < this.getInnerHandler().getSlots(); ++y) {
                    slots.add((Slot)new FilteredSlot(this.getItemHandlerForContainer(), y, boundingRectangle.getLeft() + 1, boundingRectangle.getTop() + 1 + y * 18));
                }
                return slots;
            }
        });
        super.addInventoryToStorage(this.inStackHandler, "pet_gen_input");
    }
    
    public ItemStack getFirstFuel(final boolean replace) {
        if (!replace) {
            return this.current;
        }
        for (int i = 0; i < this.inStackHandler.getSlots(); ++i) {
            if (!this.inStackHandler.getStackInSlot(i).func_190926_b()) {
                this.current = new ItemStack(this.inStackHandler.getStackInSlot(i).func_77973_b(), 1);
                this.forceSync();
                return this.inStackHandler.getStackInSlot(i);
            }
        }
        return this.current = ItemStack.field_190927_a;
    }
    
    public long consumeFuel() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return 0L;
        }
        final ItemStack temp = this.getFirstFuel(true);
        if (temp.func_190926_b()) {
            return 0L;
        }
        this.burnTime = TileEntityFurnace.func_145952_a(temp);
        temp.func_190920_e(temp.func_190916_E() - 1);
        return (long)(this.burnTime * 100 * this.getMultiplier());
    }
    
    @Override
    public List<IGuiContainerPiece> getGuiContainerPieces(final BasicTeslaGuiContainer container) {
        final List<IGuiContainerPiece> list = super.getGuiContainerPieces((BasicTeslaGuiContainer<?>)container);
        list.add((IGuiContainerPiece)new PetrifiedFuelInfoPiece(this, 88, 25));
        return list;
    }
    
    public abstract boolean acceptsItemStack(final ItemStack p0);
    
    public abstract long getEnergyProduced(final int p0);
    
    public abstract float getMultiplier();
    
    protected long getEnergyFillRate() {
        return this.getEnergyProduced(this.burnTime);
    }
    
    public ItemStack getCurrent() {
        return this.current;
    }
}

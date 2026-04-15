// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.misc;

import net.minecraftforge.items.ItemHandlerHelper;
import javax.annotation.Nonnull;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;
import net.ndrei.teslacorelib.gui.LockedInventoryTogglePiece;
import net.ndrei.teslacorelib.gui.IGuiContainerPiece;
import java.util.List;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import net.minecraft.inventory.InventoryHelper;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import com.buuz135.industrial.utils.WorkUtils;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraftforge.items.IItemHandler;
import net.ndrei.teslacorelib.inventory.ColoredItemHandler;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import com.buuz135.industrial.proxy.BlockRegistry;
import net.minecraftforge.items.ItemStackHandler;
import net.ndrei.teslacorelib.inventory.LockableItemHandler;
import com.buuz135.industrial.tile.CustomSidedTileEntity;

public class BlackHoleControllerTile extends CustomSidedTileEntity
{
    private LockableItemHandler input;
    private ItemStackHandler storage;
    private LockableItemHandler output;
    private BlackHoleControllerHandler itemHandler;
    
    public BlackHoleControllerTile() {
        super(BlackHoleControllerTile.class.getName().hashCode());
        this.itemHandler = new BlackHoleControllerHandler(this);
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.input = new LockableItemHandler(9) {
            protected void onContentsChanged(final int slot) {
                if (slot < 0) {
                    return;
                }
                final ItemStack in = BlackHoleControllerTile.this.input.getStackInSlot(slot);
                final int amount = BlockRegistry.blackHoleUnitBlock.getAmount(BlackHoleControllerTile.this.storage.getStackInSlot(slot));
                if (!in.func_190926_b() && in.func_190916_E() + amount < Integer.MAX_VALUE) {
                    BlockRegistry.blackHoleUnitBlock.setItemStack(BlackHoleControllerTile.this.storage.getStackInSlot(slot), in);
                    BlockRegistry.blackHoleUnitBlock.setAmount(BlackHoleControllerTile.this.storage.getStackInSlot(slot), amount + in.func_190916_E());
                    BlackHoleControllerTile.this.input.setStackInSlot(0, ItemStack.field_190927_a);
                }
                BlackHoleControllerTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new ColoredItemHandler(this.input, EnumDyeColor.BLUE, "Input items", new BoundingRectangle(15, 18, 162, 18)) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                if (BlackHoleControllerTile.this.storage.getStackInSlot(slot).func_190926_b() || stack.func_77973_b().equals(Item.func_150898_a((Block)BlockRegistry.blackHoleUnitBlock))) {
                    return false;
                }
                if (BlackHoleControllerTile.this.input.getLocked()) {
                    return BlackHoleControllerTile.this.input.getFilterStack(slot).func_77969_a(stack) && ItemStack.func_77970_a(stack, BlackHoleControllerTile.this.input.getFilterStack(slot));
                }
                if (!BlackHoleControllerTile.this.output.getStackInSlot(slot).func_190926_b() && (!BlackHoleControllerTile.this.output.getStackInSlot(slot).func_77969_a(stack) || !ItemStack.func_77970_a(stack, BlackHoleControllerTile.this.output.getStackInSlot(slot)))) {
                    return false;
                }
                final ItemStack contained = BlockRegistry.blackHoleUnitBlock.getItemStack(BlackHoleControllerTile.this.storage.getStackInSlot(slot));
                return (stack.func_77969_a(contained) && ItemStack.func_77970_a(stack, contained)) || (!BlackHoleControllerTile.this.input.getLocked() && contained.func_190926_b());
            }
            
            public boolean canExtractItem(final int slot) {
                return false;
            }
        });
        this.addInventoryToStorage((ItemStackHandler)this.input, "input");
        this.storage = new ItemStackHandler(9) {
            protected void onContentsChanged(final int slot) {
                BlackHoleControllerTile.this.func_70296_d();
            }
            
            public int getSlotLimit(final int slot) {
                return 1;
            }
        };
        this.addInventory((IItemHandler)new ColoredItemHandler(this.storage, EnumDyeColor.YELLOW, "Black hole units", new BoundingRectangle(15, 40, 162, 18)) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return stack.func_77973_b().equals(Item.func_150898_a((Block)BlockRegistry.blackHoleUnitBlock));
            }
            
            public boolean canExtractItem(final int slot) {
                return super.canExtractItem(slot);
            }
        });
        this.addInventoryToStorage(this.storage, "storage");
        this.output = new LockableItemHandler(9) {
            protected void onContentsChanged(final int slot) {
                BlackHoleControllerTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new ColoredItemHandler(this.output, EnumDyeColor.ORANGE, "Output items", new BoundingRectangle(15, 63, 162, 18)) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return false;
            }
            
            public boolean canExtractItem(final int slot) {
                return true;
            }
        });
        this.addInventoryToStorage((ItemStackHandler)this.output, "output");
    }
    
    protected boolean supportsAddons() {
        return false;
    }
    
    protected void innerUpdate() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return;
        }
    }
    
    public ItemStackHandler getInput() {
        return (ItemStackHandler)this.input;
    }
    
    public ItemStackHandler getStorage() {
        return this.storage;
    }
    
    public ItemStackHandler getOutput() {
        return (ItemStackHandler)this.output;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability != null && (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability((Capability)capability, facing));
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)this.itemHandler;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public void dropItems() {
        for (final ItemStackHandler items : new ItemStackHandler[] { (ItemStackHandler)this.input, this.storage, (ItemStackHandler)this.output }) {
            for (int i = 0; i < items.getSlots(); ++i) {
                final ItemStack stack = items.getStackInSlot(i);
                if (!stack.func_190926_b()) {
                    InventoryHelper.func_180173_a(this.func_145831_w(), (double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), stack);
                }
            }
        }
    }
    
    public List<IGuiContainerPiece> getGuiContainerPieces(final BasicTeslaGuiContainer<?> container) {
        final List<IGuiContainerPiece> pieces = super.getGuiContainerPieces((BasicTeslaGuiContainer)container);
        pieces.add((IGuiContainerPiece)new LockedInventoryTogglePiece(153, 83, (SidedTileEntity)this, EnumDyeColor.ORANGE));
        return pieces;
    }
    
    public boolean getAllowRedstoneControl() {
        return false;
    }
    
    protected boolean getShowPauseDrawerPiece() {
        return false;
    }
    
    private class BlackHoleControllerHandler implements IItemHandler
    {
        private BlackHoleControllerTile tile;
        
        public BlackHoleControllerHandler(final BlackHoleControllerTile tile) {
            this.tile = tile;
        }
        
        public int getSlots() {
            return 9;
        }
        
        @Nonnull
        public ItemStack getStackInSlot(final int slot) {
            if (!BlackHoleControllerTile.this.storage.getStackInSlot(slot).func_190926_b()) {
                final ItemStack stack = BlockRegistry.blackHoleUnitBlock.getItemStack(BlackHoleControllerTile.this.storage.getStackInSlot(slot)).func_77946_l();
                stack.func_190920_e(BlockRegistry.blackHoleUnitBlock.getAmount(BlackHoleControllerTile.this.storage.getStackInSlot(slot)) + BlackHoleControllerTile.this.output.getStackInSlot(slot).func_190916_E());
                return stack;
            }
            return ItemStack.field_190927_a;
        }
        
        @Nonnull
        public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
            for (int i = 0; i < 9; ++i) {
                if (!BlackHoleControllerTile.this.storage.getStackInSlot(i).func_190926_b()) {
                    if (BlackHoleControllerTile.this.input.canInsertItem(i, stack)) {
                        return this.tile.getInput().insertItem(i, stack, simulate);
                    }
                }
            }
            return stack;
        }
        
        @Nonnull
        public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
            if (BlackHoleControllerTile.this.storage.getStackInSlot(slot).func_190926_b() || amount == 0) {
                return ItemStack.field_190927_a;
            }
            ItemStack existing = BlockRegistry.blackHoleUnitBlock.getItemStack(BlackHoleControllerTile.this.storage.getStackInSlot(slot)).func_77946_l();
            if (existing.func_190926_b() && BlackHoleControllerTile.this.output.getStackInSlot(slot).func_190926_b()) {
                return ItemStack.field_190927_a;
            }
            if (existing.func_190926_b()) {
                existing = BlackHoleControllerTile.this.output.getStackInSlot(slot);
            }
            final int visualAmount = BlockRegistry.blackHoleUnitBlock.getAmount(BlackHoleControllerTile.this.storage.getStackInSlot(slot)) + BlackHoleControllerTile.this.output.getStackInSlot(slot).func_190916_E();
            if (visualAmount <= amount) {
                if (!simulate) {
                    BlockRegistry.blackHoleUnitBlock.setAmount(BlackHoleControllerTile.this.storage.getStackInSlot(slot), 0);
                    BlackHoleControllerTile.this.output.setStackInSlot(slot, ItemStack.field_190927_a);
                }
                return ItemHandlerHelper.copyStackWithSize(existing, visualAmount);
            }
            if (!simulate) {
                BlockRegistry.blackHoleUnitBlock.setAmount(BlackHoleControllerTile.this.storage.getStackInSlot(slot), Math.max(0, BlockRegistry.blackHoleUnitBlock.getAmount(BlackHoleControllerTile.this.storage.getStackInSlot(slot)) - amount));
                BlackHoleControllerTile.this.output.setStackInSlot(slot, ItemHandlerHelper.copyStackWithSize(existing, Math.min(existing.func_77976_d(), visualAmount - amount)));
            }
            return ItemHandlerHelper.copyStackWithSize(existing, amount);
        }
        
        public int getSlotLimit(final int slot) {
            return Integer.MAX_VALUE;
        }
    }
}

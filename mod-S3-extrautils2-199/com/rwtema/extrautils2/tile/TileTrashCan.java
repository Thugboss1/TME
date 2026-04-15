// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import com.rwtema.extrautils2.gui.backend.WidgetSlotItemHandler;
import com.rwtema.extrautils2.gui.backend.IWidget;
import net.minecraft.block.Block;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.itemhandler.InventoryHelper;
import com.rwtema.extrautils2.compatibility.StackHelper;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.itemhandler.IItemHandlerModifiableCompat;
import net.minecraftforge.items.IItemHandler;
import com.rwtema.extrautils2.itemhandler.SingleStackHandlerFilter;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;

public class TileTrashCan extends XUTile implements IDynamicHandler
{
    SingleStackHandlerFilter.ItemFilter FILTER;
    IItemHandler ABSORB_HANDLER;
    
    public TileTrashCan() {
        this.FILTER = this.registerNBT("filter", new SingleStackHandlerFilter.ItemFilter());
        this.ABSORB_HANDLER = (IItemHandler)new IItemHandlerModifiableCompat() {
            @Override
            public void setStackInSlot(final int slot, @ItemStackNonNull final ItemStack stack) {
            }
            
            public int getSlots() {
                return 32;
            }
            
            @ItemStackNonNull
            public ItemStack getStackInSlot(final int slot) {
                return StackHelper.empty();
            }
            
            @ItemStackNonNull
            public ItemStack insertItem(final int slot, @ItemStackNonNull final ItemStack stack, final boolean simulate) {
                return (StackHelper.isNull(stack) || TileTrashCan.this.FILTER.isEmpty() || TileTrashCan.this.FILTER.matches(stack)) ? StackHelper.empty() : stack;
            }
            
            @ItemStackNonNull
            public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
                return StackHelper.empty();
            }
        };
    }
    
    @Override
    protected Iterable<ItemStack> getDropHandler() {
        return InventoryHelper.getItemHandlerIterator((IItemHandler)this.FILTER);
    }
    
    @Override
    public IItemHandler getItemHandler(final EnumFacing facing) {
        return this.ABSORB_HANDLER;
    }
    
    @Override
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return new ContainerTrashCan(player);
    }
    
    public class ContainerTrashCan extends DynamicContainerTile
    {
        public ContainerTrashCan(final EntityPlayer player) {
            super(TileTrashCan.this, 16, 64);
            this.addTitle(Lang.getItemName(TileTrashCan.this.getXUBlock()), false);
            this.addWidget(TileTrashCan.this.FILTER.newSlot(144, 40));
            this.addWidget(new WidgetSlotItemHandler(TileTrashCan.this.ABSORB_HANDLER, 0, 76, 40));
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
        }
    }
}

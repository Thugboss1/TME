// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import net.minecraft.inventory.Slot;
import com.rwtema.extrautils2.gui.backend.IWidget;
import com.rwtema.extrautils2.gui.backend.WidgetSlotItemHandler;
import net.minecraft.block.Block;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.utils.XURandom;
import com.rwtema.extrautils2.utils.datastructures.ItemRef;
import gnu.trove.map.hash.TObjectIntHashMap;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.itemhandler.IItemHandlerCompat;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import com.rwtema.extrautils2.itemhandler.XUTileItemStackHandler;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;

public class TileTrashChest extends XUTile implements IDynamicHandler
{
    static final int BUFFER_SIZE = 27;
    private final XUTileItemStackHandler contents;
    private final NBTSerializable.NBTIntArray priorities;
    int[] ordering;
    private final IItemHandlerCompat insertion_handler;
    
    public TileTrashChest() {
        this.contents = this.registerNBT("contents", new XUTileItemStackHandler(27, this));
        this.priorities = this.registerNBT("priority", new NBTSerializable.NBTIntArray(new int[27]));
        this.insertion_handler = new IItemHandlerCompat() {
            @Override
            public int getSlots() {
                return 47;
            }
            
            @ItemStackNonNull
            @Override
            public ItemStack getStackInSlot(final int slot) {
                if (slot < 27) {
                    return TileTrashChest.this.contents.getStackInSlot(slot);
                }
                return StackHelper.empty();
            }
            
            @ItemStackNonNull
            @Override
            public ItemStack insertItem(final int slot, @ItemStackNonNull ItemStack stack, final boolean simulate) {
                if (!simulate) {
                    if (slot < 27) {
                        stack = TileTrashChest.this.contents.insertItem(slot, stack, false);
                    }
                    TileTrashChest.this.insertStack(stack);
                }
                return StackHelper.empty();
            }
            
            @ItemStackNonNull
            @Override
            public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
                if (slot < 27) {
                    return TileTrashChest.this.contents.extractItem(slot, amount, false);
                }
                return StackHelper.empty();
            }
        };
    }
    
    @Override
    public IItemHandler getItemHandler(final EnumFacing facing) {
        return (IItemHandler)this.insertion_handler;
    }
    
    public void insertStack(ItemStack stack) {
        if (StackHelper.isEmpty(stack)) {
            return;
        }
        int fallback = -1;
        boolean hasDuplicates = false;
        for (int i = 0; i < this.contents.getSlots(); ++i) {
            final ItemStack stackInSlot = this.contents.getStackInSlot(i);
            if (StackHelper.isEmpty(stackInSlot)) {
                if (fallback == -1) {
                    fallback = i;
                }
            }
            else if (ItemHandlerHelper.canItemStacksStack(stack, stackInSlot)) {
                hasDuplicates = true;
                stack = this.contents.insertItem(i, stack, false);
                if (StackHelper.isEmpty(stack)) {
                    return;
                }
            }
        }
        if (fallback != -1) {
            this.contents.setStackInSlot(fallback, stack);
            return;
        }
        if (hasDuplicates) {
            return;
        }
        final TObjectIntHashMap<ItemRef> curSlot = (TObjectIntHashMap<ItemRef>)new TObjectIntHashMap();
        for (int j = 0; j < this.contents.getSlots(); ++j) {
            final ItemStack stackInSlot2 = this.contents.getStackInSlot(j);
            if (StackHelper.isEmpty(stackInSlot2)) {
                this.contents.setStackInSlot(j, stack);
                return;
            }
            final ItemRef ref = ItemRef.wrap(stackInSlot2);
            if (curSlot.containsKey((Object)ref)) {
                final int k = curSlot.get((Object)ref);
                this.contents.insertItem(k, stackInSlot2, false);
                this.contents.setStackInSlot(j, stack);
                return;
            }
            curSlot.put((Object)ref, j);
        }
        curSlot.clear();
        final int[] randomOrder = XURandom.createRandomOrder(this.contents.getSlots(), this.ordering);
        this.ordering = randomOrder;
        for (final int l : randomOrder) {
            final ItemStack stackInSlot3 = this.contents.getStackInSlot(l);
            if (StackHelper.isEmpty(stackInSlot3)) {
                this.contents.setStackInSlot(l, stack);
                return;
            }
            final ItemRef ref2 = ItemRef.wrapCrafting(stackInSlot3);
            if (curSlot.containsKey((Object)ref2)) {
                final int m = curSlot.get((Object)ref2);
                this.contents.insertItem(m, stack, false);
                this.contents.setStackInSlot(l, stack);
                return;
            }
            curSlot.put((Object)ref2, l);
        }
        int j = XURandom.rand.nextInt(27);
        this.contents.setStackInSlot(j, stack);
    }
    
    @Override
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return new ContainerTrashChest(this, player);
    }
    
    public static class ContainerTrashChest extends DynamicContainerTile
    {
        private TileTrashChest trashChest;
        
        public ContainerTrashChest(final TileTrashChest tile, final EntityPlayer player) {
            super(tile);
            this.trashChest = tile;
            this.addTitle(Lang.getItemName(tile.getXUBlock()), false);
            for (int j = 0; j < 3; ++j) {
                for (int k = 0; k < 9; ++k) {
                    this.addWidget(new WidgetSlotItemHandler((IItemHandler)tile.contents, k + j * 9, 4 + k * 18, 17 + j * 18));
                }
            }
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
        }
        
        @ItemStackNonNull
        @Override
        public ItemStack func_82846_b(final EntityPlayer par1EntityPlayer, final int par2) {
            ItemStack itemstack = StackHelper.empty();
            final Slot slot = this.field_75151_b.get(par2);
            if (par2 >= this.playerSlotsStart) {
                if (slot != null && slot.func_75216_d()) {
                    final ItemStack otherItemStack = slot.func_75211_c();
                    if (StackHelper.isNull(otherItemStack)) {
                        return StackHelper.empty();
                    }
                    itemstack = otherItemStack.func_77946_l();
                    if (!this.trashChest.field_145850_b.field_72995_K) {
                        this.trashChest.insertStack(otherItemStack);
                    }
                    slot.func_75215_d(StackHelper.empty());
                }
                return itemstack;
            }
            return super.func_82846_b(par1EntityPlayer, par2);
        }
    }
}

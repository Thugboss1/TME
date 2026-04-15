// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.transfernodes;

import com.rwtema.extrautils2.gui.backend.WidgetClickMCButtonChoices;
import com.rwtema.extrautils2.gui.backend.IWidget;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.items.ItemHandlerHelper;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import com.rwtema.extrautils2.itemhandler.IItemHandlerCompat;
import net.minecraftforge.items.IItemHandler;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.fluids.capability.IFluidHandler;
import com.rwtema.extrautils2.utils.CapGetter;
import net.minecraft.tileentity.TileEntity;
import com.google.common.collect.Lists;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import java.util.List;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import com.rwtema.extrautils2.itemhandler.SingleStackHandlerFilter;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;

public class GrocketTransferFilter extends Grocket implements IDynamicHandler
{
    public SingleStackHandlerFilter.EitherFilter filter;
    public NBTSerializable.NBTEnum<Limit> limit;
    public NBTSerializable.NBTEnum<Order> order;
    
    public GrocketTransferFilter() {
        this.filter = this.registerNBT("filter", new SingleStackHandlerFilter.EitherFilter());
        this.limit = this.registerNBT("limit", new NBTSerializable.NBTEnum<Limit>(Limit.UNLIMITED));
        this.order = this.registerNBT("order", new NBTSerializable.NBTEnum<Order>(Order.Normal));
    }
    
    @Override
    public List<ItemStack> getDrops() {
        if (StackHelper.isNonNull(this.filter.getStack())) {
            final List<ItemStack> drops = Lists.newArrayList((Iterable)super.getDrops());
            drops.add(this.filter.getStack());
            return drops;
        }
        return super.getDrops();
    }
    
    @Override
    public <T> T getInterface(final TileEntity tileEntity, final CapGetter<T> capability) {
        if (capability == CapGetter.FluidHandler) {
            final IFluidHandler handler = CapGetter.FluidHandler.getInterface((ICapabilityProvider)tileEntity, this.side.func_176734_d());
            if (handler != null) {
                return (T)new IFluidHandler() {
                    public IFluidTankProperties[] getTankProperties() {
                        return handler.getTankProperties();
                    }
                    
                    public int fill(final FluidStack resource, final boolean doFill) {
                        if (resource == null || !GrocketTransferFilter.this.filter.matches(resource)) {
                            return 0;
                        }
                        return handler.fill(resource, doFill);
                    }
                    
                    @Nullable
                    public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                        if (resource == null || !GrocketTransferFilter.this.filter.matches(resource)) {
                            return null;
                        }
                        return handler.drain(resource, doDrain);
                    }
                    
                    @Nullable
                    public FluidStack drain(final int maxDrain, final boolean doDrain) {
                        if (maxDrain == 0) {
                            return null;
                        }
                        final FluidStack drain = handler.drain(maxDrain, false);
                        if (drain == null || !GrocketTransferFilter.this.filter.matches(drain)) {
                            return null;
                        }
                        if (doDrain) {
                            return handler.drain(maxDrain, true);
                        }
                        return drain;
                    }
                };
            }
        }
        if (capability == CapGetter.ItemHandler) {
            final IItemHandler handler2 = CapGetter.ItemHandler.getInterface((ICapabilityProvider)tileEntity, this.side.func_176734_d());
            if (handler2 != null) {
                return (T)new IItemHandlerCompat() {
                    @Override
                    public int getSlots() {
                        return handler2.getSlots();
                    }
                    
                    @ItemStackNonNull
                    @Override
                    public ItemStack getStackInSlot(final int slot) {
                        return handler2.getStackInSlot(slot);
                    }
                    
                    @ItemStackNonNull
                    @Override
                    public ItemStack insertItem(final int slot, @ItemStackNonNull final ItemStack stack, final boolean simulate) {
                        if (StackHelper.isNull(stack)) {
                            return StackHelper.empty();
                        }
                        if (!GrocketTransferFilter.this.filter.matches(stack)) {
                            return stack;
                        }
                        final Limit limit = GrocketTransferFilter.this.limit.value;
                        if (limit == Limit.UNLIMITED) {
                            return handler2.insertItem(slot, stack, simulate);
                        }
                        if (limit == Limit.SINGLE) {
                            if (StackHelper.isNonNull(handler2.getStackInSlot(slot))) {
                                return stack;
                            }
                        }
                        else {
                            final ItemStack test = handler2.insertItem(slot, stack, true);
                            if (test == stack || (StackHelper.isNonNull(test) && StackHelper.getStacksize(test) == StackHelper.getStacksize(stack))) {
                                return stack;
                            }
                        }
                        for (int i = 0; i < handler2.getSlots(); ++i) {
                            if (i != slot) {
                                final ItemStack stackInSlot = handler2.getStackInSlot(i);
                                if (StackHelper.isNonNull(stackInSlot) && ItemHandlerHelper.canItemStacksStack(stackInSlot, stack)) {
                                    return stack;
                                }
                            }
                        }
                        if (limit != Limit.SINGLE || StackHelper.getStacksize(stack) <= 1) {
                            return handler2.insertItem(slot, stack, simulate);
                        }
                        final ItemStack singleVariant = ItemHandlerHelper.copyStackWithSize(stack, 1);
                        final boolean success = StackHelper.isNull(handler2.insertItem(slot, singleVariant, simulate));
                        if (success) {
                            return ItemHandlerHelper.copyStackWithSize(stack, StackHelper.getStacksize(stack) - 1);
                        }
                        return stack;
                    }
                    
                    @ItemStackNonNull
                    @Override
                    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
                        if (amount == 0) {
                            return StackHelper.empty();
                        }
                        final ItemStack itemStack = handler2.extractItem(slot, amount, true);
                        if (StackHelper.isNull(itemStack)) {
                            return StackHelper.empty();
                        }
                        if (!GrocketTransferFilter.this.filter.matches(itemStack)) {
                            return StackHelper.empty();
                        }
                        if (simulate) {
                            return itemStack;
                        }
                        return handler2.extractItem(slot, amount, false);
                    }
                };
            }
        }
        return super.getInterface(tileEntity, capability);
    }
    
    @Override
    public GrocketType getType() {
        return GrocketType.FILTER_ITEMS;
    }
    
    @Override
    public float getPower() {
        return Float.NaN;
    }
    
    @Override
    public boolean onActivated(final EntityPlayer playerIn, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!this.holder.func_145831_w().field_72995_K) {
            this.holder.openGui(playerIn, this);
        }
        return true;
    }
    
    @Override
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return new TransferNodeContainer(player);
    }
    
    enum Order
    {
        Normal, 
        Reverse;
    }
    
    enum Limit
    {
        UNLIMITED, 
        SINGLE, 
        SINGLESTACK;
    }
    
    public class TransferNodeContainer extends DynamicContainerTile
    {
        public TransferNodeContainer(final EntityPlayer player) {
            super(GrocketTransferFilter.this.holder);
            this.addTitle("Transfer Filter");
            this.crop();
            this.addWidget(GrocketTransferFilter.this.filter.newSlot(4, this.height + 4));
            this.addWidget(new WidgetClickMCButtonChoices<Limit>(26, this.height + 4) {
                @Override
                protected void onSelectedServer(final Limit marker) {
                    GrocketTransferFilter.this.limit.value = marker;
                    GrocketTransferFilter.this.markDirty();
                }
                
                @Override
                public Limit getSelectedValue() {
                    return GrocketTransferFilter.this.limit.value;
                }
            }.addChoice(Limit.UNLIMITED, "Unlimited", null).addChoice(Limit.SINGLE, "Single Item", null).addChoice(Limit.SINGLESTACK, "Single Stack", null));
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
        }
    }
}
